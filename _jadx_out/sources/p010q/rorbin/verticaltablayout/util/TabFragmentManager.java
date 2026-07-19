package p010q.rorbin.verticaltablayout.util;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.List;
import p010q.rorbin.verticaltablayout.VerticalTabLayout;
import p010q.rorbin.verticaltablayout.widget.TabView;

/* JADX INFO: loaded from: classes6.dex */
public class TabFragmentManager {
    private int mContainerResid;
    private List<Fragment> mFragments;
    private VerticalTabLayout.OnTabSelectedListener mListener;
    private FragmentManager mManager;
    private VerticalTabLayout mTabLayout;

    public TabFragmentManager(FragmentManager manager, List<Fragment> fragments, VerticalTabLayout tabLayout) {
        this.mManager = manager;
        this.mFragments = fragments;
        this.mTabLayout = tabLayout;
        OnFragmentTabSelectedListener onFragmentTabSelectedListener = new OnFragmentTabSelectedListener();
        this.mListener = onFragmentTabSelectedListener;
        this.mTabLayout.addOnTabSelectedListener(onFragmentTabSelectedListener);
    }

    public TabFragmentManager(FragmentManager manager, int containerResid, List<Fragment> fragments, VerticalTabLayout tabLayout) {
        this(manager, fragments, tabLayout);
        this.mContainerResid = containerResid;
        changeFragment();
    }

    public void changeFragment() {
        int i;
        FragmentTransaction ft = this.mManager.beginTransaction();
        int position = this.mTabLayout.getSelectedTabPosition();
        List<Fragment> addedFragments = this.mManager.getFragments();
        for (int i2 = 0; i2 < this.mFragments.size(); i2++) {
            Fragment fragment = this.mFragments.get(i2);
            if ((addedFragments == null || !addedFragments.contains(fragment)) && (i = this.mContainerResid) != 0) {
                ft.add(i, fragment);
            }
            if ((this.mFragments.size() > position && i2 == position) || (this.mFragments.size() <= position && i2 == this.mFragments.size() - 1)) {
                ft.show(fragment);
            } else {
                ft.hide(fragment);
            }
        }
        ft.commit();
        this.mManager.executePendingTransactions();
    }

    public void detach() {
        FragmentTransaction ft = this.mManager.beginTransaction();
        for (Fragment fragment : this.mFragments) {
            ft.remove(fragment);
        }
        ft.commit();
        this.mManager.executePendingTransactions();
        this.mManager = null;
        this.mFragments = null;
        this.mTabLayout.removeOnTabSelectedListener(this.mListener);
        this.mListener = null;
        this.mTabLayout = null;
    }

    private class OnFragmentTabSelectedListener implements VerticalTabLayout.OnTabSelectedListener {
        private OnFragmentTabSelectedListener() {
        }

        @Override // q.rorbin.verticaltablayout.VerticalTabLayout.OnTabSelectedListener
        public void onTabSelected(TabView tab, int position) {
            TabFragmentManager.this.changeFragment();
        }

        @Override // q.rorbin.verticaltablayout.VerticalTabLayout.OnTabSelectedListener
        public void onTabReselected(TabView tab, int position) {
        }
    }
}
