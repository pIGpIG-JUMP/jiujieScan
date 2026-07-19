package com.bumptech.glide.gifdecoder;

/* JADX INFO: loaded from: classes.dex */
class GifFrame {
    static final int DISPOSAL_BACKGROUND = 2;
    static final int DISPOSAL_NONE = 1;
    static final int DISPOSAL_PREVIOUS = 3;
    static final int DISPOSAL_UNSPECIFIED = 0;
    int bufferFrameStart;
    int delay;
    int dispose;

    /* JADX INFO: renamed from: ih */
    int f108ih;
    boolean interlace;

    /* JADX INFO: renamed from: iw */
    int f109iw;

    /* JADX INFO: renamed from: ix */
    int f110ix;

    /* JADX INFO: renamed from: iy */
    int f111iy;
    int[] lct;
    int transIndex;
    boolean transparency;

    GifFrame() {
    }
}
