package org.apache.log4j;

import org.apache.log4j.helpers.AppenderAttachableImpl;
import org.apache.log4j.helpers.BoundedFIFO;
import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes6.dex */
class Dispatcher extends Thread {
    private AppenderAttachableImpl aai;

    /* JADX INFO: renamed from: bf */
    private BoundedFIFO f346bf;
    AsyncAppender container;
    private boolean interrupted = false;

    Dispatcher(BoundedFIFO bf, AsyncAppender container) {
        this.f346bf = bf;
        this.container = container;
        this.aai = container.aai;
        setDaemon(true);
        setPriority(1);
        setName(new StringBuffer().append("Dispatcher-").append(getName()).toString());
    }

    void close() {
        synchronized (this.f346bf) {
            this.interrupted = true;
            if (this.f346bf.length() == 0) {
                this.f346bf.notify();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0034, code lost:
    
        r1 = r3.container.aai;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        r2 = r3.aai;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        if (r2 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (r0 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        r2.appendLoopOnAppenders(r0);
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        AppenderAttachableImpl appenderAttachableImpl;
        while (true) {
            synchronized (this.f346bf) {
                try {
                    if (this.f346bf.length() == 0) {
                        if (this.interrupted) {
                            break;
                        } else {
                            try {
                                this.f346bf.wait();
                            } catch (InterruptedException e) {
                            }
                        }
                        this.aai.removeAllAppenders();
                    }
                    LoggingEvent event = this.f346bf.get();
                    try {
                        if (this.f346bf.wasFull()) {
                            this.f346bf.notify();
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        this.aai.removeAllAppenders();
    }
}
