package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.util.Log;
import com.jiujie.scamqode.R;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class OptimizedSoundManager {
    private static final int SOUND_DUPLICATE = 2;
    private static final int SOUND_ERROR = 0;
    private static final int[] SOUND_RESOURCES = {R.raw.error, R.raw.weak, R.raw.weak_btn};
    private static final int SOUND_SUCCESS = 1;
    private static final String TAG = "OptimizedSoundManager";
    private Context context;
    private HashMap<Integer, Integer> soundMap;
    private SoundPool soundPool;
    private boolean isProcessingQueue = false;
    private ConcurrentLinkedQueue<AudioTask> audioQueue = new ConcurrentLinkedQueue<>();

    private static class AudioTask {
        boolean mute;
        int soundId;
        long timestamp = System.currentTimeMillis();

        AudioTask(int soundId, boolean mute) {
            this.soundId = soundId;
            this.mute = mute;
        }
    }

    public OptimizedSoundManager(Context context) {
        this.context = context.getApplicationContext();
        initializeSoundPool();
    }

    private void initializeSoundPool() {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedSoundManager$iZti7tubN4PK-KX0a-oCnUxbito
            @Override // java.lang.Runnable
            public final void run() {
                OptimizedSoundManager.this.lambda$initializeSoundPool$0$OptimizedSoundManager();
            }
        }).start();
    }

    public /* synthetic */ void lambda$initializeSoundPool$0$OptimizedSoundManager() {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                AudioAttributes attr = new AudioAttributes.Builder().setUsage(14).setContentType(1).build();
                this.soundPool = new SoundPool.Builder().setAudioAttributes(attr).setMaxStreams(10).build();
            } else {
                this.soundPool = new SoundPool(10, 3, 0);
            }
            loadSoundResources();
            Log.i(TAG, "音频池初始化完成");
        } catch (Exception e) {
            Log.e(TAG, "音频池初始化失败", e);
        }
    }

    private void loadSoundResources() {
        this.soundMap = new HashMap<>();
        int i = 0;
        while (true) {
            int[] iArr = SOUND_RESOURCES;
            if (i < iArr.length) {
                try {
                    int soundId = this.soundPool.load(this.context, iArr[i], 1);
                    this.soundMap.put(Integer.valueOf(i), Integer.valueOf(soundId));
                    Log.d(TAG, "加载音频资源: " + i + " -> " + soundId);
                } catch (Exception e) {
                    Log.e(TAG, "加载音频资源失败: " + i, e);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void playSound(int soundType, boolean mute) {
        if (this.soundPool == null || this.soundMap == null) {
            Log.w(TAG, "音频池未初始化，无法播放音频");
        } else {
            this.audioQueue.offer(new AudioTask(soundType, mute));
            processAudioQueue();
        }
    }

    private void processAudioQueue() {
        if (this.isProcessingQueue) {
            return;
        }
        this.isProcessingQueue = true;
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$OptimizedSoundManager$BthnBl7j1NsoxzL9LHGPq-uMOv4
            @Override // java.lang.Runnable
            public final void run() {
                OptimizedSoundManager.this.lambda$processAudioQueue$1$OptimizedSoundManager();
            }
        }).start();
    }

    public /* synthetic */ void lambda$processAudioQueue$1$OptimizedSoundManager() {
        while (!this.audioQueue.isEmpty()) {
            AudioTask task = this.audioQueue.poll();
            if (task != null) {
                playAudioTask(task);
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        this.isProcessingQueue = false;
    }

    private void playAudioTask(AudioTask task) {
        try {
            Integer soundId = this.soundMap.get(Integer.valueOf(task.soundId));
            if (soundId != null && task.mute) {
                this.soundPool.play(soundId.intValue(), 1.0f, 1.0f, 0, 0, 1.0f);
                Log.d(TAG, "播放音频: " + task.soundId);
            }
        } catch (Exception e) {
            Log.e(TAG, "播放音频失败", e);
        }
    }

    public String getQueueStatus() {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(this.audioQueue.size());
        objArr[1] = this.isProcessingQueue ? "是" : "否";
        return String.format("队列大小: %d, 处理中: %s", objArr);
    }

    public void clearQueue() {
        this.audioQueue.clear();
        Log.i(TAG, "音频队列已清空");
    }

    public void release() {
        clearQueue();
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
            this.soundPool = null;
        }
        HashMap<Integer, Integer> map = this.soundMap;
        if (map != null) {
            map.clear();
            this.soundMap = null;
        }
        Log.i(TAG, "音频管理器资源已释放");
    }
}
