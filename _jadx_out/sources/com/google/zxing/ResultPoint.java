package com.google.zxing;

import com.google.zxing.common.detector.MathUtils;

/* JADX INFO: loaded from: classes.dex */
public class ResultPoint {

    /* JADX INFO: renamed from: x */
    private final float f180x;

    /* JADX INFO: renamed from: y */
    private final float f181y;

    public ResultPoint(float x, float y) {
        this.f180x = x;
        this.f181y = y;
    }

    public final float getX() {
        return this.f180x;
    }

    public final float getY() {
        return this.f181y;
    }

    public final boolean equals(Object other) {
        if (!(other instanceof ResultPoint)) {
            return false;
        }
        ResultPoint otherPoint = (ResultPoint) other;
        return this.f180x == otherPoint.f180x && this.f181y == otherPoint.f181y;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f180x) * 31) + Float.floatToIntBits(this.f181y);
    }

    public final String toString() {
        return "(" + this.f180x + ',' + this.f181y + ')';
    }

    public static void orderBestPatterns(ResultPoint[] patterns) {
        ResultPoint pointB;
        ResultPoint pointA;
        ResultPoint pointC;
        float zeroOneDistance = distance(patterns[0], patterns[1]);
        float oneTwoDistance = distance(patterns[1], patterns[2]);
        float zeroTwoDistance = distance(patterns[0], patterns[2]);
        if (oneTwoDistance >= zeroOneDistance && oneTwoDistance >= zeroTwoDistance) {
            pointB = patterns[0];
            pointA = patterns[1];
            pointC = patterns[2];
        } else if (zeroTwoDistance >= oneTwoDistance && zeroTwoDistance >= zeroOneDistance) {
            pointB = patterns[1];
            pointA = patterns[0];
            pointC = patterns[2];
        } else {
            pointB = patterns[2];
            pointA = patterns[0];
            pointC = patterns[1];
        }
        if (crossProductZ(pointA, pointB, pointC) < 0.0f) {
            ResultPoint temp = pointA;
            pointA = pointC;
            pointC = temp;
        }
        patterns[0] = pointA;
        patterns[1] = pointB;
        patterns[2] = pointC;
    }

    public static float distance(ResultPoint pattern1, ResultPoint pattern2) {
        return MathUtils.distance(pattern1.f180x, pattern1.f181y, pattern2.f180x, pattern2.f181y);
    }

    private static float crossProductZ(ResultPoint pointA, ResultPoint pointB, ResultPoint pointC) {
        float bX = pointB.f180x;
        float bY = pointB.f181y;
        return ((pointC.f180x - bX) * (pointA.f181y - bY)) - ((pointC.f181y - bY) * (pointA.f180x - bX));
    }
}
