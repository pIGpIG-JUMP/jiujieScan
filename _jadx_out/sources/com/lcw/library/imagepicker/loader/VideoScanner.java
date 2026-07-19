package com.lcw.library.imagepicker.loader;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lcw.library.imagepicker.data.MediaFile;

/* JADX INFO: loaded from: classes.dex */
public class VideoScanner extends AbsMediaScanner<MediaFile> {
    public static final int ALL_IMAGES_FOLDER = -1;
    private Context mContext;

    public VideoScanner(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    protected Uri getScanUri() {
        return MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    }

    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    protected String[] getProjection() {
        return new String[]{"_data", "mime_type", "bucket_id", "bucket_display_name", TypedValues.TransitionType.S_DURATION, "datetaken"};
    }

    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    protected String getSelection() {
        return null;
    }

    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    protected String[] getSelectionArgs() {
        return null;
    }

    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    protected String getOrder() {
        return "datetaken desc";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lcw.library.imagepicker.loader.AbsMediaScanner
    public MediaFile parse(Cursor cursor) {
        String path = cursor.getString(cursor.getColumnIndex("_data"));
        String mime = cursor.getString(cursor.getColumnIndex("mime_type"));
        Integer folderId = Integer.valueOf(cursor.getInt(cursor.getColumnIndex("bucket_id")));
        String folderName = cursor.getString(cursor.getColumnIndex("bucket_display_name"));
        long duration = cursor.getLong(cursor.getColumnIndex(TypedValues.TransitionType.S_DURATION));
        long dateToken = cursor.getLong(cursor.getColumnIndex("datetaken"));
        MediaFile mediaFile = new MediaFile();
        mediaFile.setPath(path);
        mediaFile.setMime(mime);
        mediaFile.setFolderId(folderId);
        mediaFile.setFolderName(folderName);
        mediaFile.setDuration(duration);
        mediaFile.setDateToken(dateToken);
        return mediaFile;
    }
}
