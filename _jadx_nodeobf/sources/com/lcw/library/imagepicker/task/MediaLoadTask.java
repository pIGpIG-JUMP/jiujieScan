package com.lcw.library.imagepicker.task;

import android.content.Context;
import com.lcw.library.imagepicker.data.MediaFile;
import com.lcw.library.imagepicker.listener.MediaLoadCallback;
import com.lcw.library.imagepicker.loader.ImageScanner;
import com.lcw.library.imagepicker.loader.MediaHandler;
import com.lcw.library.imagepicker.loader.VideoScanner;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MediaLoadTask implements Runnable {
    private Context mContext;
    private ImageScanner mImageScanner;
    private MediaLoadCallback mMediaLoadCallback;
    private VideoScanner mVideoScanner;

    public MediaLoadTask(Context context, MediaLoadCallback mediaLoadCallback) {
        this.mContext = context;
        this.mMediaLoadCallback = mediaLoadCallback;
        this.mImageScanner = new ImageScanner(context);
        this.mVideoScanner = new VideoScanner(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<MediaFile> imageFileList = new ArrayList<>();
        ArrayList<MediaFile> videoFileList = new ArrayList<>();
        ImageScanner imageScanner = this.mImageScanner;
        if (imageScanner != null) {
            imageFileList = imageScanner.queryMedia();
        }
        VideoScanner videoScanner = this.mVideoScanner;
        if (videoScanner != null) {
            videoFileList = videoScanner.queryMedia();
        }
        MediaLoadCallback mediaLoadCallback = this.mMediaLoadCallback;
        if (mediaLoadCallback != null) {
            mediaLoadCallback.loadMediaSuccess(MediaHandler.getMediaFolder(this.mContext, imageFileList, videoFileList));
        }
    }
}
