package org.apache.log4j.helpers;

import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes6.dex */
public class CyclicBuffer {

    /* JADX INFO: renamed from: ea */
    LoggingEvent[] f350ea;
    int first;
    int last;
    int maxSize;
    int numElems;

    public CyclicBuffer(int maxSize) throws IllegalArgumentException {
        if (maxSize < 1) {
            throw new IllegalArgumentException(new StringBuffer().append("The maxSize argument (").append(maxSize).append(") is not a positive integer.").toString());
        }
        this.maxSize = maxSize;
        this.f350ea = new LoggingEvent[maxSize];
        this.first = 0;
        this.last = 0;
        this.numElems = 0;
    }

    public void add(LoggingEvent event) {
        LoggingEvent[] loggingEventArr = this.f350ea;
        int i = this.last;
        loggingEventArr[i] = event;
        int i2 = i + 1;
        this.last = i2;
        int i3 = this.maxSize;
        if (i2 == i3) {
            this.last = 0;
        }
        int i4 = this.numElems;
        if (i4 < i3) {
            this.numElems = i4 + 1;
            return;
        }
        int i5 = this.first + 1;
        this.first = i5;
        if (i5 == i3) {
            this.first = 0;
        }
    }

    public LoggingEvent get(int i) {
        if (i < 0 || i >= this.numElems) {
            return null;
        }
        return this.f350ea[(this.first + i) % this.maxSize];
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public LoggingEvent get() {
        LoggingEvent r = null;
        int i = this.numElems;
        if (i > 0) {
            this.numElems = i - 1;
            LoggingEvent[] loggingEventArr = this.f350ea;
            int i2 = this.first;
            r = loggingEventArr[i2];
            loggingEventArr[i2] = null;
            int i3 = i2 + 1;
            this.first = i3;
            if (i3 == this.maxSize) {
                this.first = 0;
            }
        }
        return r;
    }

    public int length() {
        return this.numElems;
    }

    public void resize(int newSize) {
        if (newSize < 0) {
            throw new IllegalArgumentException(new StringBuffer().append("Negative array size [").append(newSize).append("] not allowed.").toString());
        }
        int loopLen = this.numElems;
        if (newSize == loopLen) {
            return;
        }
        LoggingEvent[] temp = new LoggingEvent[newSize];
        if (newSize < loopLen) {
            loopLen = newSize;
        }
        for (int i = 0; i < loopLen; i++) {
            LoggingEvent[] loggingEventArr = this.f350ea;
            int i2 = this.first;
            temp[i] = loggingEventArr[i2];
            loggingEventArr[i2] = null;
            int i3 = i2 + 1;
            this.first = i3;
            if (i3 == this.numElems) {
                this.first = 0;
            }
        }
        this.f350ea = temp;
        this.first = 0;
        this.numElems = loopLen;
        this.maxSize = newSize;
        if (loopLen == newSize) {
            this.last = 0;
        } else {
            this.last = loopLen;
        }
    }
}
