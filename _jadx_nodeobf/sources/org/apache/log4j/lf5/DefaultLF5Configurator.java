package org.apache.log4j.lf5;

import java.io.IOException;
import java.net.URL;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.spi.Configurator;
import org.apache.log4j.spi.LoggerRepository;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultLF5Configurator implements Configurator {
    static /* synthetic */ Class class$org$apache$log4j$lf5$DefaultLF5Configurator;

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    private DefaultLF5Configurator() {
    }

    public static void configure() throws IOException {
        Class clsClass$ = class$org$apache$log4j$lf5$DefaultLF5Configurator;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.lf5.DefaultLF5Configurator");
            class$org$apache$log4j$lf5$DefaultLF5Configurator = clsClass$;
        }
        URL configFileResource = clsClass$.getResource("/org/apache/log4j/lf5/config/defaultconfig.properties");
        if (configFileResource != null) {
            PropertyConfigurator.configure(configFileResource);
            return;
        }
        throw new IOException(new StringBuffer().append("Error: Unable to open the resource").append("/org/apache/log4j/lf5/config/defaultconfig.properties").toString());
    }

    @Override // org.apache.log4j.spi.Configurator
    public void doConfigure(URL configURL, LoggerRepository repository) {
        throw new IllegalStateException("This class should NOT be instantiated!");
    }
}
