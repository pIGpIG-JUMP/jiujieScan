package jxl.read.biff;

import jxl.biff.RecordData;

/* JADX INFO: loaded from: classes.dex */
class PrintHeadersRecord extends RecordData {
    private boolean printHeaders;

    public PrintHeadersRecord(Record ph) {
        super(ph);
        byte[] data = ph.getData();
        this.printHeaders = data[0] == 1;
    }

    public boolean getPrintHeaders() {
        return this.printHeaders;
    }
}
