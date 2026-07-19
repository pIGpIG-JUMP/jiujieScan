package jxl.biff.drawing;

/* JADX INFO: loaded from: classes.dex */
public class DrawingDataException extends RuntimeException {
    private static String message = "Drawing number exceeds available SpContainers";

    DrawingDataException() {
        super(message);
    }
}
