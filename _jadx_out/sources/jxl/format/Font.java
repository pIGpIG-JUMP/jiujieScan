package jxl.format;

/* JADX INFO: loaded from: classes.dex */
public interface Font {
    int getBoldWeight();

    Colour getColour();

    String getName();

    int getPointSize();

    ScriptStyle getScriptStyle();

    UnderlineStyle getUnderlineStyle();

    boolean isItalic();

    boolean isStruckout();
}
