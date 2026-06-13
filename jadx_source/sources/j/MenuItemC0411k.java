package j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import g.AbstractC0319a;
import java.util.ArrayList;
import v.AbstractC0702a;

/* JADX INFO: renamed from: j.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemC0411k implements MenuItem {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f4148A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4153d;
    public CharSequence e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f4154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f4155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f4156h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f4158j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4160l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MenuC0410j f4162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SubMenuC0420t f4163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f4164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f4165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4166r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f4173z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4157i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4159k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4161m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f4167s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f4168t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4169u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4170v = false;
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4171x = 16;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f4149B = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4172y = 0;

    public MenuItemC0411k(MenuC0410j menuC0410j, int i3, int i4, int i5, int i6, CharSequence charSequence) {
        this.f4162n = menuC0410j;
        this.f4150a = i4;
        this.f4151b = i3;
        this.f4152c = i5;
        this.f4153d = i6;
        this.e = charSequence;
    }

    public static void a(StringBuilder sb, int i3, int i4, String str) {
        if ((i3 & i4) == i4) {
            sb.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.w && (this.f4169u || this.f4170v)) {
            drawable = drawable.mutate();
            if (this.f4169u) {
                AbstractC0702a.h(drawable, this.f4167s);
            }
            if (this.f4170v) {
                AbstractC0702a.i(drawable, this.f4168t);
            }
            this.w = false;
        }
        return drawable;
    }

    public final boolean c() {
        return ((this.f4172y & 8) == 0 || this.f4173z == null) ? false : true;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f4172y & 8) == 0) {
            return false;
        }
        if (this.f4173z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4148A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f4162n.d(this);
        }
        return false;
    }

    public final boolean d() {
        return (this.f4171x & 32) == 32;
    }

    public final MenuItemC0411k e(CharSequence charSequence) {
        this.f4165q = charSequence;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!c()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4148A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f4162n.f(this);
        }
        return false;
    }

    public final void f(boolean z3) {
        if (z3) {
            this.f4171x |= 32;
        } else {
            this.f4171x &= -33;
        }
    }

    public final MenuItemC0411k g(CharSequence charSequence) {
        this.f4166r = charSequence;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f4173z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f4159k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f4158j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f4165q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f4151b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f4160l;
        if (drawable != null) {
            return b(drawable);
        }
        int i3 = this.f4161m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableA = AbstractC0319a.a(this.f4162n.f4129a, i3);
        this.f4161m = 0;
        this.f4160l = drawableA;
        return b(drawableA);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f4167s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f4168t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f4155g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f4150a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f4157i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f4156h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f4152c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f4163o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4154f;
        return charSequence != null ? charSequence : this.e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f4166r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f4163o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f4149B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f4171x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f4171x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f4171x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f4171x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i3;
        this.f4173z = view;
        if (view != null && view.getId() == -1 && (i3 = this.f4150a) > 0) {
            view.setId(i3);
        }
        MenuC0410j menuC0410j = this.f4162n;
        menuC0410j.f4138k = true;
        menuC0410j.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f4158j == c3) {
            return this;
        }
        this.f4158j = Character.toLowerCase(c3);
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i3 = this.f4171x;
        int i4 = (z3 ? 1 : 0) | (i3 & (-2));
        this.f4171x = i4;
        if (i3 != i4) {
            this.f4162n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        int i3 = this.f4171x;
        if ((i3 & 4) != 0) {
            MenuC0410j menuC0410j = this.f4162n;
            menuC0410j.getClass();
            ArrayList arrayList = menuC0410j.f4133f;
            int size = arrayList.size();
            menuC0410j.s();
            for (int i4 = 0; i4 < size; i4++) {
                MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayList.get(i4);
                if (menuItemC0411k.f4151b == this.f4151b && (menuItemC0411k.f4171x & 4) != 0 && menuItemC0411k.isCheckable()) {
                    boolean z4 = menuItemC0411k == this;
                    int i5 = menuItemC0411k.f4171x;
                    int i6 = (z4 ? 2 : 0) | (i5 & (-3));
                    menuItemC0411k.f4171x = i6;
                    if (i5 != i6) {
                        menuItemC0411k.f4162n.o(false);
                    }
                }
            }
            menuC0410j.r();
        } else {
            int i7 = (i3 & (-3)) | (z3 ? 2 : 0);
            this.f4171x = i7;
            if (i3 != i7) {
                this.f4162n.o(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f4171x |= 16;
        } else {
            this.f4171x &= -17;
        }
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f4161m = 0;
        this.f4160l = drawable;
        this.w = true;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4167s = colorStateList;
        this.f4169u = true;
        this.w = true;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4168t = mode;
        this.f4170v = true;
        this.w = true;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f4155g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        if (this.f4156h == c3) {
            return this;
        }
        this.f4156h = c3;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f4148A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f4164p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4) {
        this.f4156h = c3;
        this.f4158j = Character.toLowerCase(c4);
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
        int i4 = i3 & 3;
        if (i4 != 0 && i4 != 1 && i4 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f4172y = i3;
        MenuC0410j menuC0410j = this.f4162n;
        menuC0410j.f4138k = true;
        menuC0410j.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        this.f4162n.o(false);
        SubMenuC0420t subMenuC0420t = this.f4163o;
        if (subMenuC0420t != null) {
            subMenuC0420t.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4154f = charSequence;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        g(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i3 = this.f4171x;
        int i4 = (z3 ? 0 : 8) | (i3 & (-9));
        this.f4171x = i4;
        if (i3 != i4) {
            MenuC0410j menuC0410j = this.f4162n;
            menuC0410j.f4135h = true;
            menuC0410j.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i3) {
        if (this.f4158j == c3 && this.f4159k == i3) {
            return this;
        }
        this.f4158j = Character.toLowerCase(c3);
        this.f4159k = KeyEvent.normalizeMetaState(i3);
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i3) {
        if (this.f4156h == c3 && this.f4157i == i3) {
            return this;
        }
        this.f4156h = c3;
        this.f4157i = KeyEvent.normalizeMetaState(i3);
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4, int i3, int i4) {
        this.f4156h = c3;
        this.f4157i = KeyEvent.normalizeMetaState(i3);
        this.f4158j = Character.toLowerCase(c4);
        this.f4159k = KeyEvent.normalizeMetaState(i4);
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f4160l = null;
        this.f4161m = i3;
        this.w = true;
        this.f4162n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        setTitle(this.f4162n.f4129a.getString(i3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        int i4;
        Context context = this.f4162n.f4129a;
        View viewInflate = LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false);
        this.f4173z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i4 = this.f4150a) > 0) {
            viewInflate.setId(i4);
        }
        MenuC0410j menuC0410j = this.f4162n;
        menuC0410j.f4138k = true;
        menuC0410j.o(true);
        return this;
    }
}
