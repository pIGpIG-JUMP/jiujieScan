package com.jiujie.scamqode.p003ui.main;

/* JADX INFO: loaded from: classes4.dex */
public class PendingScanFillEvent {
    private String customerName;
    private String orderDate;
    private String orderNumber;
    private long pendingScanItemId;
    private int pieceCount;
    private String productName;

    public PendingScanFillEvent(String orderNumber, String customerName, String productName, String orderDate, int pieceCount, long pendingScanItemId) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.productName = productName;
        this.orderDate = orderDate;
        this.pieceCount = pieceCount;
        this.pendingScanItemId = pendingScanItemId;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getOrderDate() {
        return this.orderDate;
    }

    public int getPieceCount() {
        return this.pieceCount;
    }

    public long getPendingScanItemId() {
        return this.pendingScanItemId;
    }

    public String toString() {
        return "PendingScanFillEvent{orderNumber='" + this.orderNumber + "', customerName='" + this.customerName + "', productName='" + this.productName + "', orderDate='" + this.orderDate + "', pieceCount=" + this.pieceCount + ", pendingScanItemId=" + this.pendingScanItemId + '}';
    }
}
