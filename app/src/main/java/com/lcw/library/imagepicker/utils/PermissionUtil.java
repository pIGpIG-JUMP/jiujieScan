package com.lcw.library.imagepicker.utils;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class PermissionUtil {
    public static boolean checkPermission(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0;
    }
}
