package com.jiujie.scamqode;

import android.os.Handler;
import android.view.KeyEvent;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ScanGunKeyEventHelper {
    private static final long SCAN_DELAY = 300;
    private boolean mCaps;
    private OnScanSuccessListener mOnScanSuccessListener;
    private StringBuffer mScanResult = new StringBuffer();
    private Handler mScanResultStatus = new Handler();
    private boolean isProcessing = false;
    private final Runnable mScanningFishedRunnable = new Runnable() { // from class: com.jiujie.scamqode.ScanGunKeyEventHelper.1
        @Override // java.lang.Runnable
        public void run() {
            String currentBarcode;
            if (!ScanGunKeyEventHelper.this.isProcessing && (currentBarcode = ScanGunKeyEventHelper.this.mScanResult.toString()) != null && currentBarcode.length() != 0) {
                ScanGunKeyEventHelper.this.isProcessing = true;
                ScanGunKeyEventHelper.this.mScanResultStatus.removeCallbacks(ScanGunKeyEventHelper.this.mScanningFishedRunnable);
                ScanGunKeyEventHelper.this.mScanResultStatus.removeCallbacks(this);
                ScanGunKeyEventHelper.this.performScanSuccess();
            }
        }
    };

    public interface OnScanSuccessListener {
        void onScanSuccess(String result);
    }

    public ScanGunKeyEventHelper(OnScanSuccessListener onScanSuccessListener) {
        this.mOnScanSuccessListener = onScanSuccessListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performScanSuccess() {
        String barcode = this.mScanResult.toString();
        if (barcode != null && barcode.length() != 0) {
            this.mScanResult.setLength(0);
            OnScanSuccessListener onScanSuccessListener = this.mOnScanSuccessListener;
            if (onScanSuccessListener != null) {
                onScanSuccessListener.onScanSuccess(barcode);
            }
            this.mScanResultStatus.postDelayed(new Runnable() { // from class: com.jiujie.scamqode.-$$Lambda$ScanGunKeyEventHelper$aZAgjxzrTZRox7iJaSnnRaXU8KQ
                @Override // java.lang.Runnable
                public final void run() {
                    ScanGunKeyEventHelper.this.lambda$performScanSuccess$0$ScanGunKeyEventHelper();
                }
            }, 500L);
            return;
        }
        this.isProcessing = false;
    }

    public /* synthetic */ void lambda$performScanSuccess$0$ScanGunKeyEventHelper() {
        this.isProcessing = false;
    }

    public boolean processKeyEvent(KeyEvent event) {
        if (this.isProcessing) {
            return true;
        }
        int keyCode = event.getKeyCode();
        checkLetterStatus(event);
        if (event.getAction() == 0) {
            char barCode = getInputCode(event);
            if (barCode != 0) {
                this.mScanResult.append(barCode);
            }
            if (keyCode == 66) {
                this.mScanResultStatus.removeCallbacks(this.mScanningFishedRunnable);
                this.mScanResultStatus.post(this.mScanningFishedRunnable);
            } else {
                this.mScanResultStatus.removeCallbacks(this.mScanningFishedRunnable);
                this.mScanResultStatus.postDelayed(this.mScanningFishedRunnable, SCAN_DELAY);
            }
        }
        return true;
    }

    private void checkLetterStatus(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (keyCode == 60 || keyCode == 59) {
            if (event.getAction() == 0) {
                this.mCaps = true;
            } else {
                this.mCaps = false;
            }
        }
    }

    private char getInputCode(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (keyCode >= 29 && keyCode <= 54) {
            char barCode = (char) (((this.mCaps ? 65 : 97) + keyCode) - 29);
            return barCode;
        }
        if (keyCode >= 7 && keyCode <= 16) {
            char barCode2 = (char) ((keyCode + 48) - 7);
            return barCode2;
        }
        switch (keyCode) {
            case 56:
                return ClassUtils.PACKAGE_SEPARATOR_CHAR;
            case 69:
                return '-';
            case 70:
                return '=';
            case 74:
                return this.mCaps ? ':' : ';';
            default:
                return (char) 0;
        }
    }
}
