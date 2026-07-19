package org.apache.log4j.spi;

import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public interface Configurator {
    public static final String INHERITED = "inherited";
    public static final String NULL = "null";

    void doConfigure(URL url, LoggerRepository loggerRepository);
}
