package com.jiujie.scamqode;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes5.dex */
public class HideSoftKeyboard implements SoftKeyboard {
    @Override // com.jiujie.scamqode.SoftKeyboard
    public void hidesoftkeyboard(Activity activity) {
        InputMethodManager inputMethodManager;
        View view = activity.getCurrentFocus();
        if (view != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }
}
