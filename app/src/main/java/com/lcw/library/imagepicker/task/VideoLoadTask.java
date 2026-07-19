package com.lcw.library.imagepicker.task;

import android.content.Context;
import com.lcw.library.imagepicker.data.MediaFile;
import com.lcw.library.imagepicker.listener.MediaLoadCallback;
import com.lcw.library.imagepicker.loader.MediaHandler;
import com.lcw.library.imagepicker.loader.VideoScanner;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class VideoLoadTask implements Runnable {
    private Context mContext;
    private MediaLoadCallback mMediaLoadCallback;
    private VideoScanner mVideoScanner;

    public VideoLoadTask(Context context, MediaLoadCallback mediaLoadCallback) {
        this.mContext = context;
        this.mMediaLoadCallback = mediaLoadCallback;
        this.mVideoScanner = new VideoScanner(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<MediaFile> videoFileList = new ArrayList<>();
        VideoScanner videoScanner = this.mVideoScanner;
        if (videoScanner != null) {
            videoFileList = videoScanner.queryMedia();
        }
        MediaLoadCallback mediaLoadCallback = this.mMediaLoadCallback;
        if (mediaLoadCallback != null) {
            mediaLoadCallback.loadMediaSuccess(MediaHandler.getVideoFolder(this.mContext, videoFileList));
        }
    }
}
