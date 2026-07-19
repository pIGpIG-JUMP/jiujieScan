package org.apache.log4j.spi;

import java.io.Writer;

/* JADX INFO: compiled from: ThrowableInformation.java */
/* JADX INFO: loaded from: classes6.dex */
class NullWriter extends Writer {
    NullWriter() {
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(char[] cbuf, int off, int len) {
    }
}
