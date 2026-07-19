package org.apache.log4j.helpers;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class ISO8601DateFormat extends AbsoluteTimeDateFormat {
    private static long lastTime;
    private static char[] lastTimeString = new char[20];

    public ISO8601DateFormat() {
    }

    public ISO8601DateFormat(TimeZone timeZone) {
        super(timeZone);
    }

    @Override // org.apache.log4j.helpers.AbsoluteTimeDateFormat, java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer sbuf, FieldPosition fieldPosition) {
        char c;
        String month;
        long now = date.getTime();
        int millis = (int) (now % 1000);
        if (now - ((long) millis) != lastTime) {
            ((DateFormat) this).calendar.setTime(date);
            int start = sbuf.length();
            int year = ((DateFormat) this).calendar.get(1);
            sbuf.append(year);
            switch (((DateFormat) this).calendar.get(2)) {
                case 0:
                    month = "-01-";
                    break;
                case 1:
                    month = "-02-";
                    break;
                case 2:
                    month = "-03-";
                    break;
                case 3:
                    month = "-04-";
                    break;
                case 4:
                    month = "-05-";
                    break;
                case 5:
                    month = "-06-";
                    break;
                case 6:
                    month = "-07-";
                    break;
                case 7:
                    month = "-08-";
                    break;
                case 8:
                    month = "-09-";
                    break;
                case 9:
                    month = "-10-";
                    break;
                case 10:
                    month = "-11-";
                    break;
                case 11:
                    month = "-12-";
                    break;
                default:
                    month = "-NA-";
                    break;
            }
            sbuf.append(month);
            int day = ((DateFormat) this).calendar.get(5);
            if (day < 10) {
                sbuf.append('0');
            }
            sbuf.append(day);
            sbuf.append(' ');
            int hour = ((DateFormat) this).calendar.get(11);
            if (hour < 10) {
                sbuf.append('0');
            }
            sbuf.append(hour);
            sbuf.append(':');
            int mins = ((DateFormat) this).calendar.get(12);
            if (mins < 10) {
                sbuf.append('0');
            }
            sbuf.append(mins);
            sbuf.append(':');
            int secs = ((DateFormat) this).calendar.get(13);
            if (secs < 10) {
                sbuf.append('0');
            }
            sbuf.append(secs);
            sbuf.append(',');
            sbuf.getChars(start, sbuf.length(), lastTimeString, 0);
            lastTime = now - ((long) millis);
        } else {
            sbuf.append(lastTimeString);
        }
        if (millis < 100) {
            c = '0';
            sbuf.append('0');
        } else {
            c = '0';
        }
        if (millis < 10) {
            sbuf.append(c);
        }
        sbuf.append(millis);
        return sbuf;
    }

    @Override // org.apache.log4j.helpers.AbsoluteTimeDateFormat, java.text.DateFormat
    public Date parse(String s, ParsePosition pos) {
        return null;
    }
}
