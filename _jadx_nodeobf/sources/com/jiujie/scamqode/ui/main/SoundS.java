package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.jiujie.scamqode.R;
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

    @Override // com.jiujie.scamqode.ui.main.Soundinference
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
                int[] m = {R.raw.weak, R.raw.computer_weak, R.raw.weak_btn, R.raw.zero, R.raw.one, R.raw.two, R.raw.three, R.raw.four, R.raw.five, R.raw.six, R.raw.seven, R.raw.eight, R.raw.nine, R.raw.pt, R.raw.add, R.raw.sub, R.raw.mul, R.raw.div, R.raw.pai, R.raw.brackets, R.raw.del, R.raw.setzero, R.raw.equ, R.raw.error, R.raw.say, R.raw.welcomeword, R.raw.mudemodefalse, R.raw.mudemodeture, R.raw.delcomplete, R.raw.notrecognize, R.raw.squared, R.raw.wakeup, R.raw.day, R.raw.night, R.raw.positivetriangle, R.raw.antitriangle, R.raw.radian, R.raw.angle, R.raw.sin, R.raw.arcsin, R.raw.cos, R.raw.arccos, R.raw.tan, R.raw.arctan, R.raw.power, R.raw.square, R.raw.log, R.raw.logarithm, R.raw.factorial, R.raw.mod, R.raw.prescribe, R.raw.reciprocal, R.raw.shi, R.raw.bai, R.raw.qian, R.raw.wan, R.raw.yi, R.raw.burden, R.raw.left, R.raw.right};
                Log.i("prescribe", String.valueOf(m.length));
                int le = m.length;
                for (int j = 0; j < le; j++) {
                    sound.put(Integer.valueOf(j), Integer.valueOf(SoundS.this.soundPool.load(SoundS.this.mContext, m[j], 1)));
                }
            }
        }).start();
    }

    @Override // com.jiujie.scamqode.ui.main.Soundinference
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
                int[] m = {R.raw.weak_btn, R.raw.computer_weak, R.raw.weak, R.raw.remeber};
                for (int j = 0; j < m.length; j++) {
                    soundmap_other.put(Integer.valueOf(j), Integer.valueOf(SoundS.this.soundPool_other.load(SoundS.this.mContext, m[j], 1)));
                }
            }
        }).start();
    }

    @Override // com.jiujie.scamqode.ui.main.Soundinference
    public void play(int i, boolean mute) {
        if (mute) {
            this.soundPool.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    @Override // com.jiujie.scamqode.ui.main.Soundinference
    public void play_other(int i) {
        this.soundPool_other.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    @Override // com.jiujie.scamqode.ui.main.Soundinference
    public void play_stop() {
        this.soundPool.stop(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @Override // com.jiujie.scamqode.ui.main.Soundinference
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

    @Override // com.jiujie.scamqode.ui.main.Soundinference
    public void reslease() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
            this.soundPool = null;
        }
    }

    @Override // com.jiujie.scamqode.ui.main.Soundinference
    public void reslease_other() {
        SoundPool soundPool = this.soundPool_other;
        if (soundPool != null) {
            soundPool.release();
            this.soundPool_other = null;
        }
    }
}
