package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* JADX INFO: loaded from: classes.dex */
class BackupRecord extends WritableRecordData {
    private boolean backup;
    private byte[] data;

    public BackupRecord(boolean bu) {
        super(Type.BACKUP);
        this.backup = bu;
        byte[] bArr = new byte[2];
        this.data = bArr;
        if (bu) {
            IntegerHelper.getTwoBytes(1, bArr, 0);
        }
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}
