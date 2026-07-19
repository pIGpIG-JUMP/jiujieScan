package p010q.rorbin.verticaltablayout.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p010q.rorbin.badgeview.QBadgeView;

/* JADX INFO: loaded from: classes6.dex */
public class TabBadgeView extends QBadgeView {
    private TabBadgeView(Context context) {
        super(context);
    }

    public static TabBadgeView bindTab(TabView tab) {
        TabBadgeView badge = null;
        for (int i = 0; i < tab.getChildCount(); i++) {
            View child = tab.getChildAt(i);
            if (child != null && (child instanceof TabBadgeView)) {
                badge = (TabBadgeView) child;
                break;
            }
        }
        if (badge == null) {
            badge = new TabBadgeView(tab.getContext());
            tab.addView(badge, new FrameLayout.LayoutParams(-1, -1));
        }
        badge.mTargetView = tab;
        return badge;
    }

    @Override // p010q.rorbin.badgeview.QBadgeView
    protected void screenFromWindow(boolean screen) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (screen) {
            this.mActivityRoot.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else if (this.mTargetView instanceof TabView) {
            ((TabView) this.mTargetView).addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            bindTarget(this.mTargetView);
        }
    }
}
