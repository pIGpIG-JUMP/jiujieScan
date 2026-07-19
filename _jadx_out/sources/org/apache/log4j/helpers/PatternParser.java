package org.apache.log4j.helpers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Layout;
import org.apache.log4j.spi.LocationInfo;
import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes6.dex */
public class PatternParser {
    static final int CLASS_LOCATION_CONVERTER = 1002;
    private static final int CONVERTER_STATE = 1;
    private static final int DOT_STATE = 3;
    private static final char ESCAPE_CHAR = '%';
    static final int FILE_LOCATION_CONVERTER = 1004;
    static final int FULL_LOCATION_CONVERTER = 1000;
    static final int LEVEL_CONVERTER = 2002;
    static final int LINE_LOCATION_CONVERTER = 1003;
    private static final int LITERAL_STATE = 0;
    private static final int MAX_STATE = 5;
    static final int MESSAGE_CONVERTER = 2004;
    static final int METHOD_LOCATION_CONVERTER = 1001;
    private static final int MINUS_STATE = 2;
    private static final int MIN_STATE = 4;
    static final int NDC_CONVERTER = 2003;
    static final int RELATIVE_TIME_CONVERTER = 2000;
    static final int THREAD_CONVERTER = 2001;
    static /* synthetic */ Class class$java$text$DateFormat;
    PatternConverter head;

    /* JADX INFO: renamed from: i */
    protected int f351i;
    protected String pattern;
    protected int patternLength;
    PatternConverter tail;
    protected StringBuffer currentLiteral = new StringBuffer(32);
    protected FormattingInfo formattingInfo = new FormattingInfo();
    int state = 0;

    public PatternParser(String pattern) {
        this.pattern = pattern;
        this.patternLength = pattern.length();
    }

    private void addToList(PatternConverter pc) {
        if (this.head == null) {
            this.tail = pc;
            this.head = pc;
        } else {
            this.tail.next = pc;
            this.tail = pc;
        }
    }

    protected String extractOption() {
        int end;
        int i;
        int i2 = this.f351i;
        if (i2 < this.patternLength && this.pattern.charAt(i2) == '{' && (end = this.pattern.indexOf(125, this.f351i)) > (i = this.f351i)) {
            String r = this.pattern.substring(i + 1, end);
            this.f351i = end + 1;
            return r;
        }
        return null;
    }

    protected int extractPrecisionOption() {
        String opt = extractOption();
        int r = 0;
        if (opt == null) {
            return 0;
        }
        try {
            r = Integer.parseInt(opt);
            if (r <= 0) {
                LogLog.error(new StringBuffer().append("Precision option (").append(opt).append(") isn't a positive integer.").toString());
                return 0;
            }
            return r;
        } catch (NumberFormatException e) {
            LogLog.error(new StringBuffer().append("Category option \"").append(opt).append("\" not a decimal integer.").toString(), e);
            return r;
        }
    }

    public PatternConverter parse() {
        this.f351i = 0;
        while (true) {
            int i = this.f351i;
            if (i < this.patternLength) {
                String str = this.pattern;
                this.f351i = i + 1;
                char c = str.charAt(i);
                switch (this.state) {
                    case 0:
                        int i2 = this.f351i;
                        if (i2 == this.patternLength) {
                            this.currentLiteral.append(c);
                            break;
                        } else if (c == '%') {
                            switch (this.pattern.charAt(i2)) {
                                case '%':
                                    this.currentLiteral.append(c);
                                    this.f351i++;
                                    break;
                                case 'n':
                                    this.currentLiteral.append(Layout.LINE_SEP);
                                    this.f351i++;
                                    break;
                                default:
                                    if (this.currentLiteral.length() != 0) {
                                        addToList(new LiteralPatternConverter(this.currentLiteral.toString()));
                                    }
                                    this.currentLiteral.setLength(0);
                                    this.currentLiteral.append(c);
                                    this.state = 1;
                                    this.formattingInfo.reset();
                                    break;
                            }
                        } else {
                            this.currentLiteral.append(c);
                            break;
                        }
                        break;
                    case 1:
                        this.currentLiteral.append(c);
                        switch (c) {
                            case '-':
                                this.formattingInfo.leftAlign = true;
                                break;
                            case '.':
                                this.state = 3;
                                break;
                            default:
                                if (c >= '0' && c <= '9') {
                                    this.formattingInfo.min = c - '0';
                                    this.state = 4;
                                } else {
                                    finalizeConverter(c);
                                }
                                break;
                        }
                        break;
                    case 3:
                        this.currentLiteral.append(c);
                        if (c >= '0' && c <= '9') {
                            this.formattingInfo.max = c - '0';
                            this.state = 5;
                        } else {
                            LogLog.error(new StringBuffer().append("Error occured in position ").append(this.f351i).append(".\n Was expecting digit, instead got char \"").append(c).append("\".").toString());
                            this.state = 0;
                        }
                        break;
                    case 4:
                        this.currentLiteral.append(c);
                        if (c >= '0' && c <= '9') {
                            FormattingInfo formattingInfo = this.formattingInfo;
                            formattingInfo.min = (formattingInfo.min * 10) + (c - '0');
                        } else if (c == '.') {
                            this.state = 3;
                        } else {
                            finalizeConverter(c);
                        }
                        break;
                    case 5:
                        this.currentLiteral.append(c);
                        if (c >= '0' && c <= '9') {
                            FormattingInfo formattingInfo2 = this.formattingInfo;
                            formattingInfo2.max = (formattingInfo2.max * 10) + (c - '0');
                        } else {
                            finalizeConverter(c);
                            this.state = 0;
                        }
                        break;
                }
            } else {
                if (this.currentLiteral.length() != 0) {
                    addToList(new LiteralPatternConverter(this.currentLiteral.toString()));
                }
                return this.head;
            }
        }
    }

