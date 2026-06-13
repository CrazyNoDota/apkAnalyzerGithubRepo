package k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import j.C0408h;
import j.MenuC0410j;
import j.MenuItemC0411k;

/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0480z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4311t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public J f4312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public MenuItemC0411k f4313v;

    public K(Context context, boolean z3) {
        super(context, z3);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f4310s = 21;
            this.f4311t = 22;
        } else {
            this.f4310s = 22;
            this.f4311t = 21;
        }
    }

    @Override // k.AbstractC0480z, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C0408h c0408h;
        int headersCount;
        int iPointToPosition;
        int i3;
        if (this.f4312u != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c0408h = (C0408h) headerViewListAdapter.getWrappedAdapter();
            } else {
                c0408h = (C0408h) adapter;
                headersCount = 0;
            }
            MenuItemC0411k item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = iPointToPosition - headersCount) < 0 || i3 >= c0408h.getCount()) ? null : c0408h.getItem(i3);
            MenuItemC0411k menuItemC0411k = this.f4313v;
            if (menuItemC0411k != item) {
                MenuC0410j menuC0410j = c0408h.f4122f;
                if (menuItemC0411k != null) {
                    this.f4312u.i(menuC0410j, menuItemC0411k);
                }
                this.f4313v = item;
                if (item != null) {
                    this.f4312u.b(menuC0410j, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i3 == this.f4310s) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i3 != this.f4311t) {
            return super.onKeyDown(i3, keyEvent);
        }
        setSelection(-1);
        ((C0408h) getAdapter()).f4122f.c(false);
        return true;
    }

    public void setHoverListener(J j3) {
        this.f4312u = j3;
    }

    @Override // k.AbstractC0480z, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
