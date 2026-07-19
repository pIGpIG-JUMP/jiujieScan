package org.apache.log4j.config;

import java.beans.BeanInfo;
import java.beans.FeatureDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Properties;
import org.apache.log4j.Appender;
import org.apache.log4j.Level;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.OptionHandler;

/* JADX INFO: loaded from: classes6.dex */
public class PropertySetter {
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$apache$log4j$Priority;
    protected Object obj;
    protected PropertyDescriptor[] props;

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    public PropertySetter(Object obj) {
        this.obj = obj;
    }

    protected void introspect() {
        try {
            BeanInfo bi = Introspector.getBeanInfo(this.obj.getClass());
            this.props = bi.getPropertyDescriptors();
        } catch (IntrospectionException ex) {
            LogLog.error(new StringBuffer().append("Failed to introspect ").append(this.obj).append(": ").append(ex.getMessage()).toString());
            this.props = new PropertyDescriptor[0];
        }
    }

    public static void setProperties(Object obj, Properties properties, String prefix) {
        new PropertySetter(obj).setProperties(properties, prefix);
    }

    public void setProperties(Properties properties, String prefix) {
        int len = prefix.length();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String key = (String) enumerationPropertyNames.nextElement();
            if (key.startsWith(prefix) && key.indexOf(46, len + 1) <= 0) {
                String value = OptionConverter.findAndSubst(key, properties);
                String key2 = key.substring(len);
                if (!"layout".equals(key2) || !(this.obj instanceof Appender)) {
                    setProperty(key2, value);
                }
            }
        }
        activate();
    }

    public void setProperty(String name, String value) {
        if (value == null) {
            return;
        }
        String name2 = Introspector.decapitalize(name);
        PropertyDescriptor prop = getPropertyDescriptor(name2);
        if (prop == null) {
            LogLog.warn(new StringBuffer().append("No such property [").append(name2).append("] in ").append(this.obj.getClass().getName()).append(".").toString());
            return;
        }
        try {
            setProperty(prop, name2, value);
        } catch (PropertySetterException ex) {
            LogLog.warn(new StringBuffer().append("Failed to set property [").append(name2).append("] to value \"").append(value).append("\". ").toString(), ex.rootCause);
        }
    }

    public void setProperty(PropertyDescriptor prop, String name, String value) throws PropertySetterException {
        Method setter = prop.getWriteMethod();
        if (setter == null) {
            throw new PropertySetterException(new StringBuffer().append("No setter for property [").append(name).append("].").toString());
        }
        Class<?>[] parameterTypes = setter.getParameterTypes();
        if (parameterTypes.length != 1) {
            throw new PropertySetterException("#params for setter != 1");
        }
        try {
            Object arg = convertArg(value, parameterTypes[0]);
            if (arg != null) {
                LogLog.debug(new StringBuffer().append("Setting property [").append(name).append("] to [").append(arg).append("].").toString());
                try {
                    setter.invoke(this.obj, arg);
                    return;
                } catch (Exception ex) {
                    throw new PropertySetterException(ex);
                }
            }
            throw new PropertySetterException(new StringBuffer().append("Conversion to type [").append(parameterTypes[0]).append("] failed.").toString());
        } catch (Throwable t) {
            throw new PropertySetterException(new StringBuffer().append("Conversion to type [").append(parameterTypes[0]).append("] failed. Reason: ").append(t).toString());
        }
    }

    protected Object convertArg(String val, Class type) {
        if (val == null) {
            return null;
        }
        String v = val.trim();
        Class clsClass$ = class$java$lang$String;
        if (clsClass$ == null) {
            clsClass$ = class$("java.lang.String");
            class$java$lang$String = clsClass$;
        }
        if (clsClass$.isAssignableFrom(type)) {
            return val;
        }
        if (Integer.TYPE.isAssignableFrom(type)) {
            return new Integer(v);
        }
        if (Long.TYPE.isAssignableFrom(type)) {
            return new Long(v);
        }
        if (Boolean.TYPE.isAssignableFrom(type)) {
            if ("true".equalsIgnoreCase(v)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(v)) {
                return Boolean.FALSE;
            }
        } else {
            Class clsClass$2 = class$org$apache$log4j$Priority;
            if (clsClass$2 == null) {
                clsClass$2 = class$("org.apache.log4j.Priority");
                class$org$apache$log4j$Priority = clsClass$2;
            }
            if (clsClass$2.isAssignableFrom(type)) {
                return OptionConverter.toLevel(v, Level.DEBUG);
            }
        }
        return null;
    }

    protected PropertyDescriptor getPropertyDescriptor(String name) {
        if (this.props == null) {
            introspect();
        }
        int i = 0;
        while (true) {
            FeatureDescriptor[] featureDescriptorArr = this.props;
            if (i < featureDescriptorArr.length) {
                if (!name.equals(featureDescriptorArr[i].getName())) {
                    i++;
                } else {
                    return this.props[i];
                }
            } else {
                return null;
            }
        }
    }

    public void activate() {
        Object obj = this.obj;
        if (obj instanceof OptionHandler) {
            ((OptionHandler) obj).activateOptions();
        }
    }
}
