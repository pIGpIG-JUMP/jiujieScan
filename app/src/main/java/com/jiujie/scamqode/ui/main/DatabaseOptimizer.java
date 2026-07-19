package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class DatabaseOptimizer {
    private static final int MAX_RECORDS = 10000;
    private static final int PAGE_SIZE = 100;
    private static final String TAG = "DatabaseOptimizer";
    private final Context context;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final StudentsDao studentsDao;

    public interface BatchCallback {
        void onError(String error);

        void onSuccess(int count);
    }

    public interface DataCallback {
        void onError(String error);

        void onSuccess(List<BasicInfo> data);
    }

    public interface DuplicateCallback {
        void onError(String error);

        void onResult(boolean isDuplicate);
    }

    public interface StatsCallback {
        void onError(String error);

        void onSuccess(DatabaseStats stats);
    }

    public DatabaseOptimizer(Context context) {
        this.context = context;
        StudentDataBase studentDb = StudentDataBase.getDatabase(context);
        this.studentsDao = studentDb.studentsDao();
    }

    public void getPagedData(final int page, final int pageSize, final DataCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$hOv0Isi6t2Ai_kqE9zWoRkitmgg
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$getPagedData$0$DatabaseOptimizer(page, pageSize, callback);
            }
        });
    }

    public /* synthetic */ void lambda$getPagedData$0$DatabaseOptimizer(int page, int pageSize, DataCallback callback) {
        int offset = page * pageSize;
        try {
            List<BasicInfo> data = this.studentsDao.getPagedData(offset, pageSize);
            callback.onSuccess(data);
        } catch (Exception e) {
            Log.e(TAG, "分页查询失败", e);
            callback.onError(e.getMessage());
        }
    }

    public void getRecentData(final int limit, final DataCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$USfkGPBbYYRwRfvAQZKGHNiFHwQ
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$getRecentData$1$DatabaseOptimizer(limit, callback);
            }
        });
    }

    public /* synthetic */ void lambda$getRecentData$1$DatabaseOptimizer(int limit, DataCallback callback) {
        try {
            List<BasicInfo> data = this.studentsDao.getRecentData(limit);
            callback.onSuccess(data);
        } catch (Exception e) {
            Log.e(TAG, "获取最近数据失败", e);
            callback.onError(e.getMessage());
        }
    }

    public void checkDuplicate(final String barcode, final String remarks, final DuplicateCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$TtAy6cAVW9Y0uhs_mUN1t8LZ8lE
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$checkDuplicate$2$DatabaseOptimizer(barcode, remarks, callback);
            }
        });
    }

    public /* synthetic */ void lambda$checkDuplicate$2$DatabaseOptimizer(String barcode, String remarks, DuplicateCallback callback) {
        try {
            boolean isDuplicate = this.studentsDao.checkDuplicate(barcode, remarks);
            callback.onResult(isDuplicate);
        } catch (Exception e) {
            Log.e(TAG, "检查重复失败", e);
            callback.onError(e.getMessage());
        }
    }

    public void cleanupOldData(final int keepCount) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$b3fFFvQcqMFpKkcXU67mtC0KuuI
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$cleanupOldData$3$DatabaseOptimizer(keepCount);
            }
        });
    }

    public /* synthetic */ void lambda$cleanupOldData$3$DatabaseOptimizer(int keepCount) {
        try {
            int deletedCount = this.studentsDao.deleteOldData(keepCount);
            Log.i(TAG, "清理了 " + deletedCount + " 条旧数据");
        } catch (Exception e) {
            Log.e(TAG, "清理旧数据失败", e);
        }
    }

    public void getDatabaseStats(final StatsCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$rXaGVh2dBXDagg4xCiRhhXLbCMU
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$getDatabaseStats$4$DatabaseOptimizer(callback);
            }
        });
    }

    public /* synthetic */ void lambda$getDatabaseStats$4$DatabaseOptimizer(StatsCallback callback) {
        try {
            int totalCount = this.studentsDao.getTotalCount();
            long oldestRecord = this.studentsDao.getOldestRecordTime();
            long newestRecord = this.studentsDao.getNewestRecordTime();
            DatabaseStats stats = new DatabaseStats(totalCount, oldestRecord, newestRecord);
            callback.onSuccess(stats);
        } catch (Exception e) {
            Log.e(TAG, "获取统计信息失败", e);
            callback.onError(e.getMessage());
        }
    }

    public void autoCleanup() {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$CJiRj6yUXRMUbm5AryuJWYFBtWo
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$autoCleanup$5$DatabaseOptimizer();
            }
        });
    }

    public /* synthetic */ void lambda$autoCleanup$5$DatabaseOptimizer() {
        try {
            int totalCount = this.studentsDao.getTotalCount();
            if (totalCount > 10000) {
                int deleteCount = totalCount - 10000;
                this.studentsDao.deleteOldData(10000);
                Log.i(TAG, "自动清理了 " + deleteCount + " 条记录");
            }
        } catch (Exception e) {
            Log.e(TAG, "自动清理失败", e);
        }
    }

    public void batchInsert(final List<BasicInfo> dataList, final BatchCallback callback) {
        this.executorService.execute(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$DatabaseOptimizer$aL18B60YJMGfawtdTHUr_pqofY8
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseOptimizer.this.lambda$batchInsert$6$DatabaseOptimizer(dataList, callback);
            }
        });
    }

    public /* synthetic */ void lambda$batchInsert$6$DatabaseOptimizer(List dataList, BatchCallback callback) {
        try {
            Iterator it = dataList.iterator();
            while (it.hasNext()) {
                BasicInfo info = (BasicInfo) it.next();
                this.studentsDao.insertBasicInfo(info);
            }
            callback.onSuccess(dataList.size());
        } catch (Exception e) {
            Log.e(TAG, "批量插入失败", e);
            callback.onError(e.getMessage());
        }
    }

    public void release() {
        this.executorService.shutdown();
    }

    public static class DatabaseStats {
        public final long newestRecordTime;
        public final long oldestRecordTime;
        public final int totalCount;

        public DatabaseStats(int totalCount, long oldestRecordTime, long newestRecordTime) {
            this.totalCount = totalCount;
            this.oldestRecordTime = oldestRecordTime;
            this.newestRecordTime = newestRecordTime;
        }

        public String toString() {
            return String.format("总数: %d, 最旧: %d, 最新: %d", Integer.valueOf(this.totalCount), Long.valueOf(this.oldestRecordTime), Long.valueOf(this.newestRecordTime));
        }
    }
}
