package org.apache.log4j.spi;

import java.io.PrintWriter;
import java.util.Vector;

/* JADX INFO: compiled from: ThrowableInformation.java */
/* JADX INFO: loaded from: classes6.dex */
class VectorWriter extends PrintWriter {

    /* JADX INFO: renamed from: v */
    private Vector f363v;

    VectorWriter() {
        super(new NullWriter());
        this.f363v = new Vector();
    }

    @Override // java.io.PrintWriter
    public void print(Object o) {
        this.f363v.addElement(o.toString());
    }

    @Override // java.io.PrintWriter
    public void print(char[] chars) {
        this.f363v.addElement(new String(chars));
    }

    @Override // java.io.PrintWriter
    public void print(String s) {
        this.f363v.addElement(s);
    }

    @Override // java.io.PrintWriter
    public void println(Object o) {
        this.f363v.addElement(o.toString());
    }

    @Override // java.io.PrintWriter
    public void println(char[] chars) {
        this.f363v.addElement(new String(chars));
    }

    @Override // java.io.PrintWriter
    public void println(String s) {
        this.f363v.addElement(s);
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] chars) {
        this.f363v.addElement(new String(chars));
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] chars, int off, int len) {
        this.f363v.addElement(new String(chars, off, len));
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String s, int off, int len) {
        this.f363v.addElement(s.substring(off, off + len));
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String s) {
        this.f363v.addElement(s);
    }

    public String[] toStringArray() {
        int len = this.f363v.size();
        String[] sa = new String[len];
        for (int i = 0; i < len; i++) {
            sa[i] = (String) this.f363v.elementAt(i);
        }
        return sa;
    }
}
