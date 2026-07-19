package org.apache.log4j.or;

/* JADX INFO: loaded from: classes6.dex */
class DefaultRenderer implements ObjectRenderer {
    DefaultRenderer() {
    }

    @Override // org.apache.log4j.or.ObjectRenderer
    public String doRender(Object o) {
        return o.toString();
    }
}
