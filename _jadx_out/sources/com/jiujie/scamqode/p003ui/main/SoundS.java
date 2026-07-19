package com.jiujie.scamqode.p003ui.main;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.jiujie.scamqode.C1092R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SoundS extends AppCompatActivity implements Soundinference {
    public Context mContext;
    SoundPool soundPool;
    SoundPool soundPool_other;

    public SoundS() {
    }

    public SoundS(Context context) {
        this.mContext = context;
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void soundSet() {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.SoundS.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 21) {
                    AudioAttributes attr = new AudioAttributes.Builder().setUsage(14).setContentType(1).build();
                    SoundS.this.soundPool = new SoundPool.Builder().setAudioAttributes(attr).setMaxStreams(60).build();
                } else {
                    SoundS.this.soundPool = new SoundPool(50, 3, 0);
                }
                HashMap<Integer, Integer> sound = new HashMap<>();
                int[] m = {C1092R.raw.weak, C1092R.raw.computer_weak, C1092R.raw.weak_btn, C1092R.raw.zero, C1092R.raw.one, C1092R.raw.two, C1092R.raw.three, C1092R.raw.four, C1092R.raw.five, C1092R.raw.six, C1092R.raw.seven, C1092R.raw.eight, C1092R.raw.nine, C1092R.raw.pt, C1092R.raw.add, C1092R.raw.sub, C1092R.raw.mul, C1092R.raw.div, C1092R.raw.pai, C1092R.raw.brackets, C1092R.raw.del, C1092R.raw.setzero, C1092R.raw.equ, C1092R.raw.error, C1092R.raw.say, C1092R.raw.welcomeword, C1092R.raw.mudemodefalse, C1092R.raw.mudemodeture, C1092R.raw.delcomplete, C1092R.raw.notrecognize, C1092R.raw.squared, C1092R.raw.wakeup, C1092R.raw.day, C1092R.raw.night, C1092R.raw.positivetriangle, C1092R.raw.antitriangle, C1092R.raw.radian, C1092R.raw.angle, C1092R.raw.sin, C1092R.raw.arcsin, C1092R.raw.cos, C1092R.raw.arccos, C1092R.raw.tan, C1092R.raw.arctan, C1092R.raw.power, C1092R.raw.square, C1092R.raw.log, C1092R.raw.logarithm, C1092R.raw.factorial, C1092R.raw.mod, C1092R.raw.prescribe, C1092R.raw.reciprocal, C1092R.raw.shi, C1092R.raw.bai, C1092R.raw.qian, C1092R.raw.wan, C1092R.raw.yi, C1092R.raw.burden, C1092R.raw.left, C1092R.raw.right};
                Log.i("prescribe", String.valueOf(m.length));
                int le = m.length;
                for (int j = 0; j < le; j++) {
                    sound.put(Integer.valueOf(j), Integer.valueOf(SoundS.this.soundPool.load(SoundS.this.mContext, m[j], 1)));
                }
            }
        }).start();
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void soundSet_other() {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.SoundS.2
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 21) {
                    AudioAttributes attr = new AudioAttributes.Builder().setUsage(14).setContentType(1).build();
                    SoundS.this.soundPool_other = new SoundPool.Builder().setAudioAttributes(attr).setMaxStreams(5).build();
                } else {
                    SoundS.this.soundPool_other = new SoundPool(5, 3, 0);
                }
                HashMap<Integer, Integer> soundmap_other = new HashMap<>();
                int[] m = {C1092R.raw.weak_btn, C1092R.raw.computer_weak, C1092R.raw.weak, C1092R.raw.remeber};
                for (int j = 0; j < m.length; j++) {
                    soundmap_other.put(Integer.valueOf(j), Integer.valueOf(SoundS.this.soundPool_other.load(SoundS.this.mContext, m[j], 1)));
                }
            }
        }).start();
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void play(int i, boolean mute) {
        if (mute) {
            this.soundPool.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void play_other(int i) {
        this.soundPool_other.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void play_stop() {
        this.soundPool.stop(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void play_other(String s, boolean mute) {
        int i = 0;
        switch (s) {
            case "didi":
            case "girl":
                i = 1;
                break;
            case "dada":
                i = 2;
                break;
            case "zi":
                i = 3;
                break;
        }
        if (mute) {
            this.soundPool_other.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void reslease() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
            this.soundPool = null;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.Soundinference
    public void reslease_other() {
        SoundPool soundPool = this.soundPool_other;
        if (soundPool != null) {
            soundPool.release();
            this.soundPool_other = null;
        }
    }
}
