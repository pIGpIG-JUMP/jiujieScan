package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.Logger;
import org.greenrobot.eventbus.MainThreadSupport;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AndroidComponents {
    private static final AndroidComponents implementation;
    public final MainThreadSupport defaultMainThreadSupport;
    public final Logger logger;

    static {
        AndroidComponents androidComponentsInstantiateAndroidComponents;
        if (AndroidDependenciesDetector.isAndroidSDKAvailable()) {
            androidComponentsInstantiateAndroidComponents = AndroidDependenciesDetector.instantiateAndroidComponents();
        } else {
            androidComponentsInstantiateAndroidComponents = null;
        }
        implementation = androidComponentsInstantiateAndroidComponents;
    }

    public static boolean areAvailable() {
        return implementation != null;
    }

    public static AndroidComponents get() {
        return implementation;
    }

    public AndroidComponents(Logger logger, MainThreadSupport defaultMainThreadSupport) {
        this.logger = logger;
        this.defaultMainThreadSupport = defaultMainThreadSupport;
    }
}
