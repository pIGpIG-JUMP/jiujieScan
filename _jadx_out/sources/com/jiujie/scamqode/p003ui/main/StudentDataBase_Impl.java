package com.jiujie.scamqode.p003ui.main;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p001db.SupportSQLiteDatabase;
import androidx.sqlite.p001db.SupportSQLiteOpenHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class StudentDataBase_Impl extends StudentDataBase {
    private volatile PendingScanDao _pendingScanDao;
    private volatile StudentsDao _studentsDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(3) { // from class: com.jiujie.scamqode.ui.main.StudentDataBase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `basicInfo` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `emgCode` TEXT, `isvCode` TEXT, `isvOwnerCode` TEXT, `remarks` TEXT, `barCode` TEXT, `threeSortCode` TEXT, `commodityName` TEXT, `commoditySize` TEXT, `commodityLong` TEXT, `commodityWide` TEXT, `commodityHigh` TEXT, `commodityWeight` TEXT, `commodityBrand` TEXT, `commodityMeasurement` TEXT, `commoditySpecifications` TEXT, `commodityPeriod` TEXT, `commodityYear` TEXT, `commodityPrice` TEXT, `commodityWay` TEXT, `commodityPacking` TEXT, `commoditySeason` TEXT, `commodityType` TEXT, `commodityRemarks` TEXT, `reserved1` TEXT, `reserved2` TEXT)");
                _db.execSQL("CREATE TABLE IF NOT EXISTS `usuallyInfo` (`infoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `commonlyUsed` TEXT, `value` TEXT, `species` TEXT, `remarks` TEXT)");
                _db.execSQL("CREATE TABLE IF NOT EXISTS `ClockInModel` (`id` INTEGER NOT NULL, `duration` TEXT, `reserve1` TEXT, `reserve2` TEXT, `reserve3` TEXT, `reserve4` TEXT, `reserve5` TEXT, `reserve6` TEXT, `reserve7` TEXT, `reserve8` TEXT, `reserve9` TEXT, `reserve10` TEXT, `reserve11` TEXT, `reserve12` TEXT, `reserve13` TEXT, `reserve14` TEXT, `reserve15` TEXT, `reserve16` TEXT, `reserve17` TEXT, PRIMARY KEY(`id`))");
                _db.execSQL("CREATE TABLE IF NOT EXISTS `pending_scan_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `orderNumber` TEXT, `customerName` TEXT, `orderDate` TEXT, `totalAmount` TEXT, `remarks` TEXT, `productName` TEXT, `specification` TEXT, `unit` TEXT, `quantity` INTEGER NOT NULL, `unitPrice` REAL NOT NULL, `amount` REAL NOT NULL, `pieceCount` INTEGER NOT NULL, `scannedCount` INTEGER NOT NULL, `remainingCount` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9bda5ade73b1346e2cda45774691ef18')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `basicInfo`");
                _db.execSQL("DROP TABLE IF EXISTS `usuallyInfo`");
                _db.execSQL("DROP TABLE IF EXISTS `ClockInModel`");
                _db.execSQL("DROP TABLE IF EXISTS `pending_scan_items`");
                if (StudentDataBase_Impl.this.mCallbacks != null) {
                    int _size = StudentDataBase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((RoomDatabase.Callback) StudentDataBase_Impl.this.mCallbacks.get(_i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected void onCreate(SupportSQLiteDatabase _db) {
                if (StudentDataBase_Impl.this.mCallbacks != null) {
                    int _size = StudentDataBase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((RoomDatabase.Callback) StudentDataBase_Impl.this.mCallbacks.get(_i)).onCreate(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase _db) {
                StudentDataBase_Impl.this.mDatabase = _db;
                StudentDataBase_Impl.this.internalInitInvalidationTracker(_db);
                if (StudentDataBase_Impl.this.mCallbacks != null) {
                    int _size = StudentDataBase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((RoomDatabase.Callback) StudentDataBase_Impl.this.mCallbacks.get(_i)).onOpen(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap<String, TableInfo.Column> _columnsBasicInfo = new HashMap<>(26);
                _columnsBasicInfo.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsBasicInfo.put("emgCode", new TableInfo.Column("emgCode", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("isvCode", new TableInfo.Column("isvCode", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("isvOwnerCode", new TableInfo.Column("isvOwnerCode", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("barCode", new TableInfo.Column("barCode", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("threeSortCode", new TableInfo.Column("threeSortCode", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityName", new TableInfo.Column("commodityName", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commoditySize", new TableInfo.Column("commoditySize", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityLong", new TableInfo.Column("commodityLong", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityWide", new TableInfo.Column("commodityWide", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityHigh", new TableInfo.Column("commodityHigh", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityWeight", new TableInfo.Column("commodityWeight", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityBrand", new TableInfo.Column("commodityBrand", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityMeasurement", new TableInfo.Column("commodityMeasurement", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commoditySpecifications", new TableInfo.Column("commoditySpecifications", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityPeriod", new TableInfo.Column("commodityPeriod", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityYear", new TableInfo.Column("commodityYear", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityPrice", new TableInfo.Column("commodityPrice", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityWay", new TableInfo.Column("commodityWay", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityPacking", new TableInfo.Column("commodityPacking", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commoditySeason", new TableInfo.Column("commoditySeason", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityType", new TableInfo.Column("commodityType", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("commodityRemarks", new TableInfo.Column("commodityRemarks", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("reserved1", new TableInfo.Column("reserved1", "TEXT", false, 0, null, 1));
                _columnsBasicInfo.put("reserved2", new TableInfo.Column("reserved2", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysBasicInfo = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesBasicInfo = new HashSet<>(0);
                TableInfo _infoBasicInfo = new TableInfo("basicInfo", _columnsBasicInfo, _foreignKeysBasicInfo, _indicesBasicInfo);
                TableInfo _existingBasicInfo = TableInfo.read(_db, "basicInfo");
                if (!_infoBasicInfo.equals(_existingBasicInfo)) {
                    return new RoomOpenHelper.ValidationResult(false, "basicInfo(com.jiujie.scamqode.ui.main.BasicInfo).\n Expected:\n" + _infoBasicInfo + "\n Found:\n" + _existingBasicInfo);
                }
                HashMap<String, TableInfo.Column> _columnsUsuallyInfo = new HashMap<>(5);
                _columnsUsuallyInfo.put("infoId", new TableInfo.Column("infoId", "INTEGER", true, 1, null, 1));
                _columnsUsuallyInfo.put("commonlyUsed", new TableInfo.Column("commonlyUsed", "TEXT", false, 0, null, 1));
                _columnsUsuallyInfo.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
                _columnsUsuallyInfo.put("species", new TableInfo.Column("species", "TEXT", false, 0, null, 1));
                _columnsUsuallyInfo.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysUsuallyInfo = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesUsuallyInfo = new HashSet<>(0);
                TableInfo _infoUsuallyInfo = new TableInfo("usuallyInfo", _columnsUsuallyInfo, _foreignKeysUsuallyInfo, _indicesUsuallyInfo);
                TableInfo _existingUsuallyInfo = TableInfo.read(_db, "usuallyInfo");
                if (!_infoUsuallyInfo.equals(_existingUsuallyInfo)) {
                    return new RoomOpenHelper.ValidationResult(false, "usuallyInfo(com.jiujie.scamqode.ui.main.UsuallyInfo).\n Expected:\n" + _infoUsuallyInfo + "\n Found:\n" + _existingUsuallyInfo);
                }
                HashMap<String, TableInfo.Column> _columnsClockInModel = new HashMap<>(19);
                _columnsClockInModel.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsClockInModel.put(TypedValues.TransitionType.S_DURATION, new TableInfo.Column(TypedValues.TransitionType.S_DURATION, "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve1", new TableInfo.Column("reserve1", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve2", new TableInfo.Column("reserve2", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve3", new TableInfo.Column("reserve3", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve4", new TableInfo.Column("reserve4", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve5", new TableInfo.Column("reserve5", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve6", new TableInfo.Column("reserve6", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve7", new TableInfo.Column("reserve7", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve8", new TableInfo.Column("reserve8", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve9", new TableInfo.Column("reserve9", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve10", new TableInfo.Column("reserve10", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve11", new TableInfo.Column("reserve11", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve12", new TableInfo.Column("reserve12", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve13", new TableInfo.Column("reserve13", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve14", new TableInfo.Column("reserve14", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve15", new TableInfo.Column("reserve15", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve16", new TableInfo.Column("reserve16", "TEXT", false, 0, null, 1));
                _columnsClockInModel.put("reserve17", new TableInfo.Column("reserve17", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysClockInModel = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesClockInModel = new HashSet<>(0);
                TableInfo _infoClockInModel = new TableInfo("ClockInModel", _columnsClockInModel, _foreignKeysClockInModel, _indicesClockInModel);
                TableInfo _existingClockInModel = TableInfo.read(_db, "ClockInModel");
                if (!_infoClockInModel.equals(_existingClockInModel)) {
                    return new RoomOpenHelper.ValidationResult(false, "ClockInModel(com.jiujie.scamqode.ClockInModel).\n Expected:\n" + _infoClockInModel + "\n Found:\n" + _existingClockInModel);
                }
                HashMap<String, TableInfo.Column> _columnsPendingScanItems = new HashMap<>(18);
                _columnsPendingScanItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsPendingScanItems.put("orderNumber", new TableInfo.Column("orderNumber", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("customerName", new TableInfo.Column("customerName", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("orderDate", new TableInfo.Column("orderDate", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("totalAmount", new TableInfo.Column("totalAmount", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("productName", new TableInfo.Column("productName", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("specification", new TableInfo.Column("specification", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("unit", new TableInfo.Column("unit", "TEXT", false, 0, null, 1));
                _columnsPendingScanItems.put("quantity", new TableInfo.Column("quantity", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("unitPrice", new TableInfo.Column("unitPrice", "REAL", true, 0, null, 1));
                _columnsPendingScanItems.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, 1));
                _columnsPendingScanItems.put("pieceCount", new TableInfo.Column("pieceCount", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("scannedCount", new TableInfo.Column("scannedCount", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("remainingCount", new TableInfo.Column("remainingCount", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("createTime", new TableInfo.Column("createTime", "INTEGER", true, 0, null, 1));
                _columnsPendingScanItems.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysPendingScanItems = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesPendingScanItems = new HashSet<>(0);
                TableInfo _infoPendingScanItems = new TableInfo("pending_scan_items", _columnsPendingScanItems, _foreignKeysPendingScanItems, _indicesPendingScanItems);
                TableInfo _existingPendingScanItems = TableInfo.read(_db, "pending_scan_items");
                return !_infoPendingScanItems.equals(_existingPendingScanItems) ? new RoomOpenHelper.ValidationResult(false, "pending_scan_items(com.jiujie.scamqode.ui.main.PendingScanItem).\n Expected:\n" + _infoPendingScanItems + "\n Found:\n" + _existingPendingScanItems) : new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "9bda5ade73b1346e2cda45774691ef18", "c0f3b6a7d29582a3289da520a6cf1775");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "basicInfo", "usuallyInfo", "ClockInModel", "pending_scan_items");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `basicInfo`");
            _db.execSQL("DELETE FROM `usuallyInfo`");
            _db.execSQL("DELETE FROM `ClockInModel`");
            _db.execSQL("DELETE FROM `pending_scan_items`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(StudentsDao.class, StudentsDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(PendingScanDao.class, PendingScanDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<>();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentDataBase
    public StudentsDao studentsDao() {
        StudentsDao studentsDao;
        if (this._studentsDao != null) {
            return this._studentsDao;
        }
        synchronized (this) {
            if (this._studentsDao == null) {
                this._studentsDao = new StudentsDao_Impl(this);
            }
            studentsDao = this._studentsDao;
        }
        return studentsDao;
    }

    @Override // com.jiujie.scamqode.p003ui.main.StudentDataBase
    public PendingScanDao pendingScanDao() {
        PendingScanDao pendingScanDao;
        if (this._pendingScanDao != null) {
            return this._pendingScanDao;
        }
        synchronized (this) {
            if (this._pendingScanDao == null) {
                this._pendingScanDao = new PendingScanDao_Impl(this);
            }
            pendingScanDao = this._pendingScanDao;
        }
        return pendingScanDao;
    }
}
