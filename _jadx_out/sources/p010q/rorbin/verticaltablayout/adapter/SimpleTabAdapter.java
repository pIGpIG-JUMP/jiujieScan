package p010q.rorbin.verticaltablayout.adapter;

import p010q.rorbin.verticaltablayout.widget.ITabView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SimpleTabAdapter implements TabAdapter {
    @Override // p010q.rorbin.verticaltablayout.adapter.TabAdapter
    public abstract int getCount();

    @Override // p010q.rorbin.verticaltablayout.adapter.TabAdapter
    public ITabView.TabBadge getBadge(int position) {
        return null;
    }

    @Override // p010q.rorbin.verticaltablayout.adapter.TabAdapter
    public ITabView.TabIcon getIcon(int position) {
        return null;
    }

    @Override // p010q.rorbin.verticaltablayout.adapter.TabAdapter
    public ITabView.TabTitle getTitle(int position) {
        return null;
    }

    @Override // p010q.rorbin.verticaltablayout.adapter.TabAdapter
    public int getBackground(int position) {
        return 0;
    }
}
