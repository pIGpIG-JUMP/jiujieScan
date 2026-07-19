package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LazyInitializer<T> implements ConcurrentInitializer<T> {
    private static final Object NO_INIT = new Object();
    private volatile T object = (T) NO_INIT;

    protected abstract T initialize() throws ConcurrentException;

    @Override // org.apache.commons.lang3.concurrent.ConcurrentInitializer
    public T get() throws ConcurrentException {
        T result = this.object;
        Object obj = NO_INIT;
        if (result == obj) {
            synchronized (this) {
                result = this.object;
                if (result == obj) {
                    T tInitialize = initialize();
                    result = tInitialize;
                    this.object = tInitialize;
                }
            }
        }
        return result;
    }
}
