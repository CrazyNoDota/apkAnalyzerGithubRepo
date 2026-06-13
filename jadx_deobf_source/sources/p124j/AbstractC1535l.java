package p124j;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: j.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1535l implements InterfaceC1541r, InterfaceC1539p, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f */
    public Rect f4368f;

    /* JADX INFO: renamed from: m */
    public static int m3289m(ListAdapter listAdapter, Context context, int i3) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i4 = 0;
        int i5 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i6 = 0; i6 < count; i6++) {
            int itemViewType = listAdapter.getItemViewType(i6);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i6, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i3) {
                return i3;
            }
            if (measuredWidth > i4) {
                i4 = measuredWidth;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m3290u(MenuC1533j menuC1533j) {
        int size = menuC1533j.f4325f.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = menuC1533j.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: e */
    public final boolean mo3292e(MenuItemC1534k menuItemC1534k) {
        return false;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: i */
    public final boolean mo3293i(MenuItemC1534k menuItemC1534k) {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo3252l(MenuC1533j menuC1533j);

    /* JADX INFO: renamed from: n */
    public abstract void mo3253n(View view);

    /* JADX INFO: renamed from: o */
    public abstract void mo3254o(boolean z3);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C1531h) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C1531h) listAdapter).f4313f.m3278p((MenuItem) listAdapter.getItem(i3), this, !(this instanceof ViewOnKeyListenerC1530g) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo3255p(int i3);

    /* JADX INFO: renamed from: q */
    public abstract void mo3256q(int i3);

    /* JADX INFO: renamed from: r */
    public abstract void mo3257r(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: s */
    public abstract void mo3258s(boolean z3);

    /* JADX INFO: renamed from: t */
    public abstract void mo3259t(int i3);

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: b */
    public final void mo3291b(Context context, MenuC1533j menuC1533j) {
    }
}
