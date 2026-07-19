package jxl.write.biff;

import androidx.exifinterface.media.ExifInterface;
import jxl.biff.FormatRecord;

/* JADX INFO: loaded from: classes.dex */
public class DateFormatRecord extends FormatRecord {
    protected DateFormatRecord(String fmt) {
        String fs = replace(fmt, "a", "AM/PM");
        setFormatString(replace(fs, ExifInterface.LATITUDE_SOUTH, "0"));
    }
}
