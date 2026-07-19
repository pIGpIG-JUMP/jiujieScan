package com.jiujie.scamqode.p003ui.main;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface PendingScanDao {
    void clearAll();

    int deleteCompletedItems();

    void deletePendingScanItem(PendingScanItem item);

    void deletePendingScanItemById(long id);

    int deletePendingScanItemsByOrderNumber(String orderNumber);

    List<String> getAllOrderNumbers();

    List<PendingScanItem> getAllPendingScanItems();

    int getCompletedItemCount();

    List<PendingScanItem> getCompletedItems();

    List<PendingScanItem> getDistinctPendingScanItems();

    int getIncompleteItemCount();

    List<PendingScanItem> getIncompleteItems();

    int getOrderCompletedCount(String orderNumber);

    int getOrderItemCount(String orderNumber);

    PendingScanItem getPendingScanItemById(long id);

    List<PendingScanItem> getPendingScanItemsByOrderNumber(String orderNumber);

    int getTotalItemCount();

    int incrementScanProgress(String orderNumber, String productName, int inc, long updateTime);

    void insertPendingScanItem(PendingScanItem item);

    void insertPendingScanItems(List<PendingScanItem> items);

    int removeDuplicateItems();

    List<PendingScanItem> searchDistinctByKeyword(String kw);

    void updatePendingScanItem(PendingScanItem item);

    void updateScanProgress(long id, int scannedCount, int remainingCount, boolean isCompleted, long updateTime);
}
