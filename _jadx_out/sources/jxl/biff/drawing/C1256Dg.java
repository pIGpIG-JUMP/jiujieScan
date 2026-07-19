package jxl.biff.drawing;

import jxl.biff.IntegerHelper;

/* JADX INFO: renamed from: jxl.biff.drawing.Dg */
/* JADX INFO: loaded from: classes.dex */
class C1256Dg extends EscherAtom {
    private byte[] data;
    private int drawingId;
    private int seed;
    private int shapeCount;

    public C1256Dg(EscherRecordData erd) {
        super(erd);
        this.drawingId = getInstance();
        byte[] bytes = getBytes();
        this.shapeCount = IntegerHelper.getInt(bytes[0], bytes[1], bytes[2], bytes[3]);
        this.seed = IntegerHelper.getInt(bytes[4], bytes[5], bytes[6], bytes[7]);
    }

    public C1256Dg(int numDrawings) {
        super(EscherRecordType.f281DG);
        this.drawingId = 1;
        int i = numDrawings + 1;
        this.shapeCount = i;
        this.seed = i + 1024 + 1;
        setInstance(1);
    }

    public int getDrawingId() {
        return this.drawingId;
    }

    int getShapeCount() {
        return this.shapeCount;
    }

    @Override // jxl.biff.drawing.EscherAtom, jxl.biff.drawing.EscherRecord
    byte[] getData() {
        byte[] bArr = new byte[8];
        this.data = bArr;
        IntegerHelper.getFourBytes(this.shapeCount, bArr, 0);
        IntegerHelper.getFourBytes(this.seed, this.data, 4);
        return setHeaderData(this.data);
    }
}
