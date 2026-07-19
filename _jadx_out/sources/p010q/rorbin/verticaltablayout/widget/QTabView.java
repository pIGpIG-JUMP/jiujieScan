package p010q.rorbin.verticaltablayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import p010q.rorbin.badgeview.Badge;
import p010q.rorbin.badgeview.DisplayUtil;

/* JADX INFO: loaded from: classes6.dex */
public class QTabView extends TabView {
    private Badge mBadgeView;
    private boolean mChecked;
    private Context mContext;
    private Drawable mDefaultBackground;
    private ITabView.TabBadge mTabBadge;
    private ITabView.TabIcon mTabIcon;
    private ITabView.TabTitle mTabTitle;
    private TextView mTitle;

    public QTabView(Context context) {
        int[] attrs;
        super(context);
        this.mContext = context;
        this.mTabIcon = new ITabView.TabIcon.Builder().build();
        this.mTabTitle = new ITabView.TabTitle.Builder().build();
        this.mTabBadge = new ITabView.TabBadge.Builder().build();
        initView();
        if (Build.VERSION.SDK_INT >= 21) {
            attrs = new int[]{R.attr.selectableItemBackgroundBorderless};
        } else {
            attrs = new int[]{R.attr.selectableItemBackground};
        }
        TypedArray a = this.mContext.getTheme().obtainStyledAttributes(attrs);
        this.mDefaultBackground = a.getDrawable(0);
        a.recycle();
        setDefaultBackground();
    }

