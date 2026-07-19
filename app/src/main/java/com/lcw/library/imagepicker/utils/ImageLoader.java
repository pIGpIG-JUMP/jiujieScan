package com.lcw.library.imagepicker.utils;

import android.widget.ImageView;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public interface ImageLoader extends Serializable {
    void clearMemoryCache();

    void loadImage(ImageView imageView, String str);

    void loadPreImage(ImageView imageView, String str);
}
