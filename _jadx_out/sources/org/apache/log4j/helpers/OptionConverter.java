package org.apache.log4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Properties;
import kotlin.text.Typography;
import okhttp3.internal.p007ws.RealWebSocket;
import org.apache.commons.lang3.ClassUtils;
import org.apache.log4j.Level;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.spi.Configurator;
import org.apache.log4j.spi.LoggerRepository;

/* JADX INFO: loaded from: classes6.dex */
public class OptionConverter {
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$apache$log4j$Level;
    static /* synthetic */ Class class$org$apache$log4j$spi$Configurator;
    static String DELIM_START = "${";
    static char DELIM_STOP = '}';
    static int DELIM_START_LEN = 2;
    static int DELIM_STOP_LEN = 1;

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    private OptionConverter() {
    }

    public static String[] concatanateArrays(String[] l, String[] r) {
        int len = l.length + r.length;
        String[] a = new String[len];
        System.arraycopy(l, 0, a, 0, l.length);
        System.arraycopy(r, 0, a, l.length, r.length);
        return a;
    }

    public static String convertSpecialChars(String s) {
        char c;
        int len = s.length();
        StringBuffer sbuf = new StringBuffer(len);
        int i = 0;
        while (i < len) {
            int i2 = i + 1;
            char c2 = s.charAt(i);
            if (c2 != '\\') {
                c = c2;
                i = i2;
            } else {
                int i3 = i2 + 1;
                char c3 = s.charAt(i2);
                if (c3 == 'n') {
                    c = '\n';
                    i = i3;
                } else if (c3 == 'r') {
                    c = '\r';
                    i = i3;
                } else if (c3 == 't') {
                    c = '\t';
                    i = i3;
                } else if (c3 == 'f') {
                    c = '\f';
                    i = i3;
                } else if (c3 == '\b') {
                    c = '\b';
                    i = i3;
                } else if (c3 == '\"') {
                    c = '\"';
                    i = i3;
                } else if (c3 == '\'') {
                    c = '\'';
                    i = i3;
                } else {
                    if (c3 == '\\') {
                        c3 = '\\';
                    }
                    c = c3;
                    i = i3;
                }
            }
            sbuf.append(c);
        }
        return sbuf.toString();
    }

    public static String getSystemProperty(String key, String def) {
        try {
            return System.getProperty(key, def);
        } catch (Throwable th) {
            LogLog.debug(new StringBuffer().append("Was not allowed to read system property \"").append(key).append("\".").toString());
            return def;
        }
    }

    public static Object instantiateByKey(Properties props, String key, Class superClass, Object defaultValue) {
        String className = findAndSubst(key, props);
        if (className == null) {
            LogLog.error(new StringBuffer().append("Could not find value for key ").append(key).toString());
            return defaultValue;
        }
        return instantiateByClassName(className.trim(), superClass, defaultValue);
    }

    public static boolean toBoolean(String value, boolean dEfault) {
        if (value == null) {
            return dEfault;
        }
        String trimmedVal = value.trim();
        if ("true".equalsIgnoreCase(trimmedVal)) {
            return true;
        }
        if ("false".equalsIgnoreCase(trimmedVal)) {
            return false;
        }
        return dEfault;
    }

    public static int toInt(String value, int dEfault) {
        if (value != null) {
            String s = value.trim();
            try {
                return Integer.valueOf(s).intValue();
            } catch (NumberFormatException e) {
                LogLog.error(new StringBuffer().append("[").append(s).append("] is not in proper int form.").toString());
                e.printStackTrace();
            }
        }
        return dEfault;
    }

