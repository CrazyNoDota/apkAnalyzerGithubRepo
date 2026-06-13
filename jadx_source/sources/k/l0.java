package k;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import i.InterfaceC0356a;
import j.InterfaceC0416p;
import j.MenuC0410j;
import j.MenuItemC0411k;
import j.SubMenuC0420t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC0416p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MenuC0410j f4409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MenuItemC0411k f4410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Toolbar f4411h;

    public l0(Toolbar toolbar) {
        this.f4411h = toolbar;
    }

    @Override // j.InterfaceC0416p
    public final void b(Context context, MenuC0410j menuC0410j) {
        MenuItemC0411k menuItemC0411k;
        MenuC0410j menuC0410j2 = this.f4409f;
        if (menuC0410j2 != null && (menuItemC0411k = this.f4410g) != null) {
            menuC0410j2.d(menuItemC0411k);
        }
        this.f4409f = menuC0410j;
    }

    @Override // j.InterfaceC0416p
    public final boolean d() {
        return false;
    }

    @Override // j.InterfaceC0416p
    public final boolean e(MenuItemC0411k menuItemC0411k) {
        Toolbar toolbar = this.f4411h;
        toolbar.c();
        ViewParent parent = toolbar.f2316m.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f2316m);
            }
            toolbar.addView(toolbar.f2316m);
        }
        View view = menuItemC0411k.f4173z;
        if (view == null) {
            view = null;
        }
        toolbar.f2317n = view;
        this.f4410g = menuItemC0411k;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f2317n);
            }
            m0 m0VarG = Toolbar.g();
            m0VarG.f4415a = (toolbar.f2322s & 112) | 8388611;
            m0VarG.f4416b = 2;
            toolbar.f2317n.setLayoutParams(m0VarG);
            toolbar.addView(toolbar.f2317n);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((m0) childAt.getLayoutParams()).f4416b != 2 && childAt != toolbar.f2309f) {
                toolbar.removeViewAt(childCount);
                toolbar.f2303J.add(childAt);
            }
        }
        toolbar.requestLayout();
        menuItemC0411k.f4149B = true;
        menuItemC0411k.f4162n.o(false);
        KeyEvent.Callback callback = toolbar.f2317n;
        if (callback instanceof InterfaceC0356a) {
            SearchView searchView = (SearchView) ((InterfaceC0356a) callback);
            if (!searchView.f2241e0) {
                searchView.f2241e0 = true;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.f2247u;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.f0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        return true;
    }

    @Override // j.InterfaceC0416p
    public final void f() {
        if (this.f4410g != null) {
            MenuC0410j menuC0410j = this.f4409f;
            if (menuC0410j != null) {
                int size = menuC0410j.f4133f.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (this.f4409f.getItem(i3) == this.f4410g) {
                        return;
                    }
                }
            }
            i(this.f4410g);
        }
    }

    @Override // j.InterfaceC0416p
    public final boolean i(MenuItemC0411k menuItemC0411k) {
        Toolbar toolbar = this.f4411h;
        KeyEvent.Callback callback = toolbar.f2317n;
        if (callback instanceof InterfaceC0356a) {
            SearchView searchView = (SearchView) ((InterfaceC0356a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f2247u;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.f2240d0 = "";
            searchView.clearFocus();
            searchView.u(true);
            searchAutoComplete.setImeOptions(searchView.f0);
            searchView.f2241e0 = false;
        }
        toolbar.removeView(toolbar.f2317n);
        toolbar.removeView(toolbar.f2316m);
        toolbar.f2317n = null;
        ArrayList arrayList = toolbar.f2303J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f4410g = null;
        toolbar.requestLayout();
        menuItemC0411k.f4149B = false;
        menuItemC0411k.f4162n.o(false);
        return true;
    }

    @Override // j.InterfaceC0416p
    public final boolean k(SubMenuC0420t subMenuC0420t) {
        return false;
    }

    @Override // j.InterfaceC0416p
    public final void a(MenuC0410j menuC0410j, boolean z3) {
    }
}
