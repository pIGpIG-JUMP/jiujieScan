package jxl.biff.drawing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.common.Logger;
import jxl.write.biff.File;

/* JADX INFO: loaded from: classes.dex */
public class SheetDrawingWriter {
    private static Logger logger = Logger.getLogger(SheetDrawingWriter.class);
    private Chart[] charts = new Chart[0];
    private ArrayList drawings;
    private boolean drawingsModified;
    private WorkbookSettings workbookSettings;

    public SheetDrawingWriter(WorkbookSettings ws) {
    }

    public void setDrawings(ArrayList dr, boolean mod) {
        this.drawings = dr;
        this.drawingsModified = mod;
    }

    public void write(File outputFile) throws IOException {
        int len;
        if (this.drawings.size() == 0 && this.charts.length == 0) {
            return;
        }
        boolean modified = this.drawingsModified;
        int numImages = this.drawings.size();
        Iterator i = this.drawings.iterator();
        while (i.hasNext() && !modified) {
            DrawingGroupObject d = (DrawingGroupObject) i.next();
            if (d.getOrigin() != Origin.READ) {
                modified = true;
            }
        }
        if (numImages > 0 && !modified) {
            DrawingGroupObject d2 = (DrawingGroupObject) this.drawings.get(0);
            if (!d2.isFirst()) {
                modified = true;
            }
        }
        if (numImages == 0) {
            Chart[] chartArr = this.charts;
            if (chartArr.length == 1 && chartArr[0].getMsoDrawingRecord() == null) {
                modified = false;
            }
        }
        if (!modified) {
            writeUnmodified(outputFile);
            return;
        }
        Object[] spContainerData = new Object[this.charts.length + numImages];
        int length = 0;
        EscherContainer firstSpContainer = null;
        for (int i2 = 0; i2 < numImages; i2++) {
            DrawingGroupObject drawing = (DrawingGroupObject) this.drawings.get(i2);
            EscherContainer spc = drawing.getSpContainer();
            if (spc != null) {
                byte[] data = spc.getData();
                spContainerData[i2] = data;
                if (i2 == 0) {
                    firstSpContainer = spc;
                } else {
                    length += data.length;
                }
            }
        }
        int i3 = 0;
        while (true) {
            Chart[] chartArr2 = this.charts;
            if (i3 >= chartArr2.length) {
                break;
            }
            EscherContainer spContainer = chartArr2[i3].getSpContainer();
            byte[] data2 = spContainer.setHeaderData(spContainer.getBytes());
            spContainerData[i3 + numImages] = data2;
            if (i3 == 0 && numImages == 0) {
                firstSpContainer = spContainer;
            } else {
                length += data2.length;
            }
            i3++;
        }
        DgContainer dgContainer = new DgContainer();
        C1256Dg dg = new C1256Dg(this.charts.length + numImages);
        dgContainer.add(dg);
        SpgrContainer spgrContainer = new SpgrContainer();
        SpContainer spContainer2 = new SpContainer();
        Spgr spgr = new Spgr();
        spContainer2.add(spgr);
        C1257Sp sp = new C1257Sp(ShapeType.MIN, 1024, 5);
        spContainer2.add(sp);
        spgrContainer.add(spContainer2);
        spgrContainer.add(firstSpContainer);
        dgContainer.add(spgrContainer);
        byte[] firstMsoData = dgContainer.getData();
        IntegerHelper.getFourBytes(IntegerHelper.getInt(firstMsoData[4], firstMsoData[5], firstMsoData[6], firstMsoData[7]) + length, firstMsoData, 4);
        int len2 = IntegerHelper.getInt(firstMsoData[28], firstMsoData[29], firstMsoData[30], firstMsoData[31]);
        IntegerHelper.getFourBytes(len2 + length, firstMsoData, 28);
        if (numImages > 0 && ((DrawingGroupObject) this.drawings.get(0)).isFormObject()) {
            byte[] msodata2 = new byte[firstMsoData.length - 8];
            System.arraycopy(firstMsoData, 0, msodata2, 0, msodata2.length);
            firstMsoData = msodata2;
        }
        MsoDrawingRecord msoDrawingRecord = new MsoDrawingRecord(firstMsoData);
        outputFile.write(msoDrawingRecord);
        if (numImages > 0) {
            DrawingGroupObject firstDrawing = (DrawingGroupObject) this.drawings.get(0);
            firstDrawing.writeAdditionalRecords(outputFile);
        } else {
            Chart chart = this.charts[0];
            ObjRecord objRecord = chart.getObjRecord();
            outputFile.write(objRecord);
            outputFile.write(chart);
        }
        int i4 = 1;
        while (i4 < spContainerData.length) {
            byte[] bytes = (byte[]) spContainerData[i4];
            if (i4 < numImages) {
                len = len2;
                if (((DrawingGroupObject) this.drawings.get(i4)).isFormObject()) {
                    byte[] bytes2 = new byte[bytes.length - 8];
                    System.arraycopy(bytes, 0, bytes2, 0, bytes2.length);
                    bytes = bytes2;
                }
            } else {
                len = len2;
            }
            msoDrawingRecord = new MsoDrawingRecord(bytes);
            outputFile.write(msoDrawingRecord);
            if (i4 < numImages) {
                DrawingGroupObject d3 = (DrawingGroupObject) this.drawings.get(i4);
                d3.writeAdditionalRecords(outputFile);
            } else {
                Chart chart2 = this.charts[i4 - numImages];
                ObjRecord objRecord2 = chart2.getObjRecord();
                outputFile.write(objRecord2);
                outputFile.write(chart2);
            }
            i4++;
            len2 = len;
            spContainerData = spContainerData;
        }
        for (DrawingGroupObject dgo2 : this.drawings) {
            dgo2.writeTailRecords(outputFile);
        }
    }

