package com.jiujie.scamqode.p003ui.main;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p001db.SupportSQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StudentDataBase extends RoomDatabase {
    private static volatile StudentDataBase INSTANCE;
    static final Migration MIGRATION_2_3 = new Migration(2, 3) { // from class: com.jiujie.scamqode.ui.main.StudentDataBase.1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS `basicInfo` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `emgCode` TEXT, `isvCode` TEXT, `isvOwnerCode` TEXT, `remarks` TEXT, `barCode` TEXT, `threeSortCode` TEXT, `commodityName` TEXT, `commoditySize` TEXT, `commodityLong` TEXT, `commodityWide` TEXT, `commodityHigh` TEXT, `commodityWeight` TEXT, `commodityBrand` TEXT, `commodityMeasurement` TEXT, `commoditySpecifications` TEXT, `commodityPeriod` TEXT, `commodityYear` TEXT, `commodityPrice` TEXT, `commodityWay` TEXT, `commodityPacking` TEXT, `commoditySeason` TEXT, `commodityType` TEXT, `commodityRemarks` TEXT, `reserved1` TEXT, `reserved2` TEXT, `reserved3` TEXT, `reserved4` TEXT, `reserved5` TEXT, `reserved6` TEXT, `reserved7` TEXT, `reserved8` TEXT, `reserved9` TEXT, `reserved10` TEXT, `reserved11` TEXT, `reserved12` TEXT, `reserved13` TEXT, `reserved14` TEXT, `reserved15` TEXT, `reserved16` TEXT, `reserved17` TEXT)");
            database.execSQL("CREATE TABLE IF NOT EXISTS `usuallyInfo` (`infoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `commonlyUsed` TEXT, `value` TEXT, `species` TEXT, `remarks` TEXT)");
            database.execSQL("CREATE TABLE IF NOT EXISTS `ClockInModel` (`id` INTEGER PRIMARY KEY NOT NULL, `duration` TEXT, `reserve1` TEXT, `reserve2` TEXT, `reserve3` TEXT, `reserve4` TEXT, `reserve5` TEXT, `reserve6` TEXT, `reserve7` TEXT, `reserve8` TEXT, `reserve9` TEXT, `reserve10` TEXT, `reserve11` TEXT, `reserve12` TEXT, `reserve13` TEXT, `reserve14` TEXT, `reserve15` TEXT, `reserve16` TEXT, `reserve17` TEXT)");
            database.execSQL("CREATE TABLE IF NOT EXISTS `pending_scan_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `orderNumber` TEXT, `customerName` TEXT, `orderDate` TEXT, `totalAmount` TEXT, `remarks` TEXT, `productName` TEXT, `specification` TEXT, `unit` TEXT, `quantity` INTEGER NOT NULL, `unitPrice` REAL NOT NULL, `amount` REAL NOT NULL, `pieceCount` INTEGER NOT NULL, `scannedCount` INTEGER NOT NULL, `remainingCount` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
        }
    };

    public abstract PendingScanDao pendingScanDao();

    public abstract StudentsDao studentsDao();

    public static StudentDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (StudentDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = (StudentDataBase) Room.databaseBuilder(context.getApplicationContext(), StudentDataBase.class, "scamcodeDB").addMigrations(MIGRATION_2_3).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}
