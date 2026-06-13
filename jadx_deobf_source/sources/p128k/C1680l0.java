package p128k;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p120i.InterfaceC1408a;
import p124j.InterfaceC1539p;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p124j.SubMenuC1543t;

/* JADX INFO: renamed from: k.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1680l0 implements InterfaceC1539p {

    /* JADX INFO: renamed from: f */
    public MenuC1533j f4616f;

    /* JADX INFO: renamed from: g */
    public MenuItemC1534k f4617g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Toolbar f4618h;

    public C1680l0(Toolbar toolbar) {
        this.f4618h = toolbar;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: b */
    public final void mo3291b(Context context, MenuC1533j menuC1533j) {
        MenuItemC1534k menuItemC1534k;
        MenuC1533j menuC1533j2 = this.f4616f;
        if (menuC1533j2 != null && (menuItemC1534k = this.f4617g) != null) {
            menuC1533j2.mo3266d(menuItemC1534k);
        }
        this.f4616f = menuC1533j;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: d */
    public final boolean mo3246d() {
        return false;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: e */
    public final boolean mo3292e(MenuItemC1534k menuItemC1534k) {
        Toolbar toolbar = this.f4618h;
        toolbar.m1763c();
        ViewParent parent = toolbar.f2430m.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f2430m);
            }
            toolbar.addView(toolbar.f2430m);
        }
        View view = menuItemC1534k.f4367z;
        if (view == null) {
            view = null;
        }
        toolbar.f2431n = view;
        this.f4617g = menuItemC1534k;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f2431n);
            }
            C1682m0 c1682m0M1757g = Toolbar.m1757g();
            c1682m0M1757g.f4622a = (toolbar.f2436s & 112) | 8388611;
            c1682m0M1757g.f4623b = 2;
            toolbar.f2431n.setLayoutParams(c1682m0M1757g);
            toolbar.addView(toolbar.f2431n);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C1682m0) childAt.getLayoutParams()).f4623b != 2 && childAt != toolbar.f2423f) {
                toolbar.removeViewAt(childCount);
                toolbar.f2416J.add(childAt);
            }
        }
        toolbar.requestLayout();
        menuItemC1534k.f4341B = true;
        menuItemC1534k.f4355n.m3277o(false);
        KeyEvent.Callback callback = toolbar.f2431n;
        if (callback instanceof InterfaceC1408a) {
            SearchView searchView = (SearchView) ((InterfaceC1408a) callback);
            if (!searchView.f2350e0) {
                searchView.f2350e0 = true;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.f2357u;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.f2351f0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        return true;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: f */
    public final void mo3247f() {
        if (this.f4617g != null) {
            MenuC1533j menuC1533j = this.f4616f;
            if (menuC1533j != null) {
                int size = menuC1533j.f4325f.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (this.f4616f.getItem(i3) == this.f4617g) {
                        return;
                    }
                }
            }
            mo3293i(this.f4617g);
        }
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: i */
    public final boolean mo3293i(MenuItemC1534k menuItemC1534k) {
        Toolbar toolbar = this.f4618h;
        KeyEvent.Callback callback = toolbar.f2431n;
        if (callback instanceof InterfaceC1408a) {
            SearchView searchView = (SearchView) ((InterfaceC1408a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f2357u;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.f2349d0 = "";
            searchView.clearFocus();
            searchView.m1753u(true);
            searchAutoComplete.setImeOptions(searchView.f2351f0);
            searchView.f2350e0 = false;
        }
        toolbar.removeView(toolbar.f2431n);
        toolbar.removeView(toolbar.f2430m);
        toolbar.f2431n = null;
        ArrayList arrayList = toolbar.f2416J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f4617g = null;
        toolbar.requestLayout();
        menuItemC1534k.f4341B = false;
        menuItemC1534k.f4355n.m3277o(false);
        return true;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: k */
    public final boolean mo3251k(SubMenuC1543t subMenuC1543t) {
        return false;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: a */
    public final void mo3244a(MenuC1533j menuC1533j, boolean z3) {
    }
}
