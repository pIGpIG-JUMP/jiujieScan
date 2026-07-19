package org.apache.log4j.lf5.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.log4j.lf5.LogLevel;
import org.apache.log4j.lf5.LogRecord;

/* JADX INFO: loaded from: classes6.dex */
public class AdapterLogRecord extends LogRecord {
    private static LogLevel severeLevel = null;

    /* JADX INFO: renamed from: sw */
    private static StringWriter f355sw = new StringWriter();

    /* JADX INFO: renamed from: pw */
    private static PrintWriter f354pw = new PrintWriter(f355sw);

    @Override // org.apache.log4j.lf5.LogRecord
    public void setCategory(String category) {
        super.setCategory(category);
        super.setLocation(getLocationInfo(category));
    }

    @Override // org.apache.log4j.lf5.LogRecord
    public boolean isSevereLevel() {
        LogLevel logLevel = severeLevel;
        if (logLevel == null) {
            return false;
        }
        return logLevel.equals(getLevel());
    }

    public static void setSevereLevel(LogLevel level) {
        severeLevel = level;
    }

    public static LogLevel getSevereLevel() {
        return severeLevel;
    }

    protected String getLocationInfo(String category) {
        String stackTrace = stackTraceToString(new Throwable());
        String line = parseLine(stackTrace, category);
        return line;
    }

    protected String stackTraceToString(Throwable t) {
        String s;
        synchronized (f355sw) {
            t.printStackTrace(f354pw);
            s = f355sw.toString();
            f355sw.getBuffer().setLength(0);
        }
        return s;
    }

    protected String parseLine(String trace, String category) {
        int index = trace.indexOf(category);
        if (index == -1) {
            return null;
        }
        String trace2 = trace.substring(index);
        return trace2.substring(0, trace2.indexOf(")") + 1);
    }
}
