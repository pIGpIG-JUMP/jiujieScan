package com.jiujie.scamqode;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes5.dex */
public class ScanService extends AccessibilityService {
    private static OnKeyEvent onKeyEvent;

    public interface OnKeyEvent {
        boolean onKeyEvent(KeyEvent event);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected boolean onKeyEvent(KeyEvent event) {
        OnKeyEvent onKeyEvent2 = onKeyEvent;
        if (onKeyEvent2 != null) {
            return onKeyEvent2.onKeyEvent(event);
        }
        return super.onKeyEvent(event);
    }

    public static void setOnKeyEvent(OnKeyEvent onKeyEvent2) {
        onKeyEvent = onKeyEvent2;
    }
}
