package com.lcw.library.imagepicker.loader;

import android.content.Context;
import com.lcw.library.imagepicker.C1230R;
import com.lcw.library.imagepicker.data.MediaFile;
import com.lcw.library.imagepicker.data.MediaFolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MediaHandler {
    public static final int ALL_MEDIA_FOLDER = -1;
    public static final int ALL_VIDEO_FOLDER = -2;

    public static List<MediaFolder> getImageFolder(Context context, ArrayList<MediaFile> imageFileList) {
        return getMediaFolder(context, imageFileList, null);
    }

    public static List<MediaFolder> getVideoFolder(Context context, ArrayList<MediaFile> imageFileList) {
        return getMediaFolder(context, null, imageFileList);
    }

    public static List<MediaFolder> getMediaFolder(Context context, ArrayList<MediaFile> imageFileList, ArrayList<MediaFile> videoFileList) {
        Map<Integer, MediaFolder> mediaFolderMap = new HashMap<>();
        ArrayList<MediaFile> mediaFileList = new ArrayList<>();
        if (imageFileList != null) {
            mediaFileList.addAll(imageFileList);
        }
        if (videoFileList != null) {
            mediaFileList.addAll(videoFileList);
        }
        Collections.sort(mediaFileList, new Comparator<MediaFile>() { // from class: com.lcw.library.imagepicker.loader.MediaHandler.1
            @Override // java.util.Comparator
            public int compare(MediaFile o1, MediaFile o2) {
                if (o1.getDateToken() > o2.getDateToken()) {
                    return -1;
                }
                if (o1.getDateToken() < o2.getDateToken()) {
                    return 1;
                }
                return 0;
            }
        });
        if (!mediaFileList.isEmpty()) {
            MediaFolder allMediaFolder = new MediaFolder(-1, context.getString(C1230R.string.all_media), mediaFileList.get(0).getPath(), mediaFileList);
            mediaFolderMap.put(-1, allMediaFolder);
        }
        if (videoFileList != null && !videoFileList.isEmpty()) {
            MediaFolder allVideoFolder = new MediaFolder(-2, context.getString(C1230R.string.all_video), videoFileList.get(0).getPath(), videoFileList);
            mediaFolderMap.put(-2, allVideoFolder);
        }
        if (imageFileList != null && !imageFileList.isEmpty()) {
            int size = imageFileList.size();
            for (int i = 0; i < size; i++) {
                MediaFile mediaFile = imageFileList.get(i);
                int imageFolderId = mediaFile.getFolderId().intValue();
                MediaFolder mediaFolder = mediaFolderMap.get(Integer.valueOf(imageFolderId));
                if (mediaFolder == null) {
                    mediaFolder = new MediaFolder(imageFolderId, mediaFile.getFolderName(), mediaFile.getPath(), new ArrayList());
                }
                ArrayList<MediaFile> imageList = mediaFolder.getMediaFileList();
                imageList.add(mediaFile);
                mediaFolder.setMediaFileList(imageList);
                mediaFolderMap.put(Integer.valueOf(imageFolderId), mediaFolder);
            }
        }
        List<MediaFolder> mediaFolderList = new ArrayList<>();
        for (Integer folderId : mediaFolderMap.keySet()) {
            mediaFolderList.add(mediaFolderMap.get(folderId));
        }
        Collections.sort(mediaFolderList, new Comparator<MediaFolder>() { // from class: com.lcw.library.imagepicker.loader.MediaHandler.2
            @Override // java.util.Comparator
            public int compare(MediaFolder o1, MediaFolder o2) {
                if (o1.getMediaFileList().size() > o2.getMediaFileList().size()) {
                    return -1;
                }
                if (o1.getMediaFileList().size() < o2.getMediaFileList().size()) {
                    return 1;
                }
                return 0;
            }
        });
        return mediaFolderList;
    }
}
