package com.jiujie.scamqode.aesrsautil;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.UByte;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ConvertUtils {
    private static final DecimalFormat simpleFormat = new DecimalFormat("####");

    public static final boolean objectToBoolean(Object o) {
        if (o != null) {
            return Boolean.valueOf(o.toString()).booleanValue();
        }
        return false;
    }

    public static final int objectToInt(Object o) {
        if (o instanceof Number) {
            return ((Number) o).intValue();
        }
        if (o == null) {
            return -1;
        }
        try {
            return Integer.parseInt(o.toString());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static final short objectToShort(Object o) {
        if (o instanceof Number) {
            return ((Number) o).shortValue();
        }
        if (o == null) {
            return (short) -1;
        }
        try {
            return Short.parseShort(o.toString());
        } catch (NumberFormatException e) {
            return (short) -1;
        }
    }

    public static final double objectToDouble(Object o) {
        if (o instanceof Number) {
            return ((Number) o).doubleValue();
        }
        if (o == null) {
            return -1.0d;
        }
        try {
            return Double.parseDouble(o.toString());
        } catch (NumberFormatException e) {
            return -1.0d;
        }
    }

    public static final long objectToLong(Object o) {
        if (o instanceof Number) {
            return ((Number) o).longValue();
        }
        if (o == null) {
            return -1L;
        }
        try {
            return Long.parseLong(o.toString());
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    public static final String objectToString(Object obj, DecimalFormat fmt) {
        fmt.setDecimalSeparatorAlwaysShown(false);
        if (obj instanceof Double) {
            return fmt.format(((Double) obj).doubleValue());
        }
        if (obj instanceof Long) {
            return fmt.format(((Long) obj).longValue());
        }
        return obj.toString();
    }

    public static final Object getObjectValue(String value) {
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException e) {
            try {
                return Double.valueOf(value);
            } catch (NumberFormatException e2) {
                return value;
            }
        }
    }

    public static String longToSimpleString(long value) {
        return simpleFormat.format(value);
    }

    public static String asHex(byte[] hash) {
        return toHex(hash);
    }

    public static String toHex(byte[] input) {
        if (input == null) {
            return null;
        }
        StringBuffer output = new StringBuffer(input.length * 2);
        for (byte b : input) {
            int current = b & UByte.MAX_VALUE;
            if (current < 16) {
                output.append("0");
            }
            output.append(Integer.toString(current, 16));
        }
        return output.toString();
    }

    public static byte[] fromHex(String input) {
        if (input == null) {
            return null;
        }
        byte[] output = new byte[input.length() / 2];
        for (int i = 0; i < output.length; i++) {
            output[i] = (byte) Integer.parseInt(input.substring(i * 2, (i + 1) * 2), 16);
        }
        return output;
    }

    public static String stringToHexString(String input, String encoding) throws UnsupportedEncodingException {
        if (input != null) {
            return toHex(input.getBytes(encoding));
        }
        return null;
    }

    public static String stringToHexString(String input) {
        try {
            return stringToHexString(input, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 encoding is not supported by JVM");
        }
    }

    public static String hexStringToString(String input, String encoding) throws UnsupportedEncodingException {
        if (input != null) {
            return new String(fromHex(input), encoding);
        }
        return null;
    }

    public static String hexStringToString(String input) {
        try {
            return hexStringToString(input, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 encoding is not supported by JVM");
        }
    }

    public static String timeZoneToCode(TimeZone tz) {
        return timeZoneToString(tz);
    }

    public static TimeZone codeToTimeZone(String tzString) {
        return stringToTimeZone(tzString);
    }

    public static String timeZoneToString(TimeZone tz) {
        return tz != null ? tz.getID() : "";
    }

    public static TimeZone stringToTimeZone(String tzString) {
        return TimeZone.getTimeZone(tzString != null ? tzString : "");
    }

    public static String localeToCode(Locale aLocale) {
        return localeToString(aLocale);
    }

    public static Locale codeToLocale(String locString) {
        return stringToLocale(locString);
    }

    public static String localeToString(Locale loc) {
        return loc != null ? loc.toString() : "";
    }

    public static Locale stringToLocale(String locString) {
        String locString2 = locString != null ? locString.trim() : "";
        if (locString2.equals("")) {
            return new Locale("", "", "");
        }
        int pos = locString2.indexOf(95);
        if (pos == -1) {
            return new Locale(locString2, "", "");
        }
        String language = locString2.substring(0, pos);
        String locString3 = locString2.substring(pos + 1);
        int pos2 = locString3.indexOf(95);
        if (pos2 == -1) {
            return new Locale(language, locString3, "");
        }
        String country = locString3.substring(0, pos2);
        return new Locale(language, country, locString3.substring(pos2 + 1));
    }

    public static Date dateToSQLDate(java.util.Date d) {
        if (d != null) {
            return new Date(d.getTime());
        }
        return null;
    }

    public static Time dateToSQLTime(java.util.Date d) {
        if (d != null) {
            return new Time(d.getTime());
        }
        return null;
    }

    public static Timestamp dateToSQLTimestamp(java.util.Date d) {
        if (d != null) {
            return new Timestamp(d.getTime());
        }
        return null;
    }

    public static java.util.Date sqlTimestampToDate(Timestamp t) {
        if (t != null) {
            return new java.util.Date(Math.round(t.getTime() + (((double) t.getNanos()) / 1000000.0d)));
        }
        return null;
    }

    public static Timestamp getCurrentDate() {
        Calendar c = Calendar.getInstance();
        c.set(c.get(1), c.get(2), c.get(5), 0, 0, 0);
        Timestamp t = new Timestamp(c.getTime().getTime());
        t.setNanos(0);
        return t;
    }

    public static java.util.Date getDate(int y, int m, int d, boolean inclusive) {
        Calendar c = Calendar.getInstance();
        c.clear();
        if (c.getActualMinimum(1) > y || y > c.getActualMaximum(1)) {
            return null;
        }
        c.set(1, y);
        if (c.getActualMinimum(2) <= m && m <= c.getActualMaximum(2)) {
            c.set(2, m);
            if (c.getActualMinimum(5) <= d && d <= c.getActualMaximum(5)) {
                c.set(5, d);
            }
        }
        if (inclusive) {
            c.add(5, 1);
            c.add(14, -1);
        }
        java.util.Date dt = c.getTime();
        return dt;
    }

    public static java.util.Date getDateStart(java.util.Date d) {
        Calendar c = new GregorianCalendar();
        c.clear();
        Calendar co = new GregorianCalendar();
        co.setTime(d);
        c.set(5, co.get(5));
        c.set(2, co.get(2));
        c.set(1, co.get(1));
        return c.getTime();
    }

    public static java.util.Date getDateEnd(java.util.Date d) {
        Calendar c = Calendar.getInstance();
        c.clear();
        Calendar co = Calendar.getInstance();
        co.setTime(d);
        c.set(5, co.get(5));
        c.set(2, co.get(2));
        c.set(1, co.get(1));
        c.add(5, 1);
        c.add(14, -1);
        return c.getTime();
    }

    public static double roundNumber(double rowNumber, int roundingPoint) {
        double base = Math.pow(10.0d, roundingPoint);
        return Math.round(rowNumber * base) / base;
    }

    public static Object getObject(String type, String value) throws Exception {
        String type2 = type.toLowerCase();
        if (TypedValues.Custom.S_BOOLEAN.equals(type2)) {
            return Boolean.valueOf(value);
        }
        if ("byte".equals(type2)) {
            return Byte.valueOf(value);
        }
        if ("short".equals(type2)) {
            return Short.valueOf(value);
        }
        if ("char".equals(type2)) {
            if (value.length() != 1) {
                throw new NumberFormatException("Argument is not a character!");
            }
            return Character.valueOf(value.toCharArray()[0]);
        }
        if ("int".equals(type2)) {
            return Integer.valueOf(value);
        }
        if ("long".equals(type2)) {
            return Long.valueOf(value);
        }
        if (TypedValues.Custom.S_FLOAT.equals(type2)) {
            return Float.valueOf(value);
        }
        if ("double".equals(type2)) {
            return Double.valueOf(value);
        }
        if (TypedValues.Custom.S_STRING.equals(type2)) {
            return value;
        }
        Object[] objs = {value};
        return Class.forName(type2).getConstructor(String.class).newInstance(objs);
    }

    private ConvertUtils() {
    }
}