    private void writeUnmodified(File outputFile) throws IOException {
        if (this.charts.length == 0 && this.drawings.size() == 0) {
            return;
        }
        if (this.charts.length == 0 && this.drawings.size() != 0) {
            for (DrawingGroupObject d : this.drawings) {
                outputFile.write(d.getMsoDrawingRecord());
                d.writeAdditionalRecords(outputFile);
            }
            Iterator i = this.drawings.iterator();
            while (i.hasNext()) {
                ((DrawingGroupObject) i.next()).writeTailRecords(outputFile);
            }
            return;
        }
        if (this.drawings.size() == 0 && this.charts.length != 0) {
            int i2 = 0;
            while (true) {
                Chart[] chartArr = this.charts;
                if (i2 < chartArr.length) {
                    Chart curChart = chartArr[i2];
                    if (curChart.getMsoDrawingRecord() != null) {
                        outputFile.write(curChart.getMsoDrawingRecord());
                    }
                    if (curChart.getObjRecord() != null) {
                        outputFile.write(curChart.getObjRecord());
                    }
                    outputFile.write(curChart);
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            int numDrawings = this.drawings.size();
            int length = 0;
            Chart[] chartArr2 = this.charts;
            EscherContainer[] spContainers = new EscherContainer[chartArr2.length + numDrawings];
            boolean[] isFormObject = new boolean[chartArr2.length + numDrawings];
            for (int i3 = 0; i3 < numDrawings; i3++) {
                DrawingGroupObject d2 = (DrawingGroupObject) this.drawings.get(i3);
                spContainers[i3] = d2.getSpContainer();
                if (i3 > 0) {
                    length += spContainers[i3].getLength();
                }
                if (d2.isFormObject()) {
                    isFormObject[i3] = true;
                }
            }
            int i4 = 0;
            while (true) {
                Chart[] chartArr3 = this.charts;
                if (i4 >= chartArr3.length) {
                    break;
                }
                spContainers[i4 + numDrawings] = chartArr3[i4].getSpContainer();
                length += spContainers[i4 + numDrawings].getLength();
                i4++;
            }
            DgContainer dgContainer = new DgContainer();
            C1256Dg dg = new C1256Dg(this.charts.length + numDrawings);
            dgContainer.add(dg);
            SpgrContainer spgrContainer = new SpgrContainer();
            SpContainer spContainer = new SpContainer();
            Spgr spgr = new Spgr();
            spContainer.add(spgr);
            C1257Sp sp = new C1257Sp(ShapeType.MIN, 1024, 5);
            spContainer.add(sp);
            spgrContainer.add(spContainer);
            spgrContainer.add(spContainers[0]);
            dgContainer.add(spgrContainer);
            byte[] firstMsoData = dgContainer.getData();
            IntegerHelper.getFourBytes(IntegerHelper.getInt(firstMsoData[4], firstMsoData[5], firstMsoData[6], firstMsoData[7]) + length, firstMsoData, 4);
            int len = IntegerHelper.getInt(firstMsoData[28], firstMsoData[29], firstMsoData[30], firstMsoData[31]);
            IntegerHelper.getFourBytes(len + length, firstMsoData, 28);
            if (isFormObject[0]) {
                byte[] cbytes = new byte[firstMsoData.length - 8];
                System.arraycopy(firstMsoData, 0, cbytes, 0, cbytes.length);
                firstMsoData = cbytes;
            }
            MsoDrawingRecord msoDrawingRecord = new MsoDrawingRecord(firstMsoData);
            outputFile.write(msoDrawingRecord);
            DrawingGroupObject dgo = (DrawingGroupObject) this.drawings.get(0);
            dgo.writeAdditionalRecords(outputFile);
            int i5 = 1;
            while (true) {
                int length2 = length;
                int length3 = spContainers.length;
                if (i5 >= length3) {
                    break;
                }
                byte[] bytes = spContainers[i5].getBytes();
                int len2 = len;
                byte[] bytes2 = spContainers[i5].setHeaderData(bytes);
                boolean[] isFormObject2 = isFormObject;
                if (isFormObject[i5]) {
                    byte[] cbytes2 = new byte[bytes2.length - 8];
                    System.arraycopy(bytes2, 0, cbytes2, 0, cbytes2.length);
                    bytes2 = cbytes2;
                }
                MsoDrawingRecord msoDrawingRecord2 = new MsoDrawingRecord(bytes2);
                outputFile.write(msoDrawingRecord2);
                if (i5 < numDrawings) {
                    DrawingGroupObject dgo2 = (DrawingGroupObject) this.drawings.get(i5);
                    dgo2.writeAdditionalRecords(outputFile);
                } else {
                    Chart chart = this.charts[i5 - numDrawings];
                    ObjRecord objRecord = chart.getObjRecord();
                    outputFile.write(objRecord);
                    outputFile.write(chart);
                }
                i5++;
                length = length2;
                len = len2;
                isFormObject = isFormObject2;
                spContainers = spContainers;
            }
            for (DrawingGroupObject dgo3 : this.drawings) {
                dgo3.writeTailRecords(outputFile);
            }
        }
    }

    public void setCharts(Chart[] ch) {
        this.charts = ch;
    }

    public Chart[] getCharts() {
        return this.charts;
    }
}
