package com.jiujie.scamqode.ui.main;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListPopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.zxing.integration.android.IntentIntegrator;
import com.jiujie.scamqode.ExcelUtil;
import com.jiujie.scamqode.FirstAEvent;
import com.jiujie.scamqode.HideSoftKeyboard;
import com.jiujie.scamqode.MainActivity;
import com.jiujie.scamqode.R;
import com.jiujie.scamqode.SERVICEDATAHANDLER;
import com.lcw.library.imagepicker.ImagePicker;
import com.lcw.library.imagepicker.utils.ImageLoader;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes4.dex */
public class PlaceholderFragment extends Fragment implements DatePicker.OnDateChangedListener {
    private static final String ARG_SECTION_NUMBER = "section_number";
    private static final long BATCH_UPLOAD_LOOKBACK_MS = 2592000000L;
    private static final long BROADCAST_COOLDOWN_MS = 1000;
    private static final int MANUAL_UPLOAD_ITEM_DELAY_MS = 150;
    private static final int MAX_VISIBLE_ITEMS = 5;
    private static final long PROCESS_COOLDOWN_MS = 1000;
    private static final int REQUEST_SELECT_IMAGES_CODE = 1;
    private static final int UPLOAD_REASON_AUTO = 3;
    private static final int UPLOAD_REASON_MANUAL = 2;
    private ArrayAdapter<String> adapter;
    private ArrayAdapter<String> adapterCus;
    private BaiduOCRRecognizer baiduOCRRecognizer;
    List<BasicInfo> basicInfos;
    TextView button3;
    private CameraHelper cameraHelper;
    EditText comdiy_name;
    TextView countSize;
    TextView count_unit;
    String dateM;
    Dialog dialog;
    HideSoftKeyboard hideSoftKeyboard;
    ImageView image_view_big;
    RelativeLayout image_view_big_rl;
    private ListPopupWindow listPopupWindow;
    private ListPopupWindow listPopupWindowCus;
    private Button manualUploadButton;
    private PageViewModel pageViewModel;
    MainActivity parentActivity;
    private PendingScanAdapter pendingAdapter;
    private RecyclerView pendingListRecyclerView;
    TextView product_cls;
    TextView product_date;
    EditText query;
    String queryStr1;
    TextView query_basic_info;
    TextView remarks_dialog;
    private RecyclerView rv_img_window;
    String s;
    EditText sale_count;
    SoundPool soundPool;
    SoundS soundS;
    protected SharedPreferencesUtil sp;
    StudentDataBase studentDb;
    StudentsDao studentsDao;
    private List<String> suggestions;
    private List<String> suggestionsCus;
    EditText supply_name;
    TagAdapter tagAdapter;
    private RecyclerView task_rv;
    private RecyclerView task_tag_rv;
    boolean scanMode = true;
    private List<PendingScanItem> pendingItems = new ArrayList();
    private Handler handler = new Handler() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            PlaceholderFragment.this.list.clear();
            synchronized (PlaceholderFragment.this) {
                if (PlaceholderFragment.this.basicInfos == null) {
                    return;
                }
                List<BasicInfo> basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
                for (BasicInfo basicInfo : basicInfosCopy) {
                    Log.i("basicInfo", basicInfo.getCommodityRemarks().toString());
                    if (basicInfo.getCommodityRemarks() != null && basicInfo.getCommodityRemarks().contains(PlaceholderFragment.this.query_basic_info.getText().toString())) {
                        Log.i("basicInfo11", basicInfo.getCommodityRemarks().toString());
                        Log.i("basicInfo22", String.valueOf(basicInfo.getId()));
                        PlaceholderFragment.this.list.add(basicInfo);
                    }
                }
                PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                PlaceholderFragment placeholderFragment2 = PlaceholderFragment.this;
                placeholderFragment.tagAdapter = placeholderFragment2.new TagAdapter(placeholderFragment2.list);
                PlaceholderFragment.this.task_tag_rv.setAdapter(PlaceholderFragment.this.tagAdapter);
                PlaceholderFragment.this.countSize.setText("" + PlaceholderFragment.this.list.size());
                PlaceholderFragment.this.tagAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.3.1
                    @Override // com.jiujie.scamqode.ui.main.PlaceholderFragment.OnItemClickListener
                    public void onItemClick(int positionT) {
                        Log.i("onItemClick", String.valueOf(PlaceholderFragment.this.list.get(positionT).commodityName));
                        PlaceholderFragment.this.dialogSet(PlaceholderFragment.this.list.get(positionT));
                    }
                });
            }
        }
    };
    private Handler handler1 = new Handler() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            List<BasicInfo> basicInfosCopy;
            final List<BasicInfo> listnew = new ArrayList<>();
            synchronized (PlaceholderFragment.this) {
                basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
            }
            for (BasicInfo basicInfo : basicInfosCopy) {
                if (basicInfo.getCommodityRemarks() != null && (basicInfo.getCommodityRemarks().contains(PlaceholderFragment.this.query_basic_info.getText().toString()) | basicInfo.getBarCode().contains(PlaceholderFragment.this.query_basic_info.getText().toString()))) {
                    listnew.add(basicInfo);
                }
            }
            SERVICEDATAHANDLER servicedatahandler = new SERVICEDATAHANDLER();
            servicedatahandler.shangchuan(PlaceholderFragment.this.getContext(), (BasicInfo) msg.obj, msg.arg1);
            int totalCount = listnew.size();
            PlaceholderFragment.this.countSize.setText("" + totalCount);
            boolean shouldAnnounce = true;
            long now = System.currentTimeMillis();
            if (totalCount == PlaceholderFragment.this.lastAnnouncedCount && now - PlaceholderFragment.this.lastAnnounceTimestamp < 500) {
                shouldAnnounce = false;
                Log.i("PlaceholderFragment", "跳过重复报数: " + totalCount);
            }
            if (shouldAnnounce) {
                PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                placeholderFragment.s = placeholderFragment.changeCaptail(String.valueOf(totalCount));
                PlaceholderFragment.this.playAssetsFile(String.valueOf(totalCount));
                PlaceholderFragment.this.lastAnnouncedCount = totalCount;
                PlaceholderFragment.this.lastAnnounceTimestamp = now;
            }
            PlaceholderFragment.this.tagAdapter = PlaceholderFragment.this.new TagAdapter(listnew);
            PlaceholderFragment.this.task_tag_rv.setAdapter(PlaceholderFragment.this.tagAdapter);
            PlaceholderFragment.this.tagAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.4.1
                @Override // com.jiujie.scamqode.ui.main.PlaceholderFragment.OnItemClickListener
                public void onItemClick(int positionT) {
                    Log.i("onItemClick", String.valueOf(((BasicInfo) listnew.get(positionT)).commodityName));
                    PlaceholderFragment.this.dialogSet((BasicInfo) listnew.get(positionT));
                }
            });
            PlaceholderFragment.this.query.setText("");
        }
    };
    Map<String, String> listDuration = new HashMap();
    int ii = 0;
    private int lastAnnouncedCount = -1;
    private long lastAnnounceTimestamp = 0;
    private Handler handlerNum = new Handler() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.5
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            Log.i("String3------------", PlaceholderFragment.this.s);
            if (PlaceholderFragment.this.ii < PlaceholderFragment.this.s.length()) {
                for (Map.Entry<String, String> duration : PlaceholderFragment.this.listDuration.entrySet()) {
                    if (duration.getKey().equals(String.valueOf(PlaceholderFragment.this.s.charAt(PlaceholderFragment.this.ii)))) {
                        String dur = duration.getValue();
                        PlaceholderFragment.this.playDuration(duration.getKey(), dur);
                        break;
                    }
                }
                PlaceholderFragment.this.ii++;
                return;
            }
            PlaceholderFragment.this.ii = 0;
        }
    };
    Map<String, Integer> listIndex = new HashMap();
    String datePick = "";
    String repeatDatePick = "自定义";
    List<BasicInfo> list = new ArrayList();
    final HashMap<Integer, Integer> soundmap_other = new HashMap<>();
    List<String> positionList = new ArrayList();
    private long currentPendingScanItemId = 0;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.50
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String cons;
            String intent_data = intent.getStringExtra("SCAN_BARCODE1").replaceAll("http://tj1.me/\\?t=", "").replaceAll("https://www.sujiu99.com/x/", "").replaceAll("http://cx.chinayanghe.com/1.aspx\\?c=", "").replaceAll("http://fw.gzxijiu.cn/\\?qrcode=", "");
            long currentTime = System.currentTimeMillis();
            if (intent_data != null && intent_data.equals(PlaceholderFragment.this.lastBroadcastBarcode) && currentTime - PlaceholderFragment.this.lastBroadcastTime < 1000) {
                Log.w("PlaceholderFragment", "忽略重复扫码广播(用友): " + intent_data);
                return;
            }
            if (intent_data.length() > 5) {
                PlaceholderFragment.this.lastBroadcastBarcode = intent_data;
                PlaceholderFragment.this.lastBroadcastTime = currentTime;
                PlaceholderFragment.this.resetNewInfo();
                PlaceholderFragment.this.newInfo.setBarCode(intent_data);
                long nowTime = System.currentTimeMillis();
                PlaceholderFragment.this.newInfo.setReserved2(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.sp.setTagGroupList(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityRemarks(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.sp.setLifeLeftTime(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityLong(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.sp.setWidgetFont(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.newInfo.setReserved1(String.valueOf(nowTime) + "未上传");
                if (!(PlaceholderFragment.this.sale_count.getText().toString().contains("件") | PlaceholderFragment.this.sale_count.getText().toString().contains("瓶"))) {
                    cons = PlaceholderFragment.this.sale_count.getText().toString() + "件";
                } else {
                    cons = PlaceholderFragment.this.sale_count.getText().toString();
                }
                PlaceholderFragment.this.newInfo.setCommodityName(PlaceholderFragment.this.supply_name.getText().toString() + "  " + cons);
                PlaceholderFragment.this.sp.setExpiredDate(PlaceholderFragment.this.supply_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityBrand(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setIsvCode("皇冠店用友扫码枪");
                PlaceholderFragment.this.newInfo.setIsvOwnerCode(PlaceholderFragment.this.product_date.getText().toString());
                PlaceholderFragment.this.sp.setCurrentSku(PlaceholderFragment.this.product_date.getText().toString());
                boolean repeat = false;
                Log.i("repeat2", String.valueOf(PlaceholderFragment.this.newInfo.toString()));
                for (BasicInfo bb : PlaceholderFragment.this.basicInfos) {
                    if ((bb.getBarCode() + bb.getCommodityRemarks()).contains(PlaceholderFragment.this.newInfo.getBarCode() + PlaceholderFragment.this.newInfo.getCommodityRemarks())) {
                        repeat = true;
                        break;
                    }
                }
                Log.i("repeat", String.valueOf(repeat));
                if (!repeat) {
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    placeholderFragment.saveInfoAndUpdateUI(placeholderFragment.newInfo);
                } else {
                    PlaceholderFragment.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
        }
    };
    private BroadcastReceiver m_S80BarCodeCheckReciever = new BroadcastReceiver() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.51
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String cons;
            String intent_data = intent.getStringExtra("data").replaceAll("http://tj1.me/\\?t=", "").replaceAll("https://www.sujiu99.com/x/", "").replaceAll("http://cx.chinayanghe.com/1.aspx\\?c=", "").replaceAll("http://fw.gzxijiu.cn/\\?qrcode=", "").replaceAll("https://j.imt519.cn/q\\?c=", "");
            Log.i("hasrefuse-----", String.valueOf(intent_data));
            long currentTime = System.currentTimeMillis();
            if (intent_data != null && intent_data.equals(PlaceholderFragment.this.lastBroadcastBarcode) && currentTime - PlaceholderFragment.this.lastBroadcastTime < 1000) {
                Log.w("PlaceholderFragment", "忽略重复扫码广播(新大陆): " + intent_data);
                return;
            }
            if (intent_data.length() > 5) {
                PlaceholderFragment.this.lastBroadcastBarcode = intent_data;
                PlaceholderFragment.this.lastBroadcastTime = currentTime;
                PlaceholderFragment.this.resetNewInfo();
                PlaceholderFragment.this.newInfo.setBarCode(intent_data);
                long nowTime = System.currentTimeMillis();
                PlaceholderFragment.this.newInfo.setReserved2(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.sp.setTagGroupList(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityRemarks(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.sp.setLifeLeftTime(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityLong(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.sp.setWidgetFont(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.newInfo.setReserved1(String.valueOf(nowTime) + "未上传");
                if (!(PlaceholderFragment.this.sale_count.getText().toString().contains("件") | PlaceholderFragment.this.sale_count.getText().toString().contains("瓶"))) {
                    cons = PlaceholderFragment.this.sale_count.getText().toString() + "件";
                } else {
                    cons = PlaceholderFragment.this.sale_count.getText().toString();
                }
                PlaceholderFragment.this.newInfo.setCommodityName(PlaceholderFragment.this.supply_name.getText().toString() + "  " + cons);
                PlaceholderFragment.this.sp.setExpiredDate(PlaceholderFragment.this.supply_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityBrand(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setIsvCode("新大陆扫码枪2");
                PlaceholderFragment.this.newInfo.setIsvOwnerCode(PlaceholderFragment.this.product_date.getText().toString());
                PlaceholderFragment.this.sp.setCurrentSku(PlaceholderFragment.this.product_date.getText().toString());
                boolean repeat = false;
                Log.i("repeat2", String.valueOf(PlaceholderFragment.this.newInfo.toString()));
                for (BasicInfo bb : PlaceholderFragment.this.basicInfos) {
                    if ((bb.getBarCode() + bb.getCommodityRemarks()).contains(PlaceholderFragment.this.newInfo.getBarCode() + PlaceholderFragment.this.newInfo.getCommodityRemarks())) {
                        repeat = true;
                        break;
                    }
                }
                Log.i("repeat", String.valueOf(repeat));
                if (!repeat) {
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    placeholderFragment.saveInfoAndUpdateUI(placeholderFragment.newInfo);
                } else {
                    PlaceholderFragment.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
        }
    };
    private BroadcastReceiver barcodeDataReceiver = new BroadcastReceiver() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.52
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String cons;
            Log.i("hasrefu2se-----", String.valueOf(intent.getData()));
            String intent_data = intent.getStringExtra("data").replaceAll("http://tj1.me/\\?t=", "").replaceAll("https://www.sujiu99.com/x/", "").replaceAll("http://cx.chinayanghe.com/1.aspx\\?c=", "").replaceAll("http://fw.gzxijiu.cn/\\?qrcode=", "");
            long currentTime = System.currentTimeMillis();
            if (intent_data != null && intent_data.equals(PlaceholderFragment.this.lastBroadcastBarcode) && currentTime - PlaceholderFragment.this.lastBroadcastTime < 1000) {
                Log.w("PlaceholderFragment", "忽略重复扫码广播(霍尼韦尔): " + intent_data);
                return;
            }
            if (intent_data.length() > 5) {
                PlaceholderFragment.this.lastBroadcastBarcode = intent_data;
                PlaceholderFragment.this.lastBroadcastTime = currentTime;
                PlaceholderFragment.this.resetNewInfo();
                PlaceholderFragment.this.newInfo.setBarCode(intent_data);
                long nowTime = System.currentTimeMillis();
                PlaceholderFragment.this.newInfo.setReserved2(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.sp.setTagGroupList(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityRemarks(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.sp.setLifeLeftTime(PlaceholderFragment.this.button3.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityLong(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.sp.setWidgetFont(PlaceholderFragment.this.sale_count.getText().toString());
                PlaceholderFragment.this.newInfo.setReserved1(String.valueOf(nowTime) + "未上传");
                if (!(PlaceholderFragment.this.sale_count.getText().toString().contains("件") | PlaceholderFragment.this.sale_count.getText().toString().contains("瓶"))) {
                    cons = PlaceholderFragment.this.sale_count.getText().toString() + "件";
                } else {
                    cons = PlaceholderFragment.this.sale_count.getText().toString();
                }
                PlaceholderFragment.this.newInfo.setCommodityName(PlaceholderFragment.this.supply_name.getText().toString() + "  " + cons);
                PlaceholderFragment.this.sp.setExpiredDate(PlaceholderFragment.this.supply_name.getText().toString());
                PlaceholderFragment.this.newInfo.setCommodityBrand(PlaceholderFragment.this.comdiy_name.getText().toString());
                PlaceholderFragment.this.newInfo.setIsvCode("霍尼韦尔扫码枪京东");
                PlaceholderFragment.this.newInfo.setIsvOwnerCode(PlaceholderFragment.this.product_date.getText().toString());
                PlaceholderFragment.this.sp.setCurrentSku(PlaceholderFragment.this.product_date.getText().toString());
                boolean repeat = false;
                Log.i("repeat2", String.valueOf(PlaceholderFragment.this.newInfo.toString()));
                for (BasicInfo bb : PlaceholderFragment.this.basicInfos) {
                    if ((bb.getBarCode() + bb.getCommodityRemarks()).contains(PlaceholderFragment.this.newInfo.getBarCode() + PlaceholderFragment.this.newInfo.getCommodityRemarks())) {
                        repeat = true;
                        break;
                    }
                }
                Log.i("repeat", String.valueOf(repeat));
                if (!repeat) {
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    placeholderFragment.saveInfoAndUpdateUI(placeholderFragment.newInfo);
                } else {
                    PlaceholderFragment.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
        }
    };
    BasicInfo newInfo = new BasicInfo();
    List<BasicInfo> listE = new ArrayList();
    int count = 0;
    private String lastProcessedBarcode = null;
    private long lastProcessTime = 0;
    private String lastBroadcastBarcode = null;
    private long lastBroadcastTime = 0;
    int ps = 0;
    private boolean isManualUploadInProgress = false;
    private boolean autoUploadInProgress = false;
    private final Set<String> manualPendingKeys = Collections.synchronizedSet(new HashSet());
    private final Set<String> autoPendingKeys = Collections.synchronizedSet(new HashSet());
    private int manualUploadTotal = 0;
    private int manualUploadSuccess = 0;
    private int autoUploadTotal = 0;
    private int autoUploadSuccess = 0;
    private boolean connectivityReceiverRegistered = false;
    private final BroadcastReceiver connectivityReceiver = new BroadcastReceiver() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.55
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
            }
        }
    };

    public interface OnItemClickListener {
        void onItemClick(int positionT);
    }

    public static PlaceholderFragment newInstance(int index) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ARG_SECTION_NUMBER, index);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        initPermission();
        this.parentActivity = (MainActivity) getActivity();
        initData();
        this.baiduOCRRecognizer = new BaiduOCRRecognizer(getContext());
        this.cameraHelper = new CameraHelper(getContext());
        this.pageViewModel = (PageViewModel) new ViewModelProvider(this).get(PageViewModel.class);
        int index = 1;
        if (getArguments() != null) {
            index = getArguments().getInt(ARG_SECTION_NUMBER);
        }
        this.pageViewModel.setIndex(index);
        StudentDataBase database = StudentDataBase.getDatabase(getActivity());
        this.studentDb = database;
        this.studentsDao = database.studentsDao();
        IntentFilter S80BarCodeCheckFilter = new IntentFilter("com.rscja.android.DATA_RESULT");
        this.parentActivity.registerReceiver(this.m_S80BarCodeCheckReciever, S80BarCodeCheckFilter);
        IntentFilter S81BarCodeCheckFilter = new IntentFilter("nlscan.action.SCANNER_RESULT");
        this.parentActivity.registerReceiver(this.mReceiver, S81BarCodeCheckFilter);
        IntentFilter intent = new IntentFilter("honeywell.action.scanner");
        this.parentActivity.registerReceiver(this.barcodeDataReceiver, intent);
        Log.i("barcodeDataReceiver1", intent.toString());
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.1
            @Override // java.lang.Runnable
            public void run() {
                List<BasicInfo> loadedInfos;
                synchronized (PlaceholderFragment.this) {
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    placeholderFragment.basicInfos = placeholderFragment.studentsDao.getAllUsuallyInfo();
                    loadedInfos = PlaceholderFragment.this.basicInfos;
                }
                Log.i("UsuallyInfo3232", String.valueOf(loadedInfos.size()));
                if (loadedInfos.size() > 0) {
                    Message message = new Message();
                    message.what = 1;
                    PlaceholderFragment.this.handler.sendMessage(message);
                }
            }
        }).start();
        new Handler().post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.2
            @Override // java.lang.Runnable
            public void run() {
                PlaceholderFragment.this.handleIntentData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0208  */
    public String changeCaptail(String test) {
        String size;
        String test2;
        String s2;
        String test3 = test;
        Log.i("sbtest1", String.valueOf(test));
        if (test3.contains(".")) {
            size = test3.substring(0, test3.indexOf("."));
        } else {
            size = test;
        }
        if (size.length() < 14 && !test3.equals("")) {
            String test4 = "";
            if (test3.contains(".")) {
                String test5 = test3.substring(test3.indexOf("."));
                test3 = test3.substring(0, test3.indexOf("."));
                test4 = test5.replaceAll("0", "零").replaceAll("1", "壹").replaceAll(ExifInterface.GPS_MEASUREMENT_2D, "贰").replaceAll(ExifInterface.GPS_MEASUREMENT_3D, "叁").replaceAll("4", "肆").replaceAll("5", "伍").replaceAll("6", "陆").replaceAll("7", "柒").replaceAll("8", "捌").replaceAll("9", "玖").replaceAll("/.", ".");
            }
            StringBuilder ll = new StringBuilder();
            for (int i = 0; i < test3.length(); i++) {
                char a = test3.charAt(i);
                if (a == '1') {
                    ll.append("壹");
                } else if (a == '2') {
                    ll.append("贰");
                } else if (a == '3') {
                    ll.append("叁");
                } else if (a == '4') {
                    ll.append("肆");
                } else if (a == '5') {
                    ll.append("伍");
                } else if (a == '6') {
                    ll.append("陆");
                } else if (a == '7') {
                    ll.append("柒");
                } else if (a == '8') {
                    ll.append("捌");
                } else if (a == '9') {
                    ll.append("玖");
                } else if (a == '0') {
                    ll.append("零");
                }
            }
            Log.i("sbtest3", String.valueOf(ll.toString()));
            String[] captailArray = {"", "拾", "佰", "仟", "万", "拾", "佰", "仟", "亿", "拾", "百", "仟", "万"};
            StringBuilder sb = new StringBuilder(ll);
            for (int i2 = 0; i2 < ll.length(); i2++) {
                sb.insert(ll.length() - i2, captailArray[i2]);
            }
            String sbtest = sb.toString();
            String s = sbtest.replaceAll("零仟", "零").replaceAll("零佰", "零").replaceAll("零拾", "零").replaceAll("零元", "元").replaceAll("零万", "万").replaceAll("零亿", "亿");
            float compareNum = Float.parseFloat(test3.replaceAll("[+]", "").replaceAll("[×]", "").replaceAll("[÷]", "").replaceAll(ExifInterface.LONGITUDE_EAST, "").replaceAll("[(]", "").replaceAll("[)]", ""));
            String pres1 = s.replaceAll("零零零", "零").replaceAll("零零", "零").replaceAll("零角", "").replaceAll("零分", "");
            String s3 = pres1;
            if (compareNum >= 10000.0f) {
                String s1 = String.valueOf(pres1.charAt(s.indexOf("万") - 1));
                if (s1.equals("零")) {
                    s3 = pres1.replaceFirst(s1, "");
                }
            }
            if (compareNum >= 1.0E8f) {
                String s4 = String.valueOf(pres1.charAt(s.indexOf("亿") - 1));
                if (s4.equals("零")) {
                    s2 = pres1.replaceFirst(s4, "");
                    test2 = test4;
                } else {
                    s2 = s3;
                    test2 = test4;
                }
            } else {
                s2 = s3;
                test2 = test4;
            }
        } else {
            test2 = "";
            s2 = "";
        }
        return s2 + test2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playAssetsFile(String fileName) {
        Message message = new Message();
        message.what = 1;
        this.handlerNum.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playDuration(String value, String dur) {
        for (Map.Entry<String, Integer> index : this.listIndex.entrySet()) {
            if (index.getKey().equals(value)) {
                play(true, index.getValue().intValue());
                new Handler().postDelayed(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.6
                    @Override // java.lang.Runnable
                    public void run() {
                        Message message = new Message();
                        message.what = 1;
                        PlaceholderFragment.this.handlerNum.sendMessage(message);
                        PlaceholderFragment.this.play_stop();
                    }
                }, Long.parseLong(dur) - 400);
                return;
            }
        }
    }

    public void play_stop() {
        this.soundS.play_stop();
    }

    public void play(boolean mute, int i) {
        this.soundS.play(i, mute);
    }

    private void initData() {
        this.parentActivity = (MainActivity) getActivity();
        SoundS soundS = new SoundS(this.parentActivity);
        this.soundS = soundS;
        soundS.soundSet();
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.7
            @Override // java.lang.Runnable
            public void run() {
                Map<String, String> map = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                map.put("零", placeholderFragment.getMp3Duration(placeholderFragment.parentActivity, R.raw.zero));
                Map<String, String> map2 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment2 = PlaceholderFragment.this;
                map2.put("壹", placeholderFragment2.getMp3Duration(placeholderFragment2.parentActivity, R.raw.one));
                Map<String, String> map3 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment3 = PlaceholderFragment.this;
                map3.put("贰", placeholderFragment3.getMp3Duration(placeholderFragment3.parentActivity, R.raw.two));
                Map<String, String> map4 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment4 = PlaceholderFragment.this;
                map4.put("叁", placeholderFragment4.getMp3Duration(placeholderFragment4.parentActivity, R.raw.three));
                Map<String, String> map5 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment5 = PlaceholderFragment.this;
                map5.put("肆", placeholderFragment5.getMp3Duration(placeholderFragment5.parentActivity, R.raw.four));
                Map<String, String> map6 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment6 = PlaceholderFragment.this;
                map6.put("伍", placeholderFragment6.getMp3Duration(placeholderFragment6.parentActivity, R.raw.five));
                Map<String, String> map7 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment7 = PlaceholderFragment.this;
                map7.put("陆", placeholderFragment7.getMp3Duration(placeholderFragment7.parentActivity, R.raw.six));
                Map<String, String> map8 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment8 = PlaceholderFragment.this;
                map8.put("柒", placeholderFragment8.getMp3Duration(placeholderFragment8.parentActivity, R.raw.seven));
                Map<String, String> map9 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment9 = PlaceholderFragment.this;
                map9.put("捌", placeholderFragment9.getMp3Duration(placeholderFragment9.parentActivity, R.raw.eight));
                Map<String, String> map10 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment10 = PlaceholderFragment.this;
                map10.put("玖", placeholderFragment10.getMp3Duration(placeholderFragment10.parentActivity, R.raw.nine));
                Map<String, String> map11 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment11 = PlaceholderFragment.this;
                map11.put("拾", placeholderFragment11.getMp3Duration(placeholderFragment11.parentActivity, R.raw.shi));
                Map<String, String> map12 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment12 = PlaceholderFragment.this;
                map12.put("佰", placeholderFragment12.getMp3Duration(placeholderFragment12.parentActivity, R.raw.bai));
                Map<String, String> map13 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment13 = PlaceholderFragment.this;
                map13.put("仟", placeholderFragment13.getMp3Duration(placeholderFragment13.parentActivity, R.raw.qian));
                Map<String, String> map14 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment14 = PlaceholderFragment.this;
                map14.put("万", placeholderFragment14.getMp3Duration(placeholderFragment14.parentActivity, R.raw.wan));
                Map<String, String> map15 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment15 = PlaceholderFragment.this;
                map15.put("亿", placeholderFragment15.getMp3Duration(placeholderFragment15.parentActivity, R.raw.yi));
                Map<String, String> map16 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment16 = PlaceholderFragment.this;
                map16.put("负", placeholderFragment16.getMp3Duration(placeholderFragment16.parentActivity, R.raw.burden));
                Map<String, String> map17 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment17 = PlaceholderFragment.this;
                map17.put(".", placeholderFragment17.getMp3Duration(placeholderFragment17.parentActivity, R.raw.pt));
                Map<String, String> map18 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment18 = PlaceholderFragment.this;
                map18.put("-", placeholderFragment18.getMp3Duration(placeholderFragment18.parentActivity, R.raw.sub));
                Map<String, String> map19 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment19 = PlaceholderFragment.this;
                map19.put("×", placeholderFragment19.getMp3Duration(placeholderFragment19.parentActivity, R.raw.mul));
                Map<String, String> map20 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment20 = PlaceholderFragment.this;
                map20.put("÷", placeholderFragment20.getMp3Duration(placeholderFragment20.parentActivity, R.raw.div));
                Map<String, String> map21 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment21 = PlaceholderFragment.this;
                map21.put("+", placeholderFragment21.getMp3Duration(placeholderFragment21.parentActivity, R.raw.add));
                Map<String, String> map22 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment22 = PlaceholderFragment.this;
                map22.put("=", placeholderFragment22.getMp3Duration(placeholderFragment22.parentActivity, R.raw.equ));
                Map<String, String> map23 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment23 = PlaceholderFragment.this;
                map23.put("(", placeholderFragment23.getMp3Duration(placeholderFragment23.parentActivity, R.raw.left));
                Map<String, String> map24 = PlaceholderFragment.this.listDuration;
                PlaceholderFragment placeholderFragment24 = PlaceholderFragment.this;
                map24.put(")", placeholderFragment24.getMp3Duration(placeholderFragment24.parentActivity, R.raw.right));
                PlaceholderFragment.this.listIndex.put("零", 4);
                PlaceholderFragment.this.listIndex.put("壹", 5);
                PlaceholderFragment.this.listIndex.put("贰", 6);
                PlaceholderFragment.this.listIndex.put("叁", 7);
                PlaceholderFragment.this.listIndex.put("肆", 8);
                PlaceholderFragment.this.listIndex.put("伍", 9);
                PlaceholderFragment.this.listIndex.put("陆", 10);
                PlaceholderFragment.this.listIndex.put("柒", 11);
                PlaceholderFragment.this.listIndex.put("捌", 12);
                PlaceholderFragment.this.listIndex.put("玖", 13);
                PlaceholderFragment.this.listIndex.put("拾", 53);
                PlaceholderFragment.this.listIndex.put("佰", 54);
                PlaceholderFragment.this.listIndex.put("仟", 55);
                PlaceholderFragment.this.listIndex.put("万", 56);
                PlaceholderFragment.this.listIndex.put("亿", 57);
                PlaceholderFragment.this.listIndex.put("负", 58);
                PlaceholderFragment.this.listIndex.put(".", 14);
                PlaceholderFragment.this.listIndex.put("+", 15);
                PlaceholderFragment.this.listIndex.put("-", 16);
                PlaceholderFragment.this.listIndex.put("×", 17);
                PlaceholderFragment.this.listIndex.put("÷", 18);
                PlaceholderFragment.this.listIndex.put("=", 23);
                PlaceholderFragment.this.listIndex.put("(", 59);
                PlaceholderFragment.this.listIndex.put(")", 60);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getMp3Duration(Context context, int rawId) {
        try {
            Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/" + rawId);
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(context, uri);
            mediaPlayer.setAudioStreamType(3);
            mediaPlayer.prepare();
            return String.valueOf(mediaPlayer.getDuration());
        } catch (IOException e) {
            e.printStackTrace();
            return String.valueOf(0);
        }
    }

    private void openAlbum() {
        ImagePicker.getInstance().showCamera(true).showImage(true).showVideo(false).setMaxCount(1).setSingleType(true).setImageLoader(new GlideLoader()).start(getActivity(), 1);
    }

    void showPermissionDialog() {
        AlertDialog dialog = new AlertDialog.Builder(getActivity()).setTitle(getString(R.string.error)).setMessage(getString(R.string.need_permission)).setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.9
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                dialog2.dismiss();
            }
        }).setPositiveButton(getString(R.string.setting), new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.addFlags(268435456);
                Uri uri = Uri.fromParts("package", PlaceholderFragment.this.getActivity().getPackageName(), null);
                intent.setData(uri);
                PlaceholderFragment.this.startActivity(intent);
            }
        }).create();
        dialog.show();
        dialog.getButton(-1).setTextColor(getResources().getColor(R.color.colorPink));
        dialog.getButton(-2).setTextColor(-7829368);
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int year, int monthOfYear, int dayOfMonth) {
        int month = monthOfYear + 1;
        String m = String.valueOf(month);
        if (month < 10) {
            m = "0" + m;
        }
        String d = String.valueOf(dayOfMonth);
        if (dayOfMonth < 10) {
            d = "0" + d;
        }
        this.datePick = year + "-" + m.replaceAll("-010", "-10") + "-" + d;
    }

    class GlideLoader implements ImageLoader {
        GlideLoader() {
        }

        @Override // com.lcw.library.imagepicker.utils.ImageLoader
        public void loadImage(ImageView imageView, String imagePath) {
            Glide.with(imageView.getContext()).load(imagePath).into(imageView);
        }

        @Override // com.lcw.library.imagepicker.utils.ImageLoader
        public void loadPreImage(ImageView imageView, String imagePath) {
            Glide.with(imageView.getContext()).load(imagePath).into(imageView);
        }

        @Override // com.lcw.library.imagepicker.utils.ImageLoader
        public void clearMemoryCache() {
            Glide.get(PlaceholderFragment.this.getActivity()).clearMemory();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == 0) {
                openAlbum();
            } else {
                Toast.makeText(getActivity(), "你拒绝了", 0).show();
            }
        }
    }

    public void dialogSet(final BasicInfo basicInfo) {
        this.scanMode = false;
        Dialog dialog = new Dialog(getContext());
        this.dialog = dialog;
        dialog.setContentView(R.layout.set_week_dialog);
        TextView week_setting_delete = (TextView) this.dialog.findViewById(R.id.week_setting_delete);
        week_setting_delete.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.dialog.dismiss();
                new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        final BasicInfo deleteSnapshot = BasicInfo.copyOf(basicInfo);
                        PlaceholderFragment.this.studentsDao.deleteById(basicInfo.getId());
                        if (PlaceholderFragment.this.list.size() > 0) {
                            PlaceholderFragment.this.list.remove(basicInfo);
                        }
                        if (PlaceholderFragment.this.listE.size() > 0) {
                            PlaceholderFragment.this.listE.remove(basicInfo);
                        }
                        synchronized (PlaceholderFragment.this) {
                            if (PlaceholderFragment.this.basicInfos != null && PlaceholderFragment.this.basicInfos.size() > 0) {
                                PlaceholderFragment.this.basicInfos.remove(basicInfo);
                            }
                        }
                        Message message = new Message();
                        message.what = 1;
                        message.arg1 = 4;
                        message.obj = deleteSnapshot;
                        PlaceholderFragment.this.handler1.sendMessage(message);
                    }
                }).start();
            }
        });
        TextView week_setting_comfirm = (TextView) this.dialog.findViewById(R.id.week_setting_comfirm);
        TextView week_setting_closed_img = (TextView) this.dialog.findViewById(R.id.week_setting_closed_img);
        this.remarks_dialog = (TextView) this.dialog.findViewById(R.id.remarks_dialog);
        TextView scan_dialog = (TextView) this.dialog.findViewById(R.id.scan_dialog);
        final TextView commodityRemarks_dialog = (TextView) this.dialog.findViewById(R.id.commodityRemarks_dialog);
        final TextView commoditySize_dialog = (TextView) this.dialog.findViewById(R.id.commoditySize_dialog);
        final TextView commodityLong_dialog = (TextView) this.dialog.findViewById(R.id.commodityLong_dialog);
        commoditySize_dialog.setText(basicInfo.getIsvOwnerCode());
        commodityLong_dialog.setText(basicInfo.getCommodityBrand());
        final TextView commodityName_dialog = (TextView) this.dialog.findViewById(R.id.commodityName_dialog);
        final TextView commoditySpecifications_dialog = (TextView) this.dialog.findViewById(R.id.commoditySpecifications_dialog);
        commoditySpecifications_dialog.setText(basicInfo.getCommodityName());
        this.remarks_dialog.setText(basicInfo.getBarCode());
        commodityName_dialog.setText(basicInfo.getReserved2());
        TextView reserved2_dialog = (TextView) this.dialog.findViewById(R.id.reserved2_dialog);
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        reserved2_dialog.setText(basicInfo.getReserved1());
        commodityRemarks_dialog.setText(basicInfo.commodityRemarks);
        scan_dialog.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.customScan();
            }
        });
        week_setting_comfirm.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.12
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PlaceholderFragment.this.dialog.dismiss();
                new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BasicInfo updateInfo = BasicInfo.copyOf(basicInfo);
                        updateInfo.setBarCode(PlaceholderFragment.this.remarks_dialog.getText().toString());
                        updateInfo.setIsvOwnerCode(commoditySize_dialog.getText().toString());
                        updateInfo.setCommodityBrand(commodityLong_dialog.getText().toString());
                        updateInfo.setCommodityName(commoditySpecifications_dialog.getText().toString());
                        updateInfo.setCommodityRemarks(commodityRemarks_dialog.getText().toString());
                        updateInfo.setReserved2(commodityName_dialog.getText().toString());
                        updateInfo.setReserved1(basicInfo.getReserved1());
                        PlaceholderFragment.this.studentsDao.updateBasicInfo(updateInfo);
                        Log.i("studentsDao", PlaceholderFragment.this.list.size() + " --- " + PlaceholderFragment.this.listE.size());
                        if (PlaceholderFragment.this.list.size() > 0) {
                            PlaceholderFragment.this.updateElement(PlaceholderFragment.this.list, basicInfo, updateInfo);
                        }
                        if (PlaceholderFragment.this.listE.size() > 0) {
                            PlaceholderFragment.this.updateElement(PlaceholderFragment.this.listE, basicInfo, updateInfo);
                        }
                        synchronized (PlaceholderFragment.this) {
                            if (PlaceholderFragment.this.basicInfos != null && PlaceholderFragment.this.basicInfos.size() > 0) {
                                PlaceholderFragment.this.updateElement(PlaceholderFragment.this.basicInfos, basicInfo, updateInfo);
                            }
                        }
                        Message message = new Message();
                        message.what = 1;
                        message.arg1 = 3;
                        message.obj = updateInfo;
                        PlaceholderFragment.this.handler1.sendMessage(message);
                    }
                }).start();
            }
        });
        week_setting_closed_img.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.13
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PlaceholderFragment.this.dialog.dismiss();
            }
        });
        this.dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNewImg() {
        boolean hasrefuse = ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), "android.permission.CAMERA");
        Log.i("hasrefuse", String.valueOf(hasrefuse));
        boolean hasrefuse1 = ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE");
        if (hasrefuse || hasrefuse1) {
            showPermissionDialog();
            return;
        }
        if ((ContextCompat.checkSelfPermission(getActivity(), "android.permission.CAMERA") != 0) | (ContextCompat.checkSelfPermission(getActivity(), "android.permission.READ_EXTERNAL_STORAGE") != 0) | (ContextCompat.checkSelfPermission(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0)) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 100);
        } else {
            openAlbum();
        }
    }

    public String getSDPath(Context context) {
        File sdDir;
        boolean sdCardExist = Environment.getExternalStorageState().equals("mounted");
        if (sdCardExist) {
            if (Build.VERSION.SDK_INT >= 29) {
                sdDir = context.getExternalFilesDir(null);
            } else {
                sdDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            }
        } else {
            sdDir = Environment.getRootDirectory();
        }
        return sdDir.toString();
    }

    public void initPermission() {
        boolean hasrefuse = ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), "android.permission.READ_EXTERNAL_STORAGE");
        if (!hasrefuse && ContextCompat.checkSelfPermission(getActivity(), "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 101);
        }
    }

    public void dialogSetNewInfo() {
        long nowTime = System.currentTimeMillis();
        this.scanMode = false;
        Dialog dialog = new Dialog(getContext());
        this.dialog = dialog;
        dialog.setContentView(R.layout.set_week_dialog_new_info);
        TextView week_setting_closed_img = (TextView) this.dialog.findViewById(R.id.week_setting_closed_img);
        this.remarks_dialog = (TextView) this.dialog.findViewById(R.id.remarks_dialog);
        TextView scan_dialog = (TextView) this.dialog.findViewById(R.id.scan_dialog);
        ImageView tagImg_dialog = (ImageView) this.dialog.findViewById(R.id.tagImg_dialog);
        TextView reserved2_dialog = (TextView) this.dialog.findViewById(R.id.reserved2_dialog);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String sd = sdf.format(new Date(nowTime));
        reserved2_dialog.setText(String.valueOf(sd));
        tagImg_dialog.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.addNewImg();
            }
        });
        scan_dialog.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.customScan();
            }
        });
        week_setting_closed_img.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.16
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PlaceholderFragment.this.dialog.dismiss();
            }
        });
        this.dialog.show();
    }

    public List<BasicInfo> updateElement(List<BasicInfo> objList, BasicInfo oldObj, BasicInfo newObj) {
        int position = objList.indexOf(oldObj);
        objList.remove(position);
        objList.add(position, newObj);
        return objList;
    }

    public void onScanBarcode() {
        IntentIntegrator integrator = new IntentIntegrator(getActivity());
        integrator.setDesiredBarcodeFormats(IntentIntegrator.ONE_D_CODE_TYPES);
        integrator.setPrompt("扫描条形码");
        integrator.setCameraId(0);
        integrator.setBeepEnabled(true);
        integrator.setOrientationLocked(true);
        integrator.initiateScan();
    }

    public void customScan() {
        new IntentIntegrator(getActivity()).setDesiredBarcodeFormats(IntentIntegrator.ONE_D_CODE_TYPES).setOrientationLocked(false).setCaptureActivity(CustomScanActivity.class).initiateScan();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.suggestions = new ArrayList();
        this.suggestions = Arrays.asList(getResources().getStringArray(R.array.items));
        this.suggestionsCus = new ArrayList();
        this.suggestionsCus = Arrays.asList(getResources().getStringArray(R.array.itemsCu));
        this.sp = SharedPreferencesUtil.getInstance(getContext());
        final View popupView = inflater.inflate(R.layout.fragment_main_merged, container, false);
        this.countSize = (TextView) popupView.findViewById(R.id.count_Size);
        this.hideSoftKeyboard = new HideSoftKeyboard();
        RecyclerView recyclerView = (RecyclerView) popupView.findViewById(R.id.pending_list_recycler);
        this.pendingListRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.pendingItems = new ArrayList();
            PendingScanAdapter pendingScanAdapter = new PendingScanAdapter(this.pendingItems, new AnonymousClass17());
            this.pendingAdapter = pendingScanAdapter;
            this.pendingListRecyclerView.setAdapter(pendingScanAdapter);
            this.pendingListRecyclerView.setItemAnimator(null);
            this.pendingListRecyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.18
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                    int dy = scrollY - oldScrollY;
                    if (PlaceholderFragment.this.pendingListRecyclerView.canScrollVertically(-1) && PlaceholderFragment.this.pendingListRecyclerView.canScrollVertically(1)) {
                        if (dy < 0) {
                            PlaceholderFragment.this.onScrolledUp();
                        } else if (dy > 0) {
                            PlaceholderFragment.this.onScrolledDown();
                        }
                    }
                }
            });
            attachSwipeToDeleteForPendingList();
            this.pendingListRecyclerView.bringToFront();
            final View taskTagRvView = popupView.findViewById(R.id.task_tag_rv);
            if (taskTagRvView != null) {
                popupView.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.19
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            int[] parentLoc = new int[2];
                            int[] taskTagLoc = new int[2];
                            popupView.getLocationOnScreen(parentLoc);
                            taskTagRvView.getLocationOnScreen(taskTagLoc);
                            int topMargin = taskTagLoc[1] - parentLoc[1];
                            ConstraintLayout.LayoutParams lp = (ConstraintLayout.LayoutParams) PlaceholderFragment.this.pendingListRecyclerView.getLayoutParams();
                            lp.topToTop = 0;
                            lp.topMargin = Math.max(0, topMargin);
                            PlaceholderFragment.this.pendingListRecyclerView.setLayoutParams(lp);
                            ViewGroup.LayoutParams params = taskTagRvView.getLayoutParams();
                            if (params instanceof RelativeLayout.LayoutParams) {
                                RelativeLayout.LayoutParams rlp = (RelativeLayout.LayoutParams) params;
                                int parentWidth = ((View) taskTagRvView.getParent()).getWidth();
                                if (parentWidth <= 0) {
                                    parentWidth = popupView.getWidth();
                                }
                                rlp.width = Math.max(0, parentWidth / 2);
                                rlp.addRule(11, -1);
                                taskTagRvView.setLayoutParams(rlp);
                            }
                        } catch (Throwable th) {
                        }
                    }
                });
            }
            final View queryBasicInfo = popupView.findViewById(R.id.query_basic_info);
            if (queryBasicInfo != null) {
                popupView.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.20
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            View bottomBar = (View) queryBasicInfo.getParent();
                            if (bottomBar != null) {
                                ViewGroup.LayoutParams lp = bottomBar.getLayoutParams();
                                if (lp instanceof RelativeLayout.LayoutParams) {
                                    RelativeLayout.LayoutParams rlp = (RelativeLayout.LayoutParams) lp;
                                    int parentWidth = ((View) bottomBar.getParent()).getWidth();
                                    if (parentWidth <= 0) {
                                        parentWidth = popupView.getWidth();
                                    }
                                    rlp.width = Math.max(0, parentWidth / 2);
                                    rlp.addRule(11, -1);
                                    bottomBar.setLayoutParams(rlp);
                                }
                            }
                        } catch (Throwable th) {
                        }
                    }
                });
            }
            EditText pendingSearchInput = (EditText) popupView.findViewById(R.id.pending_search_input);
            if (pendingSearchInput != null) {
                pendingSearchInput.addTextChangedListener(new AnonymousClass21());
            }
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$aLIQ7ChR6UdKjsQeagy1xV9CJuA
                @Override // java.lang.Runnable
                public final void run() {
                    PlaceholderFragment.this.lambda$onCreateView$1$PlaceholderFragment();
                }
            }).start();
        }
        this.image_view_big = (ImageView) popupView.findViewById(R.id.image_view_big);
        this.image_view_big_rl = (RelativeLayout) popupView.findViewById(R.id.image_view_big_rl);
        final TextView query_time_basic_info = (TextView) popupView.findViewById(R.id.query_time_basic_info);
        final RelativeLayout date_picker_rl = (RelativeLayout) popupView.findViewById(R.id.date_picker_rl);
        this.product_cls = (TextView) popupView.findViewById(R.id.product_cls);
        View tmpPendingBtn = popupView.findViewById(R.id.btn_pending_list);
        if (tmpPendingBtn != null) {
            tmpPendingBtn.setVisibility(8);
        }
        final long nowTime = System.currentTimeMillis();
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String date = sdf.format(new Date(nowTime));
        String json = this.sp.getWeekRepeatContent();
        if (!json.contains(date)) {
            this.sp.setWeekRepeatContent("");
        }
        Log.i("handler1", "重复");
        AudioAttributes attr = new AudioAttributes.Builder().setUsage(14).setContentType(1).build();
        this.soundPool = new SoundPool.Builder().setAudioAttributes(attr).setMaxStreams(60).build();
        this.soundmap_other.put(1, Integer.valueOf(this.soundPool.load(getActivity(), R.raw.repeatt, 1)));
        query_time_basic_info.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                date_picker_rl.setVisibility(0);
            }
        });
        TextView date_picker_cancel = (TextView) popupView.findViewById(R.id.date_picker_cancel);
        TextView date_picker_confirm = (TextView) popupView.findViewById(R.id.date_picker_confirm);
        date_picker_cancel.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.23
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                date_picker_rl.setVisibility(8);
            }
        });
        date_picker_confirm.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.24
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                date_picker_rl.setVisibility(8);
                query_time_basic_info.setText(PlaceholderFragment.this.datePick);
            }
        });
        DatePicker datePicker = (DatePicker) popupView.findViewById(R.id.date_picker);
        datePicker.setVisibility(0);
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(1);
        int monthOfYear = calendar.get(2);
        int dayOfMonth = calendar.get(5);
        datePicker.init(year, monthOfYear, dayOfMonth, this);
        this.image_view_big.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.25
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PlaceholderFragment.this.image_view_big_rl.setVisibility(8);
            }
        });
        this.pageViewModel.getText().observe(getActivity(), new Observer<String>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.26
            @Override // androidx.lifecycle.Observer
            public void onChanged(String s) {
            }
        });
        Button bt = (Button) popupView.findViewById(R.id.button2);
        bt.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.27
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.count = 0;
                PlaceholderFragment.this.scanMode = true;
                PlaceholderFragment.this.customScan();
            }
        });
        TextView out_excel_basic_info = (TextView) popupView.findViewById(R.id.out_excel_basic_info);
        out_excel_basic_info.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.28
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                File file1 = new File(placeholderFragment.getSDPath(placeholderFragment.getActivity()));
                if (!file1.exists()) {
                    file1.mkdirs();
                }
                StringBuilder sb = new StringBuilder();
                PlaceholderFragment placeholderFragment2 = PlaceholderFragment.this;
                String fileName = sb.append(placeholderFragment2.getSDPath(placeholderFragment2.getActivity())).append("/商品信息采集表.xls").toString();
                ExcelUtil.initExcel(fileName);
                List<BasicInfo> list = new ArrayList<>();
                synchronized (PlaceholderFragment.this) {
                    if (PlaceholderFragment.this.basicInfos == null) {
                        return;
                    }
                    List<BasicInfo> basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
                    for (BasicInfo basicInfo : basicInfosCopy) {
                        if (basicInfo.getCommodityRemarks() != null && (basicInfo.getCommodityRemarks().contains(PlaceholderFragment.this.query_basic_info.getText().toString()) | basicInfo.getBarCode().contains(PlaceholderFragment.this.query_basic_info.getText().toString()))) {
                            list.add(basicInfo);
                        }
                    }
                    ExcelUtil.writeObjListToExcel(list, fileName, PlaceholderFragment.this.getContext(), "class1", "name", "ID1", "phonenumber1");
                }
            }
        });
        this.count_unit = (TextView) popupView.findViewById(R.id.count_unit);
        this.comdiy_name = (EditText) popupView.findViewById(R.id.comdiy_name);
        this.supply_name = (EditText) popupView.findViewById(R.id.supply_name);
        this.product_date = (TextView) popupView.findViewById(R.id.product_date);
        this.sale_count = (EditText) popupView.findViewById(R.id.sale_count);
        this.button3 = (TextView) popupView.findViewById(R.id.button3);
        setDefaultValues();
        Button btnOcrPhoto = (Button) popupView.findViewById(R.id.btn_ocr_photo);
        if (btnOcrPhoto != null) {
            btnOcrPhoto.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.29
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlaceholderFragment.this.showPhotoOptionsDialog();
                }
            });
        }
        Button btnManualUpload = (Button) popupView.findViewById(R.id.btn_manual_upload);
        if (btnManualUpload != null) {
            this.manualUploadButton = btnManualUpload;
            btnManualUpload.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.30
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlaceholderFragment.this.triggerManualUpload();
                }
            });
        }
        Button btnPendingList = (Button) popupView.findViewById(R.id.btn_pending_list);
        if (btnPendingList != null) {
            btnPendingList.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.31
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlaceholderFragment.this.openPendingScanList();
                }
            });
        }
        TextView add_new_task = (TextView) popupView.findViewById(R.id.add_new_task);
        add_new_task.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.32
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                if (PlaceholderFragment.this.sp.getWeekRepeatContent().equals("")) {
                    String date2 = sdf.format(new Date(nowTime));
                    PlaceholderFragment.this.button3.setText("XD-MY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("XD-MY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("XD-MY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setWeekRepeatContent(json2);
                } else {
                    String date3 = sdf.format(new Date(nowTime));
                    Log.i("positionList1", PlaceholderFragment.this.sp.getWeekRepeatContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.32.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getWeekRepeatContent(), token.getType());
                    String dateN = PlaceholderFragment.this.positionList.get(PlaceholderFragment.this.positionList.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date3 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date3 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date3 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("XD-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("XD-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("XD-MY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setWeekRepeatContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        TextView my_sale = (TextView) popupView.findViewById(R.id.my_sale);
        TextView my_db = (TextView) popupView.findViewById(R.id.my_db);
        TextView my_qt = (TextView) popupView.findViewById(R.id.my_qt);
        TextView cy_sale = (TextView) popupView.findViewById(R.id.cy_sale);
        TextView cy_db = (TextView) popupView.findViewById(R.id.cy_db);
        TextView cy_qt = (TextView) popupView.findViewById(R.id.cy_qt);
        my_sale.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.33
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getMYSaleContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("XD-MY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("XD-MY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("XD-MY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYSaleContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getMYSaleContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.33.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getMYSaleContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("XD-MY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("XD-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("XD-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("XD-MY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYSaleContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        my_db.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.34
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getMYDBContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("TB-MY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("TB-MY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("TB-MY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYDBContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getMYDBContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.34.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getMYDBContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("TB-MY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("TB-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("TB-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("TB-MY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYDBContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        my_qt.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.35
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getMYQTContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("QT-MY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("QT-MY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("QT-MY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYQTContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getMYQTContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.35.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getMYQTContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("QT-MY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("QT-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("QT-MY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("QT-MY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMYQTContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        cy_sale.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.36
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getCYSaleContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("XS-CY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("XS-CY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("XS-CY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYSaleContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getCYSaleContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.36.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getCYSaleContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("XS-CY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("XS-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("XS-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("XS-CY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYSaleContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        cy_db.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.37
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getCYDBContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("TB-CY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("TB-CY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("TB-CY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYDBContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getCYDBContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.37.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getCYDBContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("TB-CY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("TB-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("TB-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("TB-CY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYDBContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        cy_qt.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.38
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getCYQTContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("QT-CY-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("QT-CY-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("QT-CY-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYQTContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getCYQTContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.38.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getCYQTContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("QT-CY") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("QT-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("QT-CY-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("QT-CY-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setCYQTContent(json3);
                }
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        TextView cy_mt_dr = (TextView) popupView.findViewById(R.id.cy_mt_dr);
        cy_mt_dr.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.39
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int foo = 0;
                String date2 = sdf.format(new Date(nowTime));
                if (!PlaceholderFragment.this.sp.getMTDRContent().contains(date2)) {
                    PlaceholderFragment.this.button3.setText("茅台到货-" + date2 + "-001");
                    PlaceholderFragment.this.query_basic_info.setText("茅台到货-" + date2 + "-001");
                    PlaceholderFragment.this.positionList.add("茅台到货-" + date2 + "-001");
                    String json2 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMTDRContent(json2);
                } else {
                    Log.i("positionList1", PlaceholderFragment.this.sp.getMTDRContent());
                    TypeToken<List<String>> token = new TypeToken<List<String>>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.39.1
                    };
                    PlaceholderFragment.this.positionList = (List) new Gson().fromJson(PlaceholderFragment.this.sp.getMTDRContent(), token.getType());
                    List<String> positionList1 = new ArrayList<>();
                    for (String ss : PlaceholderFragment.this.positionList) {
                        if (ss.contains("茅台到货") & ss.contains(date2)) {
                            positionList1.add(ss);
                        }
                    }
                    String dateN = positionList1.get(positionList1.size() - 1);
                    String dateE = dateN.substring(17);
                    foo = Integer.parseInt(dateE) + 1;
                    if (foo < 10) {
                        PlaceholderFragment.this.dateM = date2 + "-00" + foo;
                    }
                    if ((foo < 100) & (9 < foo)) {
                        PlaceholderFragment.this.dateM = date2 + "-0" + foo;
                    }
                    if (99 < foo) {
                        PlaceholderFragment.this.dateM = date2 + "-" + foo;
                    }
                    PlaceholderFragment.this.button3.setText("茅台到货-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.query_basic_info.setText("茅台到货-" + PlaceholderFragment.this.dateM);
                    PlaceholderFragment.this.positionList.add("茅台到货-" + PlaceholderFragment.this.dateM);
                    String json3 = new Gson().toJson(PlaceholderFragment.this.positionList);
                    PlaceholderFragment.this.sp.setMTDRContent(json3);
                }
                PlaceholderFragment.this.comdiy_name.setText("茅台到货");
                PlaceholderFragment.this.supply_name.setText("53度贵州茅台酒 (新飞天)（带杯）500ml*6");
                PlaceholderFragment.this.product_date.setText("2024");
                Log.i("positionList", String.valueOf(foo));
                Log.i("positionList", PlaceholderFragment.this.positionList.toString());
            }
        });
        this.button3.addTextChangedListener(new TextWatcher() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.40
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int selectedPosition;
                PendingScanItem selectedItem;
                PlaceholderFragment.this.query_basic_info.setText(PlaceholderFragment.this.button3.getText().toString());
                String newOrderNumber = PlaceholderFragment.this.button3.getText().toString();
                if (PlaceholderFragment.this.pendingAdapter != null && PlaceholderFragment.this.pendingItems != null && !PlaceholderFragment.this.pendingItems.isEmpty() && (selectedPosition = PlaceholderFragment.this.pendingAdapter.getSelectedPosition()) != -1 && selectedPosition < PlaceholderFragment.this.pendingItems.size() && (selectedItem = (PendingScanItem) PlaceholderFragment.this.pendingItems.get(selectedPosition)) != null) {
                    String selectedOrderNumber = selectedItem.getOrderNumber();
                    if (!newOrderNumber.equals(selectedOrderNumber)) {
                        PlaceholderFragment.this.pendingAdapter.setSelectedPosition(-1);
                        PlaceholderFragment.this.currentPendingScanItemId = 0L;
                    }
                }
            }
        });
        this.sale_count.addTextChangedListener(new AnonymousClass41());
        TextView textView = (TextView) popupView.findViewById(R.id.query_basic_info);
        this.query_basic_info = textView;
        textView.addTextChangedListener(new TextWatcher() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.42
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                PlaceholderFragment.this.list.clear();
                synchronized (PlaceholderFragment.this) {
                    if (PlaceholderFragment.this.basicInfos == null) {
                        return;
                    }
                    List<BasicInfo> basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
                    for (BasicInfo basicInfo : basicInfosCopy) {
                        Log.i("basicInfo", basicInfo.getCommodityRemarks().toString());
                        if (basicInfo.getCommodityRemarks() != null && basicInfo.getCommodityRemarks().contains(PlaceholderFragment.this.query_basic_info.getText().toString())) {
                            Log.i("basicInfo11", basicInfo.getCommodityRemarks().toString());
                            Log.i("basicInfo22", String.valueOf(basicInfo.getId()));
                            PlaceholderFragment.this.list.add(basicInfo);
                        }
                    }
                    TextView count_Size = (TextView) popupView.findViewById(R.id.count_Size);
                    count_Size.setText("" + PlaceholderFragment.this.list.size());
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    PlaceholderFragment placeholderFragment2 = PlaceholderFragment.this;
                    placeholderFragment.tagAdapter = placeholderFragment2.new TagAdapter(placeholderFragment2.list);
                    PlaceholderFragment.this.task_tag_rv.setAdapter(PlaceholderFragment.this.tagAdapter);
                    PlaceholderFragment.this.tagAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.42.1
                        @Override // com.jiujie.scamqode.ui.main.PlaceholderFragment.OnItemClickListener
                        public void onItemClick(int positionT) {
                            Log.i("onItemClick22", String.valueOf(PlaceholderFragment.this.list.get(positionT).commodityName));
                            PlaceholderFragment.this.dialogSet(PlaceholderFragment.this.list.get(positionT));
                        }
                    });
                }
            }
        });
        TextView add_basic_info = (TextView) popupView.findViewById(R.id.add_basic_info);
        add_basic_info.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.43
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.dialogSetNewInfo();
            }
        });
        Button bt2 = (Button) popupView.findViewById(R.id.button);
        bt2.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.44
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.query = (EditText) popupView.findViewById(R.id.query);
                String queryStr = PlaceholderFragment.this.query.getText().toString();
                synchronized (PlaceholderFragment.this) {
                    if (PlaceholderFragment.this.basicInfos == null) {
                        return;
                    }
                    List<BasicInfo> basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
                    for (BasicInfo basicInfo : basicInfosCopy) {
                        if (basicInfo.commodityName.contains(queryStr) | basicInfo.barCode.equals(PlaceholderFragment.this.queryStr1) | basicInfo.remarks.equals(PlaceholderFragment.this.queryStr1)) {
                            PlaceholderFragment.this.list.add(basicInfo);
                        }
                    }
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    PlaceholderFragment placeholderFragment2 = PlaceholderFragment.this;
                    placeholderFragment.tagAdapter = placeholderFragment2.new TagAdapter(placeholderFragment2.list);
                    PlaceholderFragment.this.task_tag_rv.setAdapter(PlaceholderFragment.this.tagAdapter);
                    PlaceholderFragment.this.tagAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.44.1
                        @Override // com.jiujie.scamqode.ui.main.PlaceholderFragment.OnItemClickListener
                        public void onItemClick(int positionT) {
                            Log.i("onItemClick", String.valueOf(PlaceholderFragment.this.list.get(positionT)));
                            PlaceholderFragment.this.dialogSet(PlaceholderFragment.this.list.get(positionT));
                        }
                    });
                }
            }
        });
        this.task_tag_rv = (RecyclerView) popupView.findViewById(R.id.task_tag_rv);
        GridLayoutManager layoutManager1 = new GridLayoutManager(getActivity(), 1);
        this.task_tag_rv.setLayoutManager(layoutManager1);
        this.task_tag_rv.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.45
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i, int i1, int dx, int dy) {
                if (PlaceholderFragment.this.task_tag_rv.canScrollVertically(-1)) {
                    if (!PlaceholderFragment.this.task_tag_rv.canScrollVertically(1)) {
                        PlaceholderFragment.this.onScrolledToBottom();
                        return;
                    } else if (dy < 0) {
                        PlaceholderFragment.this.onScrolledUp();
                        return;
                    } else {
                        if (dy > 0) {
                            PlaceholderFragment.this.onScrolledDown();
                            return;
                        }
                        return;
                    }
                }
                PlaceholderFragment.this.onScrolledToTop();
            }
        });
        EditText editText = (EditText) popupView.findViewById(R.id.query);
        this.query = editText;
        editText.addTextChangedListener(new TextWatcher() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.46
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String cons;
                List<BasicInfo> basicInfosCopy;
                String intent_data = PlaceholderFragment.this.query.getText().toString().replaceAll("http://tj1.me/\\?t=", "").replaceAll("https://www.sujiu99.com/x/", "").replaceAll("http://cx.chinayanghe.com/1.aspx\\?c=", "");
                if (intent_data.length() > 5) {
                    long currentTime = System.currentTimeMillis();
                    if (intent_data == null || !intent_data.equals(PlaceholderFragment.this.lastProcessedBarcode) || currentTime - PlaceholderFragment.this.lastProcessTime >= 1000) {
                        PlaceholderFragment.this.lastProcessedBarcode = intent_data;
                        PlaceholderFragment.this.lastProcessTime = currentTime;
                        PlaceholderFragment.this.resetNewInfo();
                        PlaceholderFragment.this.newInfo.setBarCode(intent_data);
                        long nowTime2 = System.currentTimeMillis();
                        PlaceholderFragment.this.newInfo.setReserved2(PlaceholderFragment.this.comdiy_name.getText().toString());
                        PlaceholderFragment.this.sp.setTagGroupList(PlaceholderFragment.this.comdiy_name.getText().toString());
                        Log.i("PlaceholderFragment", "摄像头扫码 - 保存供应商: " + PlaceholderFragment.this.comdiy_name.getText().toString());
                        PlaceholderFragment.this.newInfo.setCommodityRemarks(PlaceholderFragment.this.button3.getText().toString());
                        PlaceholderFragment.this.sp.setLifeLeftTime(PlaceholderFragment.this.button3.getText().toString());
                        Log.i("PlaceholderFragment", "摄像头扫码 - 保存单据编号: " + PlaceholderFragment.this.button3.getText().toString());
                        PlaceholderFragment.this.newInfo.setCommodityLong(PlaceholderFragment.this.sale_count.getText().toString());
                        PlaceholderFragment.this.sp.setWidgetFont(PlaceholderFragment.this.sale_count.getText().toString());
                        Log.i("PlaceholderFragment", "摄像头扫码 - 保存件数: " + PlaceholderFragment.this.sale_count.getText().toString());
                        PlaceholderFragment.this.newInfo.setReserved1(String.valueOf(nowTime2) + "未上传");
                        if (!(PlaceholderFragment.this.sale_count.getText().toString().contains("件") | PlaceholderFragment.this.sale_count.getText().toString().contains("瓶"))) {
                            cons = PlaceholderFragment.this.sale_count.getText().toString() + "件";
                        } else {
                            cons = PlaceholderFragment.this.sale_count.getText().toString();
                        }
                        PlaceholderFragment.this.newInfo.setCommodityName(PlaceholderFragment.this.supply_name.getText().toString() + "  " + cons);
                        PlaceholderFragment.this.newInfo.setCommodityBrand(PlaceholderFragment.this.comdiy_name.getText().toString());
                        PlaceholderFragment.this.sp.setExpiredDate(PlaceholderFragment.this.supply_name.getText().toString());
                        Log.i("PlaceholderFragment", "摄像头扫码 - 保存品名: " + PlaceholderFragment.this.supply_name.getText().toString());
                        PlaceholderFragment.this.newInfo.setIsvCode("摄像头扫码");
                        PlaceholderFragment.this.newInfo.setIsvOwnerCode(PlaceholderFragment.this.product_date.getText().toString());
                        PlaceholderFragment.this.sp.setCurrentSku(PlaceholderFragment.this.product_date.getText().toString());
                        Log.i("PlaceholderFragment", "摄像头扫码 - 保存生产日期批次: " + PlaceholderFragment.this.product_date.getText().toString());
                        boolean repeat = false;
                        Log.i("repeat2", String.valueOf(PlaceholderFragment.this.newInfo.toString()));
                        synchronized (PlaceholderFragment.this) {
                            if (PlaceholderFragment.this.basicInfos == null) {
                                basicInfosCopy = new ArrayList<>();
                            } else {
                                basicInfosCopy = new ArrayList<>(PlaceholderFragment.this.basicInfos);
                            }
                        }
                        for (BasicInfo bb : basicInfosCopy) {
                            if ((bb.getBarCode() + bb.getCommodityRemarks()).contains(PlaceholderFragment.this.newInfo.getBarCode() + PlaceholderFragment.this.newInfo.getCommodityRemarks())) {
                                repeat = true;
                                break;
                            }
                        }
                        PlaceholderFragment.this.query.setText("");
                        PlaceholderFragment.this.lastProcessedBarcode = null;
                        PlaceholderFragment.this.lastProcessTime = 0L;
                        Log.i("repeat", String.valueOf(repeat));
                        if (!repeat) {
                            PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                            placeholderFragment.saveInfoAndUpdateUI(placeholderFragment.newInfo);
                            return;
                        } else {
                            PlaceholderFragment.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
                            return;
                        }
                    }
                    Log.w("PlaceholderFragment", "忽略重复扫码afterTextChanged: " + intent_data);
                    PlaceholderFragment.this.query.setText("");
                }
            }
        });
        this.supply_name.addTextChangedListener(new TextWatcher() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.47
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                PlaceholderFragment.this.showSuggestions(s.toString());
            }
        });
        this.comdiy_name.addTextChangedListener(new TextWatcher() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.48
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }
        });
        this.product_cls.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.49
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaceholderFragment.this.comdiy_name.setText("");
                PlaceholderFragment.this.supply_name.setText("");
                PlaceholderFragment.this.product_date.setText("");
                PlaceholderFragment.this.sale_count.setText("");
                PlaceholderFragment.this.sp.setWidgetFont("");
                PlaceholderFragment.this.sp.setTagGroupList("");
                PlaceholderFragment.this.sp.setExpiredDate("");
                PlaceholderFragment.this.sp.setCurrentSku("");
            }
        });
        return popupView;
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$17, reason: invalid class name */
    class AnonymousClass17 implements PendingScanAdapter.OnItemClickListener {
        AnonymousClass17() {
        }

        @Override // com.jiujie.scamqode.ui.main.PendingScanAdapter.OnItemClickListener
        public void onItemClick(PendingScanItem item) {
            if (PlaceholderFragment.this.button3 != null) {
                PlaceholderFragment.this.button3.setText(item.getOrderNumber());
            }
            if (PlaceholderFragment.this.comdiy_name != null) {
                PlaceholderFragment.this.comdiy_name.setText(item.getCustomerName());
            }
            if (PlaceholderFragment.this.supply_name != null) {
                PlaceholderFragment.this.supply_name.setText(item.getProductName());
            }
            if (PlaceholderFragment.this.sale_count != null) {
                PlaceholderFragment.this.sale_count.setText(String.valueOf(item.getPieceCount()));
            }
            PlaceholderFragment.this.currentPendingScanItemId = item.getId();
        }

        @Override // com.jiujie.scamqode.ui.main.PendingScanAdapter.OnItemClickListener
        public void onDeleteClick(final PendingScanItem item) {
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$17$E4ZBYaLWDJtKmc75qCCnN374NDs
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass17.this.lambda$onDeleteClick$1$PlaceholderFragment$17(item);
                }
            }).start();
        }

        public /* synthetic */ void lambda$onDeleteClick$1$PlaceholderFragment$17(PendingScanItem item) {
            StudentDataBase db;
            try {
                Context ctx = PlaceholderFragment.this.getContext();
                if (ctx != null && (db = StudentDataBase.getDatabase(ctx)) != null && db.isOpen()) {
                    db.pendingScanDao().deletePendingScanItemById(item.getId());
                    final List<PendingScanItem> fresh = db.pendingScanDao().getDistinctPendingScanItems();
                    PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$17$dz4WyRZpjVQuXcxfnbak8hQHve8
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass17.this.lambda$onDeleteClick$0$PlaceholderFragment$17(fresh);
                        }
                    });
                }
            } catch (Exception e) {
            }
        }

        public /* synthetic */ void lambda$onDeleteClick$0$PlaceholderFragment$17(List fresh) {
            PlaceholderFragment.this.pendingItems.clear();
            PlaceholderFragment.this.pendingItems.addAll(fresh);
            if (PlaceholderFragment.this.pendingListRecyclerView == null || PlaceholderFragment.this.pendingListRecyclerView.getAdapter() == null) {
                if (PlaceholderFragment.this.pendingAdapter != null) {
                    PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            PlaceholderFragment.this.pendingListRecyclerView.getAdapter().notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$21, reason: invalid class name */
    class AnonymousClass21 implements TextWatcher {
        AnonymousClass21() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            final String keyword = s.toString().trim();
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$21$SplY1BlW9njE_R995_PhO0pHMjw
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass21.this.lambda$afterTextChanged$1$PlaceholderFragment$21(keyword);
                }
            }).start();
        }

        public /* synthetic */ void lambda$afterTextChanged$1$PlaceholderFragment$21(String keyword) {
            StudentDataBase db;
            final List<PendingScanItem> list;
            try {
                Context ctx = PlaceholderFragment.this.getContext();
                if (ctx != null && (db = StudentDataBase.getDatabase(ctx)) != null && db.isOpen()) {
                    if (!keyword.isEmpty()) {
                        String kw = "%" + keyword + "%";
                        list = db.pendingScanDao().searchDistinctByKeyword(kw);
                    } else {
                        list = db.pendingScanDao().getDistinctPendingScanItems();
                    }
                    PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$21$E9Qqa9QPa3z1J3RhZcp8lixRhWo
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass21.this.lambda$afterTextChanged$0$PlaceholderFragment$21(list);
                        }
                    });
                }
            } catch (Exception e) {
            }
        }

        public /* synthetic */ void lambda$afterTextChanged$0$PlaceholderFragment$21(List list) {
            PlaceholderFragment.this.pendingItems.clear();
            PlaceholderFragment.this.pendingItems.addAll(list);
            if (PlaceholderFragment.this.pendingAdapter != null) {
                PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
            }
        }
    }

    public /* synthetic */ void lambda$onCreateView$1$PlaceholderFragment() {
        StudentDataBase db;
        try {
            Context ctx = getContext();
            if (ctx != null && (db = StudentDataBase.getDatabase(ctx)) != null && db.isOpen()) {
                final List<PendingScanItem> list = db.pendingScanDao().getDistinctPendingScanItems();
                requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$SWqkO4Q6EQqjPwKDbwTIAryb-_A
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaceholderFragment.this.lambda$onCreateView$0$PlaceholderFragment(list);
                    }
                });
            }
        } catch (Exception e) {
            Log.e("OCR", "加载待扫码列表失败", e);
        }
    }

    public /* synthetic */ void lambda$onCreateView$0$PlaceholderFragment(List list) {
        this.pendingItems.clear();
        this.pendingItems.addAll(list);
        PendingScanAdapter pendingScanAdapter = this.pendingAdapter;
        if (pendingScanAdapter != null) {
            pendingScanAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$41, reason: invalid class name */
    class AnonymousClass41 implements TextWatcher {
        AnonymousClass41() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String text = editable.toString();
            if (text.contains("瓶") | text.contains("件")) {
                PlaceholderFragment.this.count_unit.setText("");
            } else {
                PlaceholderFragment.this.count_unit.setText("件");
            }
            if (PlaceholderFragment.this.currentPendingScanItemId > 0 && text != null && !text.trim().isEmpty()) {
                try {
                    String countStr = text.trim().replaceAll("件", "").replaceAll("瓶", "").replaceAll("[^0-9]", "").trim();
                    if (!countStr.isEmpty()) {
                        final int newPieceCount = Integer.parseInt(countStr);
                        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$41$EnQKH3ED4kkzrMKYn3NfmAsTmEw
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass41.this.lambda$afterTextChanged$1$PlaceholderFragment$41(newPieceCount);
                            }
                        }).start();
                    }
                } catch (NumberFormatException e) {
                }
            }
        }

        public /* synthetic */ void lambda$afterTextChanged$1$PlaceholderFragment$41(int newPieceCount) {
            StudentDataBase db;
            PendingScanItem item;
            try {
                Context ctx = PlaceholderFragment.this.getContext();
                if (ctx != null && (db = StudentDataBase.getDatabase(ctx)) != null && db.isOpen() && (item = db.pendingScanDao().getPendingScanItemById(PlaceholderFragment.this.currentPendingScanItemId)) != null) {
                    item.setPieceCount(newPieceCount);
                    int remainingCount = newPieceCount - item.getScannedCount();
                    item.setRemainingCount(remainingCount);
                    item.setCompleted(remainingCount <= 0);
                    item.setUpdateTime(System.currentTimeMillis());
                    db.pendingScanDao().updatePendingScanItem(item);
                    final List<PendingScanItem> fresh = db.pendingScanDao().getDistinctPendingScanItems();
                    PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$41$W9r9jhoQ5Ki952w3uag_KO9pHHs
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass41.this.lambda$afterTextChanged$0$PlaceholderFragment$41(fresh);
                        }
                    });
                }
            } catch (Exception e) {
                Log.e("PlaceholderFragment", "更新件数失败", e);
            }
        }

        public /* synthetic */ void lambda$afterTextChanged$0$PlaceholderFragment$41(List fresh) {
            PlaceholderFragment.this.pendingItems.clear();
            PlaceholderFragment.this.pendingItems.addAll(fresh);
            if (PlaceholderFragment.this.pendingListRecyclerView == null || PlaceholderFragment.this.pendingListRecyclerView.getAdapter() == null) {
                if (PlaceholderFragment.this.pendingAdapter != null) {
                    PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            PlaceholderFragment.this.pendingListRecyclerView.getAdapter().notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private boolean canShowSuggestionsPopup(EditText anchor) {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return false;
        }
        if (anchor == null || anchor.getWindowToken() == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSuggestions(String query) {
        Log.i("showSuggestions12222", query);
        if (!canShowSuggestionsPopup(this.supply_name)) {
            return;
        }
        if (this.listPopupWindow == null) {
            this.listPopupWindow = new ListPopupWindow(getActivity());
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, new ArrayList());
            this.adapter = arrayAdapter;
            this.listPopupWindow.setAdapter(arrayAdapter);
            this.listPopupWindow.setAnchorView(this.supply_name);
            this.listPopupWindow.setWidth(680);
            this.listPopupWindow.setHeight(550);
            this.listPopupWindow.setModal(false);
            this.listPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$3UUR6H_vmJ61znWogk3efvtMGe8
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    PlaceholderFragment.this.lambda$showSuggestions$2$PlaceholderFragment(adapterView, view, i, j);
                }
            });
        }
        List<String> filteredSuggestions = new ArrayList<>();
        Log.i("showSuggestions13", String.valueOf(query.toLowerCase()));
        Log.i("showSuggestions12", String.valueOf(this.suggestions.size()));
        Log.i("showSuggestions16", String.valueOf(query));
        for (int i = 0; i < this.suggestions.size(); i++) {
            Log.i("showSuggestions199", String.valueOf(this.suggestions.get(i)) + "   " + query);
            if (this.suggestions.get(i).contains(String.valueOf(query))) {
                Log.i("showSuggestions15", String.valueOf(query));
                filteredSuggestions.add(this.suggestions.get(i));
            }
        }
        Log.i("showSuggestions144", filteredSuggestions.toString());
        this.adapter.clear();
        this.adapter.addAll(filteredSuggestions);
        try {
            this.listPopupWindow.show();
            if (!filteredSuggestions.isEmpty()) {
                int itemHeight = getResources().getDimensionPixelSize(android.R.dimen.app_icon_size);
                int height = Math.min(filteredSuggestions.size(), 5) * itemHeight;
                this.listPopupWindow.setHeight(height);
                this.listPopupWindow.show();
                return;
            }
            this.listPopupWindow.dismiss();
        } catch (WindowManager.BadTokenException e) {
            Log.w("PlaceholderFragment", "无法显示品名建议弹窗", e);
        }
    }

    public /* synthetic */ void lambda$showSuggestions$2$PlaceholderFragment(AdapterView parent, View view, int position, long id) {
        String selectedItem = this.adapter.getItem(position);
        if (selectedItem != null) {
            this.supply_name.setText(selectedItem);
            this.supply_name.setSelection(selectedItem.length());
        }
        this.listPopupWindow.dismiss();
    }

    private void showSuggestionsCus(String query) {
        Log.i("showSuggestions12222", query);
        if (!canShowSuggestionsPopup(this.comdiy_name)) {
            return;
        }
        if (this.listPopupWindowCus == null) {
            this.listPopupWindowCus = new ListPopupWindow(getActivity());
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, new ArrayList());
            this.adapterCus = arrayAdapter;
            this.listPopupWindowCus.setAdapter(arrayAdapter);
            this.listPopupWindowCus.setAnchorView(this.comdiy_name);
            this.listPopupWindowCus.setWidth(480);
            this.listPopupWindowCus.setHeight(550);
            this.listPopupWindowCus.setModal(false);
            this.listPopupWindowCus.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$WPKqWO1yhCSgpE1WCOrRFackWDs
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    PlaceholderFragment.this.lambda$showSuggestionsCus$3$PlaceholderFragment(adapterView, view, i, j);
                }
            });
        }
        List<String> filteredSuggestions = new ArrayList<>();
        Log.i("showSuggestions13", String.valueOf(query.toLowerCase()));
        Log.i("showSuggestions12", String.valueOf(this.suggestionsCus.size()));
        Log.i("showSuggestions16", String.valueOf(query));
        for (int i = 0; i < this.suggestionsCus.size(); i++) {
            Log.i("showSuggestions299", String.valueOf(this.suggestionsCus.get(i)) + "   " + query);
            if (this.suggestionsCus.get(i).contains(String.valueOf(query))) {
                Log.i("showSuggestions15", String.valueOf(query));
                filteredSuggestions.add(this.suggestionsCus.get(i));
            }
        }
        Log.i("showSuggestions144", filteredSuggestions.toString());
        this.adapterCus.clear();
        this.adapterCus.addAll(filteredSuggestions);
        try {
            this.listPopupWindowCus.show();
            if (!filteredSuggestions.isEmpty()) {
                int itemHeight = getResources().getDimensionPixelSize(android.R.dimen.app_icon_size);
                int height = Math.min(filteredSuggestions.size(), 5) * itemHeight;
                this.listPopupWindowCus.setHeight(height);
                this.listPopupWindowCus.show();
                return;
            }
            this.listPopupWindowCus.dismiss();
        } catch (WindowManager.BadTokenException e) {
            Log.w("PlaceholderFragment", "无法显示客户建议弹窗", e);
        }
    }

    public /* synthetic */ void lambda$showSuggestionsCus$3$PlaceholderFragment(AdapterView parent, View view, int position, long id) {
        String selectedItem = this.adapterCus.getItem(position);
        if (selectedItem != null) {
            this.comdiy_name.setText(selectedItem);
            this.comdiy_name.setSelection(selectedItem.length());
        }
        this.listPopupWindowCus.dismiss();
    }

    public void onScrolledUp() {
        this.hideSoftKeyboard.hidesoftkeyboard(getActivity());
    }

    public void onScrolledDown() {
    }

    public void onScrolledToTop() {
    }

    public void onScrolledToBottom() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetNewInfo() {
        BasicInfo basicInfo = new BasicInfo();
        this.newInfo = basicInfo;
        basicInfo.setId(0);
    }

    private int getDistance() {
        LinearLayoutManager layoutManager = (LinearLayoutManager) this.task_tag_rv.getLayoutManager();
        View firstVisibItem = this.task_tag_rv.getChildAt(0);
        int firstItemPosition = layoutManager.findFirstVisibleItemPosition();
        int itemCount = layoutManager.getItemCount();
        int recycleViewHeight = this.task_tag_rv.getHeight();
        int itemHeight = firstVisibItem.getHeight();
        int firstItemBottom = layoutManager.getDecoratedBottom(firstVisibItem);
        return ((((itemCount - firstItemPosition) - 1) * itemHeight) - recycleViewHeight) + firstItemBottom;
    }

    private void selectLatestPendingScanItem() {
        List<PendingScanItem> list = this.pendingItems;
        if (list == null || list.isEmpty() || this.pendingAdapter == null || this.pendingListRecyclerView == null) {
            return;
        }
        final int latestPosition = 0;
        if (0 < this.pendingItems.size()) {
            this.pendingAdapter.setSelectedPosition(0);
            this.pendingListRecyclerView.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.53
                @Override // java.lang.Runnable
                public void run() {
                    LinearLayoutManager layoutManager = (LinearLayoutManager) PlaceholderFragment.this.pendingListRecyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.scrollToPositionWithOffset(latestPosition, 0);
                    }
                }
            });
            PendingScanItem latestItem = this.pendingItems.get(0);
            if (latestItem != null) {
                TextView textView = this.button3;
                if (textView != null) {
                    textView.setText(latestItem.getOrderNumber());
                }
                EditText editText = this.comdiy_name;
                if (editText != null) {
                    editText.setText(latestItem.getCustomerName());
                }
                EditText editText2 = this.supply_name;
                if (editText2 != null) {
                    editText2.setText(latestItem.getProductName());
                }
                EditText editText3 = this.sale_count;
                if (editText3 != null) {
                    editText3.setText(String.valueOf(latestItem.getPieceCount()));
                }
                this.currentPendingScanItemId = latestItem.getId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int extractPieceCount() {
        int jianIndex;
        int pieceCount = 0;
        EditText editText = this.sale_count;
        if (editText != null) {
            String countText = editText.getText().toString().trim();
            if (!countText.isEmpty()) {
                String countStr = countText.replaceAll("件", "").replaceAll("瓶", "").replaceAll("[^0-9]", "").trim();
                if (!countStr.isEmpty()) {
                    try {
                        pieceCount = Integer.parseInt(countStr);
                        if (pieceCount > 0) {
                            return pieceCount;
                        }
                    } catch (NumberFormatException e) {
                        Log.w("PlaceholderFragment", "件数textview解析失败: " + countText);
                    }
                }
            }
        }
        EditText editText2 = this.supply_name;
        if (editText2 != null) {
            String productName = editText2.getText().toString();
            if (!productName.isEmpty() && (jianIndex = productName.indexOf("件")) > 0) {
                StringBuilder numberStr = new StringBuilder();
                for (int i = jianIndex - 1; i >= 0; i--) {
                    char c = productName.charAt(i);
                    if (c >= '0' && c <= '9') {
                        numberStr.insert(0, c);
                    } else if (c != ' ' && c != '\t' && c != '\n') {
                        break;
                    }
                }
                int i2 = numberStr.length();
                if (i2 > 0) {
                    try {
                        pieceCount = Integer.parseInt(numberStr.toString());
                        if (pieceCount > 0) {
                            return pieceCount;
                        }
                    } catch (NumberFormatException e2) {
                        Log.w("PlaceholderFragment", "从品名提取件数失败: " + numberStr.toString());
                    }
                }
            }
        }
        if (pieceCount > 0) {
            return pieceCount;
        }
        return 1;
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$54, reason: invalid class name */
    class AnonymousClass54 implements Runnable {
        final /* synthetic */ BasicInfo val$infoToSave;

        AnonymousClass54(final BasicInfo val$infoToSave) {
            this.val$infoToSave = val$infoToSave;
        }

        @Override // java.lang.Runnable
        public void run() {
            StudentDataBase db2;
            String cleanProductName;
            boolean exists;
            boolean createdNew;
            StudentDataBase db3;
            String customerName;
            String dateBatch;
            String pieceCount;
            String productName;
            String orderNumber;
            try {
                PlaceholderFragment.this.studentsDao.insertBasicInfo(this.val$infoToSave);
                synchronized (PlaceholderFragment.this) {
                    PlaceholderFragment.this.basicInfos.clear();
                    PlaceholderFragment placeholderFragment = PlaceholderFragment.this;
                    placeholderFragment.basicInfos = placeholderFragment.studentsDao.getAllUsuallyInfo();
                }
                try {
                    if (PlaceholderFragment.this.button3 != null && (orderNumber = PlaceholderFragment.this.button3.getText().toString()) != null && !orderNumber.trim().isEmpty()) {
                        PlaceholderFragment.this.sp.setLifeLeftTime(orderNumber);
                    }
                    if (PlaceholderFragment.this.supply_name != null && (productName = PlaceholderFragment.this.supply_name.getText().toString()) != null && !productName.trim().isEmpty()) {
                        PlaceholderFragment.this.sp.setExpiredDate(productName);
                    }
                    if (PlaceholderFragment.this.sale_count != null && (pieceCount = PlaceholderFragment.this.sale_count.getText().toString()) != null && !pieceCount.trim().isEmpty()) {
                        PlaceholderFragment.this.sp.setWidgetFont(pieceCount);
                    }
                    if (PlaceholderFragment.this.product_date != null && (dateBatch = PlaceholderFragment.this.product_date.getText().toString()) != null && !dateBatch.trim().isEmpty()) {
                        PlaceholderFragment.this.sp.setCurrentSku(dateBatch);
                    }
                    if (PlaceholderFragment.this.comdiy_name != null && (customerName = PlaceholderFragment.this.comdiy_name.getText().toString()) != null && !customerName.trim().isEmpty()) {
                        PlaceholderFragment.this.sp.setTagGroupList(customerName);
                    }
                    Log.i("PlaceholderFragment", "扫码成功后已保存：单据编号=" + (PlaceholderFragment.this.button3 != null ? PlaceholderFragment.this.button3.getText().toString() : "") + ", 品名=" + (PlaceholderFragment.this.supply_name != null ? PlaceholderFragment.this.supply_name.getText().toString() : "") + ", 件数=" + (PlaceholderFragment.this.sale_count != null ? PlaceholderFragment.this.sale_count.getText().toString() : "") + ", 日期批次=" + (PlaceholderFragment.this.product_date != null ? PlaceholderFragment.this.product_date.getText().toString() : ""));
                } catch (Exception e) {
                    Log.e("PlaceholderFragment", "保存扫码数据到SharedPreferences失败", e);
                }
                try {
                    Context ctx2 = PlaceholderFragment.this.getContext();
                    if (ctx2 != null && (db2 = StudentDataBase.getDatabase(ctx2)) != null && db2.isOpen()) {
                        final String ord = PlaceholderFragment.this.button3 != null ? PlaceholderFragment.this.button3.getText().toString() : null;
                        String prod = PlaceholderFragment.this.supply_name != null ? PlaceholderFragment.this.supply_name.getText().toString() : null;
                        String cust = PlaceholderFragment.this.comdiy_name != null ? PlaceholderFragment.this.comdiy_name.getText().toString() : null;
                        if (ord != null && !ord.trim().isEmpty() && prod != null && !prod.trim().isEmpty()) {
                            if (!prod.contains("件")) {
                                cleanProductName = prod;
                            } else {
                                cleanProductName = prod.replaceAll("\\d+\\s*件", "").replaceAll("件", "").trim();
                            }
                            List<PendingScanItem> existingItems = db2.pendingScanDao().getPendingScanItemsByOrderNumber(ord);
                            Iterator<PendingScanItem> it = existingItems.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    exists = false;
                                    break;
                                }
                                PendingScanItem item = it.next();
                                if (cleanProductName.equals(item.getProductName())) {
                                    db2.pendingScanDao().incrementScanProgress(ord, cleanProductName, 1, System.currentTimeMillis());
                                    exists = true;
                                    break;
                                }
                            }
                            if (!exists) {
                                int pieceCount2 = PlaceholderFragment.this.extractPieceCount();
                                PendingScanItem newItem = new PendingScanItem();
                                newItem.setOrderNumber(ord);
                                newItem.setCustomerName(cust != null ? cust : "");
                                newItem.setProductName(cleanProductName);
                                newItem.setPieceCount(pieceCount2);
                                newItem.setScannedCount(1);
                                newItem.setRemainingCount(pieceCount2 - 1);
                                newItem.setCompleted(pieceCount2 <= 1);
                                newItem.setCreateTime(System.currentTimeMillis());
                                newItem.setUpdateTime(System.currentTimeMillis());
                                db2.pendingScanDao().insertPendingScanItem(newItem);
                                Log.i("PlaceholderFragment", "自动创建待扫码项: " + ord + " - " + cleanProductName + " (" + pieceCount2 + "件)");
                                createdNew = true;
                            } else {
                                createdNew = false;
                            }
                            final String finalCleanProductName = cleanProductName;
                            final boolean shouldSelect = createdNew;
                            try {
                                Context ctx3 = PlaceholderFragment.this.getContext();
                                if (ctx3 != null && PlaceholderFragment.this.getActivity() != null && (db3 = StudentDataBase.getDatabase(ctx3)) != null && db3.isOpen()) {
                                    final List<PendingScanItem> fresh = db3.pendingScanDao().getDistinctPendingScanItems();
                                    try {
                                        PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$54$3lnE-JYp5LrvLe3pJaXU_IVwiNY
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                AnonymousClass54.this.lambda$run$0$PlaceholderFragment$54(fresh, shouldSelect, ord, finalCleanProductName);
                                            }
                                        });
                                    } catch (Exception e2) {
                                    }
                                }
                            } catch (Exception e3) {
                            }
                        }
                    }
                } catch (Exception e4) {
                    Log.e("PlaceholderFragment", "创建或更新待扫码项失败", e4);
                }
                if (!PlaceholderFragment.this.basicInfos.isEmpty()) {
                    Message message = new Message();
                    message.what = 1;
                    message.arg1 = 2;
                    message.obj = this.val$infoToSave;
                    PlaceholderFragment.this.handler1.sendMessage(message);
                }
            } catch (Exception e5) {
                Log.e("PlaceholderFragment", "保存扫码数据失败", e5);
            }
        }

        public /* synthetic */ void lambda$run$0$PlaceholderFragment$54(List fresh, boolean shouldSelect, String finalOrderNumber, String finalCleanProductName) {
            PlaceholderFragment.this.pendingItems.clear();
            PlaceholderFragment.this.pendingItems.addAll(fresh);
            if (PlaceholderFragment.this.pendingListRecyclerView == null || PlaceholderFragment.this.pendingListRecyclerView.getAdapter() == null) {
                if (PlaceholderFragment.this.pendingAdapter != null) {
                    PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
                }
            } else {
                PlaceholderFragment.this.pendingListRecyclerView.getAdapter().notifyDataSetChanged();
            }
            if (shouldSelect && PlaceholderFragment.this.pendingAdapter != null && PlaceholderFragment.this.pendingItems != null) {
                for (int i = 0; i < PlaceholderFragment.this.pendingItems.size(); i++) {
                    PendingScanItem item = (PendingScanItem) PlaceholderFragment.this.pendingItems.get(i);
                    if (item != null && finalOrderNumber.equals(item.getOrderNumber()) && finalCleanProductName.equals(item.getProductName())) {
                        final int selectedPosition = i;
                        PlaceholderFragment.this.pendingAdapter.setSelectedPosition(selectedPosition);
                        PlaceholderFragment.this.currentPendingScanItemId = item.getId();
                        if (PlaceholderFragment.this.pendingListRecyclerView != null) {
                            PlaceholderFragment.this.pendingListRecyclerView.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.54.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    LinearLayoutManager layoutManager = (LinearLayoutManager) PlaceholderFragment.this.pendingListRecyclerView.getLayoutManager();
                                    if (layoutManager != null) {
                                        layoutManager.scrollToPositionWithOffset(selectedPosition, 0);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveInfoAndUpdateUI(BasicInfo infoToSave) {
        new Thread(new AnonymousClass54(infoToSave)).start();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void getMsg(FirstAEvent firstEvent) {
        String barcode = firstEvent.getmMsg();
        if (this.scanMode) {
            String currentQuery = this.query.getText().toString();
            if (!barcode.equals(currentQuery)) {
                this.query.setText(barcode);
                return;
            }
            return;
        }
        String currentRemarks = this.remarks_dialog.getText().toString();
        if (!barcode.equals(currentRemarks)) {
            this.remarks_dialog.setText(barcode);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUploadStatusEvent(UploadStatusEvent event) {
        String message;
        if (event == null) {
            return;
        }
        if (event.getOperation() == UploadStatusEvent.OP_DELETE) {
            if (event.isSuccess()) {
                showToast("删除已同步到服务器");
            } else {
                showToast(formatUploadErrorMessage("删除同步失败", event.getErrorMessage()));
            }
            return;
        }
        if (event.getOperation() == UploadStatusEvent.OP_MODIFY) {
            if (event.isSuccess()) {
                showToast("修改已同步到服务器");
            } else if (!TextUtils.isEmpty(event.getErrorMessage())) {
                showToast(formatUploadErrorMessage("修改同步失败", event.getErrorMessage()));
            }
        }
        boolean updated = false;
        synchronized (this) {
            List<BasicInfo> list = this.basicInfos;
            if (list != null) {
                for (BasicInfo info : list) {
                    boolean barcodeMatch = true;
                    boolean idMatch = event.getBasicInfoId() != 0 && info.getId() == event.getBasicInfoId();
                    if (TextUtils.isEmpty(event.getBarcode()) || !event.getBarcode().equals(info.getBarCode())) {
                        barcodeMatch = false;
                    }
                    if (!idMatch && !barcodeMatch) {
                    }
                    info.setReserved1(event.getReserved1());
                    updated = true;
                }
            }
        }
        TagAdapter tagAdapter = this.tagAdapter;
        if (tagAdapter != null) {
            boolean adapterUpdated = tagAdapter.updateUploadStatus(event.getBasicInfoId(), event.getBarcode(), event.getReserved1());
            if (!adapterUpdated && updated) {
                this.tagAdapter.notifyDataSetChanged();
            }
        }
        if (!event.isSuccess() && event.getOperation() == UploadStatusEvent.OP_ADD) {
            String message2 = event.getErrorMessage();
            if (TextUtils.isEmpty(message2)) {
                message = "上传失败";
            } else {
                message = formatUploadErrorMessage("上传失败", message2);
            }
            showToast(message);
        }
        handleBatchUploadFeedback(event);
    }

    private String formatUploadErrorMessage(String prefix, String detail) {
        if (TextUtils.isEmpty(detail)) {
            return prefix;
        }
        if (detail.contains("<html") || detail.contains("<!doctype")) {
            if (detail.contains("modifyClockInData.jsp") && detail.contains("not found")) {
                return prefix + ": 服务器缺少成功页，但数据可能已保存";
            }
            return prefix + ": 服务器返回异常页面";
        }
        if (detail.length() > 80) {
            return prefix + ": " + detail.substring(0, 80) + "...";
        }
        return prefix + ": " + detail;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPendingScanFillEvent(PendingScanFillEvent event) {
        Log.i("PlaceholderFragment", "收到PendingScanFillEvent: " + event.toString());
        fillFieldsFromPendingScan(event);
    }

    private boolean isNetworkConnected(Context context) {
        ConnectivityManager cm;
        NetworkCapabilities capabilities;
        if (context == null || (cm = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Network network = cm.getActiveNetwork();
            if (network == null || (capabilities = cm.getNetworkCapabilities(network)) == null) {
                return false;
            }
            boolean hasTransport = capabilities.hasTransport(1) || capabilities.hasTransport(0) || capabilities.hasTransport(3) || capabilities.hasTransport(2);
            boolean hasInternet = capabilities.hasCapability(12);
            boolean isValidated = capabilities.hasCapability(16);
            return hasTransport && hasInternet && isValidated;
        }
        NetworkInfo info = cm.getActiveNetworkInfo();
        return info != null && info.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerManualUpload() {
        Context ctx = getContext();
        if (ctx == null) {
            showToast("无法获取上下文，稍后再试");
            return;
        }
        if (!isNetworkConnected(ctx)) {
            showToast("当前网络不可用，无法上传");
        } else if (this.isManualUploadInProgress || this.autoUploadInProgress) {
            showToast("上传任务正在进行中，请稍候");
        } else {
            this.isManualUploadInProgress = true;
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$3oaVxWsGHkH_NWp47dkEawoDiCQ
                @Override // java.lang.Runnable
                public final void run() {
                    PlaceholderFragment.this.lambda$triggerManualUpload$6$PlaceholderFragment();
                }
            }).start();
        }
    }

    public /* synthetic */ void lambda$triggerManualUpload$6$PlaceholderFragment() {
        final List<BasicInfo> pending = loadPendingRecords();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            this.isManualUploadInProgress = false;
            Button button = this.manualUploadButton;
            if (button != null) {
                button.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$V6V35e0r3bMCLlR0LOXhWDxkO5A
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaceholderFragment.this.lambda$triggerManualUpload$4$PlaceholderFragment();
                    }
                });
                return;
            }
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$M2Mkju_iyhn2etI-7jzK-QLrABk
            @Override // java.lang.Runnable
            public final void run() {
                PlaceholderFragment.this.lambda$triggerManualUpload$5$PlaceholderFragment(pending);
            }
        });
    }

    public /* synthetic */ void lambda$triggerManualUpload$4$PlaceholderFragment() {
        this.manualUploadButton.setEnabled(true);
    }

    public /* synthetic */ void lambda$triggerManualUpload$5$PlaceholderFragment(List pending) {
        beginBatchUpload(pending, true);
    }

    private void triggerAutoUpload() {
        if (this.autoUploadInProgress || this.isManualUploadInProgress) {
            return;
        }
        Context ctx = getContext();
        if (ctx == null) {
            return;
        }
        this.autoUploadInProgress = true;
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$ow6whTZDYiefXhzhvuPxqr9FlGU
            @Override // java.lang.Runnable
            public final void run() {
                PlaceholderFragment.this.lambda$triggerAutoUpload$8$PlaceholderFragment();
            }
        }).start();
    }

    public /* synthetic */ void lambda$triggerAutoUpload$8$PlaceholderFragment() {
        final List<BasicInfo> pending = loadPendingRecords();
        if (pending.isEmpty()) {
            this.autoUploadInProgress = false;
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            this.autoUploadInProgress = false;
        } else {
            activity.runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$0VWD7xQQIhIMEOOM5Os8U3_nuyo
                @Override // java.lang.Runnable
                public final void run() {
                    PlaceholderFragment.this.lambda$triggerAutoUpload$7$PlaceholderFragment(pending);
                }
            });
        }
    }

    public /* synthetic */ void lambda$triggerAutoUpload$7$PlaceholderFragment(List pending) {
        beginBatchUpload(pending, false);
    }

    private List<BasicInfo> loadPendingRecords() {
        Context ctx;
        StudentsDao dao = this.studentsDao;
        if (dao == null && (ctx = getContext()) != null) {
            StudentDataBase db = StudentDataBase.getDatabase(ctx.getApplicationContext());
            dao = db.studentsDao();
        }
        if (dao == null) {
            return Collections.emptyList();
        }
        try {
            List<BasicInfo> pending = dao.getByReserved1Status("未上传");
            if (pending != null && !pending.isEmpty()) {
                long cutoff = System.currentTimeMillis() - BATCH_UPLOAD_LOOKBACK_MS;
                List<BasicInfo> filtered = new ArrayList<>();
                for (BasicInfo info : pending) {
                    if (info != null) {
                        long timestamp = parseReserved1Timestamp(info.getReserved1());
                        if (timestamp == -1 || timestamp >= cutoff) {
                            filtered.add(info);
                        }
                    }
                }
                return filtered;
            }
            return Collections.emptyList();
        } catch (Exception e) {
            Log.e("PlaceholderFragment", "加载未上传记录失败", e);
            return Collections.emptyList();
        }
    }

    private void beginBatchUpload(List<BasicInfo> records, boolean manual) {
        if (records == null || records.isEmpty()) {
            if (manual) {
                showToast("近30天内没有未上传记录");
                this.isManualUploadInProgress = false;
                Button button = this.manualUploadButton;
                if (button != null) {
                    button.setEnabled(true);
                    return;
                }
                return;
            }
            this.autoUploadInProgress = false;
            return;
        }
        List<BasicInfo> deduped = deduplicateRecords(records);
        if (deduped.isEmpty()) {
            if (manual) {
                showToast("近30天内没有未上传记录");
                this.isManualUploadInProgress = false;
                Button button2 = this.manualUploadButton;
                if (button2 != null) {
                    button2.setEnabled(true);
                    return;
                }
                return;
            }
            this.autoUploadInProgress = false;
            return;
        }
        Set<String> targetSet = manual ? this.manualPendingKeys : this.autoPendingKeys;
        targetSet.clear();
        for (BasicInfo info : deduped) {
            String key = buildRecordKey(info);
            if (!TextUtils.isEmpty(key)) {
                targetSet.add(key);
            }
        }
        if (manual) {
            this.manualUploadTotal = targetSet.size();
            this.manualUploadSuccess = 0;
            this.isManualUploadInProgress = true;
            Button button3 = this.manualUploadButton;
            if (button3 != null) {
                button3.setEnabled(false);
            }
        } else {
            this.autoUploadTotal = targetSet.size();
            this.autoUploadSuccess = 0;
            this.autoUploadInProgress = true;
        }
        int reason = manual ? 2 : 3;
        int delay = 0;
        for (BasicInfo info2 : deduped) {
            Message m = Message.obtain();
            m.what = 1;
            m.arg1 = reason;
            m.obj = info2;
            if (manual) {
                this.handler1.sendMessageDelayed(m, delay);
                delay += MANUAL_UPLOAD_ITEM_DELAY_MS;
            } else {
                this.handler1.sendMessage(m);
            }
        }
    }

    private List<BasicInfo> deduplicateRecords(List<BasicInfo> records) {
        if (records == null || records.isEmpty()) {
            return Collections.emptyList();
        }
        LinkedHashMap<String, BasicInfo> map = new LinkedHashMap<>();
        for (BasicInfo info : records) {
            if (info != null) {
                String key = buildRecordKey(info);
                if (!TextUtils.isEmpty(key)) {
                    map.put(key, info);
                }
            }
        }
        return new ArrayList(map.values());
    }

    private String buildRecordKey(BasicInfo info) {
        if (info == null) {
            return "";
        }
        return buildRecordKey(info.getId(), info.getBarCode());
    }

    private String buildRecordKey(int id, String barcode) {
        if (id > 0) {
            return "ID:" + id;
        }
        if (!TextUtils.isEmpty(barcode)) {
            return "BAR:" + barcode;
        }
        return "";
    }

    private long parseReserved1Timestamp(String reserved1) {
        char c;
        try {
            if (TextUtils.isEmpty(reserved1)) {
                return -1L;
            }
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < reserved1.length() && (c = reserved1.charAt(i)) >= '0' && c <= '9'; i++) {
                digits.append(c);
            }
            int i2 = digits.length();
            if (i2 == 0) {
                return -1L;
            }
            return Long.parseLong(digits.toString());
        } catch (Exception e) {
            return -1L;
        }
    }

    private void handleBatchUploadFeedback(UploadStatusEvent event) {
        if (event == null) {
            return;
        }
        String key = buildRecordKey(event.getBasicInfoId(), event.getBarcode());
        if (TextUtils.isEmpty(key)) {
            return;
        }
        if (this.manualPendingKeys.remove(key)) {
            if (event.isSuccess()) {
                this.manualUploadSuccess++;
            }
            if (this.manualPendingKeys.isEmpty()) {
                int success = this.manualUploadSuccess;
                int total = this.manualUploadTotal;
                this.manualUploadSuccess = 0;
                this.manualUploadTotal = 0;
                this.isManualUploadInProgress = false;
                Button button = this.manualUploadButton;
                if (button != null) {
                    button.setEnabled(true);
                }
                if (total > 0) {
                    int fail = Math.max(total - success, 0);
                    if (success > 0) {
                        showToast(fail > 0 ? "手动上传成功 " + success + " 条，失败 " + fail + " 条" : "手动上传成功 " + success + " 条记录");
                        return;
                    } else {
                        showToast("手动上传未成功");
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (this.autoPendingKeys.remove(key)) {
            if (event.isSuccess()) {
                this.autoUploadSuccess++;
            }
            if (this.autoPendingKeys.isEmpty()) {
                int success2 = this.autoUploadSuccess;
                int total2 = this.autoUploadTotal;
                this.autoUploadSuccess = 0;
                this.autoUploadTotal = 0;
                this.autoUploadInProgress = false;
                if (success2 > 0) {
                    int fail2 = Math.max(total2 - success2, 0);
                    showToast(fail2 > 0 ? "自动上传成功 " + success2 + " 条，失败 " + fail2 + " 条" : "自动上传成功 " + success2 + " 条记录");
                } else if (total2 > 0) {
                    showToast("自动上传未成功");
                }
            }
        }
    }

    class TagAdapter extends RecyclerView.Adapter<TagAdapter.ViewHolder> {
        private List<BasicInfo> list;
        private OnItemClickListener onItemClickListener;

        public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
            this.onItemClickListener = onItemClickListener;
        }

        public TagAdapter(List<BasicInfo> list) {
            Collections.sort(list, new Comparator<BasicInfo>() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.TagAdapter.1
                @Override // java.util.Comparator
                public int compare(BasicInfo o1, BasicInfo o2) {
                    return o2.getId() - o1.getId();
                }
            });
            this.list = list;
            Log.i("listlist", String.valueOf(list.size()));
        }

        public boolean updateUploadStatus(int targetId, String barcode, String reserved1) {
            if (this.list == null || reserved1 == null) {
                return false;
            }
            for (int i = 0; i < this.list.size(); i++) {
                BasicInfo info = this.list.get(i);
                if (info != null) {
                    boolean idMatch = targetId > 0 && info.getId() == targetId;
                    boolean barcodeMatch = !TextUtils.isEmpty(barcode) && barcode.equals(info.getBarCode());
                    if (idMatch || barcodeMatch) {
                        info.setReserved1(reserved1);
                        notifyItemChanged(i);
                        return true;
                    }
                }
            }
            return false;
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView barCode;
            TextView commodityCustomer;
            TextView commodityDate;
            TextView commodityName;
            TextView commodityRemarks;
            TextView commoditySupply;
            TextView commodityUpFlag;
            TextView info_id;
            private View myView;
            LinearLayout task_item_rl;

            public ViewHolder(View itemView) {
                super(itemView);
                this.myView = itemView;
                this.barCode = (TextView) itemView.findViewById(R.id.barCode);
                this.commodityRemarks = (TextView) itemView.findViewById(R.id.commodityRemarks);
                this.info_id = (TextView) itemView.findViewById(R.id.info_id);
                this.task_item_rl = (LinearLayout) itemView.findViewById(R.id.task_item_rl);
                this.commodityName = (TextView) itemView.findViewById(R.id.commodityName);
                this.commodityCustomer = (TextView) itemView.findViewById(R.id.commodityCustomer);
                this.commodityDate = (TextView) itemView.findViewById(R.id.commodityDate);
                this.commoditySupply = (TextView) itemView.findViewById(R.id.commoditySupply);
                this.commodityUpFlag = (TextView) itemView.findViewById(R.id.commodityUpFlag);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(PlaceholderFragment.this.getContext()).inflate(R.layout.task_item_tag, parent, false);
            return new ViewHolder(v);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, final int position) {
            String supplyText;
            char c;
            Log.i("stringImg", String.valueOf(position));
            holder.barCode.setText("" + this.list.get(position).barCode);
            holder.info_id.setText("" + this.list.get(position).id);
            holder.commodityName.setText("" + this.list.get(position).getCommodityName());
            holder.commodityCustomer.setText("" + this.list.get(position).getReserved2());
            holder.commodityDate.setText("" + this.list.get(position).getIsvOwnerCode());
            String reserved1 = String.valueOf(this.list.get(position).getReserved1());
            StringBuilder digitPrefix = new StringBuilder();
            for (int i = 0; i < reserved1.length() && (c = reserved1.charAt(i)) >= '0' && c <= '9'; i++) {
                digitPrefix.append(c);
            }
            try {
                int i2 = digitPrefix.length();
                long ts = i2 > 0 ? Long.parseLong(digitPrefix.toString()) : -1L;
                if (ts > 0) {
                    SimpleDateFormat fmt = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
                    supplyText = "扫码：" + fmt.format(new Date(ts));
                } else {
                    supplyText = reserved1;
                }
            } catch (Exception e) {
                supplyText = reserved1;
            }
            holder.commoditySupply.setText(supplyText);
            boolean uploadSuccess = reserved1 != null && reserved1.contains("已上传");
            holder.commodityUpFlag.setVisibility(0);
            holder.commodityUpFlag.setText(uploadSuccess ? "已上传" : "未上传");
            int statusColor = ContextCompat.getColor(holder.itemView.getContext(), uploadSuccess ? R.color.colorLightGreen : R.color.red);
            holder.commodityUpFlag.setTextColor(statusColor);
            holder.commodityRemarks.setText(this.list.get(position).getCommodityRemarks());
            holder.task_item_rl.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.TagAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (TagAdapter.this.onItemClickListener != null) {
                        TagAdapter.this.onItemClickListener.onItemClick(position);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<BasicInfo> list = this.list;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Context ctx = getContext();
        if (ctx != null && !this.connectivityReceiverRegistered) {
            try {
                IntentFilter filter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                ctx.registerReceiver(this.connectivityReceiver, filter);
                this.connectivityReceiverRegistered = true;
            } catch (Exception e) {
                Log.e("PlaceholderFragment", "注册网络广播失败", e);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Context ctx = getContext();
        if (ctx != null && this.connectivityReceiverRegistered) {
            try {
                ctx.unregisterReceiver(this.connectivityReceiver);
            } catch (Exception e) {
                Log.e("PlaceholderFragment", "注销网络广播失败", e);
            }
            this.connectivityReceiverRegistered = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.manualUploadButton = null;
        this.isManualUploadInProgress = false;
        this.autoUploadInProgress = false;
        this.manualPendingKeys.clear();
        this.autoPendingKeys.clear();
        Log.i("PlaceholderFragment", "Fragment视图销毁，数据库连接由Room自动管理");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPhotoOptionsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("选择图片来源").setItems(new String[]{"拍照", "从相册选择"}, new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.56
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    PlaceholderFragment.this.takePhoto();
                } else if (which == 1) {
                    PlaceholderFragment.this.selectFromGallery();
                }
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePhoto() {
        Intent cameraIntent = this.cameraHelper.takePhoto(getActivity());
        if (cameraIntent != null) {
            startActivityForResult(cameraIntent, 1001);
        } else {
            showToast("无法启动相机");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectFromGallery() {
        Intent galleryIntent = this.cameraHelper.selectFromGallery();
        startActivityForResult(galleryIntent, 1002);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 1001) {
            this.cameraHelper.handleCameraResult(new CameraHelper.CameraCallback() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.57
                @Override // com.jiujie.scamqode.ui.main.CameraHelper.CameraCallback
                public void onPhotoTaken(Bitmap bitmap, String photoPath) {
                    PlaceholderFragment.this.recognizeOrderFromPhoto(bitmap);
                }

                @Override // com.jiujie.scamqode.ui.main.CameraHelper.CameraCallback
                public void onError(String error) {
                    PlaceholderFragment.this.showToast("拍照失败: " + error);
                }
            });
        } else if (requestCode == 1002) {
            this.cameraHelper.handleGalleryResult(data, new CameraHelper.CameraCallback() { // from class: com.jiujie.scamqode.ui.main.PlaceholderFragment.58
                @Override // com.jiujie.scamqode.ui.main.CameraHelper.CameraCallback
                public void onPhotoTaken(Bitmap bitmap, String photoPath) {
                    PlaceholderFragment.this.recognizeOrderFromPhoto(bitmap);
                }

                @Override // com.jiujie.scamqode.ui.main.CameraHelper.CameraCallback
                public void onError(String error) {
                    PlaceholderFragment.this.showToast("选择图片失败: " + error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recognizeOrderFromPhoto(Bitmap bitmap) {
        BaiduOCRRecognizer baiduOCRRecognizer = this.baiduOCRRecognizer;
        if (baiduOCRRecognizer == null) {
            return;
        }
        baiduOCRRecognizer.recognizeOrder(bitmap, new AnonymousClass59());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$59, reason: invalid class name */
    class AnonymousClass59 implements BaiduOCRRecognizer.OCRResultCallback {
        AnonymousClass59() {
        }

        @Override // com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.OCRResultCallback
        public void onSuccess(final BaiduOCRRecognizer.OrderInfo orderInfo) {
            if (PlaceholderFragment.this.getActivity() != null) {
                PlaceholderFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$59$M9RF9ne1DdFyWA_OFotXTbGfI8Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass59.this.lambda$onSuccess$0$PlaceholderFragment$59(orderInfo);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onSuccess$0$PlaceholderFragment$59(BaiduOCRRecognizer.OrderInfo orderInfo) {
            PlaceholderFragment.this.fillOrderInfoToFields(orderInfo);
        }

        @Override // com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.OCRResultCallback
        public void onError(final String error) {
            if (PlaceholderFragment.this.getActivity() != null) {
                PlaceholderFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$59$fiYEtJUYCL1LyyQLOM9Ufj4xPgg
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass59.this.lambda$onError$1$PlaceholderFragment$59(error);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onError$1$PlaceholderFragment$59(String error) {
            PlaceholderFragment.this.showToast("百度OCR识别失败: " + error);
            Log.e("OCR", "识别失败: " + error);
        }

        @Override // com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.OCRResultCallback
        public void onProgress(String message) {
            Log.i("BaiduOCR", message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillOrderInfoToFields(BaiduOCRRecognizer.OrderInfo orderInfo) {
        Log.i("OCR", "开始处理百度OCR识别结果");
        Log.i("OCR", "订单信息: " + orderInfo.toString());
        if (orderInfo.products == null || orderInfo.products.size() <= 0) {
            Log.w("OCR", "未检测到产品信息，检查是否有订单基本信息");
            if (orderInfo.orderNumber == null || orderInfo.orderNumber.isEmpty()) {
                Log.w("OCR", "无订单信息，尝试使用兼容性字段填到界面");
                if (this.button3 != null && orderInfo.orderNumber != null) {
                    this.button3.setText(orderInfo.orderNumber);
                }
                if (this.comdiy_name != null && orderInfo.customerName != null) {
                    this.comdiy_name.setText(orderInfo.customerName);
                }
                if (this.supply_name != null && orderInfo.productName != null) {
                    this.supply_name.setText(orderInfo.productName);
                }
                if (this.remarks_dialog != null && orderInfo.pieceCount > 0) {
                    this.remarks_dialog.setText(String.valueOf(orderInfo.pieceCount));
                    return;
                }
                return;
            }
            Log.i("OCR", "发现订单号，保存到待扫码列表（无产品信息）");
            saveBaiduOCRToPendingScanList(orderInfo);
            return;
        }
        Log.i("OCR", "检测到" + orderInfo.products.size() + "个品种，保存到待扫码列表");
        saveBaiduOCRToPendingScanList(orderInfo);
    }

    private void saveBaiduOCRToPendingScanList(final BaiduOCRRecognizer.OrderInfo orderInfo) {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$LktO6vwE13YzYZobQpLyRocE3QE
            @Override // java.lang.Runnable
            public final void run() {
                PlaceholderFragment.this.lambda$saveBaiduOCRToPendingScanList$12$PlaceholderFragment(orderInfo);
            }
        }).start();
    }

    /* JADX WARN: Code duplicated, block: B:139:0x04b9 A[Catch: all -> 0x04a6, TRY_LEAVE, TryCatch #4 {all -> 0x04a6, blocks: (B:3:0x0009, B:5:0x0014, B:8:0x001d, B:22:0x00b3, B:137:0x04ab, B:139:0x04b9), top: B:148:0x0009 }] */
    public /* synthetic */ void lambda$saveBaiduOCRToPendingScanList$12$PlaceholderFragment(BaiduOCRRecognizer.OrderInfo orderInfo) {
        Exception e;
        Throwable th;
        String str;
        StudentDataBase studentDb;
        PendingScanDao pendingScanDao;
        String str2 = "数据库操作完成，连接由Room自动管理";
        try {
            try {
                Log.i("OCR", "开始保存百度OCR识别结果到待扫码列表");
                Context context = getContext();
                if (context == null) {
                    Log.e("OCR", "Context为空，无法保存到待扫码列表");
                    Log.i("OCR", "数据库操作完成，连接由Room自动管理");
                    return;
                }
                StudentDataBase studentDb2 = StudentDataBase.getDatabase(context);
                try {
                    if (studentDb2 != null) {
                        try {
                            if (studentDb2.isOpen()) {
                                PendingScanDao pendingScanDao2 = studentDb2.pendingScanDao();
                                Log.i("OCR", "开始清理订单号 " + orderInfo.orderNumber + " 的所有记录");
                                int deletedCount = pendingScanDao2.deletePendingScanItemsByOrderNumber(orderInfo.orderNumber);
                                Log.i("OCR", "已清理 " + deletedCount + " 条记录");
                                Map<String, BaiduOCRRecognizer.ProductInfo> groupedProducts = new HashMap<>();
                                try {
                                    try {
                                        if (orderInfo.products == null || orderInfo.products.size() <= 0) {
                                            str = "数据库操作完成，连接由Room自动管理";
                                            studentDb = studentDb2;
                                            pendingScanDao = pendingScanDao2;
                                            try {
                                                Log.w("OCR", "OCR识别器未返回产品信息，使用兼容性字段创建默认记录");
                                                BaiduOCRRecognizer.ProductInfo defaultProduct = new BaiduOCRRecognizer.ProductInfo();
                                                defaultProduct.productName = orderInfo.productName != null ? orderInfo.productName : "未知产品";
                                                defaultProduct.pieceCount = orderInfo.pieceCount;
                                                defaultProduct.bottleCount = 0;
                                                defaultProduct.specification = "";
                                                defaultProduct.productCode = "";
                                                groupedProducts.put(defaultProduct.productName, defaultProduct);
                                                Log.i("OCR", "创建默认产品记录: " + defaultProduct.productName + ", 件数: " + defaultProduct.pieceCount);
                                            } catch (Exception e2) {
                                                e = e2;
                                                str2 = str;
                                                e = e;
                                                Log.e("OCR", "保存百度OCR结果到待扫码列表失败", e);
                                                e.printStackTrace();
                                                if (getActivity() != null) {
                                                    getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$sFI5bZMiU1Z7HLMTmAYPKkAfXg4
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            PlaceholderFragment.lambda$saveBaiduOCRToPendingScanList$11();
                                                        }
                                                    });
                                                }
                                                Log.i("OCR", str2);
                                                return;
                                            } catch (Throwable th2) {
                                                Log.i("OCR", str2);
                                                if (th2 instanceof RuntimeException) {
                                                    throw (RuntimeException) th2;
                                                }
                                                if (th2 instanceof Error) {
                                                    throw (Error) th2;
                                                }
                                                throw new RuntimeException(th2);
                                            }
                                        } else {
                                            Log.i("OCR", "OCR识别器返回的产品数量: " + orderInfo.products.size());
                                            Log.i("OCR", "OCR识别器返回的产品详情:");
                                            for (int i = 0; i < orderInfo.products.size(); i++) {
                                                BaiduOCRRecognizer.ProductInfo p = orderInfo.products.get(i);
                                                Log.i("OCR", "  产品" + (i + 1) + ": " + p.productName + ", 件数: " + p.pieceCount);
                                            }
                                            Iterator<BaiduOCRRecognizer.ProductInfo> it = orderInfo.products.iterator();
                                            while (it.hasNext()) {
                                                BaiduOCRRecognizer.ProductInfo product = it.next();
                                                String productName = product.productName;
                                                String specification = product.specification;
                                                StudentDataBase studentDb3 = studentDb2;
                                                String productCode = product.productCode;
                                                boolean shouldMerge = false;
                                                String existingKey = findProductByKeyInMap(groupedProducts, productName, specification, productCode);
                                                Context context2 = context;
                                                int deletedCount2 = deletedCount;
                                                if (existingKey != null) {
                                                    shouldMerge = true;
                                                    Log.i("OCR", "找到相同产品，准备合并: " + existingKey + " (名称: " + productName + ", 规格: " + specification + ", 编码: " + ((productCode == null || productCode.isEmpty()) ? "无" : productCode) + ")");
                                                }
                                                if (shouldMerge && existingKey != null) {
                                                    BaiduOCRRecognizer.ProductInfo existing = groupedProducts.get(existingKey);
                                                    existing.pieceCount += product.pieceCount;
                                                    existing.bottleCount += product.bottleCount;
                                                    Log.i("OCR", "合并产品: " + existingKey + " + " + productName + " (编码: " + ((productCode == null || productCode.isEmpty()) ? "无" : productCode) + "), 原件数: " + (existing.pieceCount - product.pieceCount) + ", 新增件数: " + product.pieceCount + ", 合计件数: " + existing.pieceCount);
                                                    pendingScanDao2 = pendingScanDao2;
                                                } else if (groupedProducts.containsKey(productName)) {
                                                    BaiduOCRRecognizer.ProductInfo existing2 = groupedProducts.get(productName);
                                                    if (existing2.productCode == null || existing2.productCode.isEmpty() || productCode == null || productCode.isEmpty() || existing2.productCode.equals(productCode)) {
                                                        String uniqueKey = productName + "_" + System.currentTimeMillis();
                                                        groupedProducts.put(uniqueKey, product);
                                                        Log.w("OCR", "同名产品处理异常，使用唯一key: " + uniqueKey);
                                                    } else {
                                                        String uniqueKey2 = productName + "_" + productCode;
                                                        groupedProducts.put(uniqueKey2, product);
                                                        Log.i("OCR", "添加新产品（同名不同编码）: " + uniqueKey2 + " (编码: " + productCode + "), 件数: " + product.pieceCount);
                                                    }
                                                } else {
                                                    pendingScanDao2 = pendingScanDao2;
                                                    groupedProducts.put(productName, product);
                                                    Log.i("OCR", "添加新产品: " + productName + ((productCode == null || productCode.isEmpty()) ? " (无编码)" : " (编码: " + productCode + ")") + ", 件数: " + product.pieceCount);
                                                }
                                                pendingScanDao2 = pendingScanDao2;
                                                studentDb2 = studentDb3;
                                                context = context2;
                                                it = it;
                                                deletedCount = deletedCount2;
                                                str2 = str2;
                                            }
                                            str = str2;
                                            studentDb = studentDb2;
                                            pendingScanDao = pendingScanDao2;
                                        }
                                        Log.i("OCR", "分组求和完成，最终产品数量: " + groupedProducts.size());
                                        int insertCount = 0;
                                        for (BaiduOCRRecognizer.ProductInfo product2 : groupedProducts.values()) {
                                            PendingScanItem item = new PendingScanItem();
                                            item.setOrderNumber(orderInfo.orderNumber);
                                            item.setCustomerName(orderInfo.customerName);
                                            item.setProductName(product2.productName);
                                            item.setSpecification(product2.specification);
                                            item.setQuantity(product2.bottleCount);
                                            item.setUnitPrice(0.0d);
                                            item.setAmount(0.0d);
                                            item.setPieceCount(product2.pieceCount);
                                            item.setOrderDate("");
                                            item.setRemarks("");
                                            Log.i("OCR", "准备插入合并后产品: " + product2.productName + ", 件数: " + product2.pieceCount + ", 瓶数: " + product2.bottleCount);
                                            pendingScanDao.insertPendingScanItem(item);
                                            insertCount++;
                                            Log.i("OCR", "第" + insertCount + "个产品插入成功: " + product2.productName);
                                        }
                                        Log.i("OCR", "百度OCR订单信息已保存到待扫码列表: " + insertCount + "个品种（分组后）");
                                        try {
                                            final List<PendingScanItem> fresh = pendingScanDao.getDistinctPendingScanItems();
                                            if (getActivity() != null) {
                                                getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$1OXOB-musnFq3kNQqknUW-G5tFo
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        PlaceholderFragment.this.lambda$saveBaiduOCRToPendingScanList$9$PlaceholderFragment(fresh);
                                                    }
                                                });
                                            }
                                        } catch (Exception e3) {
                                            Log.w("OCR", "刷新左侧待扫码列表失败", e3);
                                        }
                                        try {
                                            Context ctx = getContext();
                                            if (ctx != null) {
                                                Intent intent = new Intent("com.jiujie.scamqode.PENDING_SCAN_UPDATED");
                                                ctx.sendBroadcast(intent);
                                                Log.i("OCR", "已发送待扫码列表更新广播");
                                            }
                                        } catch (Exception e4) {
                                            Log.w("OCR", "发送更新广播失败", e4);
                                        }
                                        if (getActivity() != null) {
                                            final int finalInsertCount = insertCount;
                                            getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$_0UUSyn1darHiByWfMMxnoj8YQk
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    PlaceholderFragment.this.lambda$saveBaiduOCRToPendingScanList$10$PlaceholderFragment(finalInsertCount);
                                                }
                                            });
                                        }
                                        Log.i("OCR", str);
                                        return;
                                    } catch (Exception e5) {
                                        Log.e("OCR", "保存百度OCR结果到待扫码列表失败", e5);
                                        e5.printStackTrace();
                                        if (getActivity() != null) {
                                            getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$sFI5bZMiU1Z7HLMTmAYPKkAfXg4
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    PlaceholderFragment.lambda$saveBaiduOCRToPendingScanList$11();
                                                }
                                            });
                                        }
                                        Log.i("OCR", str2);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    Log.i("OCR", str2);
                                    if (th3 instanceof RuntimeException) {
                                        throw (RuntimeException) th3;
                                    }
                                    if (th3 instanceof Error) {
                                        throw (Error) th3;
                                    }
                                    throw new RuntimeException(th3);
                                }
                            }
                        } catch (Exception e6) {
                            Log.e("OCR", "保存百度OCR结果到待扫码列表失败", e6);
                            e6.printStackTrace();
                            if (getActivity() != null) {
                                getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$sFI5bZMiU1Z7HLMTmAYPKkAfXg4
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PlaceholderFragment.lambda$saveBaiduOCRToPendingScanList$11();
                                    }
                                });
                            }
                            Log.i("OCR", str2);
                            return;
                        } catch (Throwable th4) {
                            Log.i("OCR", str2);
                            if (th4 instanceof RuntimeException) {
                                throw (RuntimeException) th4;
                            }
                            if (th4 instanceof Error) {
                                throw (Error) th4;
                            }
                            throw new RuntimeException(th4);
                        }
                    }
                    Log.e("OCR", "数据库连接失败或已关闭");
                    Log.i("OCR", "数据库操作完成，连接由Room自动管理");
                } catch (Exception e7) {
                    Log.e("OCR", "保存百度OCR结果到待扫码列表失败", e7);
                }
            } catch (Throwable th6) {
                if (th6 instanceof RuntimeException) {
                    throw (RuntimeException) th6;
                }
                if (th6 instanceof Error) {
                    throw (Error) th6;
                }
                throw new RuntimeException(th6);
            }
        } catch (Exception e8) {
            Log.e("OCR", "保存百度OCR结果到待扫码列表失败", e8);
        }
    }

    public /* synthetic */ void lambda$saveBaiduOCRToPendingScanList$9$PlaceholderFragment(List fresh) {
        List<PendingScanItem> list = this.pendingItems;
        if (list != null && this.pendingAdapter != null) {
            list.clear();
            this.pendingItems.addAll(fresh);
            this.pendingAdapter.notifyDataSetChanged();
            Log.i("OCR", "左侧待扫码列表已更新，当前显示 " + fresh.size() + " 个项目");
            selectLatestPendingScanItem();
        }
    }

    public /* synthetic */ void lambda$saveBaiduOCRToPendingScanList$10$PlaceholderFragment(int finalInsertCount) {
        showToast("成功保存" + finalInsertCount + "个品种到待扫码列表");
    }

    static /* synthetic */ void lambda$saveBaiduOCRToPendingScanList$11() {
    }

    private void setDefaultValues() {
        String savedProductName;
        String savedOrderNumber;
        String savedPieceCount;
        String savedOrderNumber2;
        String savedCustomer;
        try {
            EditText editText = this.comdiy_name;
            if (editText != null && ((editText.getText() == null || this.comdiy_name.getText().toString().isEmpty()) && (savedCustomer = this.sp.getTagGroupList()) != null && !savedCustomer.isEmpty())) {
                this.comdiy_name.setText(savedCustomer);
                Log.i("PlaceholderFragment", "恢复客户名: " + savedCustomer);
            }
            TextView textView = this.button3;
            if (textView != null && ((textView.getText() == null || this.button3.getText().toString().isEmpty()) && (savedOrderNumber2 = this.sp.getLifeLeftTime()) != null && !savedOrderNumber2.isEmpty())) {
                this.button3.setText(savedOrderNumber2);
                Log.i("PlaceholderFragment", "恢复单据编号: " + savedOrderNumber2);
            }
            EditText editText2 = this.sale_count;
            if (editText2 != null && ((editText2.getText() == null || this.sale_count.getText().toString().isEmpty()) && (savedPieceCount = this.sp.getWidgetFont()) != null && !savedPieceCount.isEmpty())) {
                this.sale_count.setText(savedPieceCount);
                Log.i("PlaceholderFragment", "恢复件数: " + savedPieceCount);
            }
            TextView textView2 = this.query_basic_info;
            if (textView2 != null && ((textView2.getText() == null || this.query_basic_info.getText().toString().isEmpty()) && (savedOrderNumber = this.sp.getLifeLeftTime()) != null && !savedOrderNumber.isEmpty())) {
                this.query_basic_info.setText(savedOrderNumber);
            }
            EditText editText3 = this.supply_name;
            if (editText3 != null && ((editText3.getText() == null || this.supply_name.getText().toString().isEmpty()) && (savedProductName = this.sp.getExpiredDate()) != null && !savedProductName.isEmpty())) {
                this.supply_name.setText(savedProductName);
                Log.i("PlaceholderFragment", "恢复品名: " + savedProductName);
            }
            TextView textView3 = this.product_date;
            if (textView3 != null && (textView3.getText() == null || this.product_date.getText().toString().isEmpty())) {
                String savedDateBatch = this.sp.getCurrentSku();
                if (savedDateBatch != null && !savedDateBatch.isEmpty()) {
                    this.product_date.setText(savedDateBatch);
                    Log.i("PlaceholderFragment", "恢复日期批次: " + savedDateBatch);
                } else {
                    this.product_date.setText("2024");
                }
            }
            Log.i("PlaceholderFragment", "默认值设置完成");
        } catch (Exception e) {
            Log.e("PlaceholderFragment", "设置默认值失败", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIntentData() {
        Intent intent;
        try {
            if (getActivity() != null && (intent = getActivity().getIntent()) != null && intent.getBooleanExtra("isFromPendingList", false)) {
                Log.i("PlaceholderFragment", "检测到从待扫码列表传递的数据");
                String orderNumber = intent.getStringExtra("orderNumber");
                String customerName = intent.getStringExtra("customerName");
                String productName = intent.getStringExtra("productName");
                String orderDate = intent.getStringExtra("orderDate");
                int pieceCount = intent.getIntExtra("pieceCount", 0);
                long pendingScanItemId = intent.getLongExtra("pendingScanItemId", 0L);
                Log.i("PlaceholderFragment", "接收到的数据: 订单号=" + orderNumber + ", 客户名=" + customerName + ", 产品名=" + productName + ", 件数=" + pieceCount);
                fillFieldsFromIntent(orderNumber, customerName, productName, orderDate, pieceCount, pendingScanItemId);
                intent.removeExtra("isFromPendingList");
            }
        } catch (Exception e) {
            Log.e("PlaceholderFragment", "处理Intent数据失败", e);
        }
    }

    private void fillFieldsFromIntent(String orderNumber, String customerName, String productName, String orderDate, int pieceCount, long pendingScanItemId) {
        try {
            Log.i("PlaceholderFragment", "开始填入待扫码订单信息");
            TextView textView = this.button3;
            if (textView != null && orderNumber != null) {
                textView.setText(orderNumber);
                Log.i("PlaceholderFragment", "已填入订单号: " + orderNumber);
            }
            EditText editText = this.comdiy_name;
            if (editText != null && customerName != null) {
                editText.setText(customerName);
                Log.i("PlaceholderFragment", "已填入客户名: " + customerName);
            }
            EditText editText2 = this.supply_name;
            if (editText2 != null && productName != null) {
                editText2.setText(productName);
                Log.i("PlaceholderFragment", "已填入品名: " + productName);
            }
            EditText editText3 = this.sale_count;
            if (editText3 != null) {
                editText3.setText(String.valueOf(pieceCount));
                Log.i("PlaceholderFragment", "已填入件数: " + pieceCount);
            }
            TextView textView2 = this.product_date;
            if (textView2 != null && orderDate != null) {
                textView2.setText(orderDate);
                Log.i("PlaceholderFragment", "已填入日期: " + orderDate);
            }
            if (pendingScanItemId > 0) {
                this.currentPendingScanItemId = pendingScanItemId;
                Log.i("PlaceholderFragment", "已保存待扫码项ID: " + pendingScanItemId);
            }
            Log.i("PlaceholderFragment", "待扫码订单信息填入完成");
            showToast("订单信息已填入，可以开始扫码");
        } catch (Exception e) {
            Log.e("PlaceholderFragment", "填入待扫码订单信息失败", e);
            showToast("填入订单信息失败");
        }
    }

    private String findProductByCode(Map<String, BaiduOCRRecognizer.ProductInfo> groupedProducts, String productCode) {
        if (productCode == null || productCode.isEmpty()) {
            return null;
        }
        for (String existingName : groupedProducts.keySet()) {
            BaiduOCRRecognizer.ProductInfo existingProduct = groupedProducts.get(existingName);
            if (productCode.equals(existingProduct.productCode)) {
                return existingName;
            }
        }
        return null;
    }

    private String findProductByKeyInMap(Map<String, BaiduOCRRecognizer.ProductInfo> groupedProducts, String productName, String specification, String productCode) {
        for (Map.Entry<String, BaiduOCRRecognizer.ProductInfo> entry : groupedProducts.entrySet()) {
            BaiduOCRRecognizer.ProductInfo existing = entry.getValue();
            if (productName == null || !productName.equals(existing.productName)) {
                continue;
            }
            String spec1 = specification == null ? "" : specification;
            String spec2 = existing.specification == null ? "" : existing.specification;
            String code1 = productCode == null ? "" : productCode;
            String code2 = existing.productCode == null ? "" : existing.productCode;
            if (spec1.equals(spec2) && code1.equals(code2)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private String findSimilarProductName(Map<String, BaiduOCRRecognizer.ProductInfo> groupedProducts, String productName) {
        for (String existingName : groupedProducts.keySet()) {
            if (isSimilarProductName(existingName, productName)) {
                return existingName;
            }
        }
        return null;
    }

    private boolean isSimilarProductName(String name1, String name2) {
        if (name1.equals(name2)) {
            return true;
        }
        if (Math.abs(name1.length() - name2.length()) > 2) {
            return false;
        }
        int diffCount = 0;
        int minLength = Math.min(name1.length(), name2.length());
        for (int i = 0; i < minLength; i++) {
            if (name1.charAt(i) != name2.charAt(i) && (diffCount = diffCount + 1) > 2) {
                return false;
            }
        }
        return diffCount <= 2 && Math.abs(name1.length() - name2.length()) <= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPendingScanList() {
        Intent intent = new Intent(getActivity(), (Class<?>) PendingScanListActivity.class);
        startActivity(intent);
    }

    private void fillFieldsFromPendingScan(PendingScanFillEvent event) {
        try {
            Log.i("PlaceholderFragment", "开始填入待扫码订单信息");
            if (this.button3 != null && event.getOrderNumber() != null) {
                this.button3.setText(event.getOrderNumber());
                Log.i("PlaceholderFragment", "已填入订单号: " + event.getOrderNumber());
            }
            if (this.comdiy_name != null && event.getCustomerName() != null) {
                this.comdiy_name.setText(event.getCustomerName());
                Log.i("PlaceholderFragment", "已填入客户名: " + event.getCustomerName());
            }
            if (this.supply_name != null && event.getProductName() != null) {
                this.supply_name.setText(event.getProductName());
                Log.i("PlaceholderFragment", "已填入品名: " + event.getProductName());
            }
            EditText editText = this.sale_count;
            if (editText != null) {
                editText.setText(String.valueOf(event.getPieceCount()));
                Log.i("PlaceholderFragment", "已填入件数: " + event.getPieceCount());
            }
            if (this.product_date != null && event.getOrderDate() != null) {
                this.product_date.setText(event.getOrderDate());
                Log.i("PlaceholderFragment", "已填入日期: " + event.getOrderDate());
            }
            Log.i("PlaceholderFragment", "待扫码订单信息填入完成");
            showToast("订单信息已填入，可以开始扫码");
        } catch (Exception e) {
            Log.e("PlaceholderFragment", "填入待扫码订单信息失败", e);
            showToast("填入订单信息失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(String message) {
        if (getActivity() != null) {
            Toast.makeText(getActivity(), message, 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CameraHelper cameraHelper = this.cameraHelper;
        if (cameraHelper != null) {
            cameraHelper.release();
        }
        Log.i("PlaceholderFragment", "Fragment销毁，数据库连接由Room自动管理");
    }

    private void attachSwipeToDeleteForTagRv() {
        if (this.task_tag_rv == null || this.tagAdapter == null) {
            return;
        }
        float buttonWidth = getResources().getDisplayMetrics().density * 60.0f;
        int[] openedPosition = {-1};
        RectF[] lastDeleteRect = {null};
        ItemTouchHelper.SimpleCallback swipeCallback = new AnonymousClass60(0, 4, buttonWidth, lastDeleteRect, openedPosition);
        new ItemTouchHelper(swipeCallback).attachToRecyclerView(this.task_tag_rv);
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$60, reason: invalid class name */
    class AnonymousClass60 extends ItemTouchHelper.SimpleCallback {
        private final Paint bgPaint;
        private final Paint textPaint;
        final /* synthetic */ float val$buttonWidth;
        final /* synthetic */ RectF[] val$lastDeleteRect;
        final /* synthetic */ int[] val$openedPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass60(int dragDirs, int swipeDirs, final float val$buttonWidth, final RectF[] val$lastDeleteRect, final int[] val$openedPosition) {
            super(dragDirs, swipeDirs);
            this.val$buttonWidth = val$buttonWidth;
            this.val$lastDeleteRect = val$lastDeleteRect;
            this.val$openedPosition = val$openedPosition;
            this.bgPaint = createBgPaint();
            this.textPaint = createTextPaint();
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeEscapeVelocity(float defaultValue) {
            return defaultValue;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
            final int pos = viewHolder.getAdapterPosition();
            if (pos < 0 || pos >= PlaceholderFragment.this.list.size()) {
                PlaceholderFragment.this.tagAdapter.notifyDataSetChanged();
            } else {
                final BasicInfo info = PlaceholderFragment.this.list.get(pos);
                new androidx.appcompat.app.AlertDialog.Builder(PlaceholderFragment.this.requireContext()).setTitle("删除确认").setMessage("确定删除该扫码记录？").setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$bP2nb-8DEeX8V7eyE16gvzCRAMY
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass60.this.lambda$onSwiped$3$PlaceholderFragment$60(info, pos, dialogInterface, i);
                    }
                }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$6OKJ3xz1bA19oOkWf6ltbmgdRk8
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass60.this.lambda$onSwiped$4$PlaceholderFragment$60(pos, dialogInterface, i);
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$RsEhlwWQPiF4YLCCCHZytvfX24w
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        AnonymousClass60.this.lambda$onSwiped$5$PlaceholderFragment$60(pos, dialogInterface);
                    }
                }).show();
            }
        }

        public /* synthetic */ void lambda$onSwiped$3$PlaceholderFragment$60(final BasicInfo info, final int pos, DialogInterface d, int w) {
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$jsr8tW_gJBzRwDqdHn77aLZ-hgw
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass60.this.lambda$onSwiped$2$PlaceholderFragment$60(info, pos);
                }
            }).start();
        }

        public /* synthetic */ void lambda$onSwiped$2$PlaceholderFragment$60(BasicInfo info, final int pos) {
            try {
                if (PlaceholderFragment.this.studentsDao != null) {
                    PlaceholderFragment.this.studentsDao.deleteById(info.getId());
                }
                PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$LkBbAL7BkGGM57qHwIPVbAg1NFI
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass60.this.lambda$onSwiped$0$PlaceholderFragment$60(pos);
                    }
                });
            } catch (Exception e) {
                PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$60$xEIG6kwJtPVFPc3JNYQflkPasNs
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass60.this.lambda$onSwiped$1$PlaceholderFragment$60(pos);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onSwiped$0$PlaceholderFragment$60(int pos) {
            PlaceholderFragment.this.list.remove(pos);
            PlaceholderFragment.this.tagAdapter.notifyItemRemoved(pos);
        }

        public /* synthetic */ void lambda$onSwiped$1$PlaceholderFragment$60(int pos) {
            PlaceholderFragment.this.tagAdapter.notifyItemChanged(pos);
        }

        public /* synthetic */ void lambda$onSwiped$4$PlaceholderFragment$60(int pos, DialogInterface d, int w) {
            PlaceholderFragment.this.tagAdapter.notifyItemChanged(pos);
        }

        public /* synthetic */ void lambda$onSwiped$5$PlaceholderFragment$60(int pos, DialogInterface dialog) {
            PlaceholderFragment.this.tagAdapter.notifyItemChanged(pos);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setTranslationX(0.0f);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
            View itemView = viewHolder.itemView;
            int position = viewHolder.getAdapterPosition();
            float right = itemView.getRight();
            float top = itemView.getTop();
            float bottom = itemView.getBottom();
            float clampedDx = dX;
            float f = this.val$buttonWidth;
            if (clampedDx < (-f)) {
                clampedDx = -f;
            }
            if (clampedDx > 0.0f) {
                clampedDx = 0.0f;
            }
            if (actionState == 1) {
                itemView.setTranslationX(clampedDx);
                RectF bg = new RectF(right - this.val$buttonWidth, top, right, bottom);
                c.drawRect(bg, this.bgPaint);
                float tw = this.textPaint.measureText("删除");
                float x = (right - (this.val$buttonWidth / 2.0f)) - (tw / 2.0f);
                float y = (top + ((bottom - top) / 2.0f)) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f);
                c.drawText("删除", x, y, this.textPaint);
                this.val$lastDeleteRect[0] = bg;
                if (!isCurrentlyActive) {
                    float fAbs = Math.abs(dX);
                    float f2 = this.val$buttonWidth;
                    if (fAbs <= 0.35f * f2) {
                        int[] iArr = this.val$openedPosition;
                        if (iArr[0] == position) {
                            iArr[0] = -1;
                            itemView.setTranslationX(0.0f);
                            return;
                        }
                        return;
                    }
                    this.val$openedPosition[0] = position;
                    itemView.setTranslationX(-f2);
                    return;
                }
                return;
            }
            if (this.val$openedPosition[0] == position) {
                itemView.setTranslationX(-f);
                RectF bg2 = new RectF(right - this.val$buttonWidth, top, right, bottom);
                c.drawRect(bg2, this.bgPaint);
                float tw2 = this.textPaint.measureText("删除");
                float x2 = (right - (this.val$buttonWidth / 2.0f)) - (tw2 / 2.0f);
                float y2 = (((bottom - top) / 2.0f) + top) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f);
                c.drawText("删除", x2, y2, this.textPaint);
                this.val$lastDeleteRect[0] = bg2;
                return;
            }
            itemView.setTranslationX(0.0f);
        }

        private Paint createBgPaint() {
            Paint p = new Paint();
            p.setColor(Color.parseColor("#F44336"));
            p.setStyle(Paint.Style.FILL);
            return p;
        }

        private Paint createTextPaint() {
            Paint p = new Paint(1);
            p.setColor(-1);
            p.setTextSize(42.0f);
            return p;
        }
    }

    private void attachSwipeToDeleteForPendingList() {
        if (this.pendingListRecyclerView == null || this.pendingAdapter == null) {
            return;
        }
        float buttonWidth = getResources().getDisplayMetrics().density * 60.0f;
        ItemTouchHelper.SimpleCallback swipeCallback = new AnonymousClass61(0, 4, buttonWidth);
        new ItemTouchHelper(swipeCallback).attachToRecyclerView(this.pendingListRecyclerView);
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PlaceholderFragment$61, reason: invalid class name */
    class AnonymousClass61 extends ItemTouchHelper.SimpleCallback {
        private final Paint bgPaint;
        private final Paint textPaint;
        final /* synthetic */ float val$buttonWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass61(int dragDirs, int swipeDirs, final float val$buttonWidth) {
            super(dragDirs, swipeDirs);
            this.val$buttonWidth = val$buttonWidth;
            this.bgPaint = createPendingListBgPaint();
            this.textPaint = createPendingListTextPaint();
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeEscapeVelocity(float defaultValue) {
            return defaultValue;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
            final int pos = viewHolder.getAdapterPosition();
            if (pos < 0 || pos >= PlaceholderFragment.this.pendingItems.size()) {
                PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
            } else {
                final PendingScanItem item = (PendingScanItem) PlaceholderFragment.this.pendingItems.get(pos);
                new androidx.appcompat.app.AlertDialog.Builder(PlaceholderFragment.this.requireContext()).setTitle("删除确认").setMessage("确定删除该待扫码记录？").setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$x2cMh1uuVnL9Qianx_8Ist9lSuU
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass61.this.lambda$onSwiped$3$PlaceholderFragment$61(item, pos, dialogInterface, i);
                    }
                }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$7uStgEwBlg1T-uLRZ_dzs5KKdSc
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass61.this.lambda$onSwiped$4$PlaceholderFragment$61(pos, dialogInterface, i);
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$jzOKA_dIxzIy5LEA9gUnq6tmUvw
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        AnonymousClass61.this.lambda$onSwiped$5$PlaceholderFragment$61(pos, dialogInterface);
                    }
                }).show();
            }
        }

        public /* synthetic */ void lambda$onSwiped$3$PlaceholderFragment$61(final PendingScanItem item, final int pos, DialogInterface d, int w) {
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$MvADsHYnXncKlftKq7Je_6LDj6E
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass61.this.lambda$onSwiped$2$PlaceholderFragment$61(item, pos);
                }
            }).start();
        }

        public /* synthetic */ void lambda$onSwiped$2$PlaceholderFragment$61(PendingScanItem item, final int pos) {
            StudentDataBase db;
            try {
                Context ctx = PlaceholderFragment.this.getContext();
                if (ctx != null && (db = StudentDataBase.getDatabase(ctx)) != null && db.isOpen()) {
                    db.pendingScanDao().deletePendingScanItemById(item.getId());
                    final List<PendingScanItem> fresh = db.pendingScanDao().getDistinctPendingScanItems();
                    PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$4HNZHQ7lziqhMQONujzTabZPFps
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass61.this.lambda$onSwiped$0$PlaceholderFragment$61(fresh);
                        }
                    });
                }
            } catch (Exception e) {
                PlaceholderFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PlaceholderFragment$61$i_v6YK0Xg9wIrLrOhryCiWXzrJk
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass61.this.lambda$onSwiped$1$PlaceholderFragment$61(pos);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onSwiped$0$PlaceholderFragment$61(List fresh) {
            PlaceholderFragment.this.pendingItems.clear();
            PlaceholderFragment.this.pendingItems.addAll(fresh);
            PlaceholderFragment.this.pendingAdapter.notifyDataSetChanged();
        }

        public /* synthetic */ void lambda$onSwiped$1$PlaceholderFragment$61(int pos) {
            PlaceholderFragment.this.pendingAdapter.notifyItemChanged(pos);
        }

        public /* synthetic */ void lambda$onSwiped$4$PlaceholderFragment$61(int pos, DialogInterface d, int w) {
            PlaceholderFragment.this.pendingAdapter.notifyItemChanged(pos);
        }

        public /* synthetic */ void lambda$onSwiped$5$PlaceholderFragment$61(int pos, DialogInterface dialog) {
            PlaceholderFragment.this.pendingAdapter.notifyItemChanged(pos);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setTranslationX(0.0f);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
            View itemView = viewHolder.itemView;
            viewHolder.getAdapterPosition();
            float right = itemView.getRight();
            float top = itemView.getTop();
            float bottom = itemView.getBottom();
            float clampedDx = dX;
            float f = this.val$buttonWidth;
            if (clampedDx < (-f)) {
                clampedDx = -f;
            }
            if (clampedDx > 0.0f) {
                clampedDx = 0.0f;
            }
            if (actionState == 1) {
                itemView.setTranslationX(clampedDx);
                RectF bg = new RectF(right - this.val$buttonWidth, top, right, bottom);
                c.drawRect(bg, this.bgPaint);
                float tw = this.textPaint.measureText("删除");
                float x = (right - (this.val$buttonWidth / 2.0f)) - (tw / 2.0f);
                float y = (((bottom - top) / 2.0f) + top) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f);
                c.drawText("删除", x, y, this.textPaint);
                return;
            }
            super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
        }

        private Paint createPendingListBgPaint() {
            Paint p = new Paint();
            p.setColor(Color.parseColor("#F44336"));
            p.setStyle(Paint.Style.FILL);
            return p;
        }

        private Paint createPendingListTextPaint() {
            Paint p = new Paint(1);
            p.setColor(-1);
            p.setTextSize(42.0f);
            return p;
        }
    }
}
