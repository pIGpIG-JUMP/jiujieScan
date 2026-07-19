package p010q.rorbin.badgeview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class QBadgeView extends View implements Badge {
    protected ViewGroup mActivityRoot;
    protected BadgeAnimator mAnimator;
    protected float mBackgroundBorderWidth;
    protected Paint mBadgeBackgroundBorderPaint;
    protected Paint mBadgeBackgroundPaint;
    protected RectF mBadgeBackgroundRect;
    protected PointF mBadgeCenter;
    protected int mBadgeGravity;
    protected int mBadgeNumber;
    protected float mBadgePadding;
    protected String mBadgeText;
    protected Paint.FontMetrics mBadgeTextFontMetrics;
    protected TextPaint mBadgeTextPaint;
    protected RectF mBadgeTextRect;
    protected float mBadgeTextSize;
    protected Bitmap mBitmapClip;
    protected int mColorBackground;
    protected int mColorBackgroundBorder;
    protected int mColorBadgeText;
    protected PointF mControlPoint;
    protected float mDefalutRadius;
    protected PointF mDragCenter;
    protected boolean mDragOutOfRange;
    protected Path mDragPath;
    protected int mDragQuadrant;
    protected Badge.OnDragStateChangedListener mDragStateChangedListener;
    protected boolean mDraggable;
    protected boolean mDragging;
    protected Drawable mDrawableBackground;
    protected boolean mDrawableBackgroundClip;
    protected boolean mExact;
    protected float mFinalDragDistance;
    protected float mGravityOffsetX;
    protected float mGravityOffsetY;
    protected int mHeight;
    protected List<PointF> mInnertangentPoints;
    protected PointF mRowBadgeCenter;
    protected boolean mShowShadow;
    protected View mTargetView;
    protected int mWidth;

    public QBadgeView(Context context) {
        this(context, null);
    }

    private QBadgeView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private QBadgeView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setLayerType(1, null);
        this.mBadgeTextRect = new RectF();
        this.mBadgeBackgroundRect = new RectF();
        this.mDragPath = new Path();
        this.mBadgeCenter = new PointF();
        this.mDragCenter = new PointF();
        this.mRowBadgeCenter = new PointF();
        this.mControlPoint = new PointF();
        this.mInnertangentPoints = new ArrayList();
        TextPaint textPaint = new TextPaint();
        this.mBadgeTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.mBadgeTextPaint.setSubpixelText(true);
        this.mBadgeTextPaint.setFakeBoldText(true);
        this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Paint paint = new Paint();
        this.mBadgeBackgroundPaint = paint;
        paint.setAntiAlias(true);
        this.mBadgeBackgroundPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.mBadgeBackgroundBorderPaint = paint2;
        paint2.setAntiAlias(true);
        this.mBadgeBackgroundBorderPaint.setStyle(Paint.Style.STROKE);
        this.mColorBackground = -1552832;
        this.mColorBadgeText = -1;
        this.mBadgeTextSize = DisplayUtil.dp2px(getContext(), 11.0f);
        this.mBadgePadding = DisplayUtil.dp2px(getContext(), 5.0f);
        this.mBadgeNumber = 0;
        this.mBadgeGravity = 8388661;
        this.mGravityOffsetX = DisplayUtil.dp2px(getContext(), 1.0f);
        this.mGravityOffsetY = DisplayUtil.dp2px(getContext(), 1.0f);
        this.mFinalDragDistance = DisplayUtil.dp2px(getContext(), 90.0f);
        this.mShowShadow = true;
        this.mDrawableBackgroundClip = false;
        if (Build.VERSION.SDK_INT >= 21) {
            setTranslationZ(1000.0f);
        }
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge bindTarget(View targetView) {
        if (targetView == null) {
            throw new IllegalStateException("targetView can not be null");
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        ViewParent targetParent = targetView.getParent();
        if (targetParent != null && (targetParent instanceof ViewGroup)) {
            this.mTargetView = targetView;
            if (targetParent instanceof BadgeContainer) {
                ((BadgeContainer) targetParent).addView(this);
            } else {
                ViewGroup targetContainer = (ViewGroup) targetParent;
                int index = targetContainer.indexOfChild(targetView);
                ViewGroup.LayoutParams targetParams = targetView.getLayoutParams();
                targetContainer.removeView(targetView);
                BadgeContainer badgeContainer = new BadgeContainer(getContext());
                if (targetContainer instanceof RelativeLayout) {
                    badgeContainer.setId(targetView.getId());
                }
                targetContainer.addView(badgeContainer, index, targetParams);
                badgeContainer.addView(targetView);
                badgeContainer.addView(this);
            }
            return this;
        }
        throw new IllegalStateException("targetView must have a parent");
    }

    @Override // p010q.rorbin.badgeview.Badge
    public View getTargetView() {
        return this.mTargetView;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mActivityRoot == null) {
            findViewRoot(this.mTargetView);
        }
    }

    private void findViewRoot(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        this.mActivityRoot = viewGroup;
        if (viewGroup == null) {
            findActivityRoot(view);
        }
    }

    private void findActivityRoot(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            findActivityRoot((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.mActivityRoot = (ViewGroup) view;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getActionMasked()) {
            case 0:
            case 5:
                float x = event.getX();
                float y = event.getY();
                if (this.mDraggable && event.getPointerId(event.getActionIndex()) == 0 && x > this.mBadgeBackgroundRect.left && x < this.mBadgeBackgroundRect.right && y > this.mBadgeBackgroundRect.top && y < this.mBadgeBackgroundRect.bottom && this.mBadgeText != null) {
                    initRowBadgeCenter();
                    this.mDragging = true;
                    updataListener(1);
                    this.mDefalutRadius = DisplayUtil.dp2px(getContext(), 7.0f);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    screenFromWindow(true);
                    this.mDragCenter.x = event.getRawX();
                    this.mDragCenter.y = event.getRawY();
                }
                break;
            case 1:
            case 3:
            case 6:
                if (event.getPointerId(event.getActionIndex()) == 0 && this.mDragging) {
                    this.mDragging = false;
                    onPointerUp();
                }
                break;
            case 2:
                if (this.mDragging) {
                    this.mDragCenter.x = event.getRawX();
                    this.mDragCenter.y = event.getRawY();
                    invalidate();
                }
                break;
        }
        return this.mDragging || super.onTouchEvent(event);
    }

    private void onPointerUp() {
        if (this.mDragOutOfRange) {
            animateHide(this.mDragCenter);
            updataListener(5);
        } else {
            reset();
            updataListener(4);
        }
    }

    protected Bitmap createBadgeBitmap() {
        Bitmap bitmap = Bitmap.createBitmap(((int) this.mBadgeBackgroundRect.width()) + DisplayUtil.dp2px(getContext(), 3.0f), ((int) this.mBadgeBackgroundRect.height()) + DisplayUtil.dp2px(getContext(), 3.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawBadge(canvas, new PointF(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f), getBadgeCircleRadius());
        return bitmap;
    }

    protected void screenFromWindow(boolean screen) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (screen) {
            this.mActivityRoot.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            bindTarget(this.mTargetView);
        }
    }

    private void showShadowImpl(boolean showShadow) {
        int x = DisplayUtil.dp2px(getContext(), 1.0f);
        int y = DisplayUtil.dp2px(getContext(), 1.5f);
        switch (this.mDragQuadrant) {
            case 1:
                x = DisplayUtil.dp2px(getContext(), 1.0f);
                y = DisplayUtil.dp2px(getContext(), -1.5f);
                break;
            case 2:
                x = DisplayUtil.dp2px(getContext(), -1.0f);
                y = DisplayUtil.dp2px(getContext(), -1.5f);
                break;
            case 3:
                x = DisplayUtil.dp2px(getContext(), -1.0f);
                y = DisplayUtil.dp2px(getContext(), 1.5f);
                break;
            case 4:
                x = DisplayUtil.dp2px(getContext(), 1.0f);
                y = DisplayUtil.dp2px(getContext(), 1.5f);
                break;
        }
        this.mBadgeBackgroundPaint.setShadowLayer(showShadow ? DisplayUtil.dp2px(getContext(), 2.0f) : 0.0f, x, y, 855638016);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.mWidth = w;
        this.mHeight = h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        BadgeAnimator badgeAnimator = this.mAnimator;
        if (badgeAnimator != null && badgeAnimator.isRunning()) {
            this.mAnimator.draw(canvas);
            return;
        }
        if (this.mBadgeText != null) {
            initPaints();
            float badgeRadius = getBadgeCircleRadius();
            float startCircleRadius = this.mDefalutRadius * (1.0f - (MathUtil.getPointDistance(this.mRowBadgeCenter, this.mDragCenter) / this.mFinalDragDistance));
            if (this.mDraggable && this.mDragging) {
                this.mDragQuadrant = MathUtil.getQuadrant(this.mDragCenter, this.mRowBadgeCenter);
                showShadowImpl(this.mShowShadow);
                boolean z = startCircleRadius < ((float) DisplayUtil.dp2px(getContext(), 1.5f));
                this.mDragOutOfRange = z;
                if (z) {
                    updataListener(3);
                    drawBadge(canvas, this.mDragCenter, badgeRadius);
                    return;
                } else {
                    updataListener(2);
                    drawDragging(canvas, startCircleRadius, badgeRadius);
                    drawBadge(canvas, this.mDragCenter, badgeRadius);
                    return;
                }
            }
            findBadgeCenter();
            drawBadge(canvas, this.mBadgeCenter, badgeRadius);
        }
    }

    private void initPaints() {
        showShadowImpl(this.mShowShadow);
        this.mBadgeBackgroundPaint.setColor(this.mColorBackground);
        this.mBadgeBackgroundBorderPaint.setColor(this.mColorBackgroundBorder);
        this.mBadgeBackgroundBorderPaint.setStrokeWidth(this.mBackgroundBorderWidth);
        this.mBadgeTextPaint.setColor(this.mColorBadgeText);
        this.mBadgeTextPaint.setTextAlign(Paint.Align.CENTER);
    }

    private void drawDragging(Canvas canvas, float startRadius, float badgeRadius) {
        float startX;
        float startY;
        float dy = this.mDragCenter.y - this.mRowBadgeCenter.y;
        float dx = this.mDragCenter.x - this.mRowBadgeCenter.x;
        this.mInnertangentPoints.clear();
        if (dx == 0.0f) {
            MathUtil.getInnertangentPoints(this.mDragCenter, badgeRadius, Double.valueOf(0.0d), this.mInnertangentPoints);
            MathUtil.getInnertangentPoints(this.mRowBadgeCenter, startRadius, Double.valueOf(0.0d), this.mInnertangentPoints);
        } else {
            double k1 = dy / dx;
            double k2 = (-1.0d) / k1;
            MathUtil.getInnertangentPoints(this.mDragCenter, badgeRadius, Double.valueOf(k2), this.mInnertangentPoints);
            MathUtil.getInnertangentPoints(this.mRowBadgeCenter, startRadius, Double.valueOf(k2), this.mInnertangentPoints);
        }
        this.mDragPath.reset();
        Path path = this.mDragPath;
        float f = this.mRowBadgeCenter.x;
        float f2 = this.mRowBadgeCenter.y;
        int i = this.mDragQuadrant;
        path.addCircle(f, f2, startRadius, (i == 1 || i == 2) ? Path.Direction.CCW : Path.Direction.CW);
        this.mControlPoint.x = (this.mRowBadgeCenter.x + this.mDragCenter.x) / 2.0f;
        this.mControlPoint.y = (this.mRowBadgeCenter.y + this.mDragCenter.y) / 2.0f;
        this.mDragPath.moveTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
        this.mDragPath.quadTo(this.mControlPoint.x, this.mControlPoint.y, this.mInnertangentPoints.get(0).x, this.mInnertangentPoints.get(0).y);
        this.mDragPath.lineTo(this.mInnertangentPoints.get(1).x, this.mInnertangentPoints.get(1).y);
        this.mDragPath.quadTo(this.mControlPoint.x, this.mControlPoint.y, this.mInnertangentPoints.get(3).x, this.mInnertangentPoints.get(3).y);
        this.mDragPath.lineTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
        this.mDragPath.close();
        canvas.drawPath(this.mDragPath, this.mBadgeBackgroundPaint);
        if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
            this.mDragPath.reset();
            this.mDragPath.moveTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
            this.mDragPath.quadTo(this.mControlPoint.x, this.mControlPoint.y, this.mInnertangentPoints.get(0).x, this.mInnertangentPoints.get(0).y);
            this.mDragPath.moveTo(this.mInnertangentPoints.get(1).x, this.mInnertangentPoints.get(1).y);
            this.mDragPath.quadTo(this.mControlPoint.x, this.mControlPoint.y, this.mInnertangentPoints.get(3).x, this.mInnertangentPoints.get(3).y);
            int i2 = this.mDragQuadrant;
            if (i2 == 1 || i2 == 2) {
                startX = this.mInnertangentPoints.get(2).x - this.mRowBadgeCenter.x;
                startY = this.mRowBadgeCenter.y - this.mInnertangentPoints.get(2).y;
            } else {
                startX = this.mInnertangentPoints.get(3).x - this.mRowBadgeCenter.x;
                startY = this.mRowBadgeCenter.y - this.mInnertangentPoints.get(3).y;
            }
            double dAtan = Math.atan(startY / startX);
            int i3 = this.mDragQuadrant;
            float startAngle = 360.0f - ((float) MathUtil.radianToAngle(MathUtil.getTanRadian(dAtan, i3 + (-1) == 0 ? 4 : i3 - 1)));
            if (Build.VERSION.SDK_INT >= 21) {
                this.mDragPath.addArc(this.mRowBadgeCenter.x - startRadius, this.mRowBadgeCenter.y - startRadius, this.mRowBadgeCenter.x + startRadius, this.mRowBadgeCenter.y + startRadius, startAngle, 180.0f);
            } else {
                this.mDragPath.addArc(new RectF(this.mRowBadgeCenter.x - startRadius, this.mRowBadgeCenter.y - startRadius, this.mRowBadgeCenter.x + startRadius, this.mRowBadgeCenter.y + startRadius), startAngle, 180.0f);
            }
            canvas.drawPath(this.mDragPath, this.mBadgeBackgroundBorderPaint);
        }
    }

    private void drawBadge(Canvas canvas, PointF center, float radius) {
        if (center.x == -1000.0f && center.y == -1000.0f) {
            return;
        }
        if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
            this.mBadgeBackgroundRect.left = center.x - ((int) radius);
            this.mBadgeBackgroundRect.top = center.y - ((int) radius);
            this.mBadgeBackgroundRect.right = center.x + ((int) radius);
            this.mBadgeBackgroundRect.bottom = center.y + ((int) radius);
            if (this.mDrawableBackground != null) {
                drawBadgeBackground(canvas);
            } else {
                canvas.drawCircle(center.x, center.y, radius, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    canvas.drawCircle(center.x, center.y, radius, this.mBadgeBackgroundBorderPaint);
                }
            }
        } else {
            this.mBadgeBackgroundRect.left = center.x - ((this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding);
            this.mBadgeBackgroundRect.top = center.y - ((this.mBadgeTextRect.height() / 2.0f) + (this.mBadgePadding * 0.5f));
            this.mBadgeBackgroundRect.right = center.x + (this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding;
            this.mBadgeBackgroundRect.bottom = center.y + (this.mBadgeTextRect.height() / 2.0f) + (this.mBadgePadding * 0.5f);
            float radius2 = this.mBadgeBackgroundRect.height() / 2.0f;
            if (this.mDrawableBackground != null) {
                drawBadgeBackground(canvas);
            } else {
                canvas.drawRoundRect(this.mBadgeBackgroundRect, radius2, radius2, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    canvas.drawRoundRect(this.mBadgeBackgroundRect, radius2, radius2, this.mBadgeBackgroundBorderPaint);
                }
            }
        }
        if (!this.mBadgeText.isEmpty()) {
            canvas.drawText(this.mBadgeText, center.x, (((this.mBadgeBackgroundRect.bottom + this.mBadgeBackgroundRect.top) - this.mBadgeTextFontMetrics.bottom) - this.mBadgeTextFontMetrics.top) / 2.0f, this.mBadgeTextPaint);
        }
    }

    private void drawBadgeBackground(Canvas canvas) {
        this.mBadgeBackgroundPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int left = (int) this.mBadgeBackgroundRect.left;
        int top = (int) this.mBadgeBackgroundRect.top;
        int right = (int) this.mBadgeBackgroundRect.right;
        int bottom = (int) this.mBadgeBackgroundRect.bottom;
        if (this.mDrawableBackgroundClip) {
            right = left + this.mBitmapClip.getWidth();
            bottom = top + this.mBitmapClip.getHeight();
            canvas.saveLayer(left, top, right, bottom, null, 31);
        }
        this.mDrawableBackground.setBounds(left, top, right, bottom);
        this.mDrawableBackground.draw(canvas);
        if (this.mDrawableBackgroundClip) {
            this.mBadgeBackgroundPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.mBitmapClip, left, top, this.mBadgeBackgroundPaint);
            canvas.restore();
            this.mBadgeBackgroundPaint.setXfermode(null);
            if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
                canvas.drawCircle(this.mBadgeBackgroundRect.centerX(), this.mBadgeBackgroundRect.centerY(), this.mBadgeBackgroundRect.width() / 2.0f, this.mBadgeBackgroundBorderPaint);
                return;
            } else {
                RectF rectF = this.mBadgeBackgroundRect;
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.mBadgeBackgroundRect.height() / 2.0f, this.mBadgeBackgroundBorderPaint);
                return;
            }
        }
        canvas.drawRect(this.mBadgeBackgroundRect, this.mBadgeBackgroundBorderPaint);
    }

    private void createClipLayer() {
        if (this.mBadgeText == null || !this.mDrawableBackgroundClip) {
            return;
        }
        Bitmap bitmap = this.mBitmapClip;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mBitmapClip.recycle();
        }
        float radius = getBadgeCircleRadius();
        if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
            this.mBitmapClip = Bitmap.createBitmap(((int) radius) * 2, ((int) radius) * 2, Bitmap.Config.ARGB_4444);
            Canvas srcCanvas = new Canvas(this.mBitmapClip);
            srcCanvas.drawCircle(srcCanvas.getWidth() / 2.0f, srcCanvas.getHeight() / 2.0f, srcCanvas.getWidth() / 2.0f, this.mBadgeBackgroundPaint);
        } else {
            this.mBitmapClip = Bitmap.createBitmap((int) (this.mBadgeTextRect.width() + (this.mBadgePadding * 2.0f)), (int) (this.mBadgeTextRect.height() + this.mBadgePadding), Bitmap.Config.ARGB_4444);
            Canvas srcCanvas2 = new Canvas(this.mBitmapClip);
            if (Build.VERSION.SDK_INT >= 21) {
                srcCanvas2.drawRoundRect(0.0f, 0.0f, srcCanvas2.getWidth(), srcCanvas2.getHeight(), srcCanvas2.getHeight() / 2.0f, srcCanvas2.getHeight() / 2.0f, this.mBadgeBackgroundPaint);
            } else {
                srcCanvas2.drawRoundRect(new RectF(0.0f, 0.0f, srcCanvas2.getWidth(), srcCanvas2.getHeight()), srcCanvas2.getHeight() / 2.0f, srcCanvas2.getHeight() / 2.0f, this.mBadgeBackgroundPaint);
            }
        }
    }

    private float getBadgeCircleRadius() {
        if (this.mBadgeText.isEmpty()) {
            return this.mBadgePadding;
        }
        if (this.mBadgeText.length() != 1) {
            return this.mBadgeBackgroundRect.height() / 2.0f;
        }
        if (this.mBadgeTextRect.height() > this.mBadgeTextRect.width()) {
            return (this.mBadgeTextRect.height() / 2.0f) + (this.mBadgePadding * 0.5f);
        }
        return (this.mBadgeTextRect.width() / 2.0f) + (this.mBadgePadding * 0.5f);
    }

    private void findBadgeCenter() {
        float rectWidth = this.mBadgeTextRect.height() > this.mBadgeTextRect.width() ? this.mBadgeTextRect.height() : this.mBadgeTextRect.width();
        switch (this.mBadgeGravity) {
            case 17:
                this.mBadgeCenter.x = this.mWidth / 2.0f;
                this.mBadgeCenter.y = this.mHeight / 2.0f;
                break;
            case 49:
                this.mBadgeCenter.x = this.mWidth / 2.0f;
                this.mBadgeCenter.y = this.mGravityOffsetY + this.mBadgePadding + (this.mBadgeTextRect.height() / 2.0f);
                break;
            case 81:
                this.mBadgeCenter.x = this.mWidth / 2.0f;
                this.mBadgeCenter.y = this.mHeight - ((this.mGravityOffsetY + this.mBadgePadding) + (this.mBadgeTextRect.height() / 2.0f));
                break;
            case 8388627:
                this.mBadgeCenter.x = this.mGravityOffsetX + this.mBadgePadding + (rectWidth / 2.0f);
                this.mBadgeCenter.y = this.mHeight / 2.0f;
                break;
            case 8388629:
                this.mBadgeCenter.x = this.mWidth - ((this.mGravityOffsetX + this.mBadgePadding) + (rectWidth / 2.0f));
                this.mBadgeCenter.y = this.mHeight / 2.0f;
                break;
            case 8388659:
                this.mBadgeCenter.x = this.mGravityOffsetX + this.mBadgePadding + (rectWidth / 2.0f);
                this.mBadgeCenter.y = this.mGravityOffsetY + this.mBadgePadding + (this.mBadgeTextRect.height() / 2.0f);
                break;
            case 8388661:
                this.mBadgeCenter.x = this.mWidth - ((this.mGravityOffsetX + this.mBadgePadding) + (rectWidth / 2.0f));
                this.mBadgeCenter.y = this.mGravityOffsetY + this.mBadgePadding + (this.mBadgeTextRect.height() / 2.0f);
                break;
            case 8388691:
                this.mBadgeCenter.x = this.mGravityOffsetX + this.mBadgePadding + (rectWidth / 2.0f);
                this.mBadgeCenter.y = this.mHeight - ((this.mGravityOffsetY + this.mBadgePadding) + (this.mBadgeTextRect.height() / 2.0f));
                break;
            case 8388693:
                this.mBadgeCenter.x = this.mWidth - ((this.mGravityOffsetX + this.mBadgePadding) + (rectWidth / 2.0f));
                this.mBadgeCenter.y = this.mHeight - ((this.mGravityOffsetY + this.mBadgePadding) + (this.mBadgeTextRect.height() / 2.0f));
                break;
        }
        initRowBadgeCenter();
    }

    private void measureText() {
        this.mBadgeTextRect.left = 0.0f;
        this.mBadgeTextRect.top = 0.0f;
        if (TextUtils.isEmpty(this.mBadgeText)) {
            this.mBadgeTextRect.right = 0.0f;
            this.mBadgeTextRect.bottom = 0.0f;
        } else {
            this.mBadgeTextPaint.setTextSize(this.mBadgeTextSize);
            this.mBadgeTextRect.right = this.mBadgeTextPaint.measureText(this.mBadgeText);
            Paint.FontMetrics fontMetrics = this.mBadgeTextPaint.getFontMetrics();
            this.mBadgeTextFontMetrics = fontMetrics;
            this.mBadgeTextRect.bottom = fontMetrics.descent - this.mBadgeTextFontMetrics.ascent;
        }
        createClipLayer();
    }

    private void initRowBadgeCenter() {
        int[] screenPoint = new int[2];
        getLocationOnScreen(screenPoint);
        this.mRowBadgeCenter.x = this.mBadgeCenter.x + screenPoint[0];
        this.mRowBadgeCenter.y = this.mBadgeCenter.y + screenPoint[1];
    }

    protected void animateHide(PointF center) {
        if (this.mBadgeText == null) {
            return;
        }
        BadgeAnimator badgeAnimator = this.mAnimator;
        if (badgeAnimator == null || !badgeAnimator.isRunning()) {
            screenFromWindow(true);
            BadgeAnimator badgeAnimator2 = new BadgeAnimator(createBadgeBitmap(), center, this);
            this.mAnimator = badgeAnimator2;
            badgeAnimator2.start();
            setBadgeNumber(0);
        }
    }

    public void reset() {
        this.mDragCenter.x = -1000.0f;
        this.mDragCenter.y = -1000.0f;
        this.mDragQuadrant = 4;
        screenFromWindow(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    @Override // p010q.rorbin.badgeview.Badge
    public void hide(boolean animate) {
        if (animate && this.mActivityRoot != null) {
            initRowBadgeCenter();
            animateHide(this.mRowBadgeCenter);
        } else {
            setBadgeNumber(0);
        }
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeNumber(int badgeNumber) {
        this.mBadgeNumber = badgeNumber;
        if (badgeNumber < 0) {
            this.mBadgeText = "";
        } else if (badgeNumber > 99) {
            this.mBadgeText = this.mExact ? String.valueOf(badgeNumber) : "99+";
        } else if (badgeNumber > 0 && badgeNumber <= 99) {
            this.mBadgeText = String.valueOf(badgeNumber);
        } else if (badgeNumber == 0) {
            this.mBadgeText = null;
        }
        measureText();
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public int getBadgeNumber() {
        return this.mBadgeNumber;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeText(String badgeText) {
        this.mBadgeText = badgeText;
        this.mBadgeNumber = 1;
        measureText();
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public String getBadgeText() {
        return this.mBadgeText;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setExactMode(boolean isExact) {
        this.mExact = isExact;
        int i = this.mBadgeNumber;
        if (i > 99) {
            setBadgeNumber(i);
        }
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public boolean isExactMode() {
        return this.mExact;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setShowShadow(boolean showShadow) {
        this.mShowShadow = showShadow;
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public boolean isShowShadow() {
        return this.mShowShadow;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeBackgroundColor(int color) {
        this.mColorBackground = color;
        if (color == 0) {
            this.mBadgeTextPaint.setXfermode(null);
        } else {
            this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge stroke(int color, float width, boolean isDpValue) {
        this.mColorBackgroundBorder = color;
        this.mBackgroundBorderWidth = isDpValue ? DisplayUtil.dp2px(getContext(), width) : width;
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public int getBadgeBackgroundColor() {
        return this.mColorBackground;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeBackground(Drawable drawable) {
        return setBadgeBackground(drawable, false);
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeBackground(Drawable drawable, boolean clip) {
        this.mDrawableBackgroundClip = clip;
        this.mDrawableBackground = drawable;
        createClipLayer();
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Drawable getBadgeBackground() {
        return this.mDrawableBackground;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeTextColor(int color) {
        this.mColorBadgeText = color;
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public int getBadgeTextColor() {
        return this.mColorBadgeText;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeTextSize(float size, boolean isSpValue) {
        this.mBadgeTextSize = isSpValue ? DisplayUtil.dp2px(getContext(), size) : size;
        measureText();
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public float getBadgeTextSize(boolean isSpValue) {
        return isSpValue ? DisplayUtil.px2dp(getContext(), this.mBadgeTextSize) : this.mBadgeTextSize;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgePadding(float padding, boolean isDpValue) {
        this.mBadgePadding = isDpValue ? DisplayUtil.dp2px(getContext(), padding) : padding;
        createClipLayer();
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public float getBadgePadding(boolean isDpValue) {
        return isDpValue ? DisplayUtil.px2dp(getContext(), this.mBadgePadding) : this.mBadgePadding;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public boolean isDraggable() {
        return this.mDraggable;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setBadgeGravity(int gravity) {
        if (gravity == 8388659 || gravity == 8388661 || gravity == 8388691 || gravity == 8388693 || gravity == 17 || gravity == 49 || gravity == 81 || gravity == 8388627 || gravity == 8388629) {
            this.mBadgeGravity = gravity;
            invalidate();
            return this;
        }
        throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
    }

    @Override // p010q.rorbin.badgeview.Badge
    public int getBadgeGravity() {
        return this.mBadgeGravity;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setGravityOffset(float offset, boolean isDpValue) {
        return setGravityOffset(offset, offset, isDpValue);
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setGravityOffset(float offsetX, float offsetY, boolean isDpValue) {
        this.mGravityOffsetX = isDpValue ? DisplayUtil.dp2px(getContext(), offsetX) : offsetX;
        this.mGravityOffsetY = isDpValue ? DisplayUtil.dp2px(getContext(), offsetY) : offsetY;
        invalidate();
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public float getGravityOffsetX(boolean isDpValue) {
        return isDpValue ? DisplayUtil.px2dp(getContext(), this.mGravityOffsetX) : this.mGravityOffsetX;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public float getGravityOffsetY(boolean isDpValue) {
        return isDpValue ? DisplayUtil.px2dp(getContext(), this.mGravityOffsetY) : this.mGravityOffsetY;
    }

    private void updataListener(int state) {
        Badge.OnDragStateChangedListener onDragStateChangedListener = this.mDragStateChangedListener;
        if (onDragStateChangedListener != null) {
            onDragStateChangedListener.onDragStateChanged(state, this, this.mTargetView);
        }
    }

    @Override // p010q.rorbin.badgeview.Badge
    public Badge setOnDragStateChangedListener(Badge.OnDragStateChangedListener l) {
        this.mDraggable = l != null;
        this.mDragStateChangedListener = l;
        return this;
    }

    @Override // p010q.rorbin.badgeview.Badge
    public PointF getDragCenter() {
        if (this.mDraggable && this.mDragging) {
            return this.mDragCenter;
        }
        return null;
    }

    private class BadgeContainer extends ViewGroup {
        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(container);
            }
        }

        public BadgeContainer(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int l, int t, int r, int b) {
            for (int i = 0; i < getChildCount(); i++) {
                View child = getChildAt(i);
                child.layout(0, 0, child.getMeasuredWidth(), child.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View targetView = null;
            View badgeView = null;
            for (int i = 0; i < getChildCount(); i++) {
                View child = getChildAt(i);
                if (!(child instanceof QBadgeView)) {
                    targetView = child;
                } else {
                    badgeView = child;
                }
            }
            if (targetView == null) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                return;
            }
            targetView.measure(widthMeasureSpec, heightMeasureSpec);
            if (badgeView != null) {
                badgeView.measure(View.MeasureSpec.makeMeasureSpec(targetView.getMeasuredWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(targetView.getMeasuredHeight(), BasicMeasure.EXACTLY));
            }
            setMeasuredDimension(targetView.getMeasuredWidth(), targetView.getMeasuredHeight());
        }
    }
}
