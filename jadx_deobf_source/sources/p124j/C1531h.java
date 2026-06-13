package p124j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: j.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1531h extends BaseAdapter {

    /* JADX INFO: renamed from: f */
    public final MenuC1533j f4313f;

    /* JADX INFO: renamed from: g */
    public int f4314g = -1;

    /* JADX INFO: renamed from: h */
    public boolean f4315h;

    /* JADX INFO: renamed from: i */
    public final boolean f4316i;

    /* JADX INFO: renamed from: j */
    public final LayoutInflater f4317j;

    /* JADX INFO: renamed from: k */
    public final int f4318k;

    public C1531h(MenuC1533j menuC1533j, LayoutInflater layoutInflater, boolean z3, int i3) {
        this.f4316i = z3;
        this.f4317j = layoutInflater;
        this.f4313f = menuC1533j;
        this.f4318k = i3;
        m3261a();
    }

    /* JADX INFO: renamed from: a */
    public final void m3261a() {
        MenuC1533j menuC1533j = this.f4313f;
        MenuItemC1534k menuItemC1534k = menuC1533j.f4338s;
        if (menuItemC1534k != null) {
            menuC1533j.m3271i();
            ArrayList arrayList = menuC1533j.f4329j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((MenuItemC1534k) arrayList.get(i3)) == menuItemC1534k) {
                    this.f4314g = i3;
                    return;
                }
            }
        }
        this.f4314g = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MenuItemC1534k getItem(int i3) {
        ArrayList arrayListM3273k;
        MenuC1533j menuC1533j = this.f4313f;
        if (this.f4316i) {
            menuC1533j.m3271i();
            arrayListM3273k = menuC1533j.f4329j;
        } else {
            arrayListM3273k = menuC1533j.m3273k();
        }
        int i4 = this.f4314g;
        if (i4 >= 0 && i3 >= i4) {
            i3++;
        }
        return (MenuItemC1534k) arrayListM3273k.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM3273k;
        MenuC1533j menuC1533j = this.f4313f;
        if (this.f4316i) {
            menuC1533j.m3271i();
            arrayListM3273k = menuC1533j.f4329j;
        } else {
            arrayListM3273k = menuC1533j.m3273k();
        }
        return this.f4314g < 0 ? arrayListM3273k.size() : arrayListM3273k.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        boolean z3 = false;
        if (view == null) {
            view = this.f4317j.inflate(this.f4318k, viewGroup, false);
        }
        int i4 = getItem(i3).f4343b;
        int i5 = i3 - 1;
        int i6 = i5 >= 0 ? getItem(i5).f4343b : i4;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f4313f.mo3274l() && i4 != i6) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        InterfaceC1540q interfaceC1540q = (InterfaceC1540q) view;
        if (this.f4315h) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC1540q.mo1721c(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3261a();
        super.notifyDataSetChanged();
    }
}
