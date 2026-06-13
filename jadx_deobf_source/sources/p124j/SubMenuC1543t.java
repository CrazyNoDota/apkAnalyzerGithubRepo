package p124j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: j.t */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC1543t extends MenuC1533j implements SubMenu {

    /* JADX INFO: renamed from: v */
    public final MenuC1533j f4400v;

    /* JADX INFO: renamed from: w */
    public final MenuItemC1534k f4401w;

    public SubMenuC1543t(Context context, MenuC1533j menuC1533j, MenuItemC1534k menuItemC1534k) {
        super(context);
        this.f4400v = menuC1533j;
        this.f4401w = menuItemC1534k;
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: d */
    public final boolean mo3266d(MenuItemC1534k menuItemC1534k) {
        return this.f4400v.mo3266d(menuItemC1534k);
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: e */
    public final boolean mo3267e(MenuC1533j menuC1533j, MenuItem menuItem) {
        super.mo3267e(menuC1533j, menuItem);
        return this.f4400v.mo3267e(menuC1533j, menuItem);
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: f */
    public final boolean mo3268f(MenuItemC1534k menuItemC1534k) {
        return this.f4400v.mo3268f(menuItemC1534k);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f4401w;
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: j */
    public final MenuC1533j mo3272j() {
        return this.f4400v.mo3272j();
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: l */
    public final boolean mo3274l() {
        return this.f4400v.mo3274l();
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: m */
    public final boolean mo3275m() {
        return this.f4400v.mo3275m();
    }

    @Override // p124j.MenuC1533j
    /* JADX INFO: renamed from: n */
    public final boolean mo3276n() {
        return this.f4400v.mo3276n();
    }

    @Override // p124j.MenuC1533j, android.view.Menu
    public final void setGroupDividerEnabled(boolean z3) {
        this.f4400v.setGroupDividerEnabled(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m3279q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m3279q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m3279q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f4401w.setIcon(drawable);
        return this;
    }

    @Override // p124j.MenuC1533j, android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f4400v.setQwertyMode(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i3) {
        m3279q(0, null, i3, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i3) {
        m3279q(i3, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i3) {
        this.f4401w.setIcon(i3);
        return this;
    }
}
