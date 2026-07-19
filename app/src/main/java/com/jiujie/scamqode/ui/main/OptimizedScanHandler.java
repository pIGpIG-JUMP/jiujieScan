package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class OptimizedScanHandler {
    private static final int MAX_CACHE_SIZE = 1000;
    private static final int MAX_MEMORY_RECORDS = 500;
    private static final long SCAN_COOLDOWN_MS = 200;
    private static final String TAG = "OptimizedScanHandler";
    private final Context context;
    private final List<BasicInfo> memoryRecords;
    private final Set<String> recentScans;
    private final LruCache<String, BasicInfo> scanCache;
    private final StudentsDao studentsDao;
    private final AtomicBoolean isProcessing = new AtomicBoolean(false);
    private long lastScanTime = 0;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public interface ScanResultCallback {
        void onScanDuplicate(BasicInfo info);

        void onScanError(String error);

        void onScanSuccess(BasicInfo info);
    }

    public OptimizedScanHandler(Context context) {
        this.context = context;
        StudentDataBase studentDb = StudentDataBase.getDatabase(context);
        this.studentsDao = studentDb.studentsDao();
        this.scanCache = new LruCache<String, BasicInfo>(1000) { // from class: com.jiujie.scamqode.ui.main.OptimizedScanHandler.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String key, BasicInfo value) {
                return 1;
            }
        };
        this.recentScans = new HashSet();
        this.memoryRecords = new ArrayList();
        loadRecentData();
    }

    public void handleScanResult(final String barcode, final BasicInfo templateInfo, final ScanResultCallback callback) {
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
            return;
        }
        final String uniqueKey = generateUniqueKey(barcode, templateInfo);
        if (this.recentScans.contains(uniqueKey)) {
            Log.i(TAG, "检测到重复扫码: " + barcode);
            callback.onScanDuplicate(templateInfo);
        } else {
            this.isProcessing.set(true);
            this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$t22ZQ9-SCKyZ_uN3OW2sfGGTVOM
                @Override // java.lang.Runnable
                public final void run() {
                    OptimizedScanHandler.this.lambda$handleScanResult$0$OptimizedScanHandler(barcode, templateInfo, uniqueKey, callback);
                }
            });
        }
    }

    public /* synthetic */ void lambda$handleScanResult$0$OptimizedScanHandler(String barcode, BasicInfo templateInfo, String uniqueKey, ScanResultCallback callback) {
        try {
            processScanAsync(barcode, templateInfo, uniqueKey, callback);
        } finally {
            this.isProcessing.set(false);
        }
    }

    private void processScanAsync(String barcode, BasicInfo templateInfo, String uniqueKey, final ScanResultCallback callback) {
        try {
            final BasicInfo newInfo = createScanRecord(barcode, templateInfo);
            boolean isDuplicate = checkDatabaseDuplicate(newInfo);
            if (isDuplicate) {
                Log.i(TAG, "数据库中检测到重复: " + barcode);
                this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$Q2Y8VQG7iU12WSlOYGEx085gnJ0
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onScanDuplicate(newInfo);
                    }
                });
            } else {
                this.studentsDao.insertBasicInfo(newInfo);
                updateCache(newInfo, uniqueKey);
                cleanupMemoryIfNeeded();
                this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$T-t61LaWthfGyFjVNVIYmqCVF4g
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onScanSuccess(newInfo);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "处理扫码失败", e);
            this.mainHandler.post(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$Wt-sfGjK5rK_PWj264UjeUN_Drs
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onScanError("处理失败: " + e.getMessage());
                }
            });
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

    private boolean checkDatabaseDuplicate(BasicInfo newInfo) {
        String query = newInfo.getBarCode() + newInfo.getCommodityRemarks();
        if (this.scanCache.get(query) != null) {
            return true;
        }
        for (BasicInfo info : this.memoryRecords) {
            if ((info.getBarCode() + info.getCommodityRemarks()).equals(query)) {
                return true;
            }
        }
        return false;
    }

    private void updateCache(BasicInfo newInfo, String uniqueKey) {
        this.recentScans.add(uniqueKey);
        this.scanCache.put(uniqueKey, newInfo);
        this.memoryRecords.add(newInfo);
        if (this.recentScans.size() > 100) {
            String oldest = this.recentScans.iterator().next();
            this.recentScans.remove(oldest);
        }
    }

    private String generateUniqueKey(String barcode, BasicInfo templateInfo) {
        return barcode + "_" + templateInfo.getCommodityRemarks();
    }

    private void loadRecentData() {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$wk45s30YLgqEph9g9h1vRjzPdl0
            @Override // java.lang.Runnable
            public final void run() {
                OptimizedScanHandler.this.lambda$loadRecentData$4$OptimizedScanHandler();
            }
        });
    }

    public /* synthetic */ void lambda$loadRecentData$4$OptimizedScanHandler() {
        try {
            List<BasicInfo> recentData = this.studentsDao.getAllUsuallyInfo();
            if (recentData != null && !recentData.isEmpty()) {
                int startIndex = Math.max(0, recentData.size() - 500);
                List<BasicInfo> recentRecords = recentData.subList(startIndex, recentData.size());
                this.memoryRecords.clear();
                this.memoryRecords.addAll(recentRecords);
                Log.i(TAG, "预加载了 " + recentRecords.size() + " 条记录");
            }
        } catch (Exception e) {
            Log.e(TAG, "预加载数据失败", e);
        }
    }

    private void cleanupMemoryIfNeeded() {
        if (this.memoryRecords.size() > MAX_MEMORY_RECORDS) {
            int removeCount = this.memoryRecords.size() - MAX_MEMORY_RECORDS;
            for (int i = 0; i < removeCount; i++) {
                this.memoryRecords.remove(0);
            }
            Log.i(TAG, "清理了 " + removeCount + " 条旧记录");
        }
    }

    public void cleanupOldData(final int keepCount) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanHandler$pqBpEf54yReMbz5X7ORSZ1hSAFk
            @Override // java.lang.Runnable
            public final void run() {
                OptimizedScanHandler.this.lambda$cleanupOldData$5$OptimizedScanHandler(keepCount);
            }
        });
    }

    public /* synthetic */ void lambda$cleanupOldData$5$OptimizedScanHandler(int keepCount) {
        try {
            this.studentsDao.deleteAll(keepCount);
            Log.i(TAG, "清理了旧数据，保留 " + keepCount + " 条记录");
        } catch (Exception e) {
            Log.e(TAG, "清理旧数据失败", e);
        }
    }

    public String getMemoryInfo() {
        return String.format("缓存: %d, 内存记录: %d, 最近扫码: %d", Integer.valueOf(this.scanCache.size()), Integer.valueOf(this.memoryRecords.size()), Integer.valueOf(this.recentScans.size()));
    }

    public void release() {
        this.executorService.shutdown();
        this.scanCache.evictAll();
        this.recentScans.clear();
        this.memoryRecords.clear();
    }
}
