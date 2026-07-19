package com.jiujie.scamqode.p003ui.main;

/* JADX INFO: loaded from: classes4.dex */
public class PendingScanItem {
    public double amount;
    public long createTime;
    public String customerName;

    /* JADX INFO: renamed from: id */
    public long f259id;
    public boolean isCompleted;
    public String orderDate;
    public String orderNumber;
    public int pieceCount;
    public String productName;
    public int quantity;
    public int remainingCount;
    public String remarks;
    public int scannedCount;
    public String specification;
    public String totalAmount;
    public String unit;
    public double unitPrice;
    public long updateTime;

    public PendingScanItem() {
        this.scannedCount = 0;
        this.isCompleted = false;
        this.createTime = System.currentTimeMillis();
        this.updateTime = System.currentTimeMillis();
        this.remainingCount = this.pieceCount;
    }

    public PendingScanItem(String orderNumber, String customerName, String orderDate, String productName, String specification, String unit, int quantity, double unitPrice, double amount, int pieceCount) {
        this();
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.productName = productName;
        this.specification = specification;
        this.unit = unit;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.amount = amount;
        this.pieceCount = pieceCount;
        this.remainingCount = pieceCount;
    }

    public long getId() {
        return this.f259id;
    }

    public void setId(long id) {
        this.f259id = id;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getOrderDate() {
        return this.orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getUnit() {
        return this.unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return this.unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getAmount() {
        return this.amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getPieceCount() {
        return this.pieceCount;
    }

    public void setPieceCount(int pieceCount) {
        this.pieceCount = pieceCount;
        this.remainingCount = pieceCount - this.scannedCount;
    }

    public int getScannedCount() {
        return this.scannedCount;
    }

    public void setScannedCount(int scannedCount) {
        this.scannedCount = scannedCount;
        int i = this.pieceCount - scannedCount;
        this.remainingCount = i;
        this.isCompleted = i <= 0;
        this.updateTime = System.currentTimeMillis();
    }

    public int getRemainingCount() {
        return this.remainingCount;
    }

    public void setRemainingCount(int remainingCount) {
        this.remainingCount = remainingCount;
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void updateScanProgress(int scannedCount) {
        setScannedCount(scannedCount);
    }

    public float getProgressPercentage() {
        int i = this.pieceCount;
        if (i <= 0) {
            return 0.0f;
        }
        return (this.scannedCount / i) * 100.0f;
    }

    public String getStatusDescription() {
        if (this.isCompleted) {
            return "已完成";
        }
        if (this.scannedCount > 0) {
            return "进行中";
        }
        return "待开始";
    }

    public String toString() {
        return String.format("PendingScanItem{订单号='%s', 客户='%s', 品名='%s', 件数=%d, 已扫=%d, 剩余=%d, 状态=%s}", this.orderNumber, this.customerName, this.productName, Integer.valueOf(this.pieceCount), Integer.valueOf(this.scannedCount), Integer.valueOf(this.remainingCount), getStatusDescription());
    }
}
