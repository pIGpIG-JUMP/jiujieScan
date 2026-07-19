package org.apache.log4j.p009or;

import java.util.Hashtable;
import org.apache.log4j.helpers.Loader;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.spi.RendererSupport;

/* JADX INFO: loaded from: classes6.dex */
public class RendererMap {
    static /* synthetic */ Class class$org$apache$log4j$or$ObjectRenderer;
    static ObjectRenderer defaultRenderer = new DefaultRenderer();
    Hashtable map = new Hashtable();

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    public static void addRenderer(RendererSupport repository, String renderedClassName, String renderingClassName) {
        LogLog.debug(new StringBuffer().append("Rendering class: [").append(renderingClassName).append("], Rendered class: [").append(renderedClassName).append("].").toString());
        Class clsClass$ = class$org$apache$log4j$or$ObjectRenderer;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.or.ObjectRenderer");
            class$org$apache$log4j$or$ObjectRenderer = clsClass$;
        }
        ObjectRenderer renderer = (ObjectRenderer) OptionConverter.instantiateByClassName(renderingClassName, clsClass$, null);
        if (renderer == null) {
            LogLog.error(new StringBuffer().append("Could not instantiate renderer [").append(renderingClassName).append("].").toString());
            return;
        }
        try {
            Class renderedClass = Loader.loadClass(renderedClassName);
            repository.setRenderer(renderedClass, renderer);
        } catch (ClassNotFoundException e) {
            LogLog.error(new StringBuffer().append("Could not find class [").append(renderedClassName).append("].").toString(), e);
        }
    }

    public String findAndRender(Object o) {
        if (o == null) {
            return null;
        }
        return get((Class) o.getClass()).doRender(o);
    }

    public ObjectRenderer get(Object o) {
        if (o == null) {
            return null;
        }
        return get((Class) o.getClass());
    }

    public ObjectRenderer get(Class clazz) {
        for (Class c = clazz; c != null; c = c.getSuperclass()) {
            ObjectRenderer r = (ObjectRenderer) this.map.get(c);
            if (r != null) {
                return r;
            }
            ObjectRenderer r2 = searchInterfaces(c);
            if (r2 != null) {
                return r2;
            }
        }
        return defaultRenderer;
    }

    ObjectRenderer searchInterfaces(Class c) {
        ObjectRenderer r = (ObjectRenderer) this.map.get(c);
        if (r != null) {
            return r;
        }
        for (Class<?> cls : c.getInterfaces()) {
            ObjectRenderer r2 = searchInterfaces(cls);
            if (r2 != null) {
                return r2;
            }
        }
        return null;
    }

    public ObjectRenderer getDefaultRenderer() {
        return defaultRenderer;
    }

    public void clear() {
        this.map.clear();
    }

    public void put(Class clazz, ObjectRenderer or) {
        this.map.put(clazz, or);
    }
}
