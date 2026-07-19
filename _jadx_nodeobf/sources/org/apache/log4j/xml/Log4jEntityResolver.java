package org.apache.log4j.xml;

import java.io.InputStream;
import org.apache.log4j.helpers.LogLog;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes6.dex */
public class Log4jEntityResolver implements EntityResolver {
    @Override // org.xml.sax.EntityResolver
    public InputSource resolveEntity(String publicId, String systemId) {
        if (!systemId.endsWith("log4j.dtd")) {
            return null;
        }
        Class<?> cls = getClass();
        InputStream in = cls.getResourceAsStream("/org/apache/log4j/xml/log4j.dtd");
        if (in == null) {
            LogLog.error(new StringBuffer().append("Could not find [log4j.dtd]. Used [").append(cls.getClassLoader()).append("] class loader in the search.").toString());
            return null;
        }
        return new InputSource(in);
    }
}
