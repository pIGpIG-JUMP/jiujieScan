package androidx.room;

import androidx.sqlite.p001db.SupportSQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
interface DelegatingOpenHelper {
    SupportSQLiteOpenHelper getDelegate();
}
