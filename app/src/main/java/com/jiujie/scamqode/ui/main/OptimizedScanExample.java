package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class OptimizedScanExample extends Fragment {
    private static final long CLEANUP_INTERVAL = 1800000;
    private static final String TAG = "OptimizedScanExample";
    private DatabaseOptimizer dbOptimizer;
    private long lastCleanupTime = 0;
    private OptimizedScanHandler scanHandler;
    private OptimizedSoundManager soundManager;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initializeOptimizedComponents();
        startAutoCleanup();
    }

    private void initializeOptimizedComponents() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.scanHandler = new OptimizedScanHandler(context);
        this.soundManager = new OptimizedSoundManager(context);
        this.dbOptimizer = new DatabaseOptimizer(context);
        Log.i(TAG, "优化组件初始化完成");
    }

    public void handleOptimizedScan(String barcode, BasicInfo templateInfo) {
        OptimizedScanHandler optimizedScanHandler = this.scanHandler;
        if (optimizedScanHandler == null) {
            Log.e(TAG, "扫码处理器未初始化");
        } else {
            optimizedScanHandler.handleScanResult(barcode, templateInfo, new OptimizedScanHandler.ScanResultCallback() { // from class: com.jiujie.scamqode.ui.main.OptimizedScanExample.1
                @Override // com.jiujie.scamqode.ui.main.OptimizedScanHandler.ScanResultCallback
                public void onScanSuccess(BasicInfo info) {
                    OptimizedScanExample.this.soundManager.playSound(1, true);
                    OptimizedScanExample.this.updateUIWithNewRecord(info);
                    Log.i(OptimizedScanExample.TAG, "扫码成功: " + info.getBarCode());
                }

                @Override // com.jiujie.scamqode.ui.main.OptimizedScanHandler.ScanResultCallback
                public void onScanDuplicate(BasicInfo info) {
                    OptimizedScanExample.this.soundManager.playSound(2, true);
                    Log.i(OptimizedScanExample.TAG, "检测到重复扫码: " + info.getBarCode());
                }

                @Override // com.jiujie.scamqode.ui.main.OptimizedScanHandler.ScanResultCallback
                public void onScanError(String error) {
                    OptimizedScanExample.this.soundManager.playSound(0, true);
                    Log.e(OptimizedScanExample.TAG, "扫码失败: " + error);
                    OptimizedScanExample.this.showToast("扫码失败: " + error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUIWithNewRecord(BasicInfo info) {
        loadRecentRecords();
    }

    private void loadRecentRecords() {
        DatabaseOptimizer databaseOptimizer = this.dbOptimizer;
        if (databaseOptimizer == null) {
            return;
        }
        databaseOptimizer.getRecentData(50, new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.OptimizedScanExample$2, reason: invalid class name */
    class AnonymousClass2 implements DatabaseOptimizer.DataCallback {
        AnonymousClass2() {
        }

        @Override // com.jiujie.scamqode.ui.main.DatabaseOptimizer.DataCallback
        public void onSuccess(final List<BasicInfo> data) {
            if (OptimizedScanExample.this.getActivity() != null) {
                OptimizedScanExample.this.getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanExample$2$DJ9VrVwyGY-yi83OJDiOuNSYs-4
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.lambda$onSuccess$0$OptimizedScanExample$2(data);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onSuccess$0$OptimizedScanExample$2(List data) {
            OptimizedScanExample.this.updateRecyclerView(data);
        }

        @Override // com.jiujie.scamqode.ui.main.DatabaseOptimizer.DataCallback
        public void onError(String error) {
            Log.e(OptimizedScanExample.TAG, "加载记录失败: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerView(List<BasicInfo> data) {
        Log.i(TAG, "更新UI，记录数: " + data.size());
    }

    private void startAutoCleanup() {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanExample$BD5lk7dGaCfuJ-G9X0YyUZ9e5mw
            @Override // java.lang.Runnable
            public final void run() {
                OptimizedScanExample.this.lambda$startAutoCleanup$0$OptimizedScanExample();
            }
        }).start();
    }

    public /* synthetic */ void lambda$startAutoCleanup$0$OptimizedScanExample() {
        while (true) {
            try {
                Thread.sleep(CLEANUP_INTERVAL);
                long currentTime = System.currentTimeMillis();
                if (currentTime - this.lastCleanupTime > CLEANUP_INTERVAL) {
                    performCleanup();
                    this.lastCleanupTime = currentTime;
                }
            } catch (InterruptedException e) {
                Log.e(TAG, "自动清理线程被中断", e);
                return;
            }
        }
    }

    private void performCleanup() {
        Log.i(TAG, "开始执行清理操作");
        DatabaseOptimizer databaseOptimizer = this.dbOptimizer;
        if (databaseOptimizer != null) {
            databaseOptimizer.autoCleanup();
        }
        OptimizedScanHandler optimizedScanHandler = this.scanHandler;
        if (optimizedScanHandler != null) {
            String memoryInfo = optimizedScanHandler.getMemoryInfo();
            Log.i(TAG, "内存状态: " + memoryInfo);
        }
        OptimizedSoundManager optimizedSoundManager = this.soundManager;
        if (optimizedSoundManager != null) {
            String queueStatus = optimizedSoundManager.getQueueStatus();
            Log.i(TAG, "音频队列状态: " + queueStatus);
        }
        Log.i(TAG, "清理操作完成");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(final String message) {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedScanExample$IYbWGL9bIQeTXYUHSomNQqqU-Vs
                @Override // java.lang.Runnable
                public final void run() {
                    OptimizedScanExample.this.lambda$showToast$1$OptimizedScanExample(message);
                }
            });
        }
    }

    public /* synthetic */ void lambda$showToast$1$OptimizedScanExample(String message) {
        Toast.makeText(getActivity(), message, 0).show();
    }

    public String getPerformanceStats() {
        StringBuilder stats = new StringBuilder();
        if (this.scanHandler != null) {
            stats.append("扫码处理器: ").append(this.scanHandler.getMemoryInfo()).append(StringUtils.LF);
        }
        if (this.soundManager != null) {
            stats.append("音频管理器: ").append(this.soundManager.getQueueStatus()).append(StringUtils.LF);
        }
        return stats.toString();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OptimizedScanHandler optimizedScanHandler = this.scanHandler;
        if (optimizedScanHandler != null) {
            optimizedScanHandler.release();
        }
        OptimizedSoundManager optimizedSoundManager = this.soundManager;
        if (optimizedSoundManager != null) {
            optimizedSoundManager.release();
        }
        DatabaseOptimizer databaseOptimizer = this.dbOptimizer;
        if (databaseOptimizer != null) {
            databaseOptimizer.release();
        }
        Log.i(TAG, "资源已释放");
    }
}
