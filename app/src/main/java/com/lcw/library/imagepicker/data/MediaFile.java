package com.lcw.library.imagepicker.data;

/* JADX INFO: loaded from: classes.dex */
public class MediaFile {
    private long dateToken;
    private long duration;
    private Integer folderId;
    private String folderName;
    private String mime;
    private String path;

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getMime() {
        return this.mime;
    }

    public void setMime(String mime) {
        this.mime = mime;
    }

    public Integer getFolderId() {
        return this.folderId;
    }

    public void setFolderId(Integer folderId) {
        this.folderId = folderId;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public long getDuration() {
        return this.duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public long getDateToken() {
        return this.dateToken;
    }

    public void setDateToken(long dateToken) {
        this.dateToken = dateToken;
    }
}
