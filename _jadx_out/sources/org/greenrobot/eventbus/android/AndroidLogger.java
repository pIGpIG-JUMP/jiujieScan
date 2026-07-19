package org.greenrobot.eventbus.android;

import android.util.Log;
import java.util.logging.Level;
import org.apache.commons.lang3.StringUtils;
import org.greenrobot.eventbus.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidLogger implements Logger {
    private final String tag;

    public AndroidLogger(String tag) {
        this.tag = tag;
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String msg) {
        if (level != Level.OFF) {
            Log.println(mapLevel(level), this.tag, msg);
        }
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String msg, Throwable th) {
        if (level != Level.OFF) {
            Log.println(mapLevel(level), this.tag, msg + StringUtils.f333LF + Log.getStackTraceString(th));
        }
    }

    private int mapLevel(Level level) {
        int value = level.intValue();
        if (value < 800) {
            if (value < 500) {
                return 2;
            }
            return 3;
        }
        if (value < 900) {
            return 4;
        }
        if (value < 1000) {
            return 5;
        }
        return 6;
    }
}
