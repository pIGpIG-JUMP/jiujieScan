package p010q.rorbin.badgeview;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MathUtil {
    public static final double CIRCLE_RADIAN = 6.283185307179586d;

    public static double getTanRadian(double atan, int quadrant) {
        if (atan < 0.0d) {
            atan += 1.5707963267948966d;
        }
        return atan + (((double) (quadrant - 1)) * 1.5707963267948966d);
    }

    public static double radianToAngle(double radian) {
        return (radian / 6.283185307179586d) * 360.0d;
    }

    public static int getQuadrant(PointF p, PointF center) {
        if (p.x > center.x) {
            if (p.y > center.y) {
                return 4;
            }
            if (p.y < center.y) {
                return 1;
            }
            return -1;
        }
        if (p.x >= center.x) {
            return -1;
        }
        if (p.y > center.y) {
            return 3;
        }
        if (p.y < center.y) {
            return 2;
        }
        return -1;
    }

    public static float getPointDistance(PointF p1, PointF p2) {
        return (float) Math.sqrt(Math.pow(p1.x - p2.x, 2.0d) + Math.pow(p1.y - p2.y, 2.0d));
    }

    public static void getInnertangentPoints(PointF circleCenter, float radius, Double slopeLine, List<PointF> points) {
        float xOffset;
        float yOffset;
        if (slopeLine != null) {
            float radian = (float) Math.atan(slopeLine.doubleValue());
            xOffset = (float) (Math.cos(radian) * ((double) radius));
            yOffset = (float) (Math.sin(radian) * ((double) radius));
        } else {
            xOffset = radius;
            yOffset = 0.0f;
        }
        points.add(new PointF(circleCenter.x + xOffset, circleCenter.y + yOffset));
        points.add(new PointF(circleCenter.x - xOffset, circleCenter.y - yOffset));
    }
}
