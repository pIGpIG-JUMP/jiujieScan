package com.jiujie.scamqode.p003ui.main;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p001db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PendingScanDao_Impl implements PendingScanDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<PendingScanItem> __deletionAdapterOfPendingScanItem;
    private final EntityInsertionAdapter<PendingScanItem> __insertionAdapterOfPendingScanItem;
    private final SharedSQLiteStatement __preparedStmtOfClearAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteCompletedItems;
    private final SharedSQLiteStatement __preparedStmtOfDeletePendingScanItemById;
    private final SharedSQLiteStatement __preparedStmtOfDeletePendingScanItemsByOrderNumber;
    private final SharedSQLiteStatement __preparedStmtOfIncrementScanProgress;
    private final SharedSQLiteStatement __preparedStmtOfRemoveDuplicateItems;
    private final SharedSQLiteStatement __preparedStmtOfUpdateScanProgress;
    private final EntityDeletionOrUpdateAdapter<PendingScanItem> __updateAdapterOfPendingScanItem;

    public PendingScanDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPendingScanItem = new EntityInsertionAdapter<PendingScanItem>(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `pending_scan_items` (`id`,`orderNumber`,`customerName`,`orderDate`,`totalAmount`,`remarks`,`productName`,`specification`,`unit`,`quantity`,`unitPrice`,`amount`,`pieceCount`,`scannedCount`,`remainingCount`,`isCompleted`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, PendingScanItem pendingScanItem) {
                supportSQLiteStatement.bindLong(1, pendingScanItem.f259id);
                if (pendingScanItem.orderNumber == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, pendingScanItem.orderNumber);
                }
                if (pendingScanItem.customerName == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, pendingScanItem.customerName);
                }
                if (pendingScanItem.orderDate == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, pendingScanItem.orderDate);
                }
                if (pendingScanItem.totalAmount == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, pendingScanItem.totalAmount);
                }
                if (pendingScanItem.remarks == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, pendingScanItem.remarks);
                }
                if (pendingScanItem.productName == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, pendingScanItem.productName);
                }
                if (pendingScanItem.specification == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, pendingScanItem.specification);
                }
                if (pendingScanItem.unit == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, pendingScanItem.unit);
                }
                supportSQLiteStatement.bindLong(10, pendingScanItem.quantity);
                supportSQLiteStatement.bindDouble(11, pendingScanItem.unitPrice);
                supportSQLiteStatement.bindDouble(12, pendingScanItem.amount);
                supportSQLiteStatement.bindLong(13, pendingScanItem.pieceCount);
                supportSQLiteStatement.bindLong(14, pendingScanItem.scannedCount);
                supportSQLiteStatement.bindLong(15, pendingScanItem.remainingCount);
                supportSQLiteStatement.bindLong(16, pendingScanItem.isCompleted ? 1L : 0L);
                supportSQLiteStatement.bindLong(17, pendingScanItem.createTime);
                supportSQLiteStatement.bindLong(18, pendingScanItem.updateTime);
            }
        };
        this.__deletionAdapterOfPendingScanItem = new EntityDeletionOrUpdateAdapter<PendingScanItem>(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `pending_scan_items` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, PendingScanItem value) {
                stmt.bindLong(1, value.f259id);
            }
        };
        this.__updateAdapterOfPendingScanItem = new EntityDeletionOrUpdateAdapter<PendingScanItem>(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `pending_scan_items` SET `id` = ?,`orderNumber` = ?,`customerName` = ?,`orderDate` = ?,`totalAmount` = ?,`remarks` = ?,`productName` = ?,`specification` = ?,`unit` = ?,`quantity` = ?,`unitPrice` = ?,`amount` = ?,`pieceCount` = ?,`scannedCount` = ?,`remainingCount` = ?,`isCompleted` = ?,`createTime` = ?,`updateTime` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, PendingScanItem pendingScanItem) {
                supportSQLiteStatement.bindLong(1, pendingScanItem.f259id);
                if (pendingScanItem.orderNumber == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, pendingScanItem.orderNumber);
                }
                if (pendingScanItem.customerName == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, pendingScanItem.customerName);
                }
                if (pendingScanItem.orderDate == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, pendingScanItem.orderDate);
                }
                if (pendingScanItem.totalAmount == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, pendingScanItem.totalAmount);
                }
                if (pendingScanItem.remarks == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, pendingScanItem.remarks);
                }
                if (pendingScanItem.productName == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, pendingScanItem.productName);
                }
                if (pendingScanItem.specification == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, pendingScanItem.specification);
                }
                if (pendingScanItem.unit == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, pendingScanItem.unit);
                }
                supportSQLiteStatement.bindLong(10, pendingScanItem.quantity);
                supportSQLiteStatement.bindDouble(11, pendingScanItem.unitPrice);
                supportSQLiteStatement.bindDouble(12, pendingScanItem.amount);
                supportSQLiteStatement.bindLong(13, pendingScanItem.pieceCount);
                supportSQLiteStatement.bindLong(14, pendingScanItem.scannedCount);
                supportSQLiteStatement.bindLong(15, pendingScanItem.remainingCount);
                supportSQLiteStatement.bindLong(16, pendingScanItem.isCompleted ? 1L : 0L);
                supportSQLiteStatement.bindLong(17, pendingScanItem.createTime);
                supportSQLiteStatement.bindLong(18, pendingScanItem.updateTime);
                supportSQLiteStatement.bindLong(19, pendingScanItem.f259id);
            }
        };
        this.__preparedStmtOfDeletePendingScanItemById = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM pending_scan_items WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeletePendingScanItemsByOrderNumber = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM pending_scan_items WHERE orderNumber = ?";
            }
        };
        this.__preparedStmtOfDeleteCompletedItems = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM pending_scan_items WHERE isCompleted = 1";
            }
        };
        this.__preparedStmtOfIncrementScanProgress = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE pending_scan_items SET scannedCount = CASE WHEN scannedCount + ? >= pieceCount THEN pieceCount ELSE scannedCount + ? END, remainingCount = CASE WHEN scannedCount + ? >= pieceCount THEN 0 ELSE pieceCount - (scannedCount + ?) END, isCompleted = CASE WHEN scannedCount + ? >= pieceCount THEN 1 ELSE 0 END, updateTime = ? WHERE orderNumber = ? AND productName = ?";
            }
        };
        this.__preparedStmtOfUpdateScanProgress = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE pending_scan_items SET scannedCount = ?, remainingCount = ?, isCompleted = ?, updateTime = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfRemoveDuplicateItems = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM pending_scan_items WHERE id NOT IN (SELECT MIN(id) FROM pending_scan_items GROUP BY orderNumber, productName)";
            }
        };
        this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.PendingScanDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM pending_scan_items";
            }
        };
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void insertPendingScanItem(final PendingScanItem item) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPendingScanItem.insert(item);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void insertPendingScanItems(final List<PendingScanItem> items) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPendingScanItem.insert(items);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void deletePendingScanItem(final PendingScanItem item) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfPendingScanItem.handle(item);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void updatePendingScanItem(final PendingScanItem item) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfPendingScanItem.handle(item);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void deletePendingScanItemById(final long id) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeletePendingScanItemById.acquire();
        _stmt.bindLong(1, id);
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeletePendingScanItemById.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int deletePendingScanItemsByOrderNumber(final String orderNumber) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeletePendingScanItemsByOrderNumber.acquire();
        if (orderNumber == null) {
            _stmt.bindNull(1);
        } else {
            _stmt.bindString(1, orderNumber);
        }
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeletePendingScanItemsByOrderNumber.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int deleteCompletedItems() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteCompletedItems.acquire();
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteCompletedItems.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int incrementScanProgress(final String orderNumber, final String productName, final int inc, final long updateTime) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfIncrementScanProgress.acquire();
        _stmt.bindLong(1, inc);
        _stmt.bindLong(2, inc);
        _stmt.bindLong(3, inc);
        _stmt.bindLong(4, inc);
        _stmt.bindLong(5, inc);
        _stmt.bindLong(6, updateTime);
        if (orderNumber == null) {
            _stmt.bindNull(7);
        } else {
            _stmt.bindString(7, orderNumber);
        }
        if (productName == null) {
            _stmt.bindNull(8);
        } else {
            _stmt.bindString(8, productName);
        }
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfIncrementScanProgress.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void updateScanProgress(long j, int i, int i2, boolean z, long j2) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateScanProgress.acquire();
        supportSQLiteStatementAcquire.bindLong(1, i);
        supportSQLiteStatementAcquire.bindLong(2, i2);
        supportSQLiteStatementAcquire.bindLong(3, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindLong(4, j2);
        supportSQLiteStatementAcquire.bindLong(5, j);
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateScanProgress.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int removeDuplicateItems() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfRemoveDuplicateItems.acquire();
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfRemoveDuplicateItems.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public void clearAll() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfClearAll.acquire();
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfClearAll.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> getAllPendingScanItems() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items ORDER BY createTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
            try {
                int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                _statement = _statement2;
                try {
                    int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                    int _tmp = _cursorIndexOfRemainingCount;
                    int _cursorIndexOfRemainingCount2 = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                    int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                    int _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime2;
                    int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                    int _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime2;
                    int _cursorIndexOfId = _cursorIndexOfScannedCount;
                    int _cursorIndexOfScannedCount3 = _cursor.getCount();
                    List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount3);
                    while (_cursor.moveToNext()) {
                        PendingScanItem _item = new PendingScanItem();
                        int _cursorIndexOfPieceCount = _cursorIndexOfUpdateTime;
                        List<PendingScanItem> _result2 = _result;
                        _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                            _item.orderNumber = null;
                        } else {
                            _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                        }
                        if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                            _item.customerName = null;
                        } else {
                            _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                            _item.orderDate = null;
                        } else {
                            _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                        }
                        if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                            _item.totalAmount = null;
                        } else {
                            _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                        }
                        if (_cursor.isNull(_cursorIndexOfRemarks)) {
                            _item.remarks = null;
                        } else {
                            _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                        }
                        if (_cursor.isNull(_cursorIndexOfProductName)) {
                            _item.productName = null;
                        } else {
                            _item.productName = _cursor.getString(_cursorIndexOfProductName);
                        }
                        if (_cursor.isNull(_cursorIndexOfSpecification)) {
                            _item.specification = null;
                        } else {
                            _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                        }
                        if (_cursor.isNull(_cursorIndexOfUnit)) {
                            _item.unit = null;
                        } else {
                            _item.unit = _cursor.getString(_cursorIndexOfUnit);
                        }
                        _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                        _item.unitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
                        _item.amount = _cursor.getDouble(_cursorIndexOfAmount);
                        _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount);
                        int _cursorIndexOfScannedCount4 = _cursorIndexOfId;
                        int _cursorIndexOfScannedCount5 = _cursorIndexOfCreateTime;
                        int _cursorIndexOfId2 = _cursor.getInt(_cursorIndexOfScannedCount4);
                        _item.scannedCount = _cursorIndexOfId2;
                        int _cursorIndexOfRemainingCount3 = _tmp;
                        _item.remainingCount = _cursor.getInt(_cursorIndexOfRemainingCount3);
                        int _cursorIndexOfIsCompleted = _cursorIndexOfRemainingCount2;
                        int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                        _item.isCompleted = _tmp2 != 0;
                        int _cursorIndexOfCreateTime3 = _cursorIndexOfScannedCount2;
                        _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                        int _cursorIndexOfUpdateTime3 = _cursorIndexOfUnitPrice2;
                        int _cursorIndexOfUpdateTime4 = _cursorIndexOfUnitPrice;
                        _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                        _result = _result2;
                        _result.add(_item);
                        _tmp = _cursorIndexOfRemainingCount3;
                        _cursorIndexOfUnitPrice = _cursorIndexOfUpdateTime4;
                        _cursorIndexOfRemainingCount2 = _cursorIndexOfIsCompleted;
                        _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime3;
                        _cursorIndexOfUpdateTime = _cursorIndexOfPieceCount;
                        _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime3;
                        _cursorIndexOfCreateTime = _cursorIndexOfScannedCount5;
                        _cursorIndexOfId = _cursorIndexOfScannedCount4;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    th = th;
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                _statement = _statement2;
            }
        } catch (Throwable th3) {
            th = th3;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> getDistinctPendingScanItems() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE id IN (SELECT MIN(id) FROM pending_scan_items GROUP BY orderNumber, productName) ORDER BY createTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
            try {
                int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                _statement = _statement2;
                try {
                    int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                    int _tmp = _cursorIndexOfRemainingCount;
                    int _cursorIndexOfRemainingCount2 = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                    int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                    int _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime2;
                    int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                    int _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime2;
                    int _cursorIndexOfId = _cursorIndexOfScannedCount;
                    int _cursorIndexOfScannedCount3 = _cursor.getCount();
                    List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount3);
                    while (_cursor.moveToNext()) {
                        PendingScanItem _item = new PendingScanItem();
                        int _cursorIndexOfPieceCount = _cursorIndexOfUpdateTime;
                        List<PendingScanItem> _result2 = _result;
                        _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                            _item.orderNumber = null;
                        } else {
                            _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                        }
                        if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                            _item.customerName = null;
                        } else {
                            _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                            _item.orderDate = null;
                        } else {
                            _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                        }
                        if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                            _item.totalAmount = null;
                        } else {
                            _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                        }
                        if (_cursor.isNull(_cursorIndexOfRemarks)) {
                            _item.remarks = null;
                        } else {
                            _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                        }
                        if (_cursor.isNull(_cursorIndexOfProductName)) {
                            _item.productName = null;
                        } else {
                            _item.productName = _cursor.getString(_cursorIndexOfProductName);
                        }
                        if (_cursor.isNull(_cursorIndexOfSpecification)) {
                            _item.specification = null;
                        } else {
                            _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                        }
                        if (_cursor.isNull(_cursorIndexOfUnit)) {
                            _item.unit = null;
                        } else {
                            _item.unit = _cursor.getString(_cursorIndexOfUnit);
                        }
                        _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                        _item.unitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
                        _item.amount = _cursor.getDouble(_cursorIndexOfAmount);
                        _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount);
                        int _cursorIndexOfScannedCount4 = _cursorIndexOfId;
                        int _cursorIndexOfScannedCount5 = _cursorIndexOfCreateTime;
                        int _cursorIndexOfId2 = _cursor.getInt(_cursorIndexOfScannedCount4);
                        _item.scannedCount = _cursorIndexOfId2;
                        int _cursorIndexOfRemainingCount3 = _tmp;
                        _item.remainingCount = _cursor.getInt(_cursorIndexOfRemainingCount3);
                        int _cursorIndexOfIsCompleted = _cursorIndexOfRemainingCount2;
                        int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                        _item.isCompleted = _tmp2 != 0;
                        int _cursorIndexOfCreateTime3 = _cursorIndexOfScannedCount2;
                        _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                        int _cursorIndexOfUpdateTime3 = _cursorIndexOfUnitPrice2;
                        int _cursorIndexOfUpdateTime4 = _cursorIndexOfUnitPrice;
                        _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                        _result = _result2;
                        _result.add(_item);
                        _tmp = _cursorIndexOfRemainingCount3;
                        _cursorIndexOfUnitPrice = _cursorIndexOfUpdateTime4;
                        _cursorIndexOfRemainingCount2 = _cursorIndexOfIsCompleted;
                        _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime3;
                        _cursorIndexOfUpdateTime = _cursorIndexOfPieceCount;
                        _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime3;
                        _cursorIndexOfCreateTime = _cursorIndexOfScannedCount5;
                        _cursorIndexOfId = _cursorIndexOfScannedCount4;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    th = th;
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                _statement = _statement2;
            }
        } catch (Throwable th3) {
            th = th3;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> searchDistinctByKeyword(final String kw) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE id IN (SELECT MIN(id) FROM pending_scan_items WHERE orderNumber LIKE ? OR customerName LIKE ? OR productName LIKE ? GROUP BY orderNumber, productName) ORDER BY createTime DESC", 3);
        if (kw == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, kw);
        }
        if (kw == null) {
            _statement2.bindNull(2);
        } else {
            _statement2.bindString(2, kw);
        }
        if (kw == null) {
            _statement2.bindNull(3);
        } else {
            _statement2.bindString(3, kw);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            try {
                int _cursorIndexOfPieceCount = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
                try {
                    int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                        int _tmp = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                        int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                        int _cursorIndexOfAmount2 = _cursorIndexOfCreateTime2;
                        int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                        int _cursorIndexOfPieceCount2 = _cursorIndexOfUpdateTime2;
                        int _cursorIndexOfId = _cursorIndexOfScannedCount;
                        int _cursorIndexOfScannedCount2 = _cursor.getCount();
                        List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount2);
                        while (_cursor.moveToNext()) {
                            PendingScanItem _item = new PendingScanItem();
                            int _cursorIndexOfPieceCount3 = _cursorIndexOfPieceCount;
                            List<PendingScanItem> _result2 = _result;
                            _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                            if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                                _item.orderNumber = null;
                            } else {
                                _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                            }
                            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                                _item.customerName = null;
                            } else {
                                _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                            }
                            if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                                _item.orderDate = null;
                            } else {
                                _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                            }
                            if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                                _item.totalAmount = null;
                            } else {
                                _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfProductName)) {
                                _item.productName = null;
                            } else {
                                _item.productName = _cursor.getString(_cursorIndexOfProductName);
                            }
                            if (_cursor.isNull(_cursorIndexOfSpecification)) {
                                _item.specification = null;
                            } else {
                                _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                            }
                            if (_cursor.isNull(_cursorIndexOfUnit)) {
                                _item.unit = null;
                            } else {
                                _item.unit = _cursor.getString(_cursorIndexOfUnit);
                            }
                            _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                            _item.unitPrice = _cursor.getDouble(_cursorIndexOfUpdateTime);
                            _item.amount = _cursor.getDouble(_cursorIndexOfAmount);
                            _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount3);
                            int _cursorIndexOfScannedCount3 = _cursorIndexOfId;
                            int _cursorIndexOfScannedCount4 = _cursorIndexOfCreateTime;
                            int _cursorIndexOfId2 = _cursor.getInt(_cursorIndexOfScannedCount3);
                            _item.scannedCount = _cursorIndexOfId2;
                            int _cursorIndexOfRemainingCount = _cursorIndexOfUnitPrice;
                            int _cursorIndexOfRemainingCount2 = _cursorIndexOfUpdateTime;
                            int _cursorIndexOfUnitPrice2 = _cursor.getInt(_cursorIndexOfRemainingCount);
                            _item.remainingCount = _cursorIndexOfUnitPrice2;
                            int _cursorIndexOfIsCompleted = _tmp;
                            int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                            _item.isCompleted = _tmp2 != 0;
                            int _cursorIndexOfCreateTime3 = _cursorIndexOfAmount2;
                            int _cursorIndexOfCreateTime4 = _cursorIndexOfAmount;
                            _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                            int _cursorIndexOfUpdateTime3 = _cursorIndexOfPieceCount2;
                            _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                            _result2.add(_item);
                            _cursorIndexOfPieceCount = _cursorIndexOfPieceCount3;
                            _tmp = _cursorIndexOfIsCompleted;
                            _cursorIndexOfPieceCount2 = _cursorIndexOfUpdateTime3;
                            _cursorIndexOfUpdateTime = _cursorIndexOfRemainingCount2;
                            _cursorIndexOfUnitPrice = _cursorIndexOfRemainingCount;
                            _cursorIndexOfAmount2 = _cursorIndexOfCreateTime3;
                            _cursorIndexOfCreateTime = _cursorIndexOfScannedCount4;
                            _cursorIndexOfId = _cursorIndexOfScannedCount3;
                            _result = _result2;
                            _cursorIndexOfAmount = _cursorIndexOfCreateTime4;
                        }
                        List<PendingScanItem> _result3 = _result;
                        _cursor.close();
                        _statement.release();
                        return _result3;
                    } catch (Throwable th) {
                        th = th;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    _statement = _statement2;
                }
            } catch (Throwable th3) {
                th = th3;
                _statement = _statement2;
            }
        } catch (Throwable th4) {
            th = th4;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> getPendingScanItemsByOrderNumber(final String orderNumber) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE orderNumber = ? ORDER BY createTime ASC", 1);
        if (orderNumber == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, orderNumber);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            try {
                int _cursorIndexOfPieceCount = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
                try {
                    int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                        int _tmp = _cursorIndexOfRemainingCount;
                        int _cursorIndexOfRemainingCount2 = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                        int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                        int _cursorIndexOfAmount2 = _cursorIndexOfCreateTime2;
                        int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                        int _cursorIndexOfId = _cursorIndexOfUpdateTime2;
                        int _cursorIndexOfScannedCount2 = _cursorIndexOfScannedCount;
                        int _cursorIndexOfScannedCount3 = _cursor.getCount();
                        List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount3);
                        while (_cursor.moveToNext()) {
                            PendingScanItem _item = new PendingScanItem();
                            int _cursorIndexOfAmount3 = _cursorIndexOfAmount;
                            int _cursorIndexOfPieceCount2 = _cursorIndexOfPieceCount;
                            _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                            if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                                _item.orderNumber = null;
                            } else {
                                _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                            }
                            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                                _item.customerName = null;
                            } else {
                                _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                            }
                            if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                                _item.orderDate = null;
                            } else {
                                _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                            }
                            if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                                _item.totalAmount = null;
                            } else {
                                _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfProductName)) {
                                _item.productName = null;
                            } else {
                                _item.productName = _cursor.getString(_cursorIndexOfProductName);
                            }
                            if (_cursor.isNull(_cursorIndexOfSpecification)) {
                                _item.specification = null;
                            } else {
                                _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                            }
                            if (_cursor.isNull(_cursorIndexOfUnit)) {
                                _item.unit = null;
                            } else {
                                _item.unit = _cursor.getString(_cursorIndexOfUnit);
                            }
                            _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                            _item.unitPrice = _cursor.getDouble(_cursorIndexOfUpdateTime);
                            int _cursorIndexOfId2 = _cursorIndexOfCreateTime;
                            int _cursorIndexOfAmount4 = _cursorIndexOfUpdateTime;
                            _item.amount = _cursor.getDouble(_cursorIndexOfAmount3);
                            _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount2);
                            int _cursorIndexOfScannedCount4 = _cursorIndexOfScannedCount2;
                            int _cursorIndexOfPieceCount3 = _cursor.getInt(_cursorIndexOfScannedCount4);
                            _item.scannedCount = _cursorIndexOfPieceCount3;
                            _cursorIndexOfScannedCount2 = _cursorIndexOfScannedCount4;
                            int _cursorIndexOfRemainingCount3 = _tmp;
                            int _cursorIndexOfScannedCount5 = _cursor.getInt(_cursorIndexOfRemainingCount3);
                            _item.remainingCount = _cursorIndexOfScannedCount5;
                            int _cursorIndexOfIsCompleted = _cursorIndexOfRemainingCount2;
                            int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                            _item.isCompleted = _tmp2 != 0;
                            int _cursorIndexOfCreateTime3 = _cursorIndexOfAmount2;
                            _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                            int _cursorIndexOfUpdateTime3 = _cursorIndexOfId;
                            _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                            _result.add(_item);
                            _tmp = _cursorIndexOfRemainingCount3;
                            _cursorIndexOfAmount = _cursorIndexOfAmount3;
                            _cursorIndexOfPieceCount = _cursorIndexOfPieceCount2;
                            _cursorIndexOfRemainingCount2 = _cursorIndexOfIsCompleted;
                            _cursorIndexOfAmount2 = _cursorIndexOfCreateTime3;
                            _cursorIndexOfCreateTime = _cursorIndexOfId2;
                            _cursorIndexOfId = _cursorIndexOfUpdateTime3;
                            _cursorIndexOfUpdateTime = _cursorIndexOfAmount4;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    _statement = _statement2;
                }
            } catch (Throwable th3) {
                th = th3;
                _statement = _statement2;
            }
        } catch (Throwable th4) {
            th = th4;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> getIncompleteItems() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE isCompleted = 0 ORDER BY createTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
            try {
                int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                _statement = _statement2;
                try {
                    int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                    int _tmp = _cursorIndexOfRemainingCount;
                    int _cursorIndexOfRemainingCount2 = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                    int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                    int _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime2;
                    int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                    int _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime2;
                    int _cursorIndexOfId = _cursorIndexOfScannedCount;
                    int _cursorIndexOfScannedCount3 = _cursor.getCount();
                    List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount3);
                    while (_cursor.moveToNext()) {
                        PendingScanItem _item = new PendingScanItem();
                        int _cursorIndexOfPieceCount = _cursorIndexOfUpdateTime;
                        List<PendingScanItem> _result2 = _result;
                        _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                            _item.orderNumber = null;
                        } else {
                            _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                        }
                        if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                            _item.customerName = null;
                        } else {
                            _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                            _item.orderDate = null;
                        } else {
                            _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                        }
                        if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                            _item.totalAmount = null;
                        } else {
                            _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                        }
                        if (_cursor.isNull(_cursorIndexOfRemarks)) {
                            _item.remarks = null;
                        } else {
                            _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                        }
                        if (_cursor.isNull(_cursorIndexOfProductName)) {
                            _item.productName = null;
                        } else {
                            _item.productName = _cursor.getString(_cursorIndexOfProductName);
                        }
                        if (_cursor.isNull(_cursorIndexOfSpecification)) {
                            _item.specification = null;
                        } else {
                            _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                        }
                        if (_cursor.isNull(_cursorIndexOfUnit)) {
                            _item.unit = null;
                        } else {
                            _item.unit = _cursor.getString(_cursorIndexOfUnit);
                        }
                        _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                        _item.unitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
                        _item.amount = _cursor.getDouble(_cursorIndexOfAmount);
                        _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount);
                        int _cursorIndexOfScannedCount4 = _cursorIndexOfId;
                        int _cursorIndexOfScannedCount5 = _cursorIndexOfCreateTime;
                        int _cursorIndexOfId2 = _cursor.getInt(_cursorIndexOfScannedCount4);
                        _item.scannedCount = _cursorIndexOfId2;
                        int _cursorIndexOfRemainingCount3 = _tmp;
                        _item.remainingCount = _cursor.getInt(_cursorIndexOfRemainingCount3);
                        int _cursorIndexOfIsCompleted = _cursorIndexOfRemainingCount2;
                        int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                        _item.isCompleted = _tmp2 != 0;
                        int _cursorIndexOfCreateTime3 = _cursorIndexOfScannedCount2;
                        _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                        int _cursorIndexOfUpdateTime3 = _cursorIndexOfUnitPrice2;
                        int _cursorIndexOfUpdateTime4 = _cursorIndexOfUnitPrice;
                        _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                        _result = _result2;
                        _result.add(_item);
                        _tmp = _cursorIndexOfRemainingCount3;
                        _cursorIndexOfUnitPrice = _cursorIndexOfUpdateTime4;
                        _cursorIndexOfRemainingCount2 = _cursorIndexOfIsCompleted;
                        _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime3;
                        _cursorIndexOfUpdateTime = _cursorIndexOfPieceCount;
                        _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime3;
                        _cursorIndexOfCreateTime = _cursorIndexOfScannedCount5;
                        _cursorIndexOfId = _cursorIndexOfScannedCount4;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    th = th;
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                _statement = _statement2;
            }
        } catch (Throwable th3) {
            th = th3;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<PendingScanItem> getCompletedItems() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE isCompleted = 1 ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
            int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
            int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
            try {
                int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                _statement = _statement2;
                try {
                    int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                    int _tmp = _cursorIndexOfRemainingCount;
                    int _cursorIndexOfRemainingCount2 = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                    int _cursorIndexOfCreateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                    int _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime2;
                    int _cursorIndexOfUpdateTime2 = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                    int _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime2;
                    int _cursorIndexOfId = _cursorIndexOfScannedCount;
                    int _cursorIndexOfScannedCount3 = _cursor.getCount();
                    List<PendingScanItem> _result = new ArrayList<>(_cursorIndexOfScannedCount3);
                    while (_cursor.moveToNext()) {
                        PendingScanItem _item = new PendingScanItem();
                        int _cursorIndexOfPieceCount = _cursorIndexOfUpdateTime;
                        List<PendingScanItem> _result2 = _result;
                        _item.f259id = _cursor.getLong(_cursorIndexOfCreateTime);
                        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                            _item.orderNumber = null;
                        } else {
                            _item.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                        }
                        if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                            _item.customerName = null;
                        } else {
                            _item.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                            _item.orderDate = null;
                        } else {
                            _item.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                        }
                        if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                            _item.totalAmount = null;
                        } else {
                            _item.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                        }
                        if (_cursor.isNull(_cursorIndexOfRemarks)) {
                            _item.remarks = null;
                        } else {
                            _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                        }
                        if (_cursor.isNull(_cursorIndexOfProductName)) {
                            _item.productName = null;
                        } else {
                            _item.productName = _cursor.getString(_cursorIndexOfProductName);
                        }
                        if (_cursor.isNull(_cursorIndexOfSpecification)) {
                            _item.specification = null;
                        } else {
                            _item.specification = _cursor.getString(_cursorIndexOfSpecification);
                        }
                        if (_cursor.isNull(_cursorIndexOfUnit)) {
                            _item.unit = null;
                        } else {
                            _item.unit = _cursor.getString(_cursorIndexOfUnit);
                        }
                        _item.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                        _item.unitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
                        _item.amount = _cursor.getDouble(_cursorIndexOfAmount);
                        _item.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount);
                        int _cursorIndexOfScannedCount4 = _cursorIndexOfId;
                        int _cursorIndexOfScannedCount5 = _cursorIndexOfCreateTime;
                        int _cursorIndexOfId2 = _cursor.getInt(_cursorIndexOfScannedCount4);
                        _item.scannedCount = _cursorIndexOfId2;
                        int _cursorIndexOfRemainingCount3 = _tmp;
                        _item.remainingCount = _cursor.getInt(_cursorIndexOfRemainingCount3);
                        int _cursorIndexOfIsCompleted = _cursorIndexOfRemainingCount2;
                        int _tmp2 = _cursor.getInt(_cursorIndexOfIsCompleted);
                        _item.isCompleted = _tmp2 != 0;
                        int _cursorIndexOfCreateTime3 = _cursorIndexOfScannedCount2;
                        _item.createTime = _cursor.getLong(_cursorIndexOfCreateTime3);
                        int _cursorIndexOfUpdateTime3 = _cursorIndexOfUnitPrice2;
                        int _cursorIndexOfUpdateTime4 = _cursorIndexOfUnitPrice;
                        _item.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime3);
                        _result = _result2;
                        _result.add(_item);
                        _tmp = _cursorIndexOfRemainingCount3;
                        _cursorIndexOfUnitPrice = _cursorIndexOfUpdateTime4;
                        _cursorIndexOfRemainingCount2 = _cursorIndexOfIsCompleted;
                        _cursorIndexOfUnitPrice2 = _cursorIndexOfUpdateTime3;
                        _cursorIndexOfUpdateTime = _cursorIndexOfPieceCount;
                        _cursorIndexOfScannedCount2 = _cursorIndexOfCreateTime3;
                        _cursorIndexOfCreateTime = _cursorIndexOfScannedCount5;
                        _cursorIndexOfId = _cursorIndexOfScannedCount4;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    th = th;
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                _statement = _statement2;
            }
        } catch (Throwable th3) {
            th = th3;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public PendingScanItem getPendingScanItemById(final long id) throws Throwable {
        RoomSQLiteQuery _statement;
        PendingScanItem _result;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM pending_scan_items WHERE id = ?", 1);
        _statement2.bindLong(1, id);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
            int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
            int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
            int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
            int _cursorIndexOfSpecification = CursorUtil.getColumnIndexOrThrow(_cursor, "specification");
            int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
            int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
            try {
                int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
                try {
                    int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
                    int _cursorIndexOfPieceCount = CursorUtil.getColumnIndexOrThrow(_cursor, "pieceCount");
                    int _cursorIndexOfScannedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "scannedCount");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfRemainingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingCount");
                        int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
                        int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
                        int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
                        if (_cursor.moveToFirst()) {
                            PendingScanItem _result2 = new PendingScanItem();
                            _result2.f259id = _cursor.getLong(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
                                _result2.orderNumber = null;
                            } else {
                                _result2.orderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
                            }
                            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
                                _result2.customerName = null;
                            } else {
                                _result2.customerName = _cursor.getString(_cursorIndexOfCustomerName);
                            }
                            if (_cursor.isNull(_cursorIndexOfOrderDate)) {
                                _result2.orderDate = null;
                            } else {
                                _result2.orderDate = _cursor.getString(_cursorIndexOfOrderDate);
                            }
                            if (_cursor.isNull(_cursorIndexOfTotalAmount)) {
                                _result2.totalAmount = null;
                            } else {
                                _result2.totalAmount = _cursor.getString(_cursorIndexOfTotalAmount);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _result2.remarks = null;
                            } else {
                                _result2.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfProductName)) {
                                _result2.productName = null;
                            } else {
                                _result2.productName = _cursor.getString(_cursorIndexOfProductName);
                            }
                            if (_cursor.isNull(_cursorIndexOfSpecification)) {
                                _result2.specification = null;
                            } else {
                                _result2.specification = _cursor.getString(_cursorIndexOfSpecification);
                            }
                            if (_cursor.isNull(_cursorIndexOfUnit)) {
                                _result2.unit = null;
                            } else {
                                _result2.unit = _cursor.getString(_cursorIndexOfUnit);
                            }
                            _result2.quantity = _cursor.getInt(_cursorIndexOfQuantity);
                            _result2.unitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
                            _result2.amount = _cursor.getDouble(_cursorIndexOfAmount);
                            _result2.pieceCount = _cursor.getInt(_cursorIndexOfPieceCount);
                            int _cursorIndexOfQuantity2 = _cursor.getInt(_cursorIndexOfScannedCount);
                            _result2.scannedCount = _cursorIndexOfQuantity2;
                            int _cursorIndexOfUnitPrice2 = _cursor.getInt(_cursorIndexOfRemainingCount);
                            _result2.remainingCount = _cursorIndexOfUnitPrice2;
                            int _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
                            _result2.isCompleted = _tmp != 0;
                            _result2.createTime = _cursor.getLong(_cursorIndexOfCreateTime);
                            _result2.updateTime = _cursor.getLong(_cursorIndexOfUpdateTime);
                            _result = _result2;
                        } else {
                            _result = null;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    _statement = _statement2;
                }
            } catch (Throwable th3) {
                th = th3;
                _statement = _statement2;
            }
        } catch (Throwable th4) {
            th = th4;
            _statement = _statement2;
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int getOrderItemCount(final String orderNumber) {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM pending_scan_items WHERE orderNumber = ?", 1);
        if (orderNumber == null) {
            _statement.bindNull(1);
        } else {
            _statement.bindString(1, orderNumber);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getInt(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int getOrderCompletedCount(final String orderNumber) {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM pending_scan_items WHERE orderNumber = ? AND isCompleted = 1", 1);
        if (orderNumber == null) {
            _statement.bindNull(1);
        } else {
            _statement.bindString(1, orderNumber);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getInt(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public List<String> getAllOrderNumbers() {
        String _item;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT DISTINCT orderNumber FROM pending_scan_items ORDER BY createTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            List<String> _result = new ArrayList<>(_cursor.getCount());
            while (_cursor.moveToNext()) {
                if (_cursor.isNull(0)) {
                    _item = null;
                } else {
                    _item = _cursor.getString(0);
                }
                _result.add(_item);
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int getTotalItemCount() {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM pending_scan_items", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getInt(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int getIncompleteItemCount() {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM pending_scan_items WHERE isCompleted = 0", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getInt(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.PendingScanDao
    public int getCompletedItemCount() {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM pending_scan_items WHERE isCompleted = 1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getInt(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
