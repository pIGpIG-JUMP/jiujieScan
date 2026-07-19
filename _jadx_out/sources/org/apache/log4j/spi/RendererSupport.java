package org.apache.log4j.spi;

import org.apache.log4j.p009or.ObjectRenderer;
import org.apache.log4j.p009or.RendererMap;

/* JADX INFO: loaded from: classes6.dex */
public interface RendererSupport {
    RendererMap getRendererMap();

    void setRenderer(Class cls, ObjectRenderer objectRenderer);
}
