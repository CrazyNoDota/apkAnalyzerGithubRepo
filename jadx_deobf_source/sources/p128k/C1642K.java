package p128k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p124j.C1531h;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;

/* JADX INFO: renamed from: k.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1642K extends AbstractC1704z {

    /* JADX INFO: renamed from: s */
    public final int f4509s;

    /* JADX INFO: renamed from: t */
    public final int f4510t;

    /* JADX INFO: renamed from: u */
    public InterfaceC1641J f4511u;

    /* JADX INFO: renamed from: v */
    public MenuItemC1534k f4512v;

    public C1642K(Context context, boolean z3) {
        super(context, z3);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f4509s = 21;
            this.f4510t = 22;
        } else {
            this.f4509s = 22;
            this.f4510t = 21;
        }
    }

    @Override // p128k.AbstractC1704z, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C1531h c1531h;
        int headersCount;
        int iPointToPosition;
        int i3;
        if (this.f4511u != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c1531h = (C1531h) headerViewListAdapter.getWrappedAdapter();
            } else {
                c1531h = (C1531h) adapter;
                headersCount = 0;
            }
            MenuItemC1534k item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = iPointToPosition - headersCount) < 0 || i3 >= c1531h.getCount()) ? null : c1531h.getItem(i3);
            MenuItemC1534k menuItemC1534k = this.f4512v;
            if (menuItemC1534k != item) {
                MenuC1533j menuC1533j = c1531h.f4313f;
                if (menuItemC1534k != null) {
                    this.f4511u.mo2205i(menuC1533j, menuItemC1534k);
                }
                this.f4512v = item;
                if (item != null) {
                    this.f4511u.mo2201b(menuC1533j, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i3 == this.f4509s) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i3 != this.f4510t) {
            return super.onKeyDown(i3, keyEvent);
        }
        setSelection(-1);
        ((C1531h) getAdapter()).f4313f.m3265c(false);
        return true;
    }

    public void setHoverListener(InterfaceC1641J interfaceC1641J) {
        this.f4511u = interfaceC1641J;
    }

    @Override // p128k.AbstractC1704z, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
