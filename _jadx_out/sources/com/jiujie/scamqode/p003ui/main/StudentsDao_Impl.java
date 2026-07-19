package com.jiujie.scamqode.p003ui.main;

import android.database.Cursor;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p001db.SupportSQLiteStatement;
import com.jiujie.scamqode.ClockInModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class StudentsDao_Impl implements StudentsDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<BasicInfo> __insertionAdapterOfBasicInfo;
    private final EntityInsertionAdapter<ClockInModel> __insertionAdapterOfClockInModel;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final SharedSQLiteStatement __preparedStmtOfDeleteClockInData;
    private final SharedSQLiteStatement __preparedStmtOfDeleteDataBeforeTime;
    private final SharedSQLiteStatement __preparedStmtOfDeleteOldData;
    private final SharedSQLiteStatement __preparedStmtOfUpdateReserved1ById;
    private final EntityDeletionOrUpdateAdapter<BasicInfo> __updateAdapterOfBasicInfo;
    private final EntityDeletionOrUpdateAdapter<ClockInModel> __updateAdapterOfClockInModel;

    public StudentsDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfBasicInfo = new EntityInsertionAdapter<BasicInfo>(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `basicInfo` (`id`,`emgCode`,`isvCode`,`isvOwnerCode`,`remarks`,`barCode`,`threeSortCode`,`commodityName`,`commoditySize`,`commodityLong`,`commodityWide`,`commodityHigh`,`commodityWeight`,`commodityBrand`,`commodityMeasurement`,`commoditySpecifications`,`commodityPeriod`,`commodityYear`,`commodityPrice`,`commodityWay`,`commodityPacking`,`commoditySeason`,`commodityType`,`commodityRemarks`,`reserved1`,`reserved2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, BasicInfo value) {
                stmt.bindLong(1, value.f258id);
                if (value.emgCode == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.emgCode);
                }
                if (value.isvCode == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.isvCode);
                }
                if (value.isvOwnerCode == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.isvOwnerCode);
                }
                if (value.remarks == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.remarks);
                }
                if (value.barCode == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.barCode);
                }
                if (value.threeSortCode == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.threeSortCode);
                }
                if (value.commodityName == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.commodityName);
                }
                if (value.commoditySize == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.commoditySize);
                }
                if (value.commodityLong == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.commodityLong);
                }
                if (value.commodityWide == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.commodityWide);
                }
                if (value.commodityHigh == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.commodityHigh);
                }
                if (value.commodityWeight == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.commodityWeight);
                }
                if (value.commodityBrand == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.commodityBrand);
                }
                if (value.commodityMeasurement == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.commodityMeasurement);
                }
                if (value.commoditySpecifications == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.commoditySpecifications);
                }
                if (value.commodityPeriod == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.commodityPeriod);
                }
                if (value.commodityYear == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.commodityYear);
                }
                if (value.commodityPrice == null) {
                    stmt.bindNull(19);
                } else {
                    stmt.bindString(19, value.commodityPrice);
                }
                if (value.commodityWay == null) {
                    stmt.bindNull(20);
                } else {
                    stmt.bindString(20, value.commodityWay);
                }
                if (value.commodityPacking == null) {
                    stmt.bindNull(21);
                } else {
                    stmt.bindString(21, value.commodityPacking);
                }
                if (value.commoditySeason == null) {
                    stmt.bindNull(22);
                } else {
                    stmt.bindString(22, value.commoditySeason);
                }
                if (value.commodityType == null) {
                    stmt.bindNull(23);
                } else {
                    stmt.bindString(23, value.commodityType);
                }
                if (value.commodityRemarks == null) {
                    stmt.bindNull(24);
                } else {
                    stmt.bindString(24, value.commodityRemarks);
                }
                if (value.reserved1 == null) {
                    stmt.bindNull(25);
                } else {
                    stmt.bindString(25, value.reserved1);
                }
                if (value.reserved2 == null) {
                    stmt.bindNull(26);
                } else {
                    stmt.bindString(26, value.reserved2);
                }
            }
        };
        this.__insertionAdapterOfClockInModel = new EntityInsertionAdapter<ClockInModel>(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `ClockInModel` (`id`,`duration`,`reserve1`,`reserve2`,`reserve3`,`reserve4`,`reserve5`,`reserve6`,`reserve7`,`reserve8`,`reserve9`,`reserve10`,`reserve11`,`reserve12`,`reserve13`,`reserve14`,`reserve15`,`reserve16`,`reserve17`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, ClockInModel value) {
                stmt.bindLong(1, value.f223id);
                if (value.duration == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.duration);
                }
                if (value.reserve1 == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.reserve1);
                }
                if (value.reserve2 == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.reserve2);
                }
                if (value.reserve3 == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.reserve3);
                }
                if (value.reserve4 == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.reserve4);
                }
                if (value.reserve5 == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.reserve5);
                }
                if (value.reserve6 == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.reserve6);
                }
                if (value.reserve7 == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.reserve7);
                }
                if (value.reserve8 == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.reserve8);
                }
                if (value.reserve9 == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.reserve9);
                }
                if (value.reserve10 == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.reserve10);
                }
                if (value.reserve11 == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.reserve11);
                }
                if (value.reserve12 == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.reserve12);
                }
                if (value.reserve13 == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.reserve13);
                }
                if (value.reserve14 == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.reserve14);
                }
                if (value.reserve15 == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.reserve15);
                }
                if (value.reserve16 == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.reserve16);
                }
                if (value.reserve17 == null) {
                    stmt.bindNull(19);
                } else {
                    stmt.bindString(19, value.reserve17);
                }
            }
        };
        this.__updateAdapterOfBasicInfo = new EntityDeletionOrUpdateAdapter<BasicInfo>(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `basicInfo` SET `id` = ?,`emgCode` = ?,`isvCode` = ?,`isvOwnerCode` = ?,`remarks` = ?,`barCode` = ?,`threeSortCode` = ?,`commodityName` = ?,`commoditySize` = ?,`commodityLong` = ?,`commodityWide` = ?,`commodityHigh` = ?,`commodityWeight` = ?,`commodityBrand` = ?,`commodityMeasurement` = ?,`commoditySpecifications` = ?,`commodityPeriod` = ?,`commodityYear` = ?,`commodityPrice` = ?,`commodityWay` = ?,`commodityPacking` = ?,`commoditySeason` = ?,`commodityType` = ?,`commodityRemarks` = ?,`reserved1` = ?,`reserved2` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, BasicInfo value) {
                stmt.bindLong(1, value.f258id);
                if (value.emgCode == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.emgCode);
                }
                if (value.isvCode == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.isvCode);
                }
                if (value.isvOwnerCode == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.isvOwnerCode);
                }
                if (value.remarks == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.remarks);
                }
                if (value.barCode == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.barCode);
                }
                if (value.threeSortCode == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.threeSortCode);
                }
                if (value.commodityName == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.commodityName);
                }
                if (value.commoditySize == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.commoditySize);
                }
                if (value.commodityLong == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.commodityLong);
                }
                if (value.commodityWide == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.commodityWide);
                }
                if (value.commodityHigh == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.commodityHigh);
                }
                if (value.commodityWeight == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.commodityWeight);
                }
                if (value.commodityBrand == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.commodityBrand);
                }
                if (value.commodityMeasurement == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.commodityMeasurement);
                }
                if (value.commoditySpecifications == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.commoditySpecifications);
                }
                if (value.commodityPeriod == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.commodityPeriod);
                }
                if (value.commodityYear == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.commodityYear);
                }
                if (value.commodityPrice == null) {
                    stmt.bindNull(19);
                } else {
                    stmt.bindString(19, value.commodityPrice);
                }
                if (value.commodityWay == null) {
                    stmt.bindNull(20);
                } else {
                    stmt.bindString(20, value.commodityWay);
                }
                if (value.commodityPacking == null) {
                    stmt.bindNull(21);
                } else {
                    stmt.bindString(21, value.commodityPacking);
                }
                if (value.commoditySeason == null) {
                    stmt.bindNull(22);
                } else {
                    stmt.bindString(22, value.commoditySeason);
                }
                if (value.commodityType == null) {
                    stmt.bindNull(23);
                } else {
                    stmt.bindString(23, value.commodityType);
                }
                if (value.commodityRemarks == null) {
                    stmt.bindNull(24);
                } else {
                    stmt.bindString(24, value.commodityRemarks);
                }
                if (value.reserved1 == null) {
                    stmt.bindNull(25);
                } else {
                    stmt.bindString(25, value.reserved1);
                }
                if (value.reserved2 == null) {
                    stmt.bindNull(26);
                } else {
                    stmt.bindString(26, value.reserved2);
                }
                stmt.bindLong(27, value.f258id);
            }
        };
        this.__updateAdapterOfClockInModel = new EntityDeletionOrUpdateAdapter<ClockInModel>(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `ClockInModel` SET `id` = ?,`duration` = ?,`reserve1` = ?,`reserve2` = ?,`reserve3` = ?,`reserve4` = ?,`reserve5` = ?,`reserve6` = ?,`reserve7` = ?,`reserve8` = ?,`reserve9` = ?,`reserve10` = ?,`reserve11` = ?,`reserve12` = ?,`reserve13` = ?,`reserve14` = ?,`reserve15` = ?,`reserve16` = ?,`reserve17` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, ClockInModel value) {
                stmt.bindLong(1, value.f223id);
                if (value.duration == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.duration);
                }
                if (value.reserve1 == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.reserve1);
                }
                if (value.reserve2 == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.reserve2);
                }
                if (value.reserve3 == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.reserve3);
                }
                if (value.reserve4 == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.reserve4);
                }
                if (value.reserve5 == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.reserve5);
                }
                if (value.reserve6 == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.reserve6);
                }
                if (value.reserve7 == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.reserve7);
                }
                if (value.reserve8 == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.reserve8);
                }
                if (value.reserve9 == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.reserve9);
                }
                if (value.reserve10 == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.reserve10);
                }
                if (value.reserve11 == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.reserve11);
                }
                if (value.reserve12 == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.reserve12);
                }
                if (value.reserve13 == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.reserve13);
                }
                if (value.reserve14 == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.reserve14);
                }
                if (value.reserve15 == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.reserve15);
                }
                if (value.reserve16 == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.reserve16);
                }
                if (value.reserve17 == null) {
                    stmt.bindNull(19);
                } else {
                    stmt.bindString(19, value.reserve17);
                }
                stmt.bindLong(20, value.f223id);
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE  FROM basicInfo WHERE id >?";
            }
        };
        this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE  FROM basicInfo WHERE id =?";
            }
        };
        this.__preparedStmtOfUpdateReserved1ById = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE basicInfo SET reserved1 = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteClockInData = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE  FROM ClockInModel where id not like 0";
            }
        };
        this.__preparedStmtOfDeleteOldData = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM basicInfo WHERE id NOT IN (SELECT id FROM basicInfo ORDER BY id DESC LIMIT ?)";
            }
        };
        this.__preparedStmtOfDeleteDataBeforeTime = new SharedSQLiteStatement(__db) { // from class: com.jiujie.scamqode.ui.main.StudentsDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM basicInfo WHERE CAST(reserved1 AS INTEGER) < ?";
            }
        };
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void insertBasicInfo(final BasicInfo basicInfo) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBasicInfo.insert(basicInfo);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void insertUsuallyInfoAndMore(final BasicInfo basicInfo, final List<BasicInfo> basicInfos) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBasicInfo.insert(basicInfo);
            this.__insertionAdapterOfBasicInfo.insert(basicInfos);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void insertClockInModel(final ClockInModel clockInModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfClockInModel.insert(clockInModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void updateBasicInfo(final BasicInfo... basicInfos) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfBasicInfo.handleMultiple(basicInfos);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void updateMoods(final ClockInModel... clockInModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfClockInModel.handleMultiple(clockInModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void deleteAll(final int m) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteAll.acquire();
        _stmt.bindLong(1, m);
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void deleteById(final int m) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteById.acquire();
        _stmt.bindLong(1, m);
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteById.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void updateReserved1ById(final int id, final String reserved1) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfUpdateReserved1ById.acquire();
        if (reserved1 == null) {
            _stmt.bindNull(1);
        } else {
            _stmt.bindString(1, reserved1);
        }
        _stmt.bindLong(2, id);
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateReserved1ById.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public void deleteClockInData() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteClockInData.acquire();
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteClockInData.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int deleteOldData(final int keepCount) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteOldData.acquire();
        _stmt.bindLong(1, keepCount);
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldData.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int deleteDataBeforeTime(final long cutoffTime) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement _stmt = this.__preparedStmtOfDeleteDataBeforeTime.acquire();
        _stmt.bindLong(1, cutoffTime);
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteDataBeforeTime.release(_stmt);
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getAllUsuallyInfo() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
            try {
                int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                _statement = _statement2;
                try {
                    int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                    int _cursorIndexOfCommodityWeight = _cursorIndexOfCommodityMeasurement;
                    int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                    int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                    int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                    int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                    int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                    int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                    int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                    int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                    int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                    int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                    int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                    int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                    int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                    int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                    int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                    int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                    int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                    int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                    int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                    int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                    int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                    int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                    int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                    int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                    List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                    while (_cursor.moveToNext()) {
                        BasicInfo _item = new BasicInfo();
                        List<BasicInfo> _result2 = _result;
                        _item.f258id = _cursor.getInt(_cursorIndexOfId);
                        if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                            _item.emgCode = null;
                        } else {
                            _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                        }
                        if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                            _item.isvCode = null;
                        } else {
                            _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                        }
                        if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                            _item.isvOwnerCode = null;
                        } else {
                            _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                        }
                        if (_cursor.isNull(_cursorIndexOfRemarks)) {
                            _item.remarks = null;
                        } else {
                            _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                        }
                        if (_cursor.isNull(_cursorIndexOfBarCode)) {
                            _item.barCode = null;
                        } else {
                            _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                        }
                        if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                            _item.threeSortCode = null;
                        } else {
                            _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                        }
                        if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                            _item.commodityName = null;
                        } else {
                            _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                        }
                        if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                            _item.commoditySize = null;
                        } else {
                            _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                        }
                        if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                            _item.commodityLong = null;
                        } else {
                            _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                        }
                        if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                            _item.commodityWide = null;
                        } else {
                            _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                        }
                        if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                            _item.commodityHigh = null;
                        } else {
                            _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserved2)) {
                            _item.commodityWeight = null;
                        } else {
                            _item.commodityWeight = _cursor.getString(_cursorIndexOfReserved2);
                        }
                        int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                        if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                            _item.commodityBrand = null;
                        } else {
                            _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                        }
                        int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityWeight;
                        if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                            _item.commodityMeasurement = null;
                        } else {
                            _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                        }
                        int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                        if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                            _item.commoditySpecifications = null;
                        } else {
                            _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                        }
                        int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                        if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                            _item.commodityPeriod = null;
                        } else {
                            _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                        }
                        int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                        if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                            _item.commodityYear = null;
                        } else {
                            _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                        }
                        int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                        if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                            _item.commodityPrice = null;
                        } else {
                            _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                        }
                        int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                        if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                            _item.commodityWay = null;
                        } else {
                            _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                        }
                        int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                        if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                            _item.commodityPacking = null;
                        } else {
                            _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                        }
                        int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                        if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                            _item.commoditySeason = null;
                        } else {
                            _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                        }
                        int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                        if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                            _item.commodityType = null;
                        } else {
                            _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                        }
                        int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                        if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                            _item.commodityRemarks = null;
                        } else {
                            _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                        }
                        int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                        if (_cursor.isNull(_cursorIndexOfReserved5)) {
                            _item.reserved1 = null;
                        } else {
                            _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                        }
                        int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                        if (_cursor.isNull(_cursorIndexOfReserved6)) {
                            _item.reserved2 = null;
                        } else {
                            _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                        }
                        _result2.add(_item);
                        _result = _result2;
                        _cursorIndexOfId = _cursorIndexOfId;
                        _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                        _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                        _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                        _cursorIndexOfCommodityWeight = _cursorIndexOfCommodityMeasurement3;
                        _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                        _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                        _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                        _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                        _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                        _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                        _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                        _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                        _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                        _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                    }
                    List<BasicInfo> _result3 = _result;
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
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo getById(final int id) throws Throwable {
        RoomSQLiteQuery _statement;
        BasicInfo _result;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE id = ? LIMIT 1", 1);
        _statement2.bindLong(1, id);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            try {
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        if (_cursor.moveToFirst()) {
                            BasicInfo _result2 = new BasicInfo();
                            _result2.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _result2.emgCode = null;
                            } else {
                                _result2.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _result2.isvCode = null;
                            } else {
                                _result2.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _result2.isvOwnerCode = null;
                            } else {
                                _result2.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _result2.remarks = null;
                            } else {
                                _result2.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _result2.barCode = null;
                            } else {
                                _result2.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _result2.threeSortCode = null;
                            } else {
                                _result2.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _result2.commodityName = null;
                            } else {
                                _result2.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _result2.commoditySize = null;
                            } else {
                                _result2.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _result2.commodityLong = null;
                            } else {
                                _result2.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _result2.commodityWide = null;
                            } else {
                                _result2.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _result2.commodityHigh = null;
                            } else {
                                _result2.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _result2.commodityWeight = null;
                            } else {
                                _result2.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _result2.commodityBrand = null;
                            } else {
                                _result2.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _result2.commodityMeasurement = null;
                            } else {
                                _result2.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications)) {
                                _result2.commoditySpecifications = null;
                            } else {
                                _result2.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod)) {
                                _result2.commodityPeriod = null;
                            } else {
                                _result2.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityYear)) {
                                _result2.commodityYear = null;
                            } else {
                                _result2.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice)) {
                                _result2.commodityPrice = null;
                            } else {
                                _result2.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWay)) {
                                _result2.commodityWay = null;
                            } else {
                                _result2.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking)) {
                                _result2.commodityPacking = null;
                            } else {
                                _result2.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason)) {
                                _result2.commoditySeason = null;
                            } else {
                                _result2.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityType)) {
                                _result2.commodityType = null;
                            } else {
                                _result2.commodityType = _cursor.getString(_cursorIndexOfCommodityType);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks)) {
                                _result2.commodityRemarks = null;
                            } else {
                                _result2.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved1)) {
                                _result2.reserved1 = null;
                            } else {
                                _result2.reserved1 = _cursor.getString(_cursorIndexOfReserved1);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _result2.reserved2 = null;
                            } else {
                                _result2.reserved2 = _cursor.getString(_cursorIndexOfReserved2);
                            }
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getByReserved1Status(final String statusSuffix) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE reserved1 LIKE '%' || ? || '%' ORDER BY id DESC", 1);
        if (statusSuffix == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, statusSuffix);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo[] getUsuallyInfoByName(final String infoName) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE commodityName LIKE?", 1);
        if (infoName == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, infoName);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfReserved5 = _cursor.getCount();
                        BasicInfo[] _result = new BasicInfo[_cursorIndexOfReserved5];
                        int _index = 0;
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            BasicInfo[] _result2 = _result;
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            int _cursorIndexOfCommodityMeasurement = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityHigh2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            int _cursorIndexOfReserved7 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved7)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved7);
                            }
                            _result2[_index] = _item;
                            _index++;
                            _cursorIndexOfCommodityHigh = _cursorIndexOfCommodityHigh;
                            _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved6;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved7;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                            _result = _result2;
                        }
                        BasicInfo[] _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo[] getAllUsuallyInfoByNameLike(final String infoName) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE commodityName LIKE '%' ||? || '%'", 1);
        if (infoName == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, infoName);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfReserved5 = _cursor.getCount();
                        BasicInfo[] _result = new BasicInfo[_cursorIndexOfReserved5];
                        int _index = 0;
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            BasicInfo[] _result2 = _result;
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            int _cursorIndexOfCommodityMeasurement = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityHigh2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            int _cursorIndexOfReserved7 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved7)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved7);
                            }
                            _result2[_index] = _item;
                            _index++;
                            _cursorIndexOfCommodityHigh = _cursorIndexOfCommodityHigh;
                            _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved6;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved7;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                            _result = _result2;
                        }
                        BasicInfo[] _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo[] getUsuallyInfoByNameLike(final String infoName, final String speciesName) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE commodityName LIKE '%' ||? || '%' and commodityName LIKE?", 2);
        if (infoName == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, infoName);
        }
        if (speciesName == null) {
            _statement2.bindNull(2);
        } else {
            _statement2.bindString(2, speciesName);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityWide2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfReserved5 = _cursor.getCount();
                        BasicInfo[] _result = new BasicInfo[_cursorIndexOfReserved5];
                        int _index = 0;
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            BasicInfo[] _result2 = _result;
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            int _cursorIndexOfCommodityMeasurement = _cursorIndexOfCommodityLong;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityWide2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            int _cursorIndexOfReserved7 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved7)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved7);
                            }
                            _result2[_index] = _item;
                            _index++;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityWide;
                            _cursorIndexOfCommodityWide2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved6;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved7;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityLong = _cursorIndexOfCommodityMeasurement;
                            _result = _result2;
                        }
                        BasicInfo[] _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo[] getUsuallySpeciesByName(final String speciesName) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE commodityName LIKE?", 1);
        if (speciesName == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, speciesName);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfReserved5 = _cursor.getCount();
                        BasicInfo[] _result = new BasicInfo[_cursorIndexOfReserved5];
                        int _index = 0;
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            BasicInfo[] _result2 = _result;
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            int _cursorIndexOfCommodityMeasurement = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityHigh2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            int _cursorIndexOfReserved7 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved7)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved7);
                            }
                            _result2[_index] = _item;
                            _index++;
                            _cursorIndexOfCommodityHigh = _cursorIndexOfCommodityHigh;
                            _cursorIndexOfCommodityHigh2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved6;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved7;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                            _result = _result2;
                        }
                        BasicInfo[] _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<String> getUsuallySpecies() {
        String _item;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT commodityName FROM basicInfo GROUP BY commodityName", 0);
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<ClockInModel> getAllClockInModel() throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM ClockInModel order by id desc", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfReserve17 = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, TypedValues.TransitionType.S_DURATION);
            int _cursorIndexOfReserve1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve1");
            int _cursorIndexOfReserve2 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve2");
            int _cursorIndexOfReserve3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve3");
            int _cursorIndexOfReserve4 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve4");
            int _cursorIndexOfReserve5 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve5");
            int _cursorIndexOfReserve6 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve6");
            int _cursorIndexOfReserve7 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve7");
            int _cursorIndexOfReserve8 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve8");
            int _cursorIndexOfReserve9 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve9");
            int _cursorIndexOfReserve10 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve10");
            int _cursorIndexOfReserve11 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve11");
            try {
                int _cursorIndexOfReserve12 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve12");
                _statement = _statement2;
                try {
                    int _cursorIndexOfReserve13 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve13");
                    int _cursorIndexOfReserve14 = _cursorIndexOfReserve13;
                    int _cursorIndexOfReserve15 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve14");
                    int _cursorIndexOfReserve16 = _cursorIndexOfReserve15;
                    int _cursorIndexOfReserve18 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve15");
                    int _cursorIndexOfReserve19 = _cursorIndexOfReserve18;
                    int _cursorIndexOfReserve110 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve16");
                    int _cursorIndexOfReserve111 = _cursorIndexOfReserve110;
                    int _cursorIndexOfReserve112 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve17");
                    int _cursorIndexOfReserve113 = _cursorIndexOfReserve112;
                    int _cursorIndexOfId = _cursorIndexOfReserve12;
                    int _cursorIndexOfReserve114 = _cursor.getCount();
                    List<ClockInModel> _result = new ArrayList<>(_cursorIndexOfReserve114);
                    while (_cursor.moveToNext()) {
                        ClockInModel _item = new ClockInModel();
                        int _cursorIndexOfReserve115 = _cursorIndexOfReserve11;
                        List<ClockInModel> _result2 = _result;
                        _item.f223id = _cursor.getLong(_cursorIndexOfReserve17);
                        if (_cursor.isNull(_cursorIndexOfDuration)) {
                            _item.duration = null;
                        } else {
                            _item.duration = _cursor.getString(_cursorIndexOfDuration);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve1)) {
                            _item.reserve1 = null;
                        } else {
                            _item.reserve1 = _cursor.getString(_cursorIndexOfReserve1);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve2)) {
                            _item.reserve2 = null;
                        } else {
                            _item.reserve2 = _cursor.getString(_cursorIndexOfReserve2);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve3)) {
                            _item.reserve3 = null;
                        } else {
                            _item.reserve3 = _cursor.getString(_cursorIndexOfReserve3);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve4)) {
                            _item.reserve4 = null;
                        } else {
                            _item.reserve4 = _cursor.getString(_cursorIndexOfReserve4);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve5)) {
                            _item.reserve5 = null;
                        } else {
                            _item.reserve5 = _cursor.getString(_cursorIndexOfReserve5);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve6)) {
                            _item.reserve6 = null;
                        } else {
                            _item.reserve6 = _cursor.getString(_cursorIndexOfReserve6);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve7)) {
                            _item.reserve7 = null;
                        } else {
                            _item.reserve7 = _cursor.getString(_cursorIndexOfReserve7);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve8)) {
                            _item.reserve8 = null;
                        } else {
                            _item.reserve8 = _cursor.getString(_cursorIndexOfReserve8);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve9)) {
                            _item.reserve9 = null;
                        } else {
                            _item.reserve9 = _cursor.getString(_cursorIndexOfReserve9);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve10)) {
                            _item.reserve10 = null;
                        } else {
                            _item.reserve10 = _cursor.getString(_cursorIndexOfReserve10);
                        }
                        if (_cursor.isNull(_cursorIndexOfReserve115)) {
                            _item.reserve11 = null;
                        } else {
                            _item.reserve11 = _cursor.getString(_cursorIndexOfReserve115);
                        }
                        int _cursorIndexOfReserve116 = _cursorIndexOfId;
                        if (_cursor.isNull(_cursorIndexOfReserve116)) {
                            _item.reserve12 = null;
                        } else {
                            _item.reserve12 = _cursor.getString(_cursorIndexOfReserve116);
                        }
                        _cursorIndexOfReserve14 = _cursorIndexOfReserve14;
                        if (_cursor.isNull(_cursorIndexOfReserve14)) {
                            _item.reserve13 = null;
                        } else {
                            _item.reserve13 = _cursor.getString(_cursorIndexOfReserve14);
                        }
                        _cursorIndexOfReserve16 = _cursorIndexOfReserve16;
                        if (_cursor.isNull(_cursorIndexOfReserve16)) {
                            _item.reserve14 = null;
                        } else {
                            _item.reserve14 = _cursor.getString(_cursorIndexOfReserve16);
                        }
                        _cursorIndexOfReserve19 = _cursorIndexOfReserve19;
                        if (_cursor.isNull(_cursorIndexOfReserve19)) {
                            _item.reserve15 = null;
                        } else {
                            _item.reserve15 = _cursor.getString(_cursorIndexOfReserve19);
                        }
                        _cursorIndexOfReserve111 = _cursorIndexOfReserve111;
                        if (_cursor.isNull(_cursorIndexOfReserve111)) {
                            _item.reserve16 = null;
                        } else {
                            _item.reserve16 = _cursor.getString(_cursorIndexOfReserve111);
                        }
                        int _cursorIndexOfReserve117 = _cursorIndexOfReserve113;
                        if (_cursor.isNull(_cursorIndexOfReserve117)) {
                            _item.reserve17 = null;
                        } else {
                            _item.reserve17 = _cursor.getString(_cursorIndexOfReserve117);
                        }
                        _result2.add(_item);
                        _cursorIndexOfReserve113 = _cursorIndexOfReserve117;
                        _cursorIndexOfReserve17 = _cursorIndexOfReserve17;
                        _cursorIndexOfId = _cursorIndexOfReserve116;
                        _result = _result2;
                        _cursorIndexOfReserve11 = _cursorIndexOfReserve115;
                    }
                    List<ClockInModel> _result3 = _result;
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
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public ClockInModel getClockInModelById(final long id) throws Throwable {
        RoomSQLiteQuery _statement;
        ClockInModel _result;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM ClockInModel WHERE id LIKE?", 1);
        _statement2.bindLong(1, id);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, TypedValues.TransitionType.S_DURATION);
            int _cursorIndexOfReserve1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve1");
            int _cursorIndexOfReserve2 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve2");
            int _cursorIndexOfReserve3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve3");
            int _cursorIndexOfReserve4 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve4");
            int _cursorIndexOfReserve5 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve5");
            int _cursorIndexOfReserve6 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve6");
            int _cursorIndexOfReserve7 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve7");
            int _cursorIndexOfReserve8 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve8");
            try {
                int _cursorIndexOfReserve9 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve9");
                try {
                    int _cursorIndexOfReserve10 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve10");
                    int _cursorIndexOfReserve11 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve11");
                    int _cursorIndexOfReserve12 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve12");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfReserve13 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve13");
                        int _cursorIndexOfReserve14 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve14");
                        int _cursorIndexOfReserve15 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve15");
                        int _cursorIndexOfReserve16 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve16");
                        int _cursorIndexOfReserve17 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserve17");
                        if (_cursor.moveToFirst()) {
                            ClockInModel _result2 = new ClockInModel();
                            _result2.f223id = _cursor.getLong(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfDuration)) {
                                _result2.duration = null;
                            } else {
                                _result2.duration = _cursor.getString(_cursorIndexOfDuration);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve1)) {
                                _result2.reserve1 = null;
                            } else {
                                _result2.reserve1 = _cursor.getString(_cursorIndexOfReserve1);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve2)) {
                                _result2.reserve2 = null;
                            } else {
                                _result2.reserve2 = _cursor.getString(_cursorIndexOfReserve2);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve3)) {
                                _result2.reserve3 = null;
                            } else {
                                _result2.reserve3 = _cursor.getString(_cursorIndexOfReserve3);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve4)) {
                                _result2.reserve4 = null;
                            } else {
                                _result2.reserve4 = _cursor.getString(_cursorIndexOfReserve4);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve5)) {
                                _result2.reserve5 = null;
                            } else {
                                _result2.reserve5 = _cursor.getString(_cursorIndexOfReserve5);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve6)) {
                                _result2.reserve6 = null;
                            } else {
                                _result2.reserve6 = _cursor.getString(_cursorIndexOfReserve6);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve7)) {
                                _result2.reserve7 = null;
                            } else {
                                _result2.reserve7 = _cursor.getString(_cursorIndexOfReserve7);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve8)) {
                                _result2.reserve8 = null;
                            } else {
                                _result2.reserve8 = _cursor.getString(_cursorIndexOfReserve8);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve9)) {
                                _result2.reserve9 = null;
                            } else {
                                _result2.reserve9 = _cursor.getString(_cursorIndexOfReserve9);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve10)) {
                                _result2.reserve10 = null;
                            } else {
                                _result2.reserve10 = _cursor.getString(_cursorIndexOfReserve10);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve11)) {
                                _result2.reserve11 = null;
                            } else {
                                _result2.reserve11 = _cursor.getString(_cursorIndexOfReserve11);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve12)) {
                                _result2.reserve12 = null;
                            } else {
                                _result2.reserve12 = _cursor.getString(_cursorIndexOfReserve12);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve13)) {
                                _result2.reserve13 = null;
                            } else {
                                _result2.reserve13 = _cursor.getString(_cursorIndexOfReserve13);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve14)) {
                                _result2.reserve14 = null;
                            } else {
                                _result2.reserve14 = _cursor.getString(_cursorIndexOfReserve14);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve15)) {
                                _result2.reserve15 = null;
                            } else {
                                _result2.reserve15 = _cursor.getString(_cursorIndexOfReserve15);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve16)) {
                                _result2.reserve16 = null;
                            } else {
                                _result2.reserve16 = _cursor.getString(_cursorIndexOfReserve16);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserve17)) {
                                _result2.reserve17 = null;
                            } else {
                                _result2.reserve17 = _cursor.getString(_cursorIndexOfReserve17);
                            }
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getByOrderNumber(final String orderNumber, final int limit, final int offset) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE reserved2 = ? ORDER BY id DESC LIMIT ? OFFSET ?", 3);
        if (orderNumber == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, orderNumber);
        }
        _statement2.bindLong(2, limit);
        _statement2.bindLong(3, offset);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            try {
                int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySize = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommoditySize;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommoditySize = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getPagedData(final int offset, final int limit) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo ORDER BY id DESC LIMIT ? OFFSET ?", 2);
        _statement2.bindLong(1, limit);
        _statement2.bindLong(2, offset);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            try {
                int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityLong = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityLong;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityLong = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getAllByOrderNumber(final String orderNumber) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE reserved2 = ? ORDER BY id DESC", 1);
        if (orderNumber == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, orderNumber);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int getTotalCount() {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM basicInfo", 0);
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int getCountByOrderNumber(final String orderNumber) {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM basicInfo WHERE reserved2 = ?", 1);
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public BasicInfo getByBarcode(final String barcode) throws Throwable {
        RoomSQLiteQuery _statement;
        BasicInfo _result;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE barCode = ? LIMIT 1", 1);
        if (barcode == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, barcode);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        if (_cursor.moveToFirst()) {
                            BasicInfo _result2 = new BasicInfo();
                            _result2.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _result2.emgCode = null;
                            } else {
                                _result2.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _result2.isvCode = null;
                            } else {
                                _result2.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _result2.isvOwnerCode = null;
                            } else {
                                _result2.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _result2.remarks = null;
                            } else {
                                _result2.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _result2.barCode = null;
                            } else {
                                _result2.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _result2.threeSortCode = null;
                            } else {
                                _result2.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _result2.commodityName = null;
                            } else {
                                _result2.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _result2.commoditySize = null;
                            } else {
                                _result2.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _result2.commodityLong = null;
                            } else {
                                _result2.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _result2.commodityWide = null;
                            } else {
                                _result2.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _result2.commodityHigh = null;
                            } else {
                                _result2.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _result2.commodityWeight = null;
                            } else {
                                _result2.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand)) {
                                _result2.commodityBrand = null;
                            } else {
                                _result2.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement)) {
                                _result2.commodityMeasurement = null;
                            } else {
                                _result2.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications)) {
                                _result2.commoditySpecifications = null;
                            } else {
                                _result2.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod)) {
                                _result2.commodityPeriod = null;
                            } else {
                                _result2.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityYear)) {
                                _result2.commodityYear = null;
                            } else {
                                _result2.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice)) {
                                _result2.commodityPrice = null;
                            } else {
                                _result2.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWay)) {
                                _result2.commodityWay = null;
                            } else {
                                _result2.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking)) {
                                _result2.commodityPacking = null;
                            } else {
                                _result2.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason)) {
                                _result2.commoditySeason = null;
                            } else {
                                _result2.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityType)) {
                                _result2.commodityType = null;
                            } else {
                                _result2.commodityType = _cursor.getString(_cursorIndexOfCommodityType);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks)) {
                                _result2.commodityRemarks = null;
                            } else {
                                _result2.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved1)) {
                                _result2.reserved1 = null;
                            } else {
                                _result2.reserved1 = _cursor.getString(_cursorIndexOfReserved1);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _result2.reserved2 = null;
                            } else {
                                _result2.reserved2 = _cursor.getString(_cursorIndexOfReserved2);
                            }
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getByOrderNumberAndTimeRange(final String orderNumber, final String timeRange, final int limit, final int offset) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE reserved2 = ? AND reserved1 LIKE '%' || ? || '%' ORDER BY id DESC LIMIT ? OFFSET ?", 4);
        if (orderNumber == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, orderNumber);
        }
        if (timeRange == null) {
            _statement2.bindNull(2);
        } else {
            _statement2.bindString(2, timeRange);
        }
        _statement2.bindLong(3, limit);
        _statement2.bindLong(4, offset);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            try {
                int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityName = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityName;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityName = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getRecentData(final int limit) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo ORDER BY id DESC LIMIT ?", 1);
        _statement2.bindLong(1, limit);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            try {
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public boolean checkDuplicate(final String barcode, final String remarks) {
        boolean _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM basicInfo WHERE barCode = ? AND reserved1 = ?", 2);
        if (barcode == null) {
            _statement.bindNull(1);
        } else {
            _statement.bindString(1, barcode);
        }
        if (remarks == null) {
            _statement.bindNull(2);
        } else {
            _statement.bindString(2, remarks);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                int _tmp = _cursor.getInt(0);
                _result = _tmp != 0;
            } else {
                _result = false;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public long getOldestRecordTime() {
        long _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT MIN(CAST(reserved1 AS INTEGER)) FROM basicInfo WHERE reserved1 NOT LIKE '%未上传%' AND reserved1 != ''", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getLong(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public long getNewestRecordTime() {
        long _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT MAX(CAST(reserved1 AS INTEGER)) FROM basicInfo WHERE reserved1 NOT LIKE '%未上传%' AND reserved1 != ''", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement, false, null);
        try {
            if (_cursor.moveToFirst()) {
                _result = _cursor.getLong(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getDataByTimeRange(final long startTime, final long endTime, final int limit, final int offset) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE reserved1 BETWEEN ? AND ? ORDER BY id DESC LIMIT ? OFFSET ?", 4);
        _statement2.bindLong(1, startTime);
        _statement2.bindLong(2, endTime);
        _statement2.bindLong(3, limit);
        _statement2.bindLong(4, offset);
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            try {
                int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
                int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
                int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
                int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
                int _cursorIndexOfCommodityWide = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
                int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
                try {
                    int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfBarCode = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWide)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfCommodityWide);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfBarCode;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfBarCode = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int getCountByTimeRange(final long startTime, final long endTime) {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM basicInfo WHERE reserved1 BETWEEN ? AND ?", 2);
        _statement.bindLong(1, startTime);
        _statement.bindLong(2, endTime);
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public int getDatabaseSize() {
        int _result;
        RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM basicInfo", 0);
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

    @Override // com.jiujie.scamqode.p003ui.main.StudentsDao
    public List<BasicInfo> getRecordsByBarcode(final String barcode) throws Throwable {
        RoomSQLiteQuery _statement;
        RoomSQLiteQuery _statement2 = RoomSQLiteQuery.acquire("SELECT * FROM basicInfo WHERE barCode = ? ORDER BY id DESC", 1);
        if (barcode == null) {
            _statement2.bindNull(1);
        } else {
            _statement2.bindString(1, barcode);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor _cursor = DBUtil.query(this.__db, _statement2, false, null);
        try {
            int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfEmgCode = CursorUtil.getColumnIndexOrThrow(_cursor, "emgCode");
            int _cursorIndexOfIsvCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvCode");
            int _cursorIndexOfIsvOwnerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "isvOwnerCode");
            int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
            int _cursorIndexOfBarCode = CursorUtil.getColumnIndexOrThrow(_cursor, "barCode");
            int _cursorIndexOfThreeSortCode = CursorUtil.getColumnIndexOrThrow(_cursor, "threeSortCode");
            int _cursorIndexOfCommodityName = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityName");
            int _cursorIndexOfCommoditySize = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySize");
            int _cursorIndexOfCommodityLong = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityLong");
            int _cursorIndexOfReserved2 = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWide");
            int _cursorIndexOfCommodityHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityHigh");
            try {
                int _cursorIndexOfCommodityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWeight");
                try {
                    int _cursorIndexOfCommodityBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityBrand");
                    _statement = _statement2;
                    try {
                        int _cursorIndexOfCommodityMeasurement = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityMeasurement");
                        int _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement;
                        int _cursorIndexOfCommoditySpecifications = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySpecifications");
                        int _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications;
                        int _cursorIndexOfCommodityPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPeriod");
                        int _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod;
                        int _cursorIndexOfCommodityYear = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityYear");
                        int _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear;
                        int _cursorIndexOfCommodityPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPrice");
                        int _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice;
                        int _cursorIndexOfCommodityWay = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityWay");
                        int _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay;
                        int _cursorIndexOfCommodityPacking = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityPacking");
                        int _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking;
                        int _cursorIndexOfCommoditySeason = CursorUtil.getColumnIndexOrThrow(_cursor, "commoditySeason");
                        int _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason;
                        int _cursorIndexOfCommodityType = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityType");
                        int _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType;
                        int _cursorIndexOfCommodityRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityRemarks");
                        int _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks;
                        int _cursorIndexOfReserved1 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved1");
                        int _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved1;
                        int _cursorIndexOfReserved3 = CursorUtil.getColumnIndexOrThrow(_cursor, "reserved2");
                        int _cursorIndexOfReserved4 = _cursorIndexOfReserved3;
                        int _cursorIndexOfId2 = _cursorIndexOfCommodityBrand;
                        int _cursorIndexOfCommodityBrand2 = _cursor.getCount();
                        List<BasicInfo> _result = new ArrayList<>(_cursorIndexOfCommodityBrand2);
                        while (_cursor.moveToNext()) {
                            BasicInfo _item = new BasicInfo();
                            List<BasicInfo> _result2 = _result;
                            _item.f258id = _cursor.getInt(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfEmgCode)) {
                                _item.emgCode = null;
                            } else {
                                _item.emgCode = _cursor.getString(_cursorIndexOfEmgCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvCode)) {
                                _item.isvCode = null;
                            } else {
                                _item.isvCode = _cursor.getString(_cursorIndexOfIsvCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfIsvOwnerCode)) {
                                _item.isvOwnerCode = null;
                            } else {
                                _item.isvOwnerCode = _cursor.getString(_cursorIndexOfIsvOwnerCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfRemarks)) {
                                _item.remarks = null;
                            } else {
                                _item.remarks = _cursor.getString(_cursorIndexOfRemarks);
                            }
                            if (_cursor.isNull(_cursorIndexOfBarCode)) {
                                _item.barCode = null;
                            } else {
                                _item.barCode = _cursor.getString(_cursorIndexOfBarCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfThreeSortCode)) {
                                _item.threeSortCode = null;
                            } else {
                                _item.threeSortCode = _cursor.getString(_cursorIndexOfThreeSortCode);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityName)) {
                                _item.commodityName = null;
                            } else {
                                _item.commodityName = _cursor.getString(_cursorIndexOfCommodityName);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommoditySize)) {
                                _item.commoditySize = null;
                            } else {
                                _item.commoditySize = _cursor.getString(_cursorIndexOfCommoditySize);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityLong)) {
                                _item.commodityLong = null;
                            } else {
                                _item.commodityLong = _cursor.getString(_cursorIndexOfCommodityLong);
                            }
                            if (_cursor.isNull(_cursorIndexOfReserved2)) {
                                _item.commodityWide = null;
                            } else {
                                _item.commodityWide = _cursor.getString(_cursorIndexOfReserved2);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityHigh)) {
                                _item.commodityHigh = null;
                            } else {
                                _item.commodityHigh = _cursor.getString(_cursorIndexOfCommodityHigh);
                            }
                            if (_cursor.isNull(_cursorIndexOfCommodityWeight)) {
                                _item.commodityWeight = null;
                            } else {
                                _item.commodityWeight = _cursor.getString(_cursorIndexOfCommodityWeight);
                            }
                            int _cursorIndexOfCommodityBrand3 = _cursorIndexOfId2;
                            if (_cursor.isNull(_cursorIndexOfCommodityBrand3)) {
                                _item.commodityBrand = null;
                            } else {
                                _item.commodityBrand = _cursor.getString(_cursorIndexOfCommodityBrand3);
                            }
                            int _cursorIndexOfCommodityMeasurement3 = _cursorIndexOfCommodityWide;
                            if (_cursor.isNull(_cursorIndexOfCommodityMeasurement3)) {
                                _item.commodityMeasurement = null;
                            } else {
                                _item.commodityMeasurement = _cursor.getString(_cursorIndexOfCommodityMeasurement3);
                            }
                            int _cursorIndexOfCommoditySpecifications3 = _cursorIndexOfCommodityMeasurement2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySpecifications3)) {
                                _item.commoditySpecifications = null;
                            } else {
                                _item.commoditySpecifications = _cursor.getString(_cursorIndexOfCommoditySpecifications3);
                            }
                            int _cursorIndexOfCommodityPeriod3 = _cursorIndexOfCommoditySpecifications2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPeriod3)) {
                                _item.commodityPeriod = null;
                            } else {
                                _item.commodityPeriod = _cursor.getString(_cursorIndexOfCommodityPeriod3);
                            }
                            int _cursorIndexOfCommodityYear3 = _cursorIndexOfCommodityPeriod2;
                            if (_cursor.isNull(_cursorIndexOfCommodityYear3)) {
                                _item.commodityYear = null;
                            } else {
                                _item.commodityYear = _cursor.getString(_cursorIndexOfCommodityYear3);
                            }
                            int _cursorIndexOfCommodityPrice3 = _cursorIndexOfCommodityYear2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPrice3)) {
                                _item.commodityPrice = null;
                            } else {
                                _item.commodityPrice = _cursor.getString(_cursorIndexOfCommodityPrice3);
                            }
                            int _cursorIndexOfCommodityWay3 = _cursorIndexOfCommodityPrice2;
                            if (_cursor.isNull(_cursorIndexOfCommodityWay3)) {
                                _item.commodityWay = null;
                            } else {
                                _item.commodityWay = _cursor.getString(_cursorIndexOfCommodityWay3);
                            }
                            int _cursorIndexOfCommodityPacking3 = _cursorIndexOfCommodityWay2;
                            if (_cursor.isNull(_cursorIndexOfCommodityPacking3)) {
                                _item.commodityPacking = null;
                            } else {
                                _item.commodityPacking = _cursor.getString(_cursorIndexOfCommodityPacking3);
                            }
                            int _cursorIndexOfCommoditySeason3 = _cursorIndexOfCommodityPacking2;
                            if (_cursor.isNull(_cursorIndexOfCommoditySeason3)) {
                                _item.commoditySeason = null;
                            } else {
                                _item.commoditySeason = _cursor.getString(_cursorIndexOfCommoditySeason3);
                            }
                            int _cursorIndexOfCommodityType3 = _cursorIndexOfCommoditySeason2;
                            if (_cursor.isNull(_cursorIndexOfCommodityType3)) {
                                _item.commodityType = null;
                            } else {
                                _item.commodityType = _cursor.getString(_cursorIndexOfCommodityType3);
                            }
                            int _cursorIndexOfCommodityRemarks3 = _cursorIndexOfCommodityType2;
                            if (_cursor.isNull(_cursorIndexOfCommodityRemarks3)) {
                                _item.commodityRemarks = null;
                            } else {
                                _item.commodityRemarks = _cursor.getString(_cursorIndexOfCommodityRemarks3);
                            }
                            int _cursorIndexOfReserved5 = _cursorIndexOfCommodityRemarks2;
                            if (_cursor.isNull(_cursorIndexOfReserved5)) {
                                _item.reserved1 = null;
                            } else {
                                _item.reserved1 = _cursor.getString(_cursorIndexOfReserved5);
                            }
                            int _cursorIndexOfReserved6 = _cursorIndexOfReserved4;
                            if (_cursor.isNull(_cursorIndexOfReserved6)) {
                                _item.reserved2 = null;
                            } else {
                                _item.reserved2 = _cursor.getString(_cursorIndexOfReserved6);
                            }
                            _result2.add(_item);
                            _result = _result2;
                            _cursorIndexOfId = _cursorIndexOfId;
                            _cursorIndexOfId2 = _cursorIndexOfCommodityBrand3;
                            _cursorIndexOfReserved4 = _cursorIndexOfReserved6;
                            _cursorIndexOfReserved2 = _cursorIndexOfReserved2;
                            _cursorIndexOfCommodityWide = _cursorIndexOfCommodityMeasurement3;
                            _cursorIndexOfCommodityMeasurement2 = _cursorIndexOfCommoditySpecifications3;
                            _cursorIndexOfCommoditySpecifications2 = _cursorIndexOfCommodityPeriod3;
                            _cursorIndexOfCommodityPeriod2 = _cursorIndexOfCommodityYear3;
                            _cursorIndexOfCommodityYear2 = _cursorIndexOfCommodityPrice3;
                            _cursorIndexOfCommodityPrice2 = _cursorIndexOfCommodityWay3;
                            _cursorIndexOfCommodityWay2 = _cursorIndexOfCommodityPacking3;
                            _cursorIndexOfCommodityPacking2 = _cursorIndexOfCommoditySeason3;
                            _cursorIndexOfCommoditySeason2 = _cursorIndexOfCommodityType3;
                            _cursorIndexOfCommodityType2 = _cursorIndexOfCommodityRemarks3;
                            _cursorIndexOfCommodityRemarks2 = _cursorIndexOfReserved5;
                        }
                        List<BasicInfo> _result3 = _result;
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

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