    public static Level toLevel(String value, Level defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        String value2 = value.trim();
        int hashIndex = value2.indexOf(35);
        Object o = null;
        if (hashIndex == -1) {
            if (DateLayout.NULL_DATE_FORMAT.equalsIgnoreCase(value2)) {
                return null;
            }
            return Level.toLevel(value2, defaultValue);
        }
        String clazz = value2.substring(hashIndex + 1);
        String levelName = value2.substring(0, hashIndex);
        if (DateLayout.NULL_DATE_FORMAT.equalsIgnoreCase(levelName)) {
            return null;
        }
        LogLog.debug(new StringBuffer().append("toLevel:class=[").append(clazz).append("]").append(":pri=[").append(levelName).append("]").toString());
        try {
            try {
                Class customLevel = Loader.loadClass(clazz);
                try {
                    try {
                        Class<?>[] clsArr = new Class[2];
                        Class<?> clsClass$ = class$java$lang$String;
                        if (clsClass$ == null) {
                            clsClass$ = class$("java.lang.String");
                            class$java$lang$String = clsClass$;
                        }
                        clsArr[0] = clsClass$;
                        Class<?> clsClass$2 = class$org$apache$log4j$Level;
                        if (clsClass$2 == null) {
                            clsClass$2 = class$("org.apache.log4j.Level");
                            class$org$apache$log4j$Level = clsClass$2;
                        }
                        clsArr[1] = clsClass$2;
                        try {
                            try {
                                Method toLevelMethod = customLevel.getMethod("toLevel", clsArr);
                                try {
                                    try {
                                        Object[] params = {levelName, defaultValue};
                                        try {
                                            o = toLevelMethod.invoke(null, params);
                                            Level result = (Level) o;
                                            return result;
                                        } catch (IllegalAccessException e) {
                                            e = e;
                                            LogLog.warn(new StringBuffer().append("class [").append(clazz).append("] cannot be instantiated due to access restrictions").toString(), e);
                                            return defaultValue;
                                        } catch (Exception e2) {
                                            e = e2;
                                            LogLog.warn(new StringBuffer().append("class [").append(clazz).append("], level [").append(levelName).append("] conversion failed.").toString(), e);
                                            return defaultValue;
                                        }
                                    } catch (ClassCastException e3) {
                                        e = e3;
                                        LogLog.warn(new StringBuffer().append("class [").append(clazz).append("] is not a subclass of org.apache.log4j.Level").toString(), e);
                                        return defaultValue;
                                    }
                                } catch (IllegalAccessException e4) {
                                    e = e4;
                                    LogLog.warn(new StringBuffer().append("class [").append(clazz).append("] cannot be instantiated due to access restrictions").toString(), e);
                                    return defaultValue;
                                } catch (Exception e5) {
                                    e = e5;
                                    LogLog.warn(new StringBuffer().append("class [").append(clazz).append("], level [").append(levelName).append("] conversion failed.").toString(), e);
                                    return defaultValue;
                                }
                            } catch (InvocationTargetException e6) {
                                e = e6;
                                LogLog.warn(new StringBuffer().append("custom level class [").append(clazz).append("]").append(" could not be instantiated").toString(), e);
                                return defaultValue;
                            }
                        } catch (ClassCastException e7) {
                            e = e7;
                        } catch (IllegalAccessException e8) {
                            e = e8;
                        } catch (Exception e9) {
                            e = e9;
                        }
                    } catch (NoSuchMethodException e10) {
                        e = e10;
                        LogLog.warn(new StringBuffer().append("custom level class [").append(clazz).append("]").append(" does not have a constructor which takes one string parameter").toString(), e);
                        return defaultValue;
                    }
                } catch (ClassCastException e11) {
                    e = e11;
                    LogLog.warn(new StringBuffer().append("class [").append(clazz).append("] is not a subclass of org.apache.log4j.Level").toString(), e);
                    return defaultValue;
                } catch (IllegalAccessException e12) {
                    e = e12;
                    LogLog.warn(new StringBuffer().append("class [").append(clazz).append("] cannot be instantiated due to access restrictions").toString(), e);
                    return defaultValue;
                } catch (InvocationTargetException e13) {
                    e = e13;
                    LogLog.warn(new StringBuffer().append("custom level class [").append(clazz).append("]").append(" could not be instantiated").toString(), e);
                    return defaultValue;
                } catch (Exception e14) {
                    e = e14;
                    LogLog.warn(new StringBuffer().append("class [").append(clazz).append("], level [").append(levelName).append("] conversion failed.").toString(), e);
                    return defaultValue;
                }
            } catch (ClassNotFoundException e15) {
                LogLog.warn(new StringBuffer().append("custom level class [").append(clazz).append("] not found.").toString());
                return defaultValue;
            }
        } catch (ClassCastException e16) {
            e = e16;
        } catch (IllegalAccessException e17) {
            e = e17;
        } catch (NoSuchMethodException e18) {
            e = e18;
        } catch (InvocationTargetException e19) {
            e = e19;
        } catch (Exception e20) {
            e = e20;
        }
    }

