package com.jiujie.scamqode.p003ui.main;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.p007ws.RealWebSocket;

/* JADX INFO: loaded from: classes4.dex */
public class BulkScanHandler {
    private static final int BATCH_SIZE = 100;
    private static final int CACHE_SIZE = 200;
    private static final int PAGE_SIZE = 50;
    private static final long SCAN_COOLDOWN_MS = 100;
    private static final String TAG = "BulkScanHandler";
    private final Context context;
    private String currentOrderNumber;
    private String currentTaskId;
    private final List<BasicInfo> currentTaskRecords;
    private final Map<String, Integer> orderRecordCounts;
    private final LruCache<String, List<BasicInfo>> pageCache;
    private final StudentsDao studentsDao;
    private final AtomicInteger totalScannedCount = new AtomicInteger(0);
    private final AtomicInteger targetCount = new AtomicInteger(0);
    private final AtomicBoolean isProcessing = new AtomicBoolean(false);
    private long lastScanTime = 0;
    private final ExecutorService executorService = Executors.newFixedThreadPool(3);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public interface BulkScanCallback {
        void onScanDuplicate(BasicInfo info);

        void onScanError(String error);

        void onScanSuccess(BasicInfo info, int currentCount, int targetCount);

        void onTaskComplete(String taskId, int totalCount);

        void onTaskProgress(int currentCount, int targetCount, float progress);
    }

    public interface DataLoadCallback {
        void onDataLoaded(List<BasicInfo> data, int totalCount, boolean hasMore);

        void onLoadError(String error);
    }