    protected void finalizeConverter(char c) {
        PatternConverter pc;
        DateFormat df;
        switch (c) {
            case 'C':
                pc = new ClassNamePatternConverter(this, this.formattingInfo, extractPrecisionOption());
                this.currentLiteral.setLength(0);
                break;
            case 'F':
                pc = new LocationPatternConverter(this, this.formattingInfo, 1004);
                this.currentLiteral.setLength(0);
                break;
            case 'L':
                pc = new LocationPatternConverter(this, this.formattingInfo, 1003);
                this.currentLiteral.setLength(0);
                break;
            case 'M':
                pc = new LocationPatternConverter(this, this.formattingInfo, 1001);
                this.currentLiteral.setLength(0);
                break;
            case 'X':
                String xOpt = extractOption();
                pc = new MDCPatternConverter(this.formattingInfo, xOpt);
                this.currentLiteral.setLength(0);
                break;
            case 'c':
                pc = new CategoryPatternConverter(this, this.formattingInfo, extractPrecisionOption());
                this.currentLiteral.setLength(0);
                break;
            case 'd':
                String dOpt = extractOption();
                String dateFormatStr = dOpt != null ? dOpt : AbsoluteTimeDateFormat.ISO8601_DATE_FORMAT;
                if (dateFormatStr.equalsIgnoreCase(AbsoluteTimeDateFormat.ISO8601_DATE_FORMAT)) {
                    df = new ISO8601DateFormat();
                } else if (dateFormatStr.equalsIgnoreCase(AbsoluteTimeDateFormat.ABS_TIME_DATE_FORMAT)) {
                    df = new AbsoluteTimeDateFormat();
                } else if (dateFormatStr.equalsIgnoreCase(AbsoluteTimeDateFormat.DATE_AND_TIME_DATE_FORMAT)) {
                    df = new DateTimeDateFormat();
                } else {
                    try {
                        df = new SimpleDateFormat(dateFormatStr);
                    } catch (IllegalArgumentException e) {
                        LogLog.error(new StringBuffer().append("Could not instantiate SimpleDateFormat with ").append(dateFormatStr).toString(), e);
                        Class clsClass$ = class$java$text$DateFormat;
                        if (clsClass$ == null) {
                            clsClass$ = class$("java.text.DateFormat");
                            class$java$text$DateFormat = clsClass$;
                        }
                        df = (DateFormat) OptionConverter.instantiateByClassName("org.apache.log4j.helpers.ISO8601DateFormat", clsClass$, null);
                    }
                }
                pc = new DatePatternConverter(this.formattingInfo, df);
                this.currentLiteral.setLength(0);
                break;
            case 'l':
                pc = new LocationPatternConverter(this, this.formattingInfo, 1000);
                this.currentLiteral.setLength(0);
                break;
            case 'm':
                pc = new BasicPatternConverter(this.formattingInfo, MESSAGE_CONVERTER);
                this.currentLiteral.setLength(0);
                break;
            case 'p':
                pc = new BasicPatternConverter(this.formattingInfo, LEVEL_CONVERTER);
                this.currentLiteral.setLength(0);
                break;
            case 'r':
                pc = new BasicPatternConverter(this.formattingInfo, RELATIVE_TIME_CONVERTER);
                this.currentLiteral.setLength(0);
                break;
            case 't':
                pc = new BasicPatternConverter(this.formattingInfo, THREAD_CONVERTER);
                this.currentLiteral.setLength(0);
                break;
            case 'x':
                pc = new BasicPatternConverter(this.formattingInfo, NDC_CONVERTER);
                this.currentLiteral.setLength(0);
                break;
            default:
                LogLog.error(new StringBuffer().append("Unexpected char [").append(c).append("] at position ").append(this.f351i).append(" in conversion patterrn.").toString());
                pc = new LiteralPatternConverter(this.currentLiteral.toString());
                this.currentLiteral.setLength(0);
                break;
        }
        addConverter(pc);
    }

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    protected void addConverter(PatternConverter pc) {
        this.currentLiteral.setLength(0);
        addToList(pc);
        this.state = 0;
        this.formattingInfo.reset();
    }

