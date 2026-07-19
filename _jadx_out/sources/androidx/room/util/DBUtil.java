package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.sqlite.p001db.SupportSQLiteCompat;
import androidx.sqlite.p001db.SupportSQLiteDatabase;
import androidx.sqlite.p001db.SupportSQLiteQuery;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class DBUtil {
    @Deprecated
    public static Cursor query(RoomDatabase db, SupportSQLiteQuery sqLiteQuery, boolean maybeCopy) {
        return query(db, sqLiteQuery, maybeCopy, null);
    }

    public static Cursor query(RoomDatabase db, SupportSQLiteQuery sqLiteQuery, boolean maybeCopy, CancellationSignal signal) {
        int rowsInWindow;
        Cursor cursor = db.query(sqLiteQuery, signal);
        if (maybeCopy && (cursor instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor windowedCursor = (AbstractWindowedCursor) cursor;
            int rowsInCursor = windowedCursor.getCount();
            if (windowedCursor.hasWindow()) {
                rowsInWindow = windowedCursor.getWindow().getNumRows();
            } else {
                rowsInWindow = rowsInCursor;
            }
            if (Build.VERSION.SDK_INT < 23 || rowsInWindow < rowsInCursor) {
                return CursorUtil.copyAndClose(windowedCursor);
            }
        }
        return cursor;
    }

    public static void dropFtsSyncTriggers(SupportSQLiteDatabase db) {
        List<String> existingTriggers = new ArrayList<>();
        Cursor cursor = db.query("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursor.moveToNext()) {
            try {
                existingTriggers.add(cursor.getString(0));
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
        }
        cursor.close();
        for (String triggerName : existingTriggers) {
            if (triggerName.startsWith("room_fts_content_sync_")) {
                db.execSQL("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    public static void foreignKeyCheck(SupportSQLiteDatabase db, String tableName) {
        Cursor cursor = db.query("PRAGMA foreign_key_check(`" + tableName + "`)");
        try {
            if (cursor.getCount() > 0) {
                String errorMsg = processForeignKeyCheckFailure(cursor);
                throw new IllegalStateException(errorMsg);
            }
            cursor.close();
        } catch (Throwable th) {
            cursor.close();
            throw th;
        }
    }

    public static int readVersion(File databaseFile) throws IOException {
        FileChannel input = null;
        try {
            ByteBuffer buffer = ByteBuffer.allocate(4);
            FileChannel input2 = new FileInputStream(databaseFile).getChannel();
            input2.tryLock(60L, 4L, true);
            input2.position(60L);
            int read = input2.read(buffer);
            if (read != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            buffer.rewind();
            int i = buffer.getInt();
            if (input2 != null) {
                input2.close();
            }
            return i;
        } catch (Throwable th) {
            if (0 != 0) {
                input.close();
            }
            throw th;
        }
    }

    public static CancellationSignal createCancellationSignal() {
        if (Build.VERSION.SDK_INT >= 16) {
            return SupportSQLiteCompat.Api16Impl.createCancellationSignal();
        }
        return null;
    }

    private static String processForeignKeyCheckFailure(Cursor cursor) {
        int rowCount = cursor.getCount();
        String childTableName = null;
        Map<String, String> fkParentTables = new HashMap<>();
        while (cursor.moveToNext()) {
            if (childTableName == null) {
                childTableName = cursor.getString(0);
            }
            String constraintIndex = cursor.getString(3);
            if (!fkParentTables.containsKey(constraintIndex)) {
                fkParentTables.put(constraintIndex, cursor.getString(2));
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Foreign key violation(s) detected in '").append(childTableName).append("'.\n");
        sb.append("Number of different violations discovered: ").append(fkParentTables.keySet().size()).append(StringUtils.f333LF);
        sb.append("Number of rows in violation: ").append(rowCount).append(StringUtils.f333LF);
        sb.append("Violation(s) detected in the following constraint(s):\n");
        for (Map.Entry<String, String> entry : fkParentTables.entrySet()) {
            sb.append("\tParent Table = ").append(entry.getValue());
            sb.append(", Foreign Key Constraint Index = ").append(entry.getKey()).append(StringUtils.f333LF);
        }
        return sb.toString();
    }

    private DBUtil() {
    }
}
