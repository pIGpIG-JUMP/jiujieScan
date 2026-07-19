package p010q.rorbin.verticaltablayout;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import p010q.rorbin.verticaltablayout.adapter.TabAdapter;
import p010q.rorbin.verticaltablayout.util.DisplayUtil;
import p010q.rorbin.verticaltablayout.util.TabFragmentManager;
import p010q.rorbin.verticaltablayout.widget.ITabView;
import p010q.rorbin.verticaltablayout.widget.QTabView;
import p010q.rorbin.verticaltablayout.widget.TabView;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalTabLayout extends NestedScrollView {
    public static int TAB_MODE_FIXED = 10;
    public static int TAB_MODE_SCROLLABLE = 11;
    private int mColorIndicator;
    private Context mContext;
    private float mIndicatorCorners;
    private int mIndicatorGravity;
    private int mIndicatorWidth;
    private float mLastPositionOffset;
    private PagerAdapter mPagerAdapter;
    private DataSetObserver mPagerAdapterObserver;
    private TabView mSelectedTab;
    private TabAdapter mTabAdapter;
    private TabFragmentManager mTabFragmentManager;
    private int mTabHeight;
    private int mTabMargin;
    private int mTabMode;
    private OnTabPageChangeListener mTabPageChangeListener;
    private List<OnTabSelectedListener> mTabSelectedListeners;
    private TabStrip mTabStrip;
    private ViewPager mViewPager;

    public interface OnTabSelectedListener {
        void onTabReselected(TabView tabView, int i);

        void onTabSelected(TabView tabView, int i);
    }

    public VerticalTabLayout(Context context) {
        this(context, null);
    }

    public VerticalTabLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VerticalTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
        this.mTabSelectedListeners = new ArrayList();
        TypedArray typedArray = context.obtainStyledAttributes(attrs, C1754R.styleable.VerticalTabLayout);
        this.mColorIndicator = typedArray.getColor(C1754R.styleable.VerticalTabLayout_indicator_color, context.getResources().getColor(C1754R.color.colorAccent));
        this.mIndicatorWidth = (int) typedArray.getDimension(C1754R.styleable.VerticalTabLayout_indicator_width, DisplayUtil.dp2px(context, 3.0f));
        this.mIndicatorCorners = typedArray.getDimension(C1754R.styleable.VerticalTabLayout_indicator_corners, 0.0f);
        int integer = typedArray.getInteger(C1754R.styleable.VerticalTabLayout_indicator_gravity, 3);
        this.mIndicatorGravity = integer;
        if (integer == 3) {
            this.mIndicatorGravity = 3;
        } else if (integer == 5) {
            this.mIndicatorGravity = 5;
        } else if (integer == 119) {
            this.mIndicatorGravity = 119;
        }
        this.mTabMargin = (int) typedArray.getDimension(C1754R.styleable.VerticalTabLayout_tab_margin, 0.0f);
        this.mTabMode = typedArray.getInteger(C1754R.styleable.VerticalTabLayout_tab_mode, TAB_MODE_FIXED);
        this.mTabHeight = (int) typedArray.getDimension(C1754R.styleable.VerticalTabLayout_tab_height, -2);
        typedArray.recycle();
        initTabStrip();
    }

    private void initTabStrip() {
        TabStrip tabStrip = new TabStrip(this.mContext);
        this.mTabStrip = tabStrip;
        addView(tabStrip, new FrameLayout.LayoutParams(-1, -1));
    }

    public void removeAllTabs() {
        this.mTabStrip.removeAllViews();
        this.mSelectedTab = null;
    }

    public TabView getTabAt(int position) {
        return (TabView) this.mTabStrip.getChildAt(position);
    }

    public int getTabCount() {
        return this.mTabStrip.getChildCount();
    }

    public int getSelectedTabPosition() {
        int index = this.mTabStrip.indexOfChild(this.mSelectedTab);
        if (index == -1) {
            return 0;
        }
        return index;
    }

    private void addTabWithMode(TabView tabView) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        initTabWithMode(params);
        this.mTabStrip.addView(tabView, params);
        if (this.mTabStrip.indexOfChild(tabView) == 0) {
            tabView.setChecked(true);
            this.mSelectedTab = tabView;
            this.mTabStrip.post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    VerticalTabLayout.this.mTabStrip.moveIndicator(0.0f);
                }
            });
        }
    }

    private void initTabWithMode(LinearLayout.LayoutParams params) {
        int i = this.mTabMode;
        if (i == TAB_MODE_FIXED) {
            params.height = 0;
            params.weight = 1.0f;
            params.setMargins(0, 0, 0, 0);
            setFillViewport(true);
            return;
        }
        if (i == TAB_MODE_SCROLLABLE) {
            params.height = this.mTabHeight;
            params.weight = 0.0f;
            int i2 = this.mTabMargin;
            params.setMargins(0, i2, 0, i2);
            setFillViewport(false);
        }
    }

    private void scrollToTab(int position) {
        TabView tabView = getTabAt(position);
        int y = getScrollY();
        int tabTop = (tabView.getTop() + (tabView.getHeight() / 2)) - y;
        int target = getHeight() / 2;
        if (tabTop > target) {
            smoothScrollBy(0, tabTop - target);
        } else if (tabTop < target) {
            smoothScrollBy(0, tabTop - target);
        }
    }

    private void scrollByTab(int position, float positionOffset) {
        TabView tabView = getTabAt(position);
        int y = getScrollY();
        int tabTop = (tabView.getTop() + (tabView.getHeight() / 2)) - y;
        int target = getHeight() / 2;
        int nextScrollY = tabView.getHeight() + this.mTabMargin;
        if (positionOffset > 0.0f) {
            float percent = positionOffset - this.mLastPositionOffset;
            if (tabTop > target) {
                smoothScrollBy(0, (int) (nextScrollY * percent));
            }
        }
        this.mLastPositionOffset = positionOffset;
    }

    public void addTab(TabView tabView) {
        if (tabView != null) {
            addTabWithMode(tabView);
            tabView.setOnClickListener(new View.OnClickListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int position = VerticalTabLayout.this.mTabStrip.indexOfChild(view);
                    VerticalTabLayout.this.setTabSelected(position);
                }
            });
            return;
        }
        throw new IllegalStateException("tabview can't be null");
    }

    public void setTabSelected(int position) {
        setTabSelected(position, true, true);
    }

    public void setTabSelected(int position, boolean callListener) {
        setTabSelected(position, true, callListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTabSelected(final int position, final boolean updataIndicator, final boolean callListener) {
        post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.3
            @Override // java.lang.Runnable
            public void run() {
                VerticalTabLayout.this.setTabSelectedImpl(position, updataIndicator, callListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTabSelectedImpl(int position, boolean updataIndicator, boolean callListener) {
        TabView view = getTabAt(position);
        TabView tabView = this.mSelectedTab;
        boolean z = view != tabView;
        boolean selected = z;
        if (z) {
            if (tabView != null) {
                tabView.setChecked(false);
            }
            view.setChecked(true);
            if (updataIndicator) {
                this.mTabStrip.moveIndicatorWithAnimator(position);
            }
            this.mSelectedTab = view;
            scrollToTab(position);
        }
        if (callListener) {
            for (int i = 0; i < this.mTabSelectedListeners.size(); i++) {
                OnTabSelectedListener listener = this.mTabSelectedListeners.get(i);
                if (listener != null) {
                    if (selected) {
                        listener.onTabSelected(view, position);
                    } else {
                        listener.onTabReselected(view, position);
                    }
                }
            }
        }
    }

    public void setTabBadge(int tabPosition, int badgeNum) {
        getTabAt(tabPosition).getBadgeView().setBadgeNumber(badgeNum);
    }

    public void setTabBadge(int tabPosition, String badgeText) {
        getTabAt(tabPosition).getBadgeView().setBadgeText(badgeText);
    }

    public void setTabMode(int mode) {
        if (mode != TAB_MODE_FIXED && mode != TAB_MODE_SCROLLABLE) {
            throw new IllegalStateException("only support TAB_MODE_FIXED or TAB_MODE_SCROLLABLE");
        }
        if (mode == this.mTabMode) {
            return;
        }
        this.mTabMode = mode;
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            View view = this.mTabStrip.getChildAt(i);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();
            initTabWithMode(params);
            if (i == 0) {
                params.setMargins(0, 0, 0, 0);
            }
            view.setLayoutParams(params);
        }
        this.mTabStrip.invalidate();
        this.mTabStrip.post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.4
            @Override // java.lang.Runnable
            public void run() {
                VerticalTabLayout.this.mTabStrip.updataIndicator();
            }
        });
    }

    public void setTabMargin(int margin) {
        if (margin == this.mTabMargin) {
            return;
        }
        this.mTabMargin = margin;
        if (this.mTabMode == TAB_MODE_FIXED) {
            return;
        }
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            View view = this.mTabStrip.getChildAt(i);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();
            int i2 = this.mTabMargin;
            params.setMargins(0, i2, 0, i2);
            view.setLayoutParams(params);
        }
        this.mTabStrip.invalidate();
        this.mTabStrip.post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.5
            @Override // java.lang.Runnable
            public void run() {
                VerticalTabLayout.this.mTabStrip.updataIndicator();
            }
        });
    }

    public void setTabHeight(int height) {
        if (height == this.mTabHeight) {
            return;
        }
        this.mTabHeight = height;
        if (this.mTabMode == TAB_MODE_FIXED) {
            return;
        }
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            View view = this.mTabStrip.getChildAt(i);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();
            params.height = this.mTabHeight;
            view.setLayoutParams(params);
        }
        this.mTabStrip.invalidate();
        this.mTabStrip.post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.6
            @Override // java.lang.Runnable
            public void run() {
                VerticalTabLayout.this.mTabStrip.updataIndicator();
            }
        });
    }

    public void setIndicatorColor(int color) {
        this.mColorIndicator = color;
        this.mTabStrip.invalidate();
    }

    public void setIndicatorWidth(int width) {
        this.mIndicatorWidth = width;
        this.mTabStrip.setIndicatorGravity();
    }

    public void setIndicatorCorners(int corners) {
        this.mIndicatorCorners = corners;
        this.mTabStrip.invalidate();
    }

    public void setIndicatorGravity(int gravity) {
        if (gravity == 3 || gravity == 5 || 119 == gravity) {
            this.mIndicatorGravity = gravity;
            this.mTabStrip.setIndicatorGravity();
            return;
        }
        throw new IllegalStateException("only support Gravity.LEFT,Gravity.RIGHT,Gravity.FILL");
    }

    public void addOnTabSelectedListener(OnTabSelectedListener listener) {
        if (listener != null) {
            this.mTabSelectedListeners.add(listener);
        }
    }

    public void removeOnTabSelectedListener(OnTabSelectedListener listener) {
        if (listener != null) {
            this.mTabSelectedListeners.remove(listener);
        }
    }

    public void clearTabSelectedListener() {
        this.mTabSelectedListeners.clear();
    }

    public void setTabAdapter(TabAdapter adapter) {
        removeAllTabs();
        if (adapter != null) {
            this.mTabAdapter = adapter;
            for (int i = 0; i < adapter.getCount(); i++) {
                addTab(new QTabView(this.mContext).setIcon(adapter.getIcon(i)).setTitle(adapter.getTitle(i)).setBadge(adapter.getBadge(i)).setBackground(adapter.getBackground(i)));
            }
        }
    }

    public void setupWithFragment(FragmentManager manager, List<Fragment> fragments) {
        setupWithFragment(manager, 0, fragments);
    }

    public void setupWithFragment(FragmentManager manager, List<Fragment> fragments, TabAdapter adapter) {
        setupWithFragment(manager, 0, fragments, adapter);
    }

    public void setupWithFragment(FragmentManager manager, int containerResid, List<Fragment> fragments) {
        TabFragmentManager tabFragmentManager = this.mTabFragmentManager;
        if (tabFragmentManager != null) {
            tabFragmentManager.detach();
        }
        if (containerResid != 0) {
            this.mTabFragmentManager = new TabFragmentManager(manager, containerResid, fragments, this);
        } else {
            this.mTabFragmentManager = new TabFragmentManager(manager, fragments, this);
        }
    }

    public void setupWithFragment(FragmentManager manager, int containerResid, List<Fragment> fragments, TabAdapter adapter) {
        setTabAdapter(adapter);
        setupWithFragment(manager, containerResid, fragments);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        OnTabPageChangeListener onTabPageChangeListener;
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null && (onTabPageChangeListener = this.mTabPageChangeListener) != null) {
            viewPager2.removeOnPageChangeListener(onTabPageChangeListener);
        }
        if (viewPager != null) {
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter == null) {
                throw new IllegalArgumentException("ViewPager does not have a PagerAdapter set");
            }
            this.mViewPager = viewPager;
            if (this.mTabPageChangeListener == null) {
                this.mTabPageChangeListener = new OnTabPageChangeListener();
            }
            viewPager.addOnPageChangeListener(this.mTabPageChangeListener);
            addOnTabSelectedListener(new OnTabSelectedListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.7
                @Override // q.rorbin.verticaltablayout.VerticalTabLayout.OnTabSelectedListener
                public void onTabSelected(TabView tab, int position) {
                    if (VerticalTabLayout.this.mViewPager != null && VerticalTabLayout.this.mViewPager.getAdapter().getCount() >= position) {
                        VerticalTabLayout.this.mViewPager.setCurrentItem(position);
                    }
                }

                @Override // q.rorbin.verticaltablayout.VerticalTabLayout.OnTabSelectedListener
                public void onTabReselected(TabView tab, int position) {
                }
            });
            setPagerAdapter(adapter, true);
            return;
        }
        this.mViewPager = null;
        setPagerAdapter(null, true);
    }

    private void setPagerAdapter(PagerAdapter adapter, boolean addObserver) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter = this.mPagerAdapter;
        if (pagerAdapter != null && (dataSetObserver = this.mPagerAdapterObserver) != null) {
            pagerAdapter.unregisterDataSetObserver(dataSetObserver);
        }
        this.mPagerAdapter = adapter;
        if (addObserver && adapter != null) {
            if (this.mPagerAdapterObserver == null) {
                this.mPagerAdapterObserver = new PagerAdapterObserver();
            }
            adapter.registerDataSetObserver(this.mPagerAdapterObserver);
        }
        populateFromPagerAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void populateFromPagerAdapter() {
        int curItem;
        removeAllTabs();
        PagerAdapter pagerAdapter = this.mPagerAdapter;
        if (pagerAdapter != null) {
            int adapterCount = pagerAdapter.getCount();
            Object obj = this.mPagerAdapter;
            if (obj instanceof TabAdapter) {
                setTabAdapter((TabAdapter) obj);
            } else {
                for (int i = 0; i < adapterCount; i++) {
                    String title = this.mPagerAdapter.getPageTitle(i) == null ? "tab" + i : this.mPagerAdapter.getPageTitle(i).toString();
                    addTab(new QTabView(this.mContext).setTitle(new ITabView.TabTitle.Builder().setContent(title).build()));
                }
            }
            ViewPager viewPager = this.mViewPager;
            if (viewPager != null && adapterCount > 0 && (curItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && curItem < getTabCount()) {
                setTabSelected(curItem);
                return;
            }
            return;
        }
        removeAllTabs();
    }

    private class TabStrip extends LinearLayout {
        private AnimatorSet mIndicatorAnimatorSet;
        private float mIndicatorBottomY;
        private Paint mIndicatorPaint;
        private RectF mIndicatorRect;
        private float mIndicatorTopY;
        private float mIndicatorX;
        private int mLastWidth;

        public TabStrip(Context context) {
            super(context);
            setWillNotDraw(false);
            setOrientation(1);
            Paint paint = new Paint();
            this.mIndicatorPaint = paint;
            paint.setAntiAlias(true);
            VerticalTabLayout.this.mIndicatorGravity = VerticalTabLayout.this.mIndicatorGravity == 0 ? 3 : VerticalTabLayout.this.mIndicatorGravity;
            this.mIndicatorRect = new RectF();
            setIndicatorGravity();
        }

        protected void setIndicatorGravity() {
            if (VerticalTabLayout.this.mIndicatorGravity != 3) {
                if (VerticalTabLayout.this.mIndicatorGravity != 5) {
                    if (VerticalTabLayout.this.mIndicatorGravity == 119) {
                        this.mIndicatorX = 0.0f;
                        setPadding(0, 0, 0, 0);
                    }
                } else {
                    int i = this.mLastWidth;
                    if (i != 0) {
                        VerticalTabLayout.this.mIndicatorWidth = i;
                    }
                    setPadding(0, 0, VerticalTabLayout.this.mIndicatorWidth, 0);
                }
            } else {
                this.mIndicatorX = 0.0f;
                int i2 = this.mLastWidth;
                if (i2 != 0) {
                    VerticalTabLayout.this.mIndicatorWidth = i2;
                }
                setPadding(VerticalTabLayout.this.mIndicatorWidth, 0, 0, 0);
            }
            post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.1
                @Override // java.lang.Runnable
                public void run() {
                    if (VerticalTabLayout.this.mIndicatorGravity != 5) {
                        if (VerticalTabLayout.this.mIndicatorGravity == 119) {
                            TabStrip tabStrip = TabStrip.this;
                            tabStrip.mLastWidth = VerticalTabLayout.this.mIndicatorWidth;
                            VerticalTabLayout.this.mIndicatorWidth = TabStrip.this.getWidth();
                        }
                    } else {
                        TabStrip tabStrip2 = TabStrip.this;
                        tabStrip2.mIndicatorX = tabStrip2.getWidth() - VerticalTabLayout.this.mIndicatorWidth;
                    }
                    TabStrip.this.invalidate();
                }
            });
        }

        private void calcIndicatorY(float offset) {
            int index = (int) Math.floor(offset);
            View childView = getChildAt(index);
            if (Math.floor(offset) != getChildCount() - 1 && Math.ceil(offset) != 0.0d) {
                View nextView = getChildAt(index + 1);
                this.mIndicatorTopY = childView.getTop() + ((nextView.getTop() - childView.getTop()) * (offset - index));
                this.mIndicatorBottomY = childView.getBottom() + ((nextView.getBottom() - childView.getBottom()) * (offset - index));
            } else {
                this.mIndicatorTopY = childView.getTop();
                this.mIndicatorBottomY = childView.getBottom();
            }
        }

        protected void updataIndicator() {
            if (getChildCount() > 0) {
                moveIndicatorWithAnimator(VerticalTabLayout.this.getSelectedTabPosition());
            }
        }

        protected void moveIndicator(float offset) {
            calcIndicatorY(offset);
            invalidate();
        }

        protected void moveIndicatorWithAnimator(int index) {
            final int direction = index - VerticalTabLayout.this.getSelectedTabPosition();
            View childView = getChildAt(index);
            final float targetTop = childView.getTop();
            final float targetBottom = childView.getBottom();
            if (this.mIndicatorTopY == targetTop && this.mIndicatorBottomY == targetBottom) {
                return;
            }
            AnimatorSet animatorSet = this.mIndicatorAnimatorSet;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.mIndicatorAnimatorSet.end();
            }
            post(new Runnable() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.2
                @Override // java.lang.Runnable
                public void run() {
                    ValueAnimator startAnime = null;
                    ValueAnimator endAnime = null;
                    int i = direction;
                    if (i > 0) {
                        startAnime = ValueAnimator.ofFloat(TabStrip.this.mIndicatorBottomY, targetBottom).setDuration(100L);
                        startAnime.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.2.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator animation) {
                                TabStrip.this.mIndicatorBottomY = Float.parseFloat(animation.getAnimatedValue().toString());
                                TabStrip.this.invalidate();
                            }
                        });
                        endAnime = ValueAnimator.ofFloat(TabStrip.this.mIndicatorTopY, targetTop).setDuration(100L);
                        endAnime.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.2.2
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator animation) {
                                TabStrip.this.mIndicatorTopY = Float.parseFloat(animation.getAnimatedValue().toString());
                                TabStrip.this.invalidate();
                            }
                        });
                    } else if (i < 0) {
                        startAnime = ValueAnimator.ofFloat(TabStrip.this.mIndicatorTopY, targetTop).setDuration(100L);
                        startAnime.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.2.3
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator animation) {
                                TabStrip.this.mIndicatorTopY = Float.parseFloat(animation.getAnimatedValue().toString());
                                TabStrip.this.invalidate();
                            }
                        });
                        endAnime = ValueAnimator.ofFloat(TabStrip.this.mIndicatorBottomY, targetBottom).setDuration(100L);
                        endAnime.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q.rorbin.verticaltablayout.VerticalTabLayout.TabStrip.2.4
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator animation) {
                                TabStrip.this.mIndicatorBottomY = Float.parseFloat(animation.getAnimatedValue().toString());
                                TabStrip.this.invalidate();
                            }
                        });
                    }
                    if (startAnime != null) {
                        TabStrip.this.mIndicatorAnimatorSet = new AnimatorSet();
                        TabStrip.this.mIndicatorAnimatorSet.play(endAnime).after(startAnime);
                        TabStrip.this.mIndicatorAnimatorSet.start();
                    }
                }
            });
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.mIndicatorPaint.setColor(VerticalTabLayout.this.mColorIndicator);
            this.mIndicatorRect.left = this.mIndicatorX;
            this.mIndicatorRect.top = this.mIndicatorTopY;
            this.mIndicatorRect.right = this.mIndicatorX + VerticalTabLayout.this.mIndicatorWidth;
            this.mIndicatorRect.bottom = this.mIndicatorBottomY;
            if (VerticalTabLayout.this.mIndicatorCorners != 0.0f) {
                canvas.drawRoundRect(this.mIndicatorRect, VerticalTabLayout.this.mIndicatorCorners, VerticalTabLayout.this.mIndicatorCorners, this.mIndicatorPaint);
            } else {
                canvas.drawRect(this.mIndicatorRect, this.mIndicatorPaint);
            }
        }
    }

    private class OnTabPageChangeListener implements ViewPager.OnPageChangeListener {
        private int mPreviousScrollState;
        private int mScrollState;
        boolean mUpdataIndicator;

        public OnTabPageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            int i = this.mScrollState;
            this.mPreviousScrollState = i;
            this.mScrollState = state;
            this.mUpdataIndicator = (state == 2 && i == 0) ? false : true;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            if (this.mUpdataIndicator) {
                VerticalTabLayout.this.mTabStrip.moveIndicator(position + positionOffset);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (position != VerticalTabLayout.this.getSelectedTabPosition()) {
                VerticalTabLayout.this.setTabSelected(position, !this.mUpdataIndicator, true);
            }
        }
    }

    private class PagerAdapterObserver extends DataSetObserver {
        private PagerAdapterObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalTabLayout.this.populateFromPagerAdapter();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalTabLayout.this.populateFromPagerAdapter();
        }
    }
}
