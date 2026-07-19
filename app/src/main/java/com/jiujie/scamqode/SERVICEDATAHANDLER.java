package com.jiujie.scamqode;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.jiujie.scamqode.R;
import com.jiujie.scamqode.aesrsautil.AES;
import com.jiujie.scamqode.aesrsautil.ConvertUtils;
import com.jiujie.scamqode.aesrsautil.EncryRequestUtil;
import com.jiujie.scamqode.aesrsautil.SecureRandomUtil;
import com.jiujie.scamqode.ui.main.BasicInfo;
import com.jiujie.scamqode.ui.main.DatePickerEvent;
import com.jiujie.scamqode.ui.main.KeyValuePair;
import com.jiujie.scamqode.ui.main.SharedPreferencesUtil;
import com.jiujie.scamqode.ui.main.StudentDataBase;
import com.jiujie.scamqode.ui.main.StudentsDao;
import com.jiujie.scamqode.ui.main.UploadStatusEvent;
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
    /** 与后端 AppUserController.modifyClockInData 中 email 参数对应：2=新增 */
    public static final String UPLOAD_OP_ADD = "2";
    /** 3=修改 */
    public static final String UPLOAD_OP_MODIFY = "3";
    /** 4=删除 */
    public static final String UPLOAD_OP_DELETE = "4";
    public static final int UPLOAD_FLAG_ADD = 2;
    public static final int UPLOAD_FLAG_MODIFY = 3;
    public static final int UPLOAD_FLAG_DELETE = 4;
    StudentsDao clockInDao;
    long curDayZeroTime;
    private Handler handler;
    protected SharedPreferencesUtil sp;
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
                        UploadRetryTracker.this.lambda$finish$0$SERVICEDATAHANDLER$UploadRetryTracker(success, total);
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
        final int operation;
        final int sessionId;
        final SharedPreferencesUtil sp;

        UploadPayload(Context appContext, SharedPreferencesUtil sp, BasicInfo basicInfo, int sessionId, int operation) {
            this.appContext = appContext;
            this.sp = sp;
            this.basicInfo = basicInfo;
            this.sessionId = sessionId;
            this.operation = operation;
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
                public final void run() {
                    SERVICEDATAHANDLER.lambda$retryPendingUploads$4(appCtx, listener, manualTrigger);
                }
            });
            return true;
        }
        Log.i("SERVICEDATAHANDLER", "距离上次重试间隔过短，暂不执行");
        return false;
    }

    static /* synthetic */ void lambda$retryPendingUploads$4(Context appCtx, final UploadRetryListener listener, boolean manualTrigger) {
        Handler handler;
        Runnable runnable;
        final int sessionId = -1;
        boolean callbackTriggered = false;
        int sessionId2 = -1;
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
                        if (callbackTriggered || sessionId != -1 || listener == null) {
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
                        if (callbackTriggered || sessionId != -1 || listener == null) {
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
                    sessionId2 = SESSION_COUNTER.incrementAndGet();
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
                    if (!callbackTriggered && listener != null) {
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
                    Log.e("SERVICEDATAHANDLER", "补传任务执行失败", e2);
                    if (listener != null && !callbackTriggered) {
                        UploadRetryTracker tracker = sessionId2 > 0 ? RETRY_SESSIONS.remove(sessionId2) : null;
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
                    if (callbackTriggered || sessionId != -1 || listener == null) {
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
                if (!callbackTriggered && sessionId == -1 && listener != null) {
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
            Log.e("SERVICEDATAHANDLER", "补传任务执行失败", e3);
        } catch (Throwable th2) {
            if (!callbackTriggered && listener != null) {
                MAIN_HANDLER.post(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$CzmicMW2ZUpzscQR0lKEoDulOSs
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.onUploadFinished(-1, 0, 0);
                    }
                });
            }
            throw th2;
        }
    }

    public void hebingData(Context context) {
        this.sp = SharedPreferencesUtil.getInstance(context);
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
        this.sp = prefs;
        final UploadPayload payload = new UploadPayload(appCtx, prefs, basicInfo, sessionId, upFlag);
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$SERVICEDATAHANDLER$FQTlCsVJ55agVGh8rX21PTpkW6U
            @Override // java.lang.Runnable
            public final void run() {
                SERVICEDATAHANDLER.this.lambda$shangchuan$5$SERVICEDATAHANDLER(appCtx, context, upFlag, payload);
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
        if (!this.sp.getEmail().equals("")) {
            Log.i("TAG", "查询打卡数据更新本地  login handlerQueryClockInCallBack。");
            try {
                TreeMap<String, Object> params = new TreeMap<>();
                params.put(NotificationCompat.CATEGORY_EMAIL, this.sp.getEmail());
                params.put("accessToken", this.sp.getToken());
                params.put("userId", this.sp.getUserId());
                params.put("clockInData", this.sp.getEmail());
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
                                                Log.i("insertClockInModel2", String.valueOf(SERVICEDATAHANDLER.this.sp.getPLCount()));
                                                Log.i("insertClockInModel2内 ", String.valueOf(m.getId()) + "--------" + m.getDuration());
                                                SERVICEDATAHANDLER.this.sp.setPLCount(Long.parseLong(m.getDuration()));
                                                SERVICEDATAHANDLER.this.sp.setEveryDayPLTime(Long.parseLong(m.getReserve1()));
                                            }
                                        }
                                        if (!clockInDataJson.isEmpty()) {
                                            List<EveryDayDataModel> everyDayDataModelList = SERVICEDATAHANDLER.this.user.getClockDays();
                                            for (EveryDayDataModel everyDayDataModel : everyDayDataModelList) {
                                                ClockInModel clockInModel = new ClockInModel();
                                                Log.i("TAG", "设置有效日期11----" + SERVICEDATAHANDLER.this.sp.getPLCount() + "--- onResume-----" + everyDayDataModel.getClockTimes());
                                                if (Long.parseLong(everyDayDataModel.getDate()) == SERVICEDATAHANDLER.this.curDayZeroTime) {
                                                    long comp = SERVICEDATAHANDLER.this.sp.getPLCount();
                                                    if (comp < Long.parseLong(everyDayDataModel.getClockTimes())) {
                                                        SERVICEDATAHANDLER.this.sp.setPLCount(Long.parseLong(everyDayDataModel.getClockTimes()));
                                                        clockInModel.setDuration(everyDayDataModel.getClockTimes());
                                                    } else {
                                                        clockInModel.setDuration(String.valueOf(comp));
                                                    }
                                                    SERVICEDATAHANDLER.this.sp.setEveryDayPLTime(Long.parseLong(everyDayDataModel.getTarTimes()));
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
                                                SERVICEDATAHANDLER.this.sp.setPLCount(0L);
                                                ClockInModel clockInModel2 = new ClockInModel();
                                                clockInModel2.setId(SERVICEDATAHANDLER.this.curDayZeroTime);
                                                clockInModel2.setDuration(String.valueOf(SERVICEDATAHANDLER.this.sp.getPLCount()));
                                                clockInModel2.setReserve1(String.valueOf(SERVICEDATAHANDLER.this.sp.getEveryDayPLTime()));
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
                                                    long ss = SERVICEDATAHANDLER.this.curDayZeroTime - SERVICEDATAHANDLER.this.clockInModels.get(i).id;
                                                    if (SERVICEDATAHANDLER.this.curDayZeroTime == SERVICEDATAHANDLER.this.clockInModels.get(0).id) {
                                                        ss++;
                                                    }
                                                    if (ss > (i * 86400000) + 86400000) {
                                                        Log.i("sevenDayFlag-小于GG", SERVICEDATAHANDLER.this.curDayZeroTime + "----" + SERVICEDATAHANDLER.this.clockInModels.get(i).id + "-----------" + String.valueOf(SERVICEDATAHANDLER.this.curDayZeroTime - SERVICEDATAHANDLER.this.clockInModels.get(i).id) + "-----------" + SERVICEDATAHANDLER.this.clockInModels.get(i).getDuration());
                                                        SERVICEDATAHANDLER.this.sp.setLEIJIxuxuexi(SERVICEDATAHANDLER.this.clockInModels.size());
                                                        Log.i("countcount-3GG", String.valueOf(SERVICEDATAHANDLER.this.count));
                                                        SERVICEDATAHANDLER.this.sp.setLianxuxuexi(SERVICEDATAHANDLER.this.count);
                                                        SERVICEDATAHANDLER.this.count = 0;
                                                        break;
                                                    }
                                                    SERVICEDATAHANDLER.this.count++;
                                                    Log.i("countcount-ee3GG", String.valueOf(SERVICEDATAHANDLER.this.count));
                                                    SERVICEDATAHANDLER.this.sp.setLEIJIxuxuexi(SERVICEDATAHANDLER.this.clockInModels.size());
                                                    SERVICEDATAHANDLER.this.sp.setLianxuxuexi(SERVICEDATAHANDLER.this.count);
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
            if (payload.appContext != null) {
                NetworkUtil.setConnectUrl(payload.appContext.getString(R.string.server_base_url));
            }
            Log.i("SERVICEDATAHANDLER", "上传扫码数据, op=" + upFlag + ", url=" + NetworkUtil.modifyClockInDataUrl());
            BasicInfo serverInfo = prepareServerPayload(payload.basicInfo, payload.operation);
            Log.i("SERVICEDATAHANDLER", "字段映射 barCode=" + serverInfo.getBarCode()
                    + ", reserved2=" + serverInfo.getReserved2()
                    + ", commodityRemarks=" + serverInfo.getCommodityRemarks()
                    + ", reserved1=" + serverInfo.getReserved1()
                    + ", commodityName=" + serverInfo.getCommodityName()
                    + ", commodityBrand=" + serverInfo.getCommodityBrand()
                    + ", isvCode=" + serverInfo.getIsvCode()
                    + ", isvOwnerCode=" + serverInfo.getIsvOwnerCode());
            TreeMap<String, Object> params = new TreeMap<>();
            params.put(NotificationCompat.CATEGORY_EMAIL, upFlag);
            if (payload.sp != null) {
                prefs = payload.sp;
            } else {
                prefs = payload.appContext != null ? SharedPreferencesUtil.getInstance(payload.appContext) : null;
            }
            if (prefs == null) {
                prefs = this.sp;
            } else {
                this.sp = prefs;
            }
            params.put("accessToken", prefs != null ? prefs.getToken() : "");
            params.put("userId", "sp.getUserId()");
            String clockInDataJson = new Gson().toJson(serverInfo);
            params.put("clockInData", clockInDataJson);
            Log.i("SERVICEDATAHANDLER", "clockInData JSON: " + clockInDataJson);
            String aesKey = SecureRandomUtil.getRandom(16);
            ArrayList<KeyValuePair> connectDatas = EncryRequestUtil.encryRequestData(params, aesKey);
            Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.jiujie.scamqode.SERVICEDATAHANDLER.4
                @Override // android.os.Handler
                public void handleMessage(Message msg) {
                    super.handleMessage(msg);
                    String result = msg.obj instanceof String ? (String) msg.obj : null;
                    if (result != null) {
                        Log.i("SERVICEDATAHANDLER", "上传接口返回: " + result);
                    }
                    if (isUploadResponseSuccess(result)) {
                        if (isBackendJspRedirectFailure(result)) {
                            Log.w("SERVICEDATAHANDLER", "后端已保存数据，但成功页 JSP 缺失，按上传成功处理");
                        }
                        SERVICEDATAHANDLER.this.markUploadResult(payload, true, null);
                        return;
                    }
                    String error = result != null ? result : "网络连接异常";
                    Log.e("SERVICEDATAHANDLER", "上传失败: " + error);
                    SERVICEDATAHANDLER.this.markUploadResult(payload, false, error);
                }
            };
            this.handler = handler;
            NetworkUtil.postRequest(connectDatas, NetworkUtil.modifyClockInDataUrl(), handler);
        } catch (Exception e) {
            Log.e("SERVICEDATAHANDLER", "上传过程中发生异常", e);
            markUploadResult(payload, false, e.getMessage());
        }
    }

    private static boolean isBackendJspRedirectFailure(String result) {
        if (TextUtils.isEmpty(result)) {
            return false;
        }
        return result.contains("modifyClockInData.jsp") && result.contains("not found");
    }

    private static boolean isUploadResponseSuccess(String result) {
        if (TextUtils.isEmpty(result)) {
            return false;
        }
        if (isBackendJspRedirectFailure(result)) {
            return true;
        }
        try {
            JSONObject json = new JSONObject(result);
            if (json.has("code")) {
                String code = String.valueOf(json.get("code"));
                return "200".equals(code);
            }
        } catch (JSONException e) {
            if (result.contains("<html") || result.contains("<!doctype")) {
                return false;
            }
            return !result.contains("错误") && !result.contains("失败");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markUploadResult(final UploadPayload payload, final boolean success, final String errorMessage) {
        if (payload == null || payload.basicInfo == null) {
            return;
        }
        final BasicInfo info = payload.basicInfo;
        final Context appCtx = payload.appContext;
        final int sessionId = payload.sessionId;
        final int operation = payload.operation;
        final int entityId = info.getId();
        final String barcode = info.getBarCode();
        if (operation == UPLOAD_FLAG_DELETE) {
            postUploadStatusEvent(entityId, barcode, info.getReserved1(), success, errorMessage, operation);
            notifyUploadTracker(sessionId, success);
            Log.i("SERVICEDATAHANDLER", "删除同步完成 - barcode=" + barcode + ", success=" + success);
            return;
        }
        final String updatedReserved1 = buildReserved1Status(info.getReserved1(), success);
        info.setReserved1(updatedReserved1);
        if (appCtx != null) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    SERVICEDATAHANDLER.this.lambda$markUploadResult$6$SERVICEDATAHANDLER(entityId, appCtx, barcode, info, updatedReserved1, success, errorMessage, sessionId, operation);
                }
            }).start();
            return;
        }
        postUploadStatusEvent(entityId, barcode, updatedReserved1, success, errorMessage, operation);
        notifyUploadTracker(sessionId, success);
        Log.i("SERVICEDATAHANDLER", "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
    }

    private void postUploadStatusEvent(int basicInfoId, String barcode, String reserved1, boolean success, String errorMessage, int operation) {
        EventBus.getDefault().post(new UploadStatusEvent(basicInfoId, barcode, reserved1, success, errorMessage, operation));
    }

    public /* synthetic */ void lambda$markUploadResult$6$SERVICEDATAHANDLER(int entityId, Context appCtx, String barcode, BasicInfo info, String updatedReserved1, boolean success, String errorMessage, int sessionId, int operation) {
        int targetId = entityId;
        try {
            StudentDataBase database = StudentDataBase.getDatabase(appCtx);
            StudentsDao dao = database.studentsDao();
            if (targetId == 0) {
                if (!TextUtils.isEmpty(barcode)) {
                    List<BasicInfo> matches = dao.getRecordsByBarcode(barcode);
                    if (matches != null && !matches.isEmpty()) {
                        targetId = matches.get(0).getId();
                        info.setId(targetId);
                    }
                }
            }
            if (targetId != 0) {
                try {
                    dao.updateReserved1ById(targetId, updatedReserved1);
                } catch (Exception e) {
                    Log.e("SERVICEDATAHANDLER", "更新上传状态失败", e);
                }
            } else {
                Log.w("SERVICEDATAHANDLER", "未能确定要更新的记录ID");
            }
        } catch (Exception e) {
            Log.e("SERVICEDATAHANDLER", "更新上传状态失败", e);
        } finally {
            postUploadStatusEvent(targetId != 0 ? targetId : entityId, barcode, updatedReserved1, success, errorMessage, operation);
            notifyUploadTracker(sessionId, success);
            Log.i("SERVICEDATAHANDLER", "上传完成 - sessionId=" + sessionId + ", barcode=" + barcode + ", success=" + success + ", error=" + errorMessage);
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

    private static BasicInfo prepareServerPayload(BasicInfo source, int operation) {
        BasicInfo info = BasicInfo.copyOf(source);
        if (operation == UPLOAD_FLAG_DELETE || operation == UPLOAD_FLAG_MODIFY) {
            String normalized = normalizePhonenumForServerLookup(info.getReserved1());
            Log.i("SERVICEDATAHANDLER", "phonenum 还原: " + info.getReserved1() + " -> " + normalized);
            info.setReserved1(normalized);
        }
        return info;
    }

    /** 后端 deleteRowsByTimeAndCode 用 username+phonenum 精确匹配，入库 phonenum 为「时间戳+未上传」。 */
    private static String normalizePhonenumForServerLookup(String reserved1) {
        String digits = extractLeadingDigits(reserved1);
        if (!TextUtils.isEmpty(digits)) {
            return digits + "未上传";
        }
        if (!TextUtils.isEmpty(reserved1) && reserved1.contains("已上传")) {
            return reserved1.replace("已上传", "未上传");
        }
        return reserved1;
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
