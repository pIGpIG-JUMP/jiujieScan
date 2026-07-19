package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jiujie.scamqode.R;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BulkScanFragment extends Fragment {
    private static final String TAG = "BulkScanFragment";
    private BulkScanAdapter adapter;
    private Button btnSearchOrder;
    private Button btnStartTask;
    private String currentOrderNumber;
    private EditText etOrderNumber;
    private EditText etTargetCount;
    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private BulkScanHandler scanHandler;
    private OptimizedSoundManager soundManager;
    private TextView tvProgress;
    private boolean isTaskRunning = false;
    private int currentPage = 0;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initializeComponents();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bulk_scan, container, false);
        initializeUI(view);
        setupListeners();
        return view;
    }

    private void initializeComponents() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.scanHandler = new BulkScanHandler(context);
        this.soundManager = new OptimizedSoundManager(context);
        this.adapter = new BulkScanAdapter();
        Log.i(TAG, "组件初始化完成");
    }

    private void initializeUI(View view) {
        this.etOrderNumber = (EditText) view.findViewById(R.id.et_order_number);
        this.etTargetCount = (EditText) view.findViewById(R.id.et_target_count);
        this.btnStartTask = (Button) view.findViewById(R.id.btn_start_task);
        this.btnSearchOrder = (Button) view.findViewById(R.id.btn_search_order);
        this.tvProgress = (TextView) view.findViewById(R.id.tv_progress);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        this.recyclerView.setLayoutManager(layoutManager);
        this.recyclerView.setAdapter(this.adapter);
        this.etTargetCount.setText("1000");
    }

    private void setupListeners() {
        this.btnStartTask.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$vVkVXM6bqEIQKDKSnq5OaE1ef64
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BulkScanFragment.this.lambda$setupListeners$0$BulkScanFragment(view);
            }
        });
        this.btnSearchOrder.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$JM4TqBRHN0Xu6q7yeZYEnyhJCjQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BulkScanFragment.this.lambda$setupListeners$1$BulkScanFragment(view);
            }
        });
        this.adapter.setOnLoadMoreListener(new BulkScanAdapter.OnLoadMoreListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$OZyGZvGj1OA1hz3-opRAKK1Dz2M
            @Override // com.jiujie.scamqode.ui.main.BulkScanAdapter.OnLoadMoreListener
            public final void onLoadMore() {
                BulkScanFragment.this.lambda$setupListeners$2$BulkScanFragment();
            }
        });
        this.adapter.setOnItemClickListener(new BulkScanAdapter.OnItemClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$hgQzVsBl1DmWBYV75ta2jGlD6Ls
            @Override // com.jiujie.scamqode.ui.main.BulkScanAdapter.OnItemClickListener
            public final void onItemClick(BasicInfo basicInfo) {
                BulkScanFragment.this.onItemClick(basicInfo);
            }
        });
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.jiujie.scamqode.ui.main.BulkScanFragment.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    int lastVisiblePosition = layoutManager.findLastVisibleItemPosition();
                    BulkScanFragment.this.adapter.checkLoadMore(lastVisiblePosition);
                }
            }
        });
    }

    public /* synthetic */ void lambda$setupListeners$0$BulkScanFragment(View v) {
        startNewScanTask();
    }

    public /* synthetic */ void lambda$setupListeners$1$BulkScanFragment(View v) {
        searchOrderRecords();
    }

    private void startNewScanTask() {
        String orderNumber = this.etOrderNumber.getText().toString().trim();
        String targetCountStr = this.etTargetCount.getText().toString().trim();
        if (orderNumber.isEmpty()) {
            showToast("请输入订单号");
            return;
        }
        if (targetCountStr.isEmpty()) {
            showToast("请输入目标数量");
            return;
        }
        try {
            int targetCount = Integer.parseInt(targetCountStr);
            if (targetCount <= 0) {
                showToast("目标数量必须大于0");
                return;
            }
            String taskId = UUID.randomUUID().toString();
            this.scanHandler.startNewTask(taskId, orderNumber, targetCount);
            this.currentOrderNumber = orderNumber;
            this.isTaskRunning = true;
            this.currentPage = 0;
            updateUIForTaskStart();
            this.adapter.clearData();
            this.adapter.setCurrentOrderNumber(orderNumber);
            loadOrderData();
            showToast("扫码任务已开始，目标: " + targetCount + " 条");
        } catch (NumberFormatException e) {
            showToast("目标数量格式错误");
        }
    }

    private void searchOrderRecords() {
        String orderNumber = this.etOrderNumber.getText().toString().trim();
        if (orderNumber.isEmpty()) {
            showToast("请输入订单号");
            return;
        }
        this.isTaskRunning = false;
        updateUIForTaskStop();
        this.currentOrderNumber = orderNumber;
        this.currentPage = 0;
        this.adapter.clearData();
        this.adapter.setCurrentOrderNumber(orderNumber);
        this.scanHandler.searchOrderRecords(orderNumber, new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BulkScanFragment$2, reason: invalid class name */
    class AnonymousClass2 implements BulkScanHandler.DataLoadCallback {
        AnonymousClass2() {
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onDataLoaded(final List<BasicInfo> data, final int totalCount, final boolean hasMore) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$2$WIXM0nEMK40xuLwNgS_QplDBZq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.lambda$onDataLoaded$0$BulkScanFragment$2(totalCount, hasMore, data);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onDataLoaded$0$BulkScanFragment$2(int totalCount, boolean hasMore, List data) {
            BulkScanFragment.this.adapter.setTotalCount(totalCount);
            BulkScanFragment.this.adapter.setHasMoreData(hasMore);
            BulkScanFragment.this.adapter.refreshData(data);
            BulkScanFragment.this.showToast("查询完成，共 " + totalCount + " 条记录");
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onLoadError(final String error) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$2$gkZoX4y0jFk469slZyd1UD05Zdk
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.lambda$onLoadError$1$BulkScanFragment$2(error);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onLoadError$1$BulkScanFragment$2(String error) {
            BulkScanFragment.this.showToast("查询失败: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadMoreData, reason: merged with bridge method [inline-methods] */
    public void lambda$setupListeners$2$BulkScanFragment() {
        String str = this.currentOrderNumber;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.adapter.setLoading(true);
        int i = this.currentPage + 1;
        this.currentPage = i;
        this.scanHandler.loadPagedData(i, this.currentOrderNumber, new AnonymousClass3());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BulkScanFragment$3, reason: invalid class name */
    class AnonymousClass3 implements BulkScanHandler.DataLoadCallback {
        AnonymousClass3() {
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onDataLoaded(final List<BasicInfo> data, int totalCount, final boolean hasMore) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$3$rNDJ24QDRVHVDA0rBxcVQ3HOYec
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3.this.lambda$onDataLoaded$0$BulkScanFragment$3(hasMore, data);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onDataLoaded$0$BulkScanFragment$3(boolean hasMore, List data) {
            BulkScanFragment.this.adapter.setLoading(false);
            BulkScanFragment.this.adapter.setHasMoreData(hasMore);
            BulkScanFragment.this.adapter.addData(data);
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onLoadError(final String error) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$3$uetqP6cxNf7I0CP93kCs5CPA7sk
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3.this.lambda$onLoadError$1$BulkScanFragment$3(error);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onLoadError$1$BulkScanFragment$3(String error) {
            BulkScanFragment.this.adapter.setLoading(false);
            BulkScanFragment.this.showToast("加载失败: " + error);
        }
    }

    private void loadOrderData() {
        String str = this.currentOrderNumber;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.scanHandler.loadPagedData(0, this.currentOrderNumber, new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BulkScanFragment$4, reason: invalid class name */
    class AnonymousClass4 implements BulkScanHandler.DataLoadCallback {
        AnonymousClass4() {
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onDataLoaded(final List<BasicInfo> data, final int totalCount, final boolean hasMore) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$4$3vsTVS3_LmzetpaWfbzW0IjNBvQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4.this.lambda$onDataLoaded$0$BulkScanFragment$4(totalCount, hasMore, data);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onDataLoaded$0$BulkScanFragment$4(int totalCount, boolean hasMore, List data) {
            BulkScanFragment.this.adapter.setTotalCount(totalCount);
            BulkScanFragment.this.adapter.setHasMoreData(hasMore);
            BulkScanFragment.this.adapter.addData(data);
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
        public void onLoadError(final String error) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$4$fnxFn4qxEip340Y62wqFfjVvEwc
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4.this.lambda$onLoadError$1$BulkScanFragment$4(error);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onLoadError$1$BulkScanFragment$4(String error) {
            BulkScanFragment.this.showToast("加载数据失败: " + error);
        }
    }

    public void handleScanResult(String barcode, BasicInfo templateInfo) {
        BulkScanHandler bulkScanHandler;
        if (!this.isTaskRunning || (bulkScanHandler = this.scanHandler) == null) {
            return;
        }
        bulkScanHandler.handleScanResult(barcode, templateInfo, new AnonymousClass5());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BulkScanFragment$5, reason: invalid class name */
    class AnonymousClass5 implements BulkScanHandler.BulkScanCallback {
        AnonymousClass5() {
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
        public void onScanSuccess(final BasicInfo info, final int currentCount, final int targetCount) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$5$gDQ1X-b4v9uYfb88y8GNGetwsPQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass5.this.lambda$onScanSuccess$0$BulkScanFragment$5(info, currentCount, targetCount);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onScanSuccess$0$BulkScanFragment$5(BasicInfo info, int currentCount, int targetCount) {
            BulkScanFragment.this.soundManager.playSound(1, true);
            BulkScanFragment.this.adapter.addSingleData(info);
            BulkScanFragment.this.updateProgress(currentCount, targetCount);
            Log.i(BulkScanFragment.TAG, "扫码成功: " + info.getBarCode());
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
        public void onScanDuplicate(final BasicInfo info) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$5$LcBj819kEpPE5yEWovfrVzJT8Pg
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass5.this.lambda$onScanDuplicate$1$BulkScanFragment$5(info);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onScanDuplicate$1$BulkScanFragment$5(BasicInfo info) {
            BulkScanFragment.this.soundManager.playSound(2, true);
            BulkScanFragment.this.showToast("重复扫码: " + info.getBarCode());
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
        public void onScanError(final String error) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$5$XJQHYwr_2vHhxPQSqIctc6EU0HQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass5.this.lambda$onScanError$2$BulkScanFragment$5(error);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onScanError$2$BulkScanFragment$5(String error) {
            BulkScanFragment.this.soundManager.playSound(0, true);
            BulkScanFragment.this.showToast("扫码失败: " + error);
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
        public void onTaskProgress(final int currentCount, final int targetCount, float progress) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$5$gyg_7lyXl3uujITFLy1y_E8_Vd0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass5.this.lambda$onTaskProgress$3$BulkScanFragment$5(currentCount, targetCount);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onTaskProgress$3$BulkScanFragment$5(int currentCount, int targetCount) {
            BulkScanFragment.this.updateProgress(currentCount, targetCount);
        }

        @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
        public void onTaskComplete(String taskId, final int totalCount) {
            if (BulkScanFragment.this.getActivity() != null) {
                BulkScanFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanFragment$5$viQll5iyHbsJQXpcRgfKpOVR0x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass5.this.lambda$onTaskComplete$4$BulkScanFragment$5(totalCount);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onTaskComplete$4$BulkScanFragment$5(int totalCount) {
            BulkScanFragment.this.isTaskRunning = false;
            BulkScanFragment.this.updateUIForTaskComplete();
            BulkScanFragment.this.showToast("任务完成！共扫码 " + totalCount + " 条");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress(int currentCount, int targetCount) {
        this.tvProgress.setText(String.format("进度: %d/%d (%.1f%%)", Integer.valueOf(currentCount), Integer.valueOf(targetCount), Float.valueOf((currentCount / targetCount) * 100.0f)));
        this.progressBar.setMax(targetCount);
        this.progressBar.setProgress(currentCount);
    }

    private void updateUIForTaskStart() {
        this.btnStartTask.setText("任务进行中...");
        this.btnStartTask.setEnabled(false);
        this.btnSearchOrder.setEnabled(false);
        this.etOrderNumber.setEnabled(false);
        this.etTargetCount.setEnabled(false);
        View progressLayout = getView().findViewById(R.id.layout_progress);
        if (progressLayout != null) {
            progressLayout.setVisibility(0);
        }
    }

    private void updateUIForTaskStop() {
        this.btnStartTask.setText("开始扫码任务");
        this.btnStartTask.setEnabled(true);
        this.btnSearchOrder.setEnabled(true);
        this.etOrderNumber.setEnabled(true);
        this.etTargetCount.setEnabled(true);
        View progressLayout = getView().findViewById(R.id.layout_progress);
        if (progressLayout != null) {
            progressLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUIForTaskComplete() {
        updateUIForTaskStop();
        showToast("扫码任务已完成！");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemClick(BasicInfo item) {
        showToast("点击了: " + item.getBarCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(String message) {
        if (getActivity() != null) {
            Toast.makeText(getActivity(), message, 0).show();
        }
    }

    public BulkScanHandler.TaskProgress getCurrentTaskProgress() {
        BulkScanHandler bulkScanHandler = this.scanHandler;
        if (bulkScanHandler != null) {
            return bulkScanHandler.getCurrentTaskProgress();
        }
        return null;
    }

    public String getOrderStatistics() {
        BulkScanHandler bulkScanHandler = this.scanHandler;
        if (bulkScanHandler != null) {
            return bulkScanHandler.getOrderStatistics().toString();
        }
        return "无统计信息";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BulkScanHandler bulkScanHandler = this.scanHandler;
        if (bulkScanHandler != null) {
            bulkScanHandler.release();
        }
        OptimizedSoundManager optimizedSoundManager = this.soundManager;
        if (optimizedSoundManager != null) {
            optimizedSoundManager.release();
        }
        Log.i(TAG, "资源已释放");
    }
}
