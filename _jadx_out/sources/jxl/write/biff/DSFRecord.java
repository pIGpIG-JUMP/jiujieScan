package jxl.write.biff;

import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* JADX INFO: loaded from: classes.dex */
class DSFRecord extends WritableRecordData {
    private byte[] data;

    public DSFRecord() {
        super(Type.DSF);
        this.data = new byte[]{0, 0};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}
