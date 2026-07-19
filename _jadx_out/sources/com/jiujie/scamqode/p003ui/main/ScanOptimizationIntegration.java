package com.jiujie.scamqode.p003ui.main;

import android.content.Context;
import android.util.Log;
import java.util.List;
import okhttp3.internal.p007ws.RealWebSocket;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ScanOptimizationIntegration {
    private static final String TAG = "ScanOptimizationIntegration";
    private BulkScanHandler bulkScanHandler;
    private Context context;
    private String currentOrderNumber;
    private boolean isBulkScanMode = false;
    private PerformanceMonitor performanceMonitor;
    private OptimizedSoundManager soundManager;

    public interface DataLoadCallback {
        void onDataLoaded(List<BasicInfo> data, int totalCount, boolean hasMore);

        void onLoadError(String error);
    }

    public interface ScanResultCallback {
        void onScanDuplicate(BasicInfo info);

        void onScanError(String error);

        void onScanSuccess(BasicInfo info, int currentCount, int targetCount);

        void onTaskComplete(String taskId, int totalCount);

        void onTaskProgress(int currentCount, int targetCount, float progress);
    }

    public ScanOptimizationIntegration(Context context) {
        this.context = context;
        initializeComponents();
    }

    private void initializeComponents() {
        this.bulkScanHandler = new BulkScanHandler(this.context);
        this.soundManager = new OptimizedSoundManager(this.context);
        PerformanceMonitor performanceMonitor = new PerformanceMonitor(this.context);
        this.performanceMonitor = performanceMonitor;
        performanceMonitor.setCallback(new PerformanceMonitor.PerformanceCallback() { // from class: com.jiujie.scamqode.ui.main.ScanOptimizationIntegration.1
            @Override // com.jiujie.scamqode.ui.main.PerformanceMonitor.PerformanceCallback
            public void onMemoryWarning(long usedMemory) {
                Log.w(ScanOptimizationIntegration.TAG, "内存警告: " + ScanOptimizationIntegration.this.formatMemory(usedMemory));
                ScanOptimizationIntegration.this.bulkScanHandler.clearCache();
            }

            @Override // com.jiujie.scamqode.ui.main.PerformanceMonitor.PerformanceCallback
            public void onMemoryCritical(long usedMemory) {
                Log.e(ScanOptimizationIntegration.TAG, "内存严重: " + ScanOptimizationIntegration.this.formatMemory(usedMemory));
                ScanOptimizationIntegration.this.bulkScanHandler.clearCache();
                System.gc();
            }

            @Override // com.jiujie.scamqode.ui.main.PerformanceMonitor.PerformanceCallback
            public void onPerformanceStats(PerformanceMonitor.PerformanceStats stats) {
                Log.d(ScanOptimizationIntegration.TAG, "性能统计: " + stats.toString());
            }
        });
        this.performanceMonitor.startMonitoring();
        Log.i(TAG, "优化组件初始化完成");
    }

    public void startBulkScanTask(String orderNumber, int targetCount) {
        if (this.bulkScanHandler == null) {
            Log.e(TAG, "批量扫码处理器未初始化");
            return;
        }
        String taskId = "TASK_" + System.currentTimeMillis();
        this.bulkScanHandler.startNewTask(taskId, orderNumber, targetCount);
        this.currentOrderNumber = orderNumber;
        this.isBulkScanMode = true;
        Log.i(TAG, String.format("开始批量扫码任务: %s, 目标: %d", orderNumber, Integer.valueOf(targetCount)));
    }

    public void handleOptimizedScan(String barcode, BasicInfo templateInfo, final ScanResultCallback callback) {
        BulkScanHandler bulkScanHandler;
        if (!this.isBulkScanMode || (bulkScanHandler = this.bulkScanHandler) == null) {
            handleNormalScan(barcode, templateInfo, callback);
        } else {
            bulkScanHandler.handleScanResult(barcode, templateInfo, new BulkScanHandler.BulkScanCallback() { // from class: com.jiujie.scamqode.ui.main.ScanOptimizationIntegration.2
                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
                public void onScanSuccess(BasicInfo info, int currentCount, int targetCount) {
                    if (ScanOptimizationIntegration.this.soundManager != null) {
                        ScanOptimizationIntegration.this.soundManager.playSound(1, true);
                    }
                    ScanResultCallback scanResultCallback = callback;
                    if (scanResultCallback != null) {
                        scanResultCallback.onScanSuccess(info, currentCount, targetCount);
                    }
                    Log.i(ScanOptimizationIntegration.TAG, String.format("扫码成功: %s, 进度: %d/%d", info.getBarCode(), Integer.valueOf(currentCount), Integer.valueOf(targetCount)));
                }

                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
                public void onScanDuplicate(BasicInfo info) {
                    if (ScanOptimizationIntegration.this.soundManager != null) {
                        ScanOptimizationIntegration.this.soundManager.playSound(2, true);
                    }
                    ScanResultCallback scanResultCallback = callback;
                    if (scanResultCallback != null) {
                        scanResultCallback.onScanDuplicate(info);
                    }
                    Log.i(ScanOptimizationIntegration.TAG, "检测到重复扫码: " + info.getBarCode());
                }

                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
                public void onScanError(String error) {
                    if (ScanOptimizationIntegration.this.soundManager != null) {
                        ScanOptimizationIntegration.this.soundManager.playSound(0, true);
                    }
                    ScanResultCallback scanResultCallback = callback;
                    if (scanResultCallback != null) {
                        scanResultCallback.onScanError(error);
                    }
                    Log.e(ScanOptimizationIntegration.TAG, "扫码失败: " + error);
                }

                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
                public void onTaskProgress(int currentCount, int targetCount, float progress) {
                    ScanResultCallback scanResultCallback = callback;
                    if (scanResultCallback != null) {
                        scanResultCallback.onTaskProgress(currentCount, targetCount, progress);
                    }
                }

                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.BulkScanCallback
                public void onTaskComplete(String taskId, int totalCount) {
                    ScanOptimizationIntegration.this.isBulkScanMode = false;
                    ScanResultCallback scanResultCallback = callback;
                    if (scanResultCallback != null) {
                        scanResultCallback.onTaskComplete(taskId, totalCount);
                    }
                    Log.i(ScanOptimizationIntegration.TAG, String.format("任务完成: %s, 总计: %d", taskId, Integer.valueOf(totalCount)));
                }
            });
        }
    }

    private void handleNormalScan(String barcode, BasicInfo templateInfo, ScanResultCallback callback) {
        Log.i(TAG, "使用普通扫码模式: " + barcode);
        if (callback != null) {
            callback.onScanSuccess(templateInfo, 1, 1);
        }
    }

    public void queryOrderRecords(final String orderNumber, final DataLoadCallback callback) {
        BulkScanHandler bulkScanHandler = this.bulkScanHandler;
        if (bulkScanHandler == null) {
            Log.e(TAG, "批量扫码处理器未初始化");
        } else {
            bulkScanHandler.searchOrderRecords(orderNumber, new BulkScanHandler.DataLoadCallback() { // from class: com.jiujie.scamqode.ui.main.ScanOptimizationIntegration.3
                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
                public void onDataLoaded(List<BasicInfo> data, int totalCount, boolean hasMore) {
                    DataLoadCallback dataLoadCallback = callback;
                    if (dataLoadCallback != null) {
                        dataLoadCallback.onDataLoaded(data, totalCount, hasMore);
                    }
                    Log.i(ScanOptimizationIntegration.TAG, String.format("查询完成: %s, 记录数: %d", orderNumber, Integer.valueOf(totalCount)));
                }

                @Override // com.jiujie.scamqode.ui.main.BulkScanHandler.DataLoadCallback
                public void onLoadError(String error) {
                    DataLoadCallback dataLoadCallback = callback;
                    if (dataLoadCallback != null) {
                        dataLoadCallback.onLoadError(error);
                    }
                    Log.e(ScanOptimizationIntegration.TAG, "查询失败: " + error);
                }
            });
        }
    }

    public BulkScanHandler.TaskProgress getCurrentTaskProgress() {
        BulkScanHandler bulkScanHandler = this.bulkScanHandler;
        if (bulkScanHandler != null) {
            return bulkScanHandler.getCurrentTaskProgress();
        }
        return null;
    }

    public String getPerformanceStats() {
        StringBuilder stats = new StringBuilder();
        if (this.bulkScanHandler != null) {
            stats.append("扫码处理器: ").append(this.bulkScanHandler.getMemoryInfo()).append(StringUtils.f333LF);
        }
        if (this.soundManager != null) {
            stats.append("音频管理器: ").append(this.soundManager.getQueueStatus()).append(StringUtils.f333LF);
        }
        if (this.performanceMonitor != null) {
            stats.append("性能监控: ").append(this.performanceMonitor.getCurrentMemoryInfo()).append(StringUtils.f333LF);
        }
        return stats.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatMemory(long bytes) {
        if (bytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return bytes + " B";
        }
        if (bytes < 1048576) {
            return String.format("%.1f KB", Double.valueOf(bytes / 1024.0d));
        }
        return bytes < 1073741824 ? String.format("%.1f MB", Double.valueOf(bytes / 1048576.0d)) : String.format("%.1f GB", Double.valueOf(bytes / 1.073741824E9d));
    }

    public void release() {
        BulkScanHandler bulkScanHandler = this.bulkScanHandler;
        if (bulkScanHandler != null) {
            bulkScanHandler.release();
        }
        OptimizedSoundManager optimizedSoundManager = this.soundManager;
        if (optimizedSoundManager != null) {
            optimizedSoundManager.release();
        }
        PerformanceMonitor performanceMonitor = this.performanceMonitor;
        if (performanceMonitor != null) {
            performanceMonitor.stopMonitoring();
        }
        Log.i(TAG, "资源已释放");
    }
}
