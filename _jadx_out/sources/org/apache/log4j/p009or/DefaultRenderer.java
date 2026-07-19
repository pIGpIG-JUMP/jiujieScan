package org.apache.log4j.p009or;

/* JADX INFO: loaded from: classes6.dex */
class DefaultRenderer implements ObjectRenderer {
    DefaultRenderer() {
    }

    @Override // org.apache.log4j.p009or.ObjectRenderer
    public String doRender(Object o) {
        return o.toString();
    }
}
