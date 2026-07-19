package jxl.demo;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.Cell;
import jxl.CellType;
import jxl.FormulaCell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.biff.CellReferenceHelper;
import jxl.biff.formula.FormulaException;

/* JADX INFO: loaded from: classes.dex */
public class Formulas {
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[Catch: UnsupportedEncodingException -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {UnsupportedEncodingException -> 0x013a, blocks: (B:15:0x0033, B:16:0x0045, B:18:0x004b, B:19:0x0055, B:21:0x0058, B:35:0x008c, B:39:0x00f0), top: B:70:0x0033 }] */
    public Formulas(Workbook w, OutputStream out, String encoding) throws IOException {
        String encoding2;
        StringBuffer sb;
        if (encoding != null && encoding.equals("UnicodeBig")) {
            encoding2 = encoding;
        } else {
            encoding2 = "UTF8";
        }
        try {
            try {
                OutputStreamWriter osw = new OutputStreamWriter(out, encoding2);
                BufferedWriter bw = new BufferedWriter(osw);
                ArrayList parseErrors = new ArrayList();
                for (int sheet = 0; sheet < w.getNumberOfSheets(); sheet++) {
                    try {
                        Sheet s = w.getSheet(sheet);
                        bw.write(s.getName());
                        bw.newLine();
                        Cell c = null;
                        int i = 0;
                        while (i < s.getRows()) {
                            Cell[] row = s.getRow(i);
                            Cell cell = c;
                            int j = 0;
                            Cell c2 = cell;
                            while (j < row.length) {
                                Cell c3 = row[j];
                                if (c3.getType() == CellType.NUMBER_FORMULA) {
                                    FormulaCell nfc = (FormulaCell) c3;
                                    sb = new StringBuffer();
                                    CellReferenceHelper.getCellReference(c3.getColumn(), c3.getRow(), sb);
                                    bw.write("Formula in " + sb.toString() + " value:  " + c3.getContents());
                                    bw.flush();
                                    bw.write(" formula: " + nfc.getFormula());
                                    bw.flush();
                                    bw.newLine();
                                } else {
                                    try {
                                        if (c3.getType() == CellType.STRING_FORMULA || c3.getType() == CellType.BOOLEAN_FORMULA || c3.getType() == CellType.DATE_FORMULA || c3.getType() == CellType.FORMULA_ERROR) {
                                            FormulaCell nfc2 = (FormulaCell) c3;
                                            sb = new StringBuffer();
                                            CellReferenceHelper.getCellReference(c3.getColumn(), c3.getRow(), sb);
                                            try {
                                                bw.write("Formula in " + sb.toString() + " value:  " + c3.getContents());
                                                bw.flush();
                                                bw.write(" formula: " + nfc2.getFormula());
                                                bw.flush();
                                                bw.newLine();
                                            } catch (FormulaException e) {
                                                bw.newLine();
                                                parseErrors.add(s.getName() + '!' + sb.toString() + ": " + e.getMessage());
                                            }
                                        }
                                    } catch (UnsupportedEncodingException e2) {
                                        e = e2;
                                        System.err.println(e.toString());
                                        return;
                                    }
                                }
                                try {
                                    j++;
                                    encoding2 = encoding2;
                                    c2 = c3;
                                } catch (UnsupportedEncodingException e3) {
                                    e = e3;
                                    System.err.println(e.toString());
                                    return;
                                }
                            }
                            i++;
                            c = c2;
                        }
                    } catch (UnsupportedEncodingException e4) {
                        e = e4;
                        System.err.println(e.toString());
                        return;
                    }
                }
                bw.flush();
                bw.close();
                if (parseErrors.size() > 0) {
                    System.err.println();
                    System.err.println("There were " + parseErrors.size() + " errors");
                    Iterator i2 = parseErrors.iterator();
                    while (i2.hasNext()) {
                        System.err.println(i2.next());
                    }
                }
            } catch (UnsupportedEncodingException e5) {
                e = e5;
            }
        } catch (UnsupportedEncodingException e6) {
            e = e6;
        }
    }
}
