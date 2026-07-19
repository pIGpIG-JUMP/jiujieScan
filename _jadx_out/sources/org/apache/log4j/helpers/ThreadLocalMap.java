package org.apache.log4j.helpers;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes6.dex */
public final class ThreadLocalMap extends InheritableThreadLocal {
    @Override // java.lang.InheritableThreadLocal
    public final Object childValue(Object parentValue) {
        Hashtable ht = (Hashtable) parentValue;
        if (ht != null) {
            return ht.clone();
        }
        return null;
    }
}
