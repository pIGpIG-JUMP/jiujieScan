package org.apache.log4j.jmx;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class MethodUnion {
    Method readMethod;
    Method writeMethod;

    MethodUnion(Method method, Method method2) {
        this.readMethod = method;
        this.writeMethod = method2;
    }
}
