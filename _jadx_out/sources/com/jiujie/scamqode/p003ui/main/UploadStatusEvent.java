package com.jiujie.scamqode.p003ui.main;

/* JADX INFO: loaded from: classes4.dex */
public class UploadStatusEvent {
    private final String barcode;
    private final int basicInfoId;
    private final String errorMessage;
    private final String reserved1;
    private final boolean success;

    public UploadStatusEvent(int basicInfoId, String barcode, String reserved1, boolean success, String errorMessage) {
        this.basicInfoId = basicInfoId;
        this.barcode = barcode;
        this.reserved1 = reserved1;
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public int getBasicInfoId() {
        return this.basicInfoId;
    }

    public String getBarcode() {
        return this.barcode;
    }

    public String getReserved1() {
        return this.reserved1;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }
}