    public BulkScanHandler(Context context) {
        this.context = context;
        StudentDataBase studentDb = StudentDataBase.getDatabase(context);
        this.studentsDao = studentDb.studentsDao();
        this.pageCache = new LruCache<String, List<BasicInfo>>(200) { // from class: com.jiujie.scamqode.ui.main.BulkScanHandler.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String key, List<BasicInfo> value) {
                return value.size();
            }
        };
        this.orderRecordCounts = new HashMap();
        this.currentTaskRecords = new ArrayList();
    }

    public void startNewTask(String taskId, String orderNumber, int targetCount) {
        this.currentTaskId = taskId;
        this.currentOrderNumber = orderNumber;
        this.targetCount.set(targetCount);
        this.totalScannedCount.set(0);
        this.currentTaskRecords.clear();
        Log.i(TAG, String.format("开始新任务: %s, 订单: %s, 目标: %d", taskId, orderNumber, Integer.valueOf(targetCount)));
    }

    public void handleScanResult(final String barcode, final BasicInfo templateInfo, final BulkScanCallback callback) {
        if (this.isProcessing.get()) {
            Log.w(TAG, "正在处理扫码，忽略重复请求");
            return;
        }
        long currentTime = System.currentTimeMillis();
        if (currentTime - this.lastScanTime < SCAN_COOLDOWN_MS) {
            Log.w(TAG, "扫码过于频繁，忽略");
            return;
        }
        this.lastScanTime = currentTime;
        if (barcode == null || barcode.length() <= 5) {
            callback.onScanError("条码长度不足");
        } else {
            this.isProcessing.set(true);
            this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$f9V3CqmJ2IA8tY_BY9u7pL43WK4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$handleScanResult$0$BulkScanHandler(barcode, templateInfo, callback);
                }
            });
        }
    }

    public /* synthetic */ void lambda$handleScanResult$0$BulkScanHandler(String barcode, BasicInfo templateInfo, BulkScanCallback callback) {
        try {
            processBulkScanAsync(barcode, templateInfo, callback);
        } finally {
            this.isProcessing.set(false);
        }
    }

    private void processBulkScanAsync(String barcode, BasicInfo templateInfo, final BulkScanCallback callback) {
        try {
            final BasicInfo newInfo = createScanRecord(barcode, templateInfo);
            boolean isDuplicate = checkDuplicateInCurrentTask(newInfo);
            try {
                if (!isDuplicate) {
                    this.studentsDao.insertBasicInfo(newInfo);
                    this.currentTaskRecords.add(newInfo);
                    final int currentCount = this.totalScannedCount.incrementAndGet();
                    final int target = this.targetCount.get();
                    updateOrderRecordCount(newInfo.getCommodityRemarks());
                    final float progress = currentCount / target;
                    this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$I-ht2HfOP3fi2xGP_o3N5SUrYfg
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$processBulkScanAsync$2$BulkScanHandler(callback, newInfo, currentCount, target, progress);
                        }
                    });
                    return;
                }
                Log.i(TAG, "检测到重复扫码: " + barcode);
                this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$E7Dbh_HrPYPykX9Ca7CXY3mM-tY
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onScanDuplicate(newInfo);
                    }
                });
                return;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        Log.e(TAG, "处理扫码失败", e);
        this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$Mtlzgd07heyoPOY39zFXQr2EMPQ
            @Override // java.lang.Runnable
            public final void run() {
                callback.onScanError("处理失败: " + e.getMessage());
            }
        });
    }

    public /* synthetic */ void lambda$processBulkScanAsync$2$BulkScanHandler(BulkScanCallback callback, BasicInfo newInfo, int currentCount, int target, float progress) {
        callback.onScanSuccess(newInfo, currentCount, target);
        callback.onTaskProgress(currentCount, target, progress);
        if (currentCount >= target) {
            callback.onTaskComplete(this.currentTaskId, currentCount);
        }
    }

    private BasicInfo createScanRecord(String barcode, BasicInfo templateInfo) {
        BasicInfo newInfo = new BasicInfo();
        newInfo.setBarCode(barcode);
        newInfo.setReserved2(templateInfo.getReserved2());
        newInfo.setCommodityRemarks(templateInfo.getCommodityRemarks());
        newInfo.setCommodityLong(templateInfo.getCommodityLong());
        newInfo.setReserved1(String.valueOf(System.currentTimeMillis()) + "未上传");
        newInfo.setCommodityName(templateInfo.getCommodityName());
        newInfo.setCommodityBrand(templateInfo.getCommodityBrand());
        newInfo.setIsvCode("皇冠店用友扫码枪");
        newInfo.setIsvOwnerCode(templateInfo.getIsvOwnerCode());
        return newInfo;
    }

    private boolean checkDuplicateInCurrentTask(BasicInfo newInfo) {
        String uniqueKey = newInfo.getBarCode() + "_" + newInfo.getCommodityRemarks();
        for (BasicInfo info : this.currentTaskRecords) {
            if ((info.getBarCode() + "_" + info.getCommodityRemarks()).equals(uniqueKey)) {
                return true;
            }
        }
        return false;
    }

    private void updateOrderRecordCount(String orderNumber) {
        if (orderNumber != null && !orderNumber.isEmpty()) {
            Map<String, Integer> map = this.orderRecordCounts;
            map.put(orderNumber, Integer.valueOf(map.getOrDefault(orderNumber, 0).intValue() + 1));
        }
    }

    public void loadPagedData(final int page, final String orderNumber, final DataLoadCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$ZBfVvnoYNa4ZuZbhTs8OP9FQZ58
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadPagedData$7$BulkScanHandler(orderNumber, page, callback);
            }
        });
    }

    public /* synthetic */ void lambda$loadPagedData$7$BulkScanHandler(final String orderNumber, final int page, final DataLoadCallback callback) {
        try {
            String cacheKey = orderNumber + "_" + page;
            final List<BasicInfo> cachedData = this.pageCache.get(cacheKey);
            if (cachedData != null) {
                this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$pSoeb2JFYAFBxlmr_TJP_Zi60Qo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$loadPagedData$4$BulkScanHandler(callback, cachedData, orderNumber, page);
                    }
                });
                return;
            }
            int offset = page * 50;
            final List<BasicInfo> data = (orderNumber == null || orderNumber.isEmpty()) ? this.studentsDao.getPagedData(offset, 50) : this.studentsDao.getByOrderNumber(orderNumber, 50, offset);
            this.pageCache.put(cacheKey, data);
            final int totalCount = getTotalCountForOrder(orderNumber);
            final boolean hasMore = hasMoreData(page, orderNumber);
            this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$zB8yivM4SgrPSpKEuxBpIq73i7s
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onDataLoaded(data, totalCount, hasMore);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "分页加载失败", e);
            this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$jBNaH-f3iyqXKSJ-bGRbobtg7rA
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onLoadError(e.getMessage());
                }
            });
        }
    }

    public /* synthetic */ void lambda$loadPagedData$4$BulkScanHandler(DataLoadCallback callback, List cachedData, String orderNumber, int page) {
        callback.onDataLoaded(cachedData, getTotalCountForOrder(orderNumber), hasMoreData(page, orderNumber));
    }

    public void searchOrderRecords(final String orderNumber, final DataLoadCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$_WG7Dy_HkwzwedSXCIVofI65bvM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$searchOrderRecords$10$BulkScanHandler(orderNumber, callback);
            }
        });
    }

    public /* synthetic */ void lambda$searchOrderRecords$10$BulkScanHandler(String orderNumber, final DataLoadCallback callback) {
        try {
            final List<BasicInfo> allRecords = this.studentsDao.getAllByOrderNumber(orderNumber);
            final int totalCount = allRecords.size();
            this.orderRecordCounts.put(orderNumber, Integer.valueOf(totalCount));
            this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$ilYYL3vQlCoze0n2A_nnQ0RCaOU
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onDataLoaded(allRecords, totalCount, false);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "查询订单记录失败", e);
            this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanHandler$uR-HN58DpU4PYPD1u8yOSa0P3Vs
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onLoadError(e.getMessage());
                }
            });
        }
    }

    private int getTotalCountForOrder(String orderNumber) {
        if (orderNumber != null && !orderNumber.isEmpty()) {
            return this.orderRecordCounts.getOrDefault(orderNumber, 0).intValue();
        }
        return this.studentsDao.getTotalCount();
    }

    private boolean hasMoreData(int currentPage, String orderNumber) {
        int totalCount = getTotalCountForOrder(orderNumber);
        int currentOffset = (currentPage + 1) * 50;
        return currentOffset < totalCount;
    }

    public TaskProgress getCurrentTaskProgress() {
        return new TaskProgress(this.currentTaskId, this.currentOrderNumber, this.totalScannedCount.get(), this.targetCount.get(), this.totalScannedCount.get() / this.targetCount.get());
    }

    public Map<String, Integer> getOrderStatistics() {
        return new HashMap(this.orderRecordCounts);
    }

    public void clearCache() {
        this.pageCache.evictAll();
        Log.i(TAG, "缓存已清理");
    }

    public String getMemoryInfo() {
        long maxMemory = Runtime.getRuntime().maxMemory();
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        long usedMemory = totalMemory - freeMemory;
        return String.format("内存使用: %d MB / %d MB (%.1f%%), 缓存大小: %d", Long.valueOf((usedMemory / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), Long.valueOf((maxMemory / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), Float.valueOf((usedMemory / maxMemory) * 100.0f), Integer.valueOf(this.pageCache.size()));
    }

    public void release() {
        this.executorService.shutdown();
        this.pageCache.evictAll();
        this.orderRecordCounts.clear();
        this.currentTaskRecords.clear();
    }

    public static class TaskProgress {
        public final int currentCount;
        public final String orderNumber;
        public final float progress;
        public final int targetCount;
        public final String taskId;

        public TaskProgress(String taskId, String orderNumber, int currentCount, int targetCount, float progress) {
            this.taskId = taskId;
            this.orderNumber = orderNumber;
            this.currentCount = currentCount;
            this.targetCount = targetCount;
            this.progress = progress;
        }

        public String toString() {
            return String.format("任务: %s, 进度: %d/%d (%.1f%%)", this.taskId, Integer.valueOf(this.currentCount), Integer.valueOf(this.targetCount), Float.valueOf(this.progress * 100.0f));
        }
    }
}