    public static long toFileSize(String value, long dEfault) {
        if (value == null) {
            return dEfault;
        }
        String s = value.trim().toUpperCase();
        long multiplier = 1;
        int index = s.indexOf("KB");
        if (index != -1) {
            multiplier = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            s = s.substring(0, index);
        } else {
            int index2 = s.indexOf("MB");
            if (index2 != -1) {
                multiplier = 1048576;
                s = s.substring(0, index2);
            } else {
                int index3 = s.indexOf("GB");
                if (index3 != -1) {
                    multiplier = 1073741824;
                    s = s.substring(0, index3);
                }
            }
        }
        if (s != null) {
            try {
                return Long.valueOf(s).longValue() * multiplier;
            } catch (NumberFormatException e) {
                LogLog.error(new StringBuffer().append("[").append(s).append("] is not in proper int form.").toString());
                LogLog.error(new StringBuffer().append("[").append(value).append("] not in expected format.").toString(), e);
            }
        }
        return dEfault;
    }

    public static String findAndSubst(String key, Properties props) {
        String value = props.getProperty(key);
        if (value == null) {
            return null;
        }
        try {
            return substVars(value, props);
        } catch (IllegalArgumentException e) {
            LogLog.error(new StringBuffer().append("Bad option value [").append(value).append("].").toString(), e);
            return value;
        }
    }

    public static Object instantiateByClassName(String className, Class superClass, Object defaultValue) {
        if (className != null) {
            try {
                Class<?> clsLoadClass = Loader.loadClass(className);
                if (!superClass.isAssignableFrom(clsLoadClass)) {
                    LogLog.error(new StringBuffer().append("A \"").append(className).append("\" object is not assignable to a \"").append(superClass.getName()).append("\" variable.").toString());
                    LogLog.error(new StringBuffer().append("The class \"").append(superClass.getName()).append("\" was loaded by ").toString());
                    LogLog.error(new StringBuffer().append("[").append(superClass.getClassLoader()).append("] whereas object of type ").toString());
                    LogLog.error(new StringBuffer().append("\"").append(clsLoadClass.getName()).append("\" was loaded by [").append(clsLoadClass.getClassLoader()).append("].").toString());
                    return defaultValue;
                }
                return clsLoadClass.newInstance();
            } catch (Exception e) {
                LogLog.error(new StringBuffer().append("Could not instantiate class [").append(className).append("].").toString(), e);
            }
        }
        return defaultValue;
    }

    public static String substVars(String val, Properties props) throws IllegalArgumentException {
        StringBuffer sbuf = new StringBuffer();
        int i = 0;
        while (true) {
            int j = val.indexOf(DELIM_START, i);
            if (j == -1) {
                if (i == 0) {
                    return val;
                }
                sbuf.append(val.substring(i, val.length()));
                return sbuf.toString();
            }
            sbuf.append(val.substring(i, j));
            int k = val.indexOf(DELIM_STOP, j);
            if (k == -1) {
                throw new IllegalArgumentException(new StringBuffer().append(Typography.quote).append(val).append("\" has no closing brace. Opening brace at position ").append(j).append(ClassUtils.PACKAGE_SEPARATOR_CHAR).toString());
            }
            String key = val.substring(j + DELIM_START_LEN, k);
            String replacement = getSystemProperty(key, null);
            if (replacement == null && props != null) {
                replacement = props.getProperty(key);
            }
            if (replacement != null) {
                String recursiveReplacement = substVars(replacement, props);
                sbuf.append(recursiveReplacement);
            }
            i = k + DELIM_STOP_LEN;
        }
    }

    public static void selectAndConfigure(URL url, String clazz, LoggerRepository hierarchy) {
        Configurator configurator;
        String filename = url.getFile();
        if (clazz == null && filename != null && filename.endsWith(".xml")) {
            clazz = "org.apache.log4j.xml.DOMConfigurator";
        }
        if (clazz != null) {
            LogLog.debug(new StringBuffer().append("Preferred configurator class: ").append(clazz).toString());
            Class clsClass$ = class$org$apache$log4j$spi$Configurator;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.log4j.spi.Configurator");
                class$org$apache$log4j$spi$Configurator = clsClass$;
            }
            configurator = (Configurator) instantiateByClassName(clazz, clsClass$, null);
            if (configurator == null) {
                LogLog.error(new StringBuffer().append("Could not instantiate configurator [").append(clazz).append("].").toString());
                return;
            }
        } else {
            configurator = new PropertyConfigurator();
        }
        configurator.doConfigure(url, hierarchy);
    }
}
