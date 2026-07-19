package devliving.online.securedpreferencestore;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class Logger {
    private static final String TAG = "SECURED-PREFERENCE";
    private static boolean enabled = false;

    public static void forceLoggingOn() {
        enabled = true;
    }

    /* JADX INFO: renamed from: i */
    public static void m49i(String message) {
        if (enabled) {
            Log.i(TAG, message);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m44d(String message) {
        if (enabled) {
            Log.d(TAG, message);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m51w(String message) {
        if (enabled) {
            Log.w(TAG, message);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m47e(String message) {
        if (enabled) {
            Log.e(TAG, message);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m43d(Exception e) {
        if (enabled) {
            Log.d(TAG, "Exception was thrown", e);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m50w(Exception e) {
        if (enabled) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m46e(Exception e) {
        if (enabled) {
            Log.e(TAG, "Exception was thrown", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m45d(String message, Exception e) {
        if (enabled) {
            Log.d(TAG, message, e);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m52w(String TAG2, String message, Exception e) {
        if (enabled) {
            Log.w(TAG2, message, e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m48e(String message, Exception e) {
        if (enabled) {
            Log.e(TAG, message, e);
        }
    }
}
