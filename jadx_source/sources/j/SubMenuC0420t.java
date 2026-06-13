package j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: j.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC0420t extends MenuC0410j implements SubMenu {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final MenuC0410j f4204v;
    public final MenuItemC0411k w;

    public SubMenuC0420t(Context context, MenuC0410j menuC0410j, MenuItemC0411k menuItemC0411k) {
        super(context);
        this.f4204v = menuC0410j;
        this.w = menuItemC0411k;
    }

    @Override // j.MenuC0410j
    public final boolean d(MenuItemC0411k menuItemC0411k) {
        return this.f4204v.d(menuItemC0411k);
    }

    @Override // j.MenuC0410j
    public final boolean e(MenuC0410j menuC0410j, MenuItem menuItem) {
        super.e(menuC0410j, menuItem);
        return this.f4204v.e(menuC0410j, menuItem);
    }

    @Override // j.MenuC0410j
    public final boolean f(MenuItemC0411k menuItemC0411k) {
        return this.f4204v.f(menuItemC0411k);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.w;
    }

    @Override // j.MenuC0410j
    public final MenuC0410j j() {
        return this.f4204v.j();
    }

    @Override // j.MenuC0410j
    public final boolean l() {
        return this.f4204v.l();
    }

    @Override // j.MenuC0410j
    public final boolean m() {
        return this.f4204v.m();
    }

    @Override // j.MenuC0410j
    public final boolean n() {
        return this.f4204v.n();
    }

    @Override // j.MenuC0410j, android.view.Menu
    public final void setGroupDividerEnabled(boolean z3) {
        this.f4204v.setGroupDividerEnabled(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.w.setIcon(drawable);
        return this;
    }

    @Override // j.MenuC0410j, android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f4204v.setQwertyMode(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i3) {
        q(0, null, i3, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i3) {
        q(i3, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i3) {
        this.w.setIcon(i3);
        return this;
    }
}
