package jxl.read.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;
import jxl.biff.Type;

/* JADX INFO: loaded from: classes.dex */
class PasswordRecord extends RecordData {
    private String password;
    private int passwordHash;

    public PasswordRecord(Record t) {
        super(Type.PASSWORD);
        byte[] data = t.getData();
        this.passwordHash = IntegerHelper.getInt(data[0], data[1]);
    }

    public int getPasswordHash() {
        return this.passwordHash;
    }
}
