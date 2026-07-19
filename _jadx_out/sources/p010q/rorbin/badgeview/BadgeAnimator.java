package p010q.rorbin.badgeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class BadgeAnimator extends ValueAnimator {
    private BitmapFragment[][] mFragments;
    private WeakReference<QBadgeView> mWeakBadge;

    public BadgeAnimator(Bitmap badgeBitmap, PointF center, QBadgeView badge) {
        this.mWeakBadge = new WeakReference<>(badge);
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
        this.mFragments = getFragments(badgeBitmap, center);
        addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q.rorbin.badgeview.BadgeAnimator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                QBadgeView badgeView = (QBadgeView) BadgeAnimator.this.mWeakBadge.get();
                if (badgeView == null || !badgeView.isShown()) {
                    BadgeAnimator.this.cancel();
                } else {
                    badgeView.invalidate();
                }
            }
        });
        addListener(new AnimatorListenerAdapter() { // from class: q.rorbin.badgeview.BadgeAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                QBadgeView badgeView = (QBadgeView) BadgeAnimator.this.mWeakBadge.get();
                if (badgeView != null) {
                    badgeView.reset();
                }
            }
        });
    }

    public void draw(Canvas canvas) {
        for (int i = 0; i < this.mFragments.length; i++) {
            int j = 0;
            while (true) {
                BitmapFragment[][] bitmapFragmentArr = this.mFragments;
                if (j < bitmapFragmentArr[i].length) {
                    BitmapFragment bf = bitmapFragmentArr[i][j];
                    float value = Float.parseFloat(getAnimatedValue().toString());
                    bf.updata(value, canvas);
                    j++;
                }
            }
        }
    }

    private BitmapFragment[][] getFragments(Bitmap badgeBitmap, PointF center) {
        int width = badgeBitmap.getWidth();
        int height = badgeBitmap.getHeight();
        float fragmentSize = Math.min(width, height) / 6.0f;
        float startX = center.x - (badgeBitmap.getWidth() / 2.0f);
        float startY = center.y - (badgeBitmap.getHeight() / 2.0f);
        BitmapFragment[][] fragments = (BitmapFragment[][]) Array.newInstance((Class<?>) BitmapFragment.class, (int) (height / fragmentSize), (int) (width / fragmentSize));
        for (int i = 0; i < fragments.length; i++) {
            for (int j = 0; j < fragments[i].length; j++) {
                BitmapFragment bf = new BitmapFragment();
                bf.color = badgeBitmap.getPixel((int) (j * fragmentSize), (int) (i * fragmentSize));
                bf.f367x = (j * fragmentSize) + startX;
                bf.f368y = (i * fragmentSize) + startY;
                bf.size = fragmentSize;
                bf.maxSize = Math.max(width, height);
                fragments[i][j] = bf;
            }
        }
        badgeBitmap.recycle();
        return fragments;
    }

    private class BitmapFragment {
        int color;
        int maxSize;
        Paint paint;
        Random random;
        float size;

        /* JADX INFO: renamed from: x */
        float f367x;

        /* JADX INFO: renamed from: y */
        float f368y;

        public BitmapFragment() {
            Paint paint = new Paint();
            this.paint = paint;
            paint.setAntiAlias(true);
            this.paint.setStyle(Paint.Style.FILL);
            this.random = new Random();
        }

        public void updata(float value, Canvas canvas) {
            this.paint.setColor(this.color);
            this.f367x += this.random.nextInt(this.maxSize) * 0.1f * (this.random.nextFloat() - 0.5f);
            float fNextInt = this.f368y + (this.random.nextInt(this.maxSize) * 0.1f * (this.random.nextFloat() - 0.5f));
            this.f368y = fNextInt;
            float f = this.f367x;
            float f2 = this.size;
            canvas.drawCircle(f, fNextInt, f2 - (value * f2), this.paint);
        }
    }
}
