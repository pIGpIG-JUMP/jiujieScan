package com.lcw.library.imagepicker.provider;

import android.content.Context;
import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class ImagePickerProvider extends FileProvider {
    public static String getFileProviderName(Context context) {
        return context.getPackageName() + ".provider";
    }
}
