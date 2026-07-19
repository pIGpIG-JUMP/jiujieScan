package com.jiujie.scamqode.p003ui.main;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.p007ws.RealWebSocket;

/* JADX INFO: loaded from: classes4.dex */
public class PerformanceMonitor {
    private static final long MEMORY_CRITICAL_THRESHOLD = 157286400;
    private static final long MEMORY_WARNING_THRESHOLD = 104857600;
    private static final long MONITOR_INTERVAL = 5000;
    private static final String TAG = "PerformanceMonitor";
    private final ActivityManager activityManager;
    private PerformanceCallback callback;
    private final Context context;
    private final AtomicBoolean isMonitoring = new AtomicBoolean(false);
    private long lastMemoryCheck = 0;
    private long peakMemoryUsage = 0;
    private int warningCount = 0;
    private int criticalCount = 0;
    private final Runnable monitorRunnable = new Runnable() { // from class: com.jiujie.scamqode.ui.main.PerformanceMonitor.1
        @Override // java.lang.Runnable
        public void run() {
            if (PerformanceMonitor.this.isMonitoring.get()) {
                try {
                    PerformanceMonitor.this.checkMemoryUsage();
                    PerformanceMonitor.this.scheduleNextCheck();
                } catch (Exception e) {
                    Log.e(PerformanceMonitor.TAG, "性能监控异常", e);
                    PerformanceMonitor.this.scheduleNextCheck();
                }
            }
        }
    };
    private final Handler handler = new Handler(Looper.getMainLooper());

    public interface PerformanceCallback {
        void onMemoryCritical(long usedMemory);

        void onMemoryWarning(long usedMemory);

        void onPerformanceStats(PerformanceStats stats);
    }

    public static class PerformanceStats {
        public long availableMemory;
        public int criticalCount;
        public float memoryUsagePercentage;
        public long peakMemoryUsage;
        public long uptime;
        public long usedMemory;
        public int warningCount;

        public String toString() {
            return String.format("PerformanceStats{usedMemory=%d MB, availableMemory=%d MB, peakMemoryUsage=%d MB, warningCount=%d, criticalCount=%d, uptime=%d ms, memoryUsage=%.1f%%}", Long.valueOf((this.usedMemory / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), Long.valueOf((this.availableMemory / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), Long.valueOf((this.peakMemoryUsage / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), Integer.valueOf(this.warningCount), Integer.valueOf(this.criticalCount), Long.valueOf(this.uptime), Float.valueOf(this.memoryUsagePercentage));
        }
    }

    public PerformanceMonitor(Context context) {
        this.context = context.getApplicationContext();
        this.activityManager = (ActivityManager) context.getSystemService("activity");
    }

    public void setCallback(PerformanceCallback callback) {
        this.callback = callback;
    }

    public void startMonitoring() {
        if (this.isMonitoring.compareAndSet(false, true)) {
            Log.i(TAG, "开始性能监控");
            scheduleNextCheck();
        }
    }

    public void stopMonitoring() {
        if (this.isMonitoring.compareAndSet(true, false)) {
            Log.i(TAG, "停止性能监控");
            this.handler.removeCallbacks(this.monitorRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNextCheck() {
        if (this.isMonitoring.get()) {
            this.handler.postDelayed(this.monitorRunnable, MONITOR_INTERVAL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkMemoryUsage() {
        if (this.activityManager == null) {
            return;
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        long usedMemory = memoryInfo.getTotalPss() * 1024;
        ActivityManager.MemoryInfo systemMemoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(systemMemoryInfo);
        long availableMemory = systemMemoryInfo.availMem;
        if (usedMemory > this.peakMemoryUsage) {
            this.peakMemoryUsage = usedMemory;
        }
        float memoryUsagePercentage = (usedMemory / (usedMemory + availableMemory)) * 100.0f;
        if (usedMemory > MEMORY_CRITICAL_THRESHOLD) {
            this.criticalCount++;
            PerformanceCallback performanceCallback = this.callback;
            if (performanceCallback != null) {
                performanceCallback.onMemoryCritical(usedMemory);
            }
            Log.w(TAG, "内存使用严重: " + formatMemory(usedMemory));
        } else if (usedMemory > MEMORY_WARNING_THRESHOLD) {
            this.warningCount++;
            PerformanceCallback performanceCallback2 = this.callback;
            if (performanceCallback2 != null) {
                performanceCallback2.onMemoryWarning(usedMemory);
            }
            Log.w(TAG, "内存使用警告: " + formatMemory(usedMemory));
        }
        if (this.callback != null) {
            PerformanceStats stats = new PerformanceStats();
            stats.usedMemory = usedMemory;
            stats.availableMemory = availableMemory;
            stats.peakMemoryUsage = this.peakMemoryUsage;
            stats.warningCount = this.warningCount;
            stats.criticalCount = this.criticalCount;
            stats.uptime = System.currentTimeMillis() - this.lastMemoryCheck;
            stats.memoryUsagePercentage = memoryUsagePercentage;
            this.callback.onPerformanceStats(stats);
        }
        this.lastMemoryCheck = System.currentTimeMillis();
    }

    public String getCurrentMemoryInfo() {
        if (this.activityManager == null) {
            return "无法获取内存信息";
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        long usedMemory = memoryInfo.getTotalPss() * 1024;
        ActivityManager.MemoryInfo systemMemoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(systemMemoryInfo);
        long availableMemory = systemMemoryInfo.availMem;
        return String.format("已用内存: %s, 可用内存: %s, 峰值内存: %s", formatMemory(usedMemory), formatMemory(availableMemory), formatMemory(this.peakMemoryUsage));
    }

    public PerformanceStats getPerformanceStats() {
        PerformanceStats stats = new PerformanceStats();
        if (this.activityManager != null) {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            stats.usedMemory = memoryInfo.getTotalPss() * 1024;
            ActivityManager.MemoryInfo systemMemoryInfo = new ActivityManager.MemoryInfo();
            this.activityManager.getMemoryInfo(systemMemoryInfo);
            stats.availableMemory = systemMemoryInfo.availMem;
        }
        stats.peakMemoryUsage = this.peakMemoryUsage;
        stats.warningCount = this.warningCount;
        stats.criticalCount = this.criticalCount;
        stats.uptime = System.currentTimeMillis() - this.lastMemoryCheck;
        if (stats.usedMemory > 0 && stats.availableMemory > 0) {
            stats.memoryUsagePercentage = (stats.usedMemory / (stats.usedMemory + stats.availableMemory)) * 100.0f;
        }
        return stats;
    }

    public void resetStats() {
        this.warningCount = 0;
        this.criticalCount = 0;
        this.peakMemoryUsage = 0L;
        this.lastMemoryCheck = System.currentTimeMillis();
        Log.i(TAG, "性能统计已重置");
    }

    public static String formatMemory(long bytes) {
        if (bytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return bytes + " B";
        }
        return bytes < 1048576 ? String.format("%.1f KB", Double.valueOf(bytes / 1024.0d)) : String.format("%.1f MB", Double.valueOf((bytes / 1024.0d) / 1024.0d));
    }

    public void release() {
        stopMonitoring();
        this.callback = null;
        Log.i(TAG, "性能监控器已释放");
    }
}
