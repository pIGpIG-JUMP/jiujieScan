package com.jiujie.scamqode;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.jiujie.scamqode.aesrsautil.AES;
import com.jiujie.scamqode.aesrsautil.ConvertUtils;
import com.jiujie.scamqode.aesrsautil.EncryRequestUtil;
import com.jiujie.scamqode.aesrsautil.SecureRandomUtil;
import com.jiujie.scamqode.p003ui.main.BasicInfo;
import com.jiujie.scamqode.p003ui.main.DatePickerEvent;
import com.jiujie.scamqode.p003ui.main.KeyValuePair;
import com.jiujie.scamqode.p003ui.main.SharedPreferencesUtil;
import com.jiujie.scamqode.p003ui.main.StudentDataBase;
import com.jiujie.scamqode.p003ui.main.StudentsDao;
import com.jiujie.scamqode.p003ui.main.UploadStatusEvent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class SERVICEDATAHANDLER {
    private static final long RETRY_INTERVAL_MS = 60000;
    private static final long RETRY_LOOKBACK_MS = 2592000000L;
    StudentsDao clockInDao;
    long curDayZeroTime;
    private Handler handler;

    /* JADX INFO: renamed from: sp */
    protected SharedPreferencesUtil f255sp;
    ClockInfoModel user;
    private static final ExecutorService RETRY_EXECUTOR = Executors.newSingleThreadExecutor();
    private static final AtomicBoolean IS_RETRYING = new AtomicBoolean(false);
    private static final AtomicInteger SESSION_COUNTER = new AtomicInteger(1000);
    private static volatile long lastRetryTimestamp = 0;
    private static final ConcurrentHashMap<Integer, UploadRetryTracker> RETRY_SESSIONS = new ConcurrentHashMap<>();
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    List<ClockInModel> hadleUpDataToServiceLists = new ArrayList();
    List<ClockInModel> queryLocalDataList = new ArrayList();
    List<ClockInModel> clockInModels = new ArrayList();
    int count = 0;
    private Handler handlerQueryLocalData = new Handler() { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            List<ClockInModel> clockInModelsSelect = new ArrayList<>();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            boolean z = false;
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(11, 0);
            calendar.set(14, 0);
            Date zero = calendar.getTime();
            long curDayZeroTime = zero.getTime();
            if (SERVICEDATAHANDLER.this.queryLocalDataList != null) {
                for (ClockInModel item : SERVICEDATAHANDLER.this.queryLocalDataList) {
                    Log.i("lessonGrammarDao11-合并", item.getId() + "     item=" + item.getDuration() + "     item= " + item.getReserve1());
                    long dur = Long.parseLong(item.getDuration());
                    long tar = Long.parseLong(item.getReserve1());
                    if ((dur > tar ? true : z) | (curDayZeroTime != item.getId() ? z : true)) {
                        clockInModelsSelect.add(item);
                        Log.i("lessonGrammarDao12-合并", item.getId() + "     item=" + item.getDuration() + "     item= " + item.getReserve1());
                    }
                    zero = zero;
                    z = false;
                }
                SERVICEDATAHANDLER.this.queryLocalDataList.clear();
                SERVICEDATAHANDLER.this.queryLocalDataList.addAll(clockInModelsSelect);
                try {
                    SERVICEDATAHANDLER.this.handlerQueryClockInCallBack();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };
    private final Handler handlerUpDataToSrevice = new Handler(Looper.getMainLooper()) { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.5
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (!(msg.obj instanceof UploadPayload)) {
                Log.w("SERVICEDATAHANDLER", "handleMessage: UploadPayload 缺失，无法执行上传");
                return;
            }
            UploadPayload payload = (UploadPayload) msg.obj;
            try {
                SERVICEDATAHANDLER.this.handlerClockInCallBack(payload, String.valueOf(msg.arg1));
            } catch (Exception e) {
                Log.e("SERVICEDATAHANDLER", "执行上传任务失败", e);
                SERVICEDATAHANDLER.this.markUploadResult(payload, false, e.getMessage());
            }
        }
    };

    public interface UploadRetryListener {
        void onUploadFinished(int sessionId, int successCount, int totalCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class UploadRetryTracker {
        final UploadRetryListener listener;
        final boolean manualTrigger;
        final int sessionId;
        final int totalCount;
        final AtomicInteger successCount = new AtomicInteger(0);
        final AtomicInteger completedCount = new AtomicInteger(0);

        UploadRetryTracker(int sessionId, int totalCount, boolean manualTrigger, UploadRetryListener listener) {
            this.sessionId = sessionId;
            this.totalCount = totalCount;
            this.manualTrigger = manualTrigger;
            this.listener = listener;
        }

        void recordResult(boolean success) {
            if (success) {
                this.successCount.incrementAndGet();
            }
            int done = this.completedCount.incrementAndGet();
            if (done >= this.totalCount) {
                finish();
            }
        }

        private void finish() {
            SERVICEDATAHANDLER.RETRY_SESSIONS.remove(Integer.valueOf(this.sessionId));
            SERVICEDATAHANDLER.IS_RETRYING.set(false);
            if (this.listener != null) {
                final int success = this.successCount.get();
                final int total = this.totalCount;
                SERVICEDATAHANDLER.MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$UploadRetryTracker$2Z1JV8VfVtGsUMKYYaVkQ99gsvY
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$finish$0$SERVICEDATAHANDLER$UploadRetryTracker(success, total);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$finish$0$SERVICEDATAHANDLER$UploadRetryTracker(int success, int total) {
            this.listener.onUploadFinished(this.sessionId, success, total);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class UploadPayload {
        final Context appContext;
        final BasicInfo basicInfo;
        final int sessionId;

        /* JADX INFO: renamed from: sp */
        final SharedPreferencesUtil f256sp;

        UploadPayload(Context appContext, SharedPreferencesUtil sp, BasicInfo basicInfo, int sessionId) {
            this.appContext = appContext;
            this.f256sp = sp;
            this.basicInfo = basicInfo;
            this.sessionId = sessionId;
        }
    }

    public static boolean retryPendingUploads(Context context) {
        return retryPendingUploads(context, false, null);
    }

    public static boolean retryPendingUploads(Context context, final boolean manualTrigger, final UploadRetryListener listener) {
        if (context == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (manualTrigger || now - lastRetryTimestamp >= 60000) {
            if (!IS_RETRYING.compareAndSet(false, true)) {
                Log.i("SERVICEDATAHANDLER", "已有重试任务在执行，忽略本次请求");
                return false;
            }
            final Context appCtx = context.getApplicationContext();
            RETRY_EXECUTOR.execute(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$hFpbOWyaZYtnqbeoMlaZAfRIOV4
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    SERVICEDATAHANDLER.lambda$retryPendingUploads$4(appCtx, listener, manualTrigger);
                }
            });
            return true;
        }
        Log.i("SERVICEDATAHANDLER", "距离上次重试间隔过短，暂不执行");
        return false;
    }

    static /* synthetic */ void lambda$retryPendingUploads$4(Context appCtx, final UploadRetryListener listener, boolean manualTrigger) throws Throwable {
        Handler handler;
        Runnable runnable;
        final int sessionId = -1;
        boolean callbackTriggered = false;
        try {
            try {
                lastRetryTimestamp = System.currentTimeMillis();
                StudentDataBase database = StudentDataBase.getDatabase(appCtx);
                StudentsDao dao = database.studentsDao();
                List<BasicInfo> pendingList = dao.getByReserved1Status("未上传");
                try {
                    if (pendingList == null || pendingList.isEmpty()) {
                        Log.i("SERVICEDATAHANDLER", "没有需要补传的记录");
                        if (listener != null) {
                            MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$P1MhT2Qoju0FxiPZM1evMgLHssc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    listener.onUploadFinished(-1, 0, 0);
                                }
                            });
                            callbackTriggered = true;
                        }
                        IS_RETRYING.set(false);
                        if (callbackTriggered || -1 != -1 || listener == null) {
                            return;
                        }
                        MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                            @Override // java.lang.Runnable
                            public final void run() {
                                listener.onUploadFinished(-1, 0, 0);
                            }
                        });
                        return;
                    }
                    long cutoff = System.currentTimeMillis() - RETRY_LOOKBACK_MS;
                    List<BasicInfo> filtered = new ArrayList<>();
                    for (BasicInfo info : pendingList) {
                        if (info != null) {
                            long timestamp = parseReserved1Timestamp(info.getReserved1());
                            if (timestamp == -1 || timestamp >= cutoff) {
                                filtered.add(info);
                            }
                        }
                    }
                    if (filtered.isEmpty()) {
                        Log.i("SERVICEDATAHANDLER", "近30天内没有需要补传的记录");
                        if (listener != null) {
                            MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$w5Xx5bhQLIIc2j40qiJLfh2RDcM
                                @Override // java.lang.Runnable
                                public final void run() {
                                    listener.onUploadFinished(-1, 0, 0);
                                }
                            });
                            callbackTriggered = true;
                        }
                        IS_RETRYING.set(false);
                        if (callbackTriggered || -1 != -1 || listener == null) {
                            return;
                        }
                        MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                            @Override // java.lang.Runnable
                            public final void run() {
                                listener.onUploadFinished(-1, 0, 0);
                            }
                        });
                        return;
                    }
                    int sessionId2 = SESSION_COUNTER.incrementAndGet();
                    RETRY_SESSIONS.put(Integer.valueOf(sessionId2), new UploadRetryTracker(sessionId2, filtered.size(), manualTrigger, listener));
                    for (BasicInfo info2 : filtered) {
                        SERVICEDATAHANDLER handler2 = new SERVICEDATAHANDLER();
                        handler2.shangchuan(appCtx, info2, manualTrigger ? 3 : 2, sessionId2);
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    if (0 == 0 && sessionId2 == -1 && listener != null) {
                        handler = MAIN_HANDLER;
                        runnable = new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                            @Override // java.lang.Runnable
                            public final void run() {
                                listener.onUploadFinished(-1, 0, 0);
                            }
                        };
                        handler.post(runnable);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.e("SERVICEDATAHANDLER", "补传任务执行失败", e);
                    if (listener != null && 0 == 0) {
                        UploadRetryTracker tracker = -1 > 0 ? RETRY_SESSIONS.remove(-1) : null;
                        final int success = tracker != null ? tracker.successCount.get() : 0;
                        final int total = tracker != null ? tracker.totalCount : 0;
                        MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$hr3zWVinNgowwuL9cSzxOg9jZv4
                            @Override // java.lang.Runnable
                            public final void run() {
                                listener.onUploadFinished(sessionId, success, total);
                            }
                        });
                        callbackTriggered = true;
                    }
                    IS_RETRYING.set(false);
                    if (callbackTriggered || -1 != -1 || listener == null) {
                        return;
                    }
                    handler = MAIN_HANDLER;
                    runnable = new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                        @Override // java.lang.Runnable
                        public final void run() {
                            listener.onUploadFinished(-1, 0, 0);
                        }
                    };
                }
            } catch (Throwable th) {
                th = th;
                if (0 == 0 && -1 == -1 && listener != null) {
                    MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                        @Override // java.lang.Runnable
                        public final void run() {
                            listener.onUploadFinished(-1, 0, 0);
                        }
                    });
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            if (0 == 0) {
                MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.onUploadFinished(-1, 0, 0);
                    }
                });
            }
            throw th;
        }
    }

    public void hebingData(Context context) {
        this.f255sp = SharedPreferencesUtil.getInstance(context);
        StudentDataBase studentDb = StudentDataBase.getDatabase(context);
        this.clockInDao = studentDb.studentsDao();
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.1
            @Override // java.lang.Runnable
            public void run() {
                SERVICEDATAHANDLER servicedatahandler = SERVICEDATAHANDLER.this;
                servicedatahandler.queryLocalDataList = servicedatahandler.clockInDao.getAllClockInModel();
                if (SERVICEDATAHANDLER.this.queryLocalDataList != null) {
                    Message msg1 = new Message();
                    msg1.what = 0;
                    SERVICEDATAHANDLER.this.handlerQueryLocalData.sendMessage(msg1);
                }
            }
        }).start();
    }

    public void shangchuan(Context context, BasicInfo basicInfo, int upFlag) {
        shangchuan(context, basicInfo, upFlag, 0);
    }

    public void shangchuan(final Context context, BasicInfo basicInfo, final int upFlag, int sessionId) {
        if (context == null || basicInfo == null) {
            Log.w("SERVICEDATAHANDLER", "shangchuan: context 或 basicInfo 为空，跳过上传");
            return;
        }
        final Context appCtx = context.getApplicationContext();
        SharedPreferencesUtil prefs = SharedPreferencesUtil.getInstance(context);
        this.f255sp = prefs;
        final UploadPayload payload = new UploadPayload(appCtx, prefs, basicInfo, sessionId);
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$FQTlCsVJ55agVGh8rX21PTpkW6U
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$shangchuan$5$SERVICEDATAHANDLER(appCtx, context, upFlag, payload);
            }
        }).start();
    }

    public /* synthetic */ void lambda$shangchuan$5$SERVICEDATAHANDLER(Context appCtx, Context context, int upFlag, UploadPayload payload) {
        try {
            StudentDataBase studentDb = StudentDataBase.getDatabase(appCtx != null ? appCtx : context);
            StudentsDao studentsDao = studentDb.studentsDao();
            this.clockInDao = studentsDao;
            List<ClockInModel> allClockInModel = studentsDao.getAllClockInModel();
            this.hadleUpDataToServiceLists = allClockInModel;
            Log.i("lessonGrammarDao11-启动", String.valueOf(allClockInModel != null ? allClockInModel.size() : 0));
            Message msg1 = this.handlerUpDataToSrevice.obtainMessage();
            msg1.what = 0;
            msg1.arg1 = upFlag;
            msg1.obj = payload;
            this.handlerUpDataToSrevice.sendMessage(msg1);
        } catch (Exception e) {
            Log.e("SERVICEDATAHANDLER", "准备上传数据失败", e);
            markUploadResult(payload, false, "准备上传数据失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerQueryClockInCallBack() throws Exception {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(11, 0);
        calendar.set(14, 0);
        Date zero = calendar.getTime();
        this.curDayZeroTime = zero.getTime();
        if (!this.f255sp.getEmail().equals("")) {
            Log.i("TAG", "查询打卡数据更新本地  login handlerQueryClockInCallBack。");
            try {
                TreeMap<String, Object> params = new TreeMap<>();
                params.put(NotificationCompat.CATEGORY_EMAIL, this.f255sp.getEmail());
                params.put("accessToken", this.f255sp.getToken());
                params.put("userId", this.f255sp.getUserId());
                params.put("clockInData", this.f255sp.getEmail());
                final String aesKey = SecureRandomUtil.getRandom(16);
                ArrayList<KeyValuePair> connectDatas = EncryRequestUtil.encryRequestData(params, aesKey);
                this.handler = new Handler() { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.3
                    @Override // android.os.Handler
                    public void handleMessage(Message msg) {
                        super.handleMessage(msg);
                        if (msg.arg1 == 0) {
                            Log.i("TAG", "查询数据失败。");
                            return;
                        }
                        if (msg.arg1 == 1) {
                            String result = (String) msg.obj;
                            Log.i("SERVICEDATAHANDLER", "上传接口返回: " + result);
                            try {
                                JSONObject jasonObject = new JSONObject(result);
                                int msg1 = jasonObject.getInt(NotificationCompat.CATEGORY_MESSAGE);
                                String encryptData = jasonObject.getString("data");
                                String data = ConvertUtils.hexStringToString(AES.decryptFromBase64(encryptData, aesKey));
                                JSONObject decodeData = new JSONObject(data);
                                String clockData = decodeData.getString("clockData");
                                JSONObject clockInData = new JSONObject(clockData);
                                final String clockInDataJson = clockInData.getString("clockInData");
                                Log.d("TAG", ", clockDatatoken登录:" + clockInDataJson);
                                SERVICEDATAHANDLER.this.user = (ClockInfoModel) new Gson().fromJson(clockInDataJson, ClockInfoModel.class);
                                new Thread(new Runnable() { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        SERVICEDATAHANDLER.this.clockInDao.deleteClockInData();
                                        Map<String, ClockInModel> insertList = new HashMap<>();
                                        for (ClockInModel m : SERVICEDATAHANDLER.this.queryLocalDataList) {
                                            insertList.put(String.valueOf(m.getId()), m);
                                            Log.i("insertClockInModel2", String.valueOf(SERVICEDATAHANDLER.this.curDayZeroTime + "----------" + m.getId()) + "--------" + m.getDuration());
                                            if (m.getId() == SERVICEDATAHANDLER.this.curDayZeroTime) {
                                                Log.i("insertClockInModel2", String.valueOf(SERVICEDATAHANDLER.this.f255sp.getPLCount()));
                                                Log.i("insertClockInModel2内 ", String.valueOf(m.getId()) + "--------" + m.getDuration());
                                                SERVICEDATAHANDLER.this.f255sp.setPLCount(Long.parseLong(m.getDuration()));
                                                SERVICEDATAHANDLER.this.f255sp.setEveryDayPLTime(Long.parseLong(m.getReserve1()));
                                            }
                                        }
                                        if (!clockInDataJson.isEmpty()) {
                                            List<EveryDayDataModel> everyDayDataModelList = SERVICEDATAHANDLER.this.user.getClockDays();
                                            for (EveryDayDataModel everyDayDataModel : everyDayDataModelList) {
                                                ClockInModel clockInModel = new ClockInModel();
                                                Log.i("TAG", "设置有效日期11----" + SERVICEDATAHANDLER.this.f255sp.getPLCount() + "--- onResume-----" + everyDayDataModel.getClockTimes());
                                                if (Long.parseLong(everyDayDataModel.getDate()) == SERVICEDATAHANDLER.this.curDayZeroTime) {
                                                    long comp = SERVICEDATAHANDLER.this.f255sp.getPLCount();
                                                    if (comp < Long.parseLong(everyDayDataModel.getClockTimes())) {
                                                        SERVICEDATAHANDLER.this.f255sp.setPLCount(Long.parseLong(everyDayDataModel.getClockTimes()));
                                                        clockInModel.setDuration(everyDayDataModel.getClockTimes());
                                                    } else {
                                                        clockInModel.setDuration(String.valueOf(comp));
                                                    }
                                                    SERVICEDATAHANDLER.this.f255sp.setEveryDayPLTime(Long.parseLong(everyDayDataModel.getTarTimes()));
                                                } else {
                                                    clockInModel.setDuration(String.valueOf(everyDayDataModel.getClockTimes()));
                                                    Log.i("insertClockInModel1远程2", everyDayDataModel.getDate() + "--------" + everyDayDataModel.getClockTimes());
                                                }
                                                clockInModel.setId(Long.parseLong(everyDayDataModel.getDate()));
                                                clockInModel.setReserve1(everyDayDataModel.getTarTimes());
                                                Log.i("insertClockInModel1远程", everyDayDataModel.getDate() + "--------" + everyDayDataModel.getClockTimes());
                                                insertList.put(everyDayDataModel.getDate(), clockInModel);
                                            }
                                        }
                                        for (Map.Entry<String, ClockInModel> entry : insertList.entrySet()) {
                                            SERVICEDATAHANDLER.this.clockInDao.insertClockInModel(entry.getValue());
                                            Log.i("insertClockInModelIN", String.valueOf(entry.getKey()) + "------" + entry.getValue().getDuration());
                                        }
                                        List<ClockInModel> list = SERVICEDATAHANDLER.this.clockInDao.getAllClockInModel();
                                        if (list != null) {
                                            ClockInModel b = SERVICEDATAHANDLER.this.clockInDao.getClockInModelById(SERVICEDATAHANDLER.this.curDayZeroTime);
                                            if (b == null) {
                                                SERVICEDATAHANDLER.this.f255sp.setPLCount(0L);
                                                ClockInModel clockInModel2 = new ClockInModel();
                                                clockInModel2.setId(SERVICEDATAHANDLER.this.curDayZeroTime);
                                                clockInModel2.setDuration(String.valueOf(SERVICEDATAHANDLER.this.f255sp.getPLCount()));
                                                clockInModel2.setReserve1(String.valueOf(SERVICEDATAHANDLER.this.f255sp.getEveryDayPLTime()));
                                                SERVICEDATAHANDLER.this.clockInDao.insertClockInModel(clockInModel2);
                                            }
                                            List<ClockInModel> clockInModelsSelect = new ArrayList<>();
                                            SERVICEDATAHANDLER.this.clockInModels = SERVICEDATAHANDLER.this.clockInDao.getAllClockInModel();
                                            if (SERVICEDATAHANDLER.this.clockInModels != null) {
                                                for (ClockInModel item : SERVICEDATAHANDLER.this.clockInModels) {
                                                    Log.i("lessonGrammarDao登录", item.getId() + "     item=" + item.getDuration() + "     item= " + item.getReserve1());
                                                    long dur = Long.parseLong(item.getDuration());
                                                    long tar = Long.parseLong(item.getReserve1());
                                                    if (dur > tar) {
                                                        clockInModelsSelect.add(item);
                                                        Log.i("lessonGrammarDao12-登录启动", item.getId() + "     item=" + item.getDuration() + "     item= " + item.getReserve1());
                                                    }
                                                }
                                                SERVICEDATAHANDLER.this.clockInModels.clear();
                                                SERVICEDATAHANDLER.this.clockInModels.addAll(clockInModelsSelect);
                                                for (int i = 0; i < SERVICEDATAHANDLER.this.clockInModels.size(); i++) {
                                                    long ss = SERVICEDATAHANDLER.this.curDayZeroTime - SERVICEDATAHANDLER.this.clockInModels.get(i).f223id;
                                                    if (SERVICEDATAHANDLER.this.curDayZeroTime == SERVICEDATAHANDLER.this.clockInModels.get(0).f223id) {
                                                        ss++;
                                                    }
                                                    if (ss > (i * 86400000) + 86400000) {
                                                        Log.i("sevenDayFlag-小于GG", SERVICEDATAHANDLER.this.curDayZeroTime + "----" + SERVICEDATAHANDLER.this.clockInModels.get(i).f223id + "-----------" + String.valueOf(SERVICEDATAHANDLER.this.curDayZeroTime - SERVICEDATAHANDLER.this.clockInModels.get(i).f223id) + "-----------" + SERVICEDATAHANDLER.this.clockInModels.get(i).getDuration());
                                                        SERVICEDATAHANDLER.this.f255sp.setLEIJIxuxuexi(SERVICEDATAHANDLER.this.clockInModels.size());
                                                        Log.i("countcount-3GG", String.valueOf(SERVICEDATAHANDLER.this.count));
                                                        SERVICEDATAHANDLER.this.f255sp.setLianxuxuexi(SERVICEDATAHANDLER.this.count);
                                                        SERVICEDATAHANDLER.this.count = 0;
                                                        break;
                                                    }
                                                    SERVICEDATAHANDLER.this.count++;
                                                    Log.i("countcount-ee3GG", String.valueOf(SERVICEDATAHANDLER.this.count));
                                                    SERVICEDATAHANDLER.this.f255sp.setLEIJIxuxuexi(SERVICEDATAHANDLER.this.clockInModels.size());
                                                    SERVICEDATAHANDLER.this.f255sp.setLianxuxuexi(SERVICEDATAHANDLER.this.count);
                                                }
                                                SERVICEDATAHANDLER.this.count = 0;
                                            }
                                        }
                                        EventBus.getDefault().post(new DatePickerEvent("1111"));
                                    }
                                }).start();
                                if (msg1 == 10111) {
                                    Log.i("TAG", "查询数据成功。");
                                } else {
                                    Log.i("TAG", "查询数据失败。");
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                };
                NetworkUtil.postRequest(connectDatas, NetworkUtil.connectURL() + "/chaojia_ssm_app/appuser/queryClockInData.do", this.handler);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerClockInCallBack(final UploadPayload payload, String upFlag) {
        SharedPreferencesUtil prefs;
        if (payload == null || payload.basicInfo == null) {
            Log.w("SERVICEDATAHANDLER", "handlerClockInCallBack: payload 或 basicInfo 为空");
            if (payload != null) {
                markUploadResult(payload, false, "上传数据为空");
                return;
            }
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(11, 0);
        calendar.set(14, 0);
        Date zero = calendar.getTime();
        this.curDayZeroTime = zero.getTime();
        try {
            Log.i("everyDayDataList", "上传本地数据到服务器后台");
            new ClockInfoModel();
            TreeMap<String, Object> params = new TreeMap<>();
            params.put(NotificationCompat.CATEGORY_EMAIL, upFlag);
            if (payload.f256sp != null) {
                prefs = payload.f256sp;
            } else {
                prefs = payload.appContext != null ? SharedPreferencesUtil.getInstance(payload.appContext) : null;
            }
            if (prefs == null) {
                prefs = this.f255sp;
            } else {
                this.f255sp = prefs;
            }
            params.put("accessToken", prefs != null ? prefs.getToken() : "");
            params.put("userId", "sp.getUserId()");
            String str = new Gson().toJson(payload.basicInfo);
            params.put("clockInData", str);
            Log.i("TAG", "更改用户名发送字符json上传。------" + str);
            String aesKey = SecureRandomUtil.getRandom(16);
            ArrayList<KeyValuePair> connectDatas = EncryRequestUtil.encryRequestData(params, aesKey);
            Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.4
                @Override // android.os.Handler
                public void handleMessage(Message msg) {
                    super.handleMessage(msg);
                    Log.i("TAG", "扣扣11。         " + msg.toString());
                    if (msg.arg1 == 1) {
                        String result = msg.obj instanceof String ? (String) msg.obj : null;
                        if (result != null) {
                            Log.i("SERVICEDATAHANDLER", "上传接口返回: " + result);
                        }
                        SERVICEDATAHANDLER.this.markUploadResult(payload, true, null);
                        return;
                    }
                    Log.i("TAG", "更改用户名失败。");
                    SERVICEDATAHANDLER.this.markUploadResult(payload, false, "网络连接异常");
                }
            };
            this.handler = handler;
            NetworkUtil.postRequest(connectDatas, "http://47.244.134.9/mycloud_maneger_web-1.0-SNAPSHOT/modifyClockInData.do", handler);
            Log.i("TAG", "扣扣。         " + connectDatas.toString());
        } catch (Exception e) {
            Log.e("SERVICEDATAHANDLER", "上传过程中发生异常", e);
            markUploadResult(payload, false, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markUploadResult(final UploadPayload payload, final boolean success, final String errorMessage) {
        if (payload != null && payload.basicInfo != null) {
            final BasicInfo info = payload.basicInfo;
            final Context appCtx = payload.appContext;
            final int sessionId = payload.sessionId;
            final int entityId = info.getId();
            final String barcode = info.getBarCode();
            final String updatedReserved1 = buildReserved1Status(info.getReserved1(), success);
            info.setReserved1(updatedReserved1);
            if (appCtx != null) {
                new Thread(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$vHbvieG7ynpabZaiH9ls8oN-_XA
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f$0.lambda$markUploadResult$6$SERVICEDATAHANDLER(entityId, appCtx, barcode, info, updatedReserved1, success, errorMessage, sessionId);
                    }
                }).start();
                return;
            }
            EventBus.getDefault().post(new UploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage));
            notifyUploadTracker(sessionId, success);
            Log.i("SERVICEDATAHANDLER", "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    public /* synthetic */ void lambda$markUploadResult$6$SERVICEDATAHANDLER(int entityId, Context appCtx, String barcode, BasicInfo info, String updatedReserved1, boolean success, String errorMessage, int sessionId) throws Throwable {
        String str;
        String str2;
        int targetId;
        String str3;
        List<BasicInfo> matches;
        int targetId2;
        String str4 = errorMessage;
        String str5 = "SERVICEDATAHANDLER";
        int targetId3 = entityId;
        try {
            StudentDataBase database = StudentDataBase.getDatabase(appCtx);
            StudentsDao dao = database.studentsDao();
            try {
                if (targetId3 == 0) {
                    try {
                        if (TextUtils.isEmpty(barcode) || (matches = dao.getRecordsByBarcode(barcode)) == null || matches.isEmpty()) {
                            targetId2 = targetId3;
                        } else {
                            targetId3 = matches.get(0).getId();
                            info.setId(targetId3);
                            targetId2 = targetId3;
                        }
                        if (targetId2 != 0) {
                            try {
                                dao.updateReserved1ById(targetId2, updatedReserved1);
                            } catch (Exception e) {
                                e = e;
                                targetId = targetId2;
                                try {
                                    Log.e(str5, "更新上传状态失败", e);
                                    str3 = str5;
                                    try {
                                        EventBus.getDefault().post(new UploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage));
                                        notifyUploadTracker(sessionId, success);
                                        Log.i(str3, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
                                    } catch (Throwable th) {
                                        th = th;
                                        str2 = errorMessage;
                                        str = str3;
                                        notifyUploadTracker(sessionId, success);
                                        Log.i(str, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + str2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = str5;
                                    str2 = str4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = "SERVICEDATAHANDLER";
                                str2 = str4;
                                notifyUploadTracker(sessionId, success);
                                Log.i(str, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + str2);
                                throw th;
                            }
                        } else {
                            try {
                                Log.w("SERVICEDATAHANDLER", "未能确定要更新的记录ID");
                            } catch (Exception e2) {
                                e = e2;
                                targetId = targetId2;
                                Log.e(str5, "更新上传状态失败", e);
                                str3 = str5;
                                EventBus.getDefault().post(new UploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage));
                                notifyUploadTracker(sessionId, success);
                                Log.i(str3, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
                            } catch (Throwable th4) {
                                th = th4;
                                str = "SERVICEDATAHANDLER";
                                str2 = str4;
                                notifyUploadTracker(sessionId, success);
                                Log.i(str, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + str2);
                                throw th;
                            }
                        }
                        targetId = targetId2;
                        EventBus.getDefault().post(new UploadStatusEvent(targetId2, barcode, updatedReserved1, success, errorMessage));
                        notifyUploadTracker(sessionId, success);
                        Log.i("SERVICEDATAHANDLER", "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
                    } catch (Exception e3) {
                        e = e3;
                        targetId = targetId3;
                        Log.e(str5, "更新上传状态失败", e);
                        str3 = str5;
                        EventBus.getDefault().post(new UploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage));
                        notifyUploadTracker(sessionId, success);
                        Log.i(str3, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
                    } catch (Throwable th5) {
                        th = th5;
                        str = "SERVICEDATAHANDLER";
                        str2 = str4;
                        notifyUploadTracker(sessionId, success);
                        Log.i(str, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + str2);
                        throw th;
                    }
                }
                EventBus.getDefault().post(new UploadStatusEvent(targetId2, barcode, updatedReserved1, success, errorMessage));
                notifyUploadTracker(sessionId, success);
                Log.i("SERVICEDATAHANDLER", "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
            } catch (Exception e4) {
                e = e4;
                str4 = errorMessage;
                str5 = "SERVICEDATAHANDLER";
                Log.e(str5, "更新上传状态失败", e);
                str3 = str5;
                EventBus.getDefault().post(new UploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage));
                notifyUploadTracker(sessionId, success);
                Log.i(str3, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
            } catch (Throwable th6) {
                th = th6;
                str2 = errorMessage;
                str = "SERVICEDATAHANDLER";
                notifyUploadTracker(sessionId, success);
                Log.i(str, "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + str2);
                throw th;
            }
            targetId2 = targetId3;
            if (targetId2 != 0) {
                dao.updateReserved1ById(targetId2, updatedReserved1);
            } else {
                Log.w("SERVICEDATAHANDLER", "未能确定要更新的记录ID");
            }
            targetId = targetId2;
        } catch (Exception e5) {
            e = e5;
        } catch (Throwable th7) {
            th = th7;
            str = "SERVICEDATAHANDLER";
            str2 = str4;
        }
    }

    private void notifyUploadTracker(int sessionId, boolean success) {
        if (sessionId <= 0) {
            return;
        }
        UploadRetryTracker tracker = RETRY_SESSIONS.get(Integer.valueOf(sessionId));
        if (tracker != null) {
            tracker.recordResult(success);
        }
        Log.i("SERVICEDATAHANDLER", "补传统计 - sessionId=" + sessionId + ", success=" + success);
    }

    private String buildReserved1Status(String original, boolean success) {
        if (TextUtils.isEmpty(original)) {
            return System.currentTimeMillis() + (success ? "已上传" : "未上传");
        }
        if (success && original.contains("已上传")) {
            return original;
        }
        if (!success && original.contains("未上传")) {
            return original;
        }
        String digits = extractLeadingDigits(original);
        if (TextUtils.isEmpty(digits)) {
            digits = String.valueOf(System.currentTimeMillis());
        }
        return digits + (success ? "已上传" : "未上传");
    }

    private static String extractLeadingDigits(String value) {
        char c;
        if (TextUtils.isEmpty(value)) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < value.length() && (c = value.charAt(i)) >= '0' && c <= '9'; i++) {
            builder.append(c);
        }
        return builder.toString();
    }

    private static long parseReserved1Timestamp(String reserved1) {
        try {
            String digits = extractLeadingDigits(reserved1);
            if (TextUtils.isEmpty(digits)) {
                return -1L;
            }
            return Long.parseLong(digits);
        } catch (Exception e) {
            return -1L;
        }
    }
}
