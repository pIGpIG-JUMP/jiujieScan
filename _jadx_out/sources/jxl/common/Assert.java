package jxl.common;

/* JADX INFO: loaded from: classes.dex */
public final class Assert {
    public static void verify(boolean condition) {
        if (!condition) {
            throw new AssertionFailed();
        }
    }

    public static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionFailed(message);
        }
    }
}
