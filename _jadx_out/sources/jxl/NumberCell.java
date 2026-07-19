package jxl;

import java.text.NumberFormat;

/* JADX INFO: loaded from: classes.dex */
public interface NumberCell extends Cell {
    NumberFormat getNumberFormat();

    double getValue();
}
