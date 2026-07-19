package jxl.write.biff;

import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* JADX INFO: loaded from: classes.dex */
class BOFRecord extends WritableRecordData {
    public static final SheetBOF sheet;
    public static final WorkbookGlobalsBOF workbookGlobals;
    private byte[] data;

    /* JADX INFO: Access modifiers changed from: private */
    static class WorkbookGlobalsBOF {
        private WorkbookGlobalsBOF() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class SheetBOF {
        private SheetBOF() {
        }
    }

    static {
        workbookGlobals = new WorkbookGlobalsBOF();
        sheet = new SheetBOF();
    }

    public BOFRecord(WorkbookGlobalsBOF dummy) {
        super(Type.BOF);
        this.data = new byte[]{0, 6, 5, 0, -14, 21, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }

    public BOFRecord(SheetBOF dummy) {
        super(Type.BOF);
        this.data = new byte[]{0, 6, 16, 0, -14, 21, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}
