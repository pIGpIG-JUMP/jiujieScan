package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes6.dex */
final class IDKey {

    /* JADX INFO: renamed from: id */
    private final int f334id;
    private final Object value;

    IDKey(Object _value) {
        this.f334id = System.identityHashCode(_value);
        this.value = _value;
    }

    public int hashCode() {
        return this.f334id;
    }

    public boolean equals(Object other) {
        if (!(other instanceof IDKey)) {
            return false;
        }
        IDKey idKey = (IDKey) other;
        return this.f334id == idKey.f334id && this.value == idKey.value;
    }
}