    private static class BasicPatternConverter extends PatternConverter {
        int type;

        BasicPatternConverter(FormattingInfo formattingInfo, int type) {
            super(formattingInfo);
            this.type = type;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            switch (this.type) {
                case PatternParser.RELATIVE_TIME_CONVERTER /* 2000 */:
                    return Long.toString(event.timeStamp - LoggingEvent.getStartTime());
                case PatternParser.THREAD_CONVERTER /* 2001 */:
                    return event.getThreadName();
                case PatternParser.LEVEL_CONVERTER /* 2002 */:
                    return event.getLevel().toString();
                case PatternParser.NDC_CONVERTER /* 2003 */:
                    return event.getNDC();
                case PatternParser.MESSAGE_CONVERTER /* 2004 */:
                    return event.getRenderedMessage();
                default:
                    return null;
            }
        }
    }

    private static class LiteralPatternConverter extends PatternConverter {
        private String literal;

        LiteralPatternConverter(String value) {
            this.literal = value;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public final void format(StringBuffer sbuf, LoggingEvent event) {
            sbuf.append(this.literal);
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            return this.literal;
        }
    }

    private static class DatePatternConverter extends PatternConverter {
        private Date date;

        /* JADX INFO: renamed from: df */
        private DateFormat f352df;

        DatePatternConverter(FormattingInfo formattingInfo, DateFormat df) {
            super(formattingInfo);
            this.date = new Date();
            this.f352df = df;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            this.date.setTime(event.timeStamp);
            try {
                String converted = this.f352df.format(this.date);
                return converted;
            } catch (Exception ex) {
                LogLog.error("Error occured while converting date.", ex);
                return null;
            }
        }
    }

    private static class MDCPatternConverter extends PatternConverter {
        private String key;

        MDCPatternConverter(FormattingInfo formattingInfo, String key) {
            super(formattingInfo);
            this.key = key;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            Object val = event.getMDC(this.key);
            if (val == null) {
                return null;
            }
            return val.toString();
        }
    }

    private class LocationPatternConverter extends PatternConverter {
        private final /* synthetic */ PatternParser this$0;
        int type;

        LocationPatternConverter(PatternParser this$0, FormattingInfo formattingInfo, int type) {
            super(formattingInfo);
            this.this$0 = this$0;
            this.type = type;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            LocationInfo locationInfo = event.getLocationInformation();
            switch (this.type) {
                case 1000:
                    return locationInfo.fullInfo;
                case 1001:
                    return locationInfo.getMethodName();
                case 1002:
                default:
                    return null;
                case 1003:
                    return locationInfo.getLineNumber();
                case 1004:
                    return locationInfo.getFileName();
            }
        }
    }

    private static abstract class NamedPatternConverter extends PatternConverter {
        int precision;

        abstract String getFullyQualifiedName(LoggingEvent loggingEvent);

        NamedPatternConverter(FormattingInfo formattingInfo, int precision) {
            super(formattingInfo);
            this.precision = precision;
        }

        @Override // org.apache.log4j.helpers.PatternConverter
        public String convert(LoggingEvent event) {
            String n = getFullyQualifiedName(event);
            if (this.precision <= 0) {
                return n;
            }
            int len = n.length();
            int end = len - 1;
            for (int i = this.precision; i > 0; i--) {
                end = n.lastIndexOf(46, end - 1);
                if (end == -1) {
                    return n;
                }
            }
            return n.substring(end + 1, len);
        }
    }

    private class ClassNamePatternConverter extends NamedPatternConverter {
        private final /* synthetic */ PatternParser this$0;

        ClassNamePatternConverter(PatternParser this$0, FormattingInfo formattingInfo, int precision) {
            super(formattingInfo, precision);
            this.this$0 = this$0;
        }

        @Override // org.apache.log4j.helpers.PatternParser.NamedPatternConverter
        String getFullyQualifiedName(LoggingEvent event) {
            return event.getLocationInformation().getClassName();
        }
    }

    private class CategoryPatternConverter extends NamedPatternConverter {
        private final /* synthetic */ PatternParser this$0;

        CategoryPatternConverter(PatternParser this$0, FormattingInfo formattingInfo, int precision) {
            super(formattingInfo, precision);
            this.this$0 = this$0;
        }

        @Override // org.apache.log4j.helpers.PatternParser.NamedPatternConverter
        String getFullyQualifiedName(LoggingEvent event) {
            return event.getLoggerName();
        }
    }
}
