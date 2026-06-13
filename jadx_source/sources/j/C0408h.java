package j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: j.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0408h extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuC0410j f4122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4123g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f4126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4127k;

    public C0408h(MenuC0410j menuC0410j, LayoutInflater layoutInflater, boolean z3, int i3) {
        this.f4125i = z3;
        this.f4126j = layoutInflater;
        this.f4122f = menuC0410j;
        this.f4127k = i3;
        a();
    }

    public final void a() {
        MenuC0410j menuC0410j = this.f4122f;
        MenuItemC0411k menuItemC0411k = menuC0410j.f4146s;
        if (menuItemC0411k != null) {
            menuC0410j.i();
            ArrayList arrayList = menuC0410j.f4137j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((MenuItemC0411k) arrayList.get(i3)) == menuItemC0411k) {
                    this.f4123g = i3;
                    return;
                }
            }
        }
        this.f4123g = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MenuItemC0411k getItem(int i3) {
        ArrayList arrayListK;
        MenuC0410j menuC0410j = this.f4122f;
        if (this.f4125i) {
            menuC0410j.i();
            arrayListK = menuC0410j.f4137j;
        } else {
            arrayListK = menuC0410j.k();
        }
        int i4 = this.f4123g;
        if (i4 >= 0 && i3 >= i4) {
            i3++;
        }
        return (MenuItemC0411k) arrayListK.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListK;
        MenuC0410j menuC0410j = this.f4122f;
        if (this.f4125i) {
            menuC0410j.i();
            arrayListK = menuC0410j.f4137j;
        } else {
            arrayListK = menuC0410j.k();
        }
        return this.f4123g < 0 ? arrayListK.size() : arrayListK.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        boolean z3 = false;
        if (view == null) {
            view = this.f4126j.inflate(this.f4127k, viewGroup, false);
        }
        int i4 = getItem(i3).f4151b;
        int i5 = i3 - 1;
        int i6 = i5 >= 0 ? getItem(i5).f4151b : i4;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f4122f.l() && i4 != i6) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        InterfaceC0417q interfaceC0417q = (InterfaceC0417q) view;
        if (this.f4124h) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC0417q.c(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
