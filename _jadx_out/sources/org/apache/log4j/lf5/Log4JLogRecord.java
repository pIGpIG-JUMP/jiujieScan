package org.apache.log4j.lf5;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.spi.ThrowableInformation;

/* JADX INFO: loaded from: classes6.dex */
public class Log4JLogRecord extends LogRecord {
    @Override // org.apache.log4j.lf5.LogRecord
    public boolean isSevereLevel() {
        if (!LogLevel.ERROR.equals(getLevel()) && !LogLevel.FATAL.equals(getLevel())) {
            return false;
        }
        return true;
    }

    public void setThrownStackTrace(ThrowableInformation throwableInfo) {
        String[] stackTraceArray = throwableInfo.getThrowableStrRep();
        StringBuffer stackTrace = new StringBuffer();
        for (String str : stackTraceArray) {
            String nextLine = new StringBuffer().append(str).append(StringUtils.f333LF).toString();
            stackTrace.append(nextLine);
        }
        this._thrownStackTrace = stackTrace.toString();
    }
}
