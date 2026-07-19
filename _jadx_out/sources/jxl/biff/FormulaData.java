package jxl.biff;

import jxl.Cell;
import jxl.biff.formula.FormulaException;

/* JADX INFO: loaded from: classes.dex */
public interface FormulaData extends Cell {
    byte[] getFormulaData() throws FormulaException;
}
