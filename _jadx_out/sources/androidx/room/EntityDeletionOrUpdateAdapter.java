package androidx.room;

import androidx.sqlite.p001db.SupportSQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public abstract class EntityDeletionOrUpdateAdapter<T> extends SharedSQLiteStatement {
    protected abstract void bind(SupportSQLiteStatement supportSQLiteStatement, T t);

    @Override // androidx.room.SharedSQLiteStatement
    protected abstract String createQuery();

    public EntityDeletionOrUpdateAdapter(RoomDatabase database) {
        super(database);
    }

    public final int handle(T entity) {
        SupportSQLiteStatement stmt = acquire();
        try {
            bind(stmt, entity);
            return stmt.executeUpdateDelete();
        } finally {
            release(stmt);
        }
    }

    public final int handleMultiple(Iterable<? extends T> entities) {
        SupportSQLiteStatement stmt = acquire();
        int total = 0;
        try {
            for (T entity : entities) {
                bind(stmt, entity);
                total += stmt.executeUpdateDelete();
            }
            release(stmt);
            return total;
        } catch (Throwable th) {
            release(stmt);
            throw th;
        }
    }

    public final int handleMultiple(T[] entities) {
        SupportSQLiteStatement stmt = acquire();
        int total = 0;
        try {
            for (T entity : entities) {
                bind(stmt, entity);
                total += stmt.executeUpdateDelete();
            }
            release(stmt);
            return total;
        } catch (Throwable th) {
            release(stmt);
            throw th;
        }
    }
}
