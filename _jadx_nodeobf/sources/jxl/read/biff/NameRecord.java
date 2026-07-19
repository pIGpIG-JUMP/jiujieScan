package jxl.read.biff;

import java.util.ArrayList;
import jxl.WorkbookSettings;
import jxl.biff.BuiltInName;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;
import jxl.biff.StringHelper;
import jxl.common.Assert;
import jxl.common.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NameRecord extends RecordData {
    private static final int areaReference = 59;
    private static final int builtIn = 32;
    private static final int cellReference = 58;
    private static final int commandMacro = 12;
    private static final int subExpression = 41;
    private static final int union = 16;
    private BuiltInName builtInName;
    private int index;
    private boolean isbiff8;
    private String name;
    private ArrayList ranges;
    private int sheetRef;
    private static Logger logger = Logger.getLogger(NameRecord.class);
    public static Biff7 biff7 = new Biff7();

    /* JADX INFO: Access modifiers changed from: private */
    static class Biff7 {
        private Biff7() {
        }
    }

    public class NameRange {
        private int columnFirst;
        private int columnLast;
        private int externalSheet;
        private int rowFirst;
        private int rowLast;

        NameRange(int s1, int c1, int r1, int c2, int r2) {
            this.columnFirst = c1;
            this.rowFirst = r1;
            this.columnLast = c2;
            this.rowLast = r2;
            this.externalSheet = s1;
        }

        public int getFirstColumn() {
            return this.columnFirst;
        }

        public int getFirstRow() {
            return this.rowFirst;
        }

        public int getLastColumn() {
            return this.columnLast;
        }

        public int getLastRow() {
            return this.rowLast;
        }

        public int getExternalSheet() {
            return this.externalSheet;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0180 A[Catch: all -> 0x027f, TryCatch #1 {all -> 0x027f, blocks: (B:9:0x0053, B:12:0x0058, B:14:0x0062, B:17:0x008e, B:18:0x00a6, B:21:0x00ba, B:23:0x00bd, B:27:0x00fa, B:31:0x0113, B:33:0x013d, B:35:0x0143, B:37:0x0151, B:39:0x0155, B:41:0x0159, B:43:0x015f, B:49:0x017d, B:51:0x0180, B:55:0x01bd, B:59:0x01d6, B:61:0x01f6, B:63:0x01fa, B:65:0x0200, B:67:0x0206, B:68:0x0217, B:70:0x021d, B:44:0x0168, B:46:0x016c, B:74:0x0242, B:78:0x024d, B:77:0x0247, B:8:0x004d), top: B:88:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d5  */
    NameRecord(Record t, WorkbookSettings ws, int ind) {
        char c;
        int c1;
        int columnMask;
        boolean z;
        int columnMask2;
        boolean z2;
        int pos;
        int i;
        super(t);
        this.sheetRef = 0;
        this.index = ind;
        this.isbiff8 = true;
        try {
            this.ranges = new ArrayList();
            byte[] data = getRecord().getData();
            int option = IntegerHelper.getInt(data[0], data[1]);
            int length = data[3];
            this.sheetRef = IntegerHelper.getInt(data[8], data[9]);
            if ((option & 32) != 0) {
                this.builtInName = BuiltInName.getBuiltInName(data[15]);
            } else {
                try {
                    this.name = StringHelper.getString(data, length, 15, ws);
                } catch (Throwable th) {
                    logger.warn("Cannot read name");
                    this.name = "ERROR";
                    return;
                }
            }
            if ((option & 12) != 0) {
                return;
            }
            int pos2 = length + 15;
            byte b = 58;
            if (data[pos2] == 58) {
                int sheet = IntegerHelper.getInt(data[pos2 + 1], data[pos2 + 2]);
                int row = IntegerHelper.getInt(data[pos2 + 3], data[pos2 + 4]);
                int columnMask3 = IntegerHelper.getInt(data[pos2 + 5], data[pos2 + 6]);
                int column = columnMask3 & 255;
                Assert.verify((columnMask3 & 786432) == 0);
                NameRange r = new NameRange(sheet, column, row, column, row);
                this.ranges.add(r);
                return;
            }
            if (data[pos2] == 59) {
                int r1 = pos2;
                while (r1 < data.length) {
                    int sheet1 = IntegerHelper.getInt(data[r1 + 1], data[r1 + 2]);
                    int r2 = IntegerHelper.getInt(data[r1 + 3], data[r1 + 4]);
                    int pos3 = r1;
                    int r3 = IntegerHelper.getInt(data[pos3 + 5], data[pos3 + 6]);
                    int columnMask4 = IntegerHelper.getInt(data[pos3 + 7], data[pos3 + 8]);
                    int c2 = columnMask4 & 255;
                    Assert.verify((columnMask4 & 786432) == 0);
                    int columnMask5 = IntegerHelper.getInt(data[pos3 + 9], data[pos3 + 10]);
                    int c3 = columnMask5 & 255;
                    Assert.verify((columnMask5 & 786432) == 0);
                    NameRange range = new NameRange(sheet1, c2, r2, c3, r3);
                    this.ranges.add(range);
                    r1 = pos3 + 11;
                }
                return;
            }
            if (data[pos2] == 41) {
                if (pos2 >= data.length || data[pos2] == 58 || data[pos2] == 59) {
                    c = ')';
                } else {
                    c = ')';
                    if (data[pos2] == 41) {
                        c1 = pos2 + 3;
                    } else if (data[pos2] == 16) {
                        c1 = pos2 + 1;
                    }
                    while (c1 < data.length) {
                        int sheet2 = IntegerHelper.getInt(data[c1 + 1], data[c1 + 2]);
                        int sheet3 = c1 + 3;
                        int r4 = IntegerHelper.getInt(data[sheet3], data[c1 + 4]);
                        int pos4 = c1;
                        int r5 = IntegerHelper.getInt(data[pos4 + 5], data[pos4 + 6]);
                        columnMask = IntegerHelper.getInt(data[pos4 + 7], data[pos4 + 8]);
                        int c4 = columnMask & 255;
                        if ((columnMask & 786432) == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Assert.verify(z);
                        columnMask2 = IntegerHelper.getInt(data[pos4 + 9], data[pos4 + 10]);
                        int columnMask6 = columnMask2 & 255;
                        if ((columnMask2 & 786432) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Assert.verify(z2);
                        b = b;
                        NameRange range2 = new NameRange(sheet2, c4, r4, columnMask6, r5);
                        this.ranges.add(range2);
                        pos = pos4 + 11;
                        if (pos < data.length || data[pos] == b || data[pos] == 59) {
                            i = 16;
                            c = ')';
                            c1 = pos;
                        } else if (data[pos] == 41) {
                            c = ')';
                            c1 = pos + 3;
                        } else {
                            i = 16;
                            if (data[pos] == 16) {
                                c = ')';
                                c1 = pos + 1;
                            } else {
                                c = ')';
                                c1 = pos;
                            }
                        }
                    }
                    return;
                }
                c1 = pos2;
                while (c1 < data.length) {
                    int sheet4 = IntegerHelper.getInt(data[c1 + 1], data[c1 + 2]);
                    int sheet5 = c1 + 3;
                    int r6 = IntegerHelper.getInt(data[sheet5], data[c1 + 4]);
                    int pos5 = c1;
                    int r7 = IntegerHelper.getInt(data[pos5 + 5], data[pos5 + 6]);
                    columnMask = IntegerHelper.getInt(data[pos5 + 7], data[pos5 + 8]);
                    int c5 = columnMask & 255;
                    if ((columnMask & 786432) == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Assert.verify(z);
                    columnMask2 = IntegerHelper.getInt(data[pos5 + 9], data[pos5 + 10]);
                    int columnMask7 = columnMask2 & 255;
                    if ((columnMask2 & 786432) == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Assert.verify(z2);
                    b = b;
                    NameRange range3 = new NameRange(sheet4, c5, r6, columnMask7, r7);
                    this.ranges.add(range3);
                    pos = pos5 + 11;
                    if (pos < data.length) {
                    }
                    i = 16;
                    c = ')';
                    c1 = pos;
                }
                return;
            }
            String n = this.name;
            if (n == null) {
                n = this.builtInName.getName();
            }
            logger.warn("Cannot read name ranges for " + n + " - setting to empty");
            NameRange range4 = new NameRange(0, 0, 0, 0, 0);
            this.ranges.add(range4);
        } catch (Throwable th2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0101  */
    NameRecord(Record t, WorkbookSettings ws, int ind, Biff7 dummy) {
        int pos;
        super(t);
        this.sheetRef = 0;
        this.index = ind;
        this.isbiff8 = false;
        try {
            this.ranges = new ArrayList();
            byte[] data = getRecord().getData();
            int length = data[3];
            this.sheetRef = IntegerHelper.getInt(data[8], data[9]);
            try {
                this.name = StringHelper.getString(data, length, 14, ws);
                int pos2 = length + 14;
                if (pos2 >= data.length) {
                    return;
                }
                if (data[pos2] == 58) {
                    int sheet = IntegerHelper.getInt(data[pos2 + 11], data[pos2 + 12]);
                    int row = IntegerHelper.getInt(data[pos2 + 15], data[pos2 + 16]);
                    int column = data[pos2 + 17];
                    NameRange r = new NameRange(sheet, column, row, column, row);
                    this.ranges.add(r);
                    return;
                }
                if (data[pos2] != 59) {
                    if (data[pos2] == 41) {
                        if (pos2 >= data.length || data[pos2] == 58 || data[pos2] == 59) {
                            pos = pos2;
                        } else if (data[pos2] == 41) {
                            pos = pos2 + 3;
                        } else if (data[pos2] == 16) {
                            pos = pos2 + 1;
                        } else {
                            pos = pos2;
                        }
                        while (pos < c1) {
                            int sheet1 = IntegerHelper.getInt(data[pos + 11], data[pos + 12]);
                            int sheet2 = pos + 15;
                            int r1 = IntegerHelper.getInt(data[sheet2], data[pos + 16]);
                            int r2 = IntegerHelper.getInt(data[pos + 17], data[pos + 18]);
                            int c1 = data[pos + 19];
                            int c2 = data[pos + 20];
                            NameRange range = new NameRange(sheet1, c1, r1, c2, r2);
                            this.ranges.add(range);
                            pos += 21;
                            if (pos < data.length && data[pos] != 58 && data[pos] != 59) {
                                if (data[pos] == 41) {
                                    pos += 3;
                                } else if (data[pos] == 16) {
                                    pos++;
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                for (int pos3 = pos2; pos3 < c1; pos3 += 21) {
                    int sheet3 = IntegerHelper.getInt(data[pos3 + 11], data[pos3 + 12]);
                    int sheet4 = pos3 + 15;
                    int r3 = IntegerHelper.getInt(data[sheet4], data[pos3 + 16]);
                    int r4 = IntegerHelper.getInt(data[pos3 + 17], data[pos3 + 18]);
                    int c3 = data[pos3 + 19];
                    int c4 = data[pos3 + 20];
                    NameRange range2 = new NameRange(sheet3, c3, r3, c4, r4);
                    this.ranges.add(range2);
                }
            } catch (Throwable th) {
                logger.warn("Cannot read name.");
                this.name = "ERROR";
            }
        } catch (Throwable th2) {
        }
    }

    public String getName() {
        return this.name;
    }

    public BuiltInName getBuiltInName() {
        return this.builtInName;
    }

    public NameRange[] getRanges() {
        NameRange[] nr = new NameRange[this.ranges.size()];
        return (NameRange[]) this.ranges.toArray(nr);
    }

    int getIndex() {
        return this.index;
    }

    public int getSheetRef() {
        return this.sheetRef;
    }

    public void setSheetRef(int i) {
        this.sheetRef = i;
    }

    public byte[] getData() {
        return getRecord().getData();
    }

    public boolean isBiff8() {
        return this.isbiff8;
    }

    public boolean isGlobal() {
        return this.sheetRef == 0;
    }
}