    private void initView() {
        setMinimumHeight(DisplayUtil.dp2px(this.mContext, 25.0f));
        if (this.mTitle == null) {
            this.mTitle = new TextView(this.mContext);
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-2, -1);
            params.gravity = 17;
            this.mTitle.setLayoutParams(params);
            addView(this.mTitle);
        }
        initTitleView();
        initIconView();
        initBadge();
    }

    @Override // android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
        this.mTitle.setPaddingRelative(start, top, end, bottom);
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        this.mTitle.setPadding(left, top, right, bottom);
    }

    private void initBadge() {
        this.mBadgeView = TabBadgeView.bindTab(this);
        if (this.mTabBadge.getBackgroundColor() != -1552832) {
            this.mBadgeView.setBadgeBackgroundColor(this.mTabBadge.getBackgroundColor());
        }
        if (this.mTabBadge.getBadgeTextColor() != -1) {
            this.mBadgeView.setBadgeTextColor(this.mTabBadge.getBadgeTextColor());
        }
        if (this.mTabBadge.getStrokeColor() != 0 || this.mTabBadge.getStrokeWidth() != 0.0f) {
            this.mBadgeView.stroke(this.mTabBadge.getStrokeColor(), this.mTabBadge.getStrokeWidth(), true);
        }
        if (this.mTabBadge.getDrawableBackground() != null || this.mTabBadge.isDrawableBackgroundClip()) {
            this.mBadgeView.setBadgeBackground(this.mTabBadge.getDrawableBackground(), this.mTabBadge.isDrawableBackgroundClip());
        }
        if (this.mTabBadge.getBadgeTextSize() != 11.0f) {
            this.mBadgeView.setBadgeTextSize(this.mTabBadge.getBadgeTextSize(), true);
        }
        if (this.mTabBadge.getBadgePadding() != 5.0f) {
            this.mBadgeView.setBadgePadding(this.mTabBadge.getBadgePadding(), true);
        }
        if (this.mTabBadge.getBadgeNumber() != 0) {
            this.mBadgeView.setBadgeNumber(this.mTabBadge.getBadgeNumber());
        }
        if (this.mTabBadge.getBadgeText() != null) {
            this.mBadgeView.setBadgeText(this.mTabBadge.getBadgeText());
        }
        if (this.mTabBadge.getBadgeGravity() != 8388661) {
            this.mBadgeView.setBadgeGravity(this.mTabBadge.getBadgeGravity());
        }
        if (this.mTabBadge.getGravityOffsetX() != 5 || this.mTabBadge.getGravityOffsetY() != 5) {
            this.mBadgeView.setGravityOffset(this.mTabBadge.getGravityOffsetX(), this.mTabBadge.getGravityOffsetY(), true);
        }
        if (this.mTabBadge.isExactMode()) {
            this.mBadgeView.setExactMode(this.mTabBadge.isExactMode());
        }
        if (!this.mTabBadge.isShowShadow()) {
            this.mBadgeView.setShowShadow(this.mTabBadge.isShowShadow());
        }
        if (this.mTabBadge.getOnDragStateChangedListener() != null) {
            this.mBadgeView.setOnDragStateChangedListener(this.mTabBadge.getOnDragStateChangedListener());
        }
    }

    private void initTitleView() {
        this.mTitle.setTextColor(isChecked() ? this.mTabTitle.getColorSelected() : this.mTabTitle.getColorNormal());
        this.mTitle.setTextSize(this.mTabTitle.getTitleTextSize());
        this.mTitle.setText(this.mTabTitle.getContent());
        this.mTitle.setGravity(17);
        this.mTitle.setEllipsize(TextUtils.TruncateAt.END);
        refreshDrawablePadding();
    }

    private void initIconView() {
        int iconResid = this.mChecked ? this.mTabIcon.getSelectedIcon() : this.mTabIcon.getNormalIcon();
        Drawable drawable = null;
        if (iconResid != 0) {
            drawable = this.mContext.getResources().getDrawable(iconResid);
            int r = this.mTabIcon.getIconWidth() != -1 ? this.mTabIcon.getIconWidth() : drawable.getIntrinsicWidth();
            int b = this.mTabIcon.getIconHeight() != -1 ? this.mTabIcon.getIconHeight() : drawable.getIntrinsicHeight();
            drawable.setBounds(0, 0, r, b);
        }
        switch (this.mTabIcon.getIconGravity()) {
            case 48:
                this.mTitle.setCompoundDrawables(null, drawable, null, null);
                break;
            case 80:
                this.mTitle.setCompoundDrawables(null, null, null, drawable);
                break;
            case GravityCompat.START /* 8388611 */:
                this.mTitle.setCompoundDrawables(drawable, null, null, null);
                break;
            case GravityCompat.END /* 8388613 */:
                this.mTitle.setCompoundDrawables(null, null, drawable, null);
                break;
        }
        refreshDrawablePadding();
    }

    private void refreshDrawablePadding() {
        int iconResid = this.mChecked ? this.mTabIcon.getSelectedIcon() : this.mTabIcon.getNormalIcon();
        if (iconResid == 0) {
            this.mTitle.setCompoundDrawablePadding(0);
            return;
        }
        if (!TextUtils.isEmpty(this.mTabTitle.getContent()) && this.mTitle.getCompoundDrawablePadding() != this.mTabIcon.getMargin()) {
            this.mTitle.setCompoundDrawablePadding(this.mTabIcon.getMargin());
        } else if (TextUtils.isEmpty(this.mTabTitle.getContent())) {
            this.mTitle.setCompoundDrawablePadding(0);
        }
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public QTabView setBadge(ITabView.TabBadge badge) {
        if (badge != null) {
            this.mTabBadge = badge;
        }
        initBadge();
        return this;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public QTabView setIcon(ITabView.TabIcon icon) {
        if (icon != null) {
            this.mTabIcon = icon;
        }
        initIconView();
        return this;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public QTabView setTitle(ITabView.TabTitle title) {
        if (title != null) {
            this.mTabTitle = title;
        }
        initTitleView();
        return this;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public QTabView setBackground(int resId) {
        if (resId == 0) {
            setDefaultBackground();
        } else if (resId <= 0) {
            setBackground((Drawable) null);
        } else {
            super.setBackgroundResource(resId);
        }
        return this;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public ITabView.TabBadge getBadge() {
        return this.mTabBadge;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public ITabView.TabIcon getIcon() {
        return this.mTabIcon;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.ITabView
    public ITabView.TabTitle getTitle() {
        return this.mTabTitle;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.TabView
    @Deprecated
    public ImageView getIconView() {
        return null;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.TabView
    public TextView getTitleView() {
        return this.mTitle;
    }

    @Override // p010q.rorbin.verticaltablayout.widget.TabView
    public Badge getBadgeView() {
        return this.mBadgeView;
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.setBackground(background);
        } else {
            super.setBackgroundDrawable(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
        setBackground(resid);
    }

    private void setDefaultBackground() {
        Drawable background = getBackground();
        Drawable drawable = this.mDefaultBackground;
        if (background != drawable) {
            setBackground(drawable);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        this.mChecked = checked;
        setSelected(checked);
        refreshDrawableState();
        TextView textView = this.mTitle;
        ITabView.TabTitle tabTitle = this.mTabTitle;
        textView.setTextColor(checked ? tabTitle.getColorSelected() : tabTitle.getColorNormal());
        initIconView();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.mChecked);
    }
}
