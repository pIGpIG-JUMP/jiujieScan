package com.jiujie.scamqode.ui.main;

/* JADX INFO: loaded from: classes4.dex */
public class UploadStatusEvent {
    public static final int OP_ADD = 2;
    public static final int OP_MODIFY = 3;
    public static final int OP_DELETE = 4;

    private final String barcode;
    private final int basicInfoId;
    private final String errorMessage;
    private final int operation;
    private final String reserved1;
    private final boolean success;

    public UploadStatusEvent(int basicInfoId, String barcode, String reserved1, boolean success, String errorMessage) {
        this(basicInfoId, barcode, reserved1, success, errorMessage, OP_ADD);
    }

    public UploadStatusEvent(int basicInfoId, String barcode, String reserved1, boolean success, String errorMessage, int operation) {
        this.basicInfoId = basicInfoId;
        this.barcode = barcode;
        this.reserved1 = reserved1;
        this.success = success;
        this.errorMessage = errorMessage;
        this.operation = operation;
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

    public int getOperation() {
        return this.operation;
    }
}
