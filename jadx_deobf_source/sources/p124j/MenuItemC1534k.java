package p124j;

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
import java.util.ArrayList;
import p112g.AbstractC1362a;
import p169v.AbstractC2104a;

/* JADX INFO: renamed from: j.k */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemC1534k implements MenuItem {

    /* JADX INFO: renamed from: A */
    public MenuItem.OnActionExpandListener f4340A;

    /* JADX INFO: renamed from: a */
    public final int f4342a;

    /* JADX INFO: renamed from: b */
    public final int f4343b;

    /* JADX INFO: renamed from: c */
    public final int f4344c;

    /* JADX INFO: renamed from: d */
    public final int f4345d;

    /* JADX INFO: renamed from: e */
    public CharSequence f4346e;

    /* JADX INFO: renamed from: f */
    public CharSequence f4347f;

    /* JADX INFO: renamed from: g */
    public Intent f4348g;

    /* JADX INFO: renamed from: h */
    public char f4349h;

    /* JADX INFO: renamed from: j */
    public char f4351j;

    /* JADX INFO: renamed from: l */
    public Drawable f4353l;

    /* JADX INFO: renamed from: n */
    public final MenuC1533j f4355n;

    /* JADX INFO: renamed from: o */
    public SubMenuC1543t f4356o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f4357p;

    /* JADX INFO: renamed from: q */
    public CharSequence f4358q;

    /* JADX INFO: renamed from: r */
    public CharSequence f4359r;

    /* JADX INFO: renamed from: z */
    public View f4367z;

    /* JADX INFO: renamed from: i */
    public int f4350i = 4096;

    /* JADX INFO: renamed from: k */
    public int f4352k = 4096;

    /* JADX INFO: renamed from: m */
    public int f4354m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f4360s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f4361t = null;

    /* JADX INFO: renamed from: u */
    public boolean f4362u = false;

    /* JADX INFO: renamed from: v */
    public boolean f4363v = false;

    /* JADX INFO: renamed from: w */
    public boolean f4364w = false;

    /* JADX INFO: renamed from: x */
    public int f4365x = 16;

    /* JADX INFO: renamed from: B */
    public boolean f4341B = false;

    /* JADX INFO: renamed from: y */
    public int f4366y = 0;

    public MenuItemC1534k(MenuC1533j menuC1533j, int i3, int i4, int i5, int i6, CharSequence charSequence) {
        this.f4355n = menuC1533j;
        this.f4342a = i4;
        this.f4343b = i3;
        this.f4344c = i5;
        this.f4345d = i6;
        this.f4346e = charSequence;
    }

    /* JADX INFO: renamed from: a */
    public static void m3282a(StringBuilder sb, int i3, int i4, String str) {
        if ((i3 & i4) == i4) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m3283b(Drawable drawable) {
        if (drawable != null && this.f4364w && (this.f4362u || this.f4363v)) {
            drawable = drawable.mutate();
            if (this.f4362u) {
                AbstractC2104a.m3956h(drawable, this.f4360s);
            }
            if (this.f4363v) {
                AbstractC2104a.m3957i(drawable, this.f4361t);
            }
            this.f4364w = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3284c() {
        return ((this.f4366y & 8) == 0 || this.f4367z == null) ? false : true;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f4366y & 8) == 0) {
            return false;
        }
        if (this.f4367z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4340A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f4355n.mo3266d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3285d() {
        return (this.f4365x & 32) == 32;
    }

    /* JADX INFO: renamed from: e */
    public final MenuItemC1534k m3286e(CharSequence charSequence) {
        this.f4358q = charSequence;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m3284c()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4340A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f4355n.mo3268f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m3287f(boolean z3) {
        if (z3) {
            this.f4365x |= 32;
        } else {
            this.f4365x &= -33;
        }
    }

    /* JADX INFO: renamed from: g */
    public final MenuItemC1534k m3288g(CharSequence charSequence) {
        this.f4359r = charSequence;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f4367z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f4352k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f4351j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f4358q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f4343b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f4353l;
        if (drawable != null) {
            return m3283b(drawable);
        }
        int i3 = this.f4354m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableM3041a = AbstractC1362a.m3041a(this.f4355n.f4320a, i3);
        this.f4354m = 0;
        this.f4353l = drawableM3041a;
        return m3283b(drawableM3041a);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f4360s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f4361t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f4348g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f4342a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f4350i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f4349h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f4344c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f4356o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f4346e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4347f;
        return charSequence != null ? charSequence : this.f4346e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f4359r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f4356o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f4341B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f4365x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f4365x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f4365x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f4365x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i3;
        this.f4367z = view;
        if (view != null && view.getId() == -1 && (i3 = this.f4342a) > 0) {
            view.setId(i3);
        }
        MenuC1533j menuC1533j = this.f4355n;
        menuC1533j.f4330k = true;
        menuC1533j.m3277o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f4351j == c3) {
            return this;
        }
        this.f4351j = Character.toLowerCase(c3);
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i3 = this.f4365x;
        int i4 = (z3 ? 1 : 0) | (i3 & (-2));
        this.f4365x = i4;
        if (i3 != i4) {
            this.f4355n.m3277o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        int i3 = this.f4365x;
        if ((i3 & 4) != 0) {
            MenuC1533j menuC1533j = this.f4355n;
            menuC1533j.getClass();
            ArrayList arrayList = menuC1533j.f4325f;
            int size = arrayList.size();
            menuC1533j.m3281s();
            for (int i4 = 0; i4 < size; i4++) {
                MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
                if (menuItemC1534k.f4343b == this.f4343b && (menuItemC1534k.f4365x & 4) != 0 && menuItemC1534k.isCheckable()) {
                    boolean z4 = menuItemC1534k == this;
                    int i5 = menuItemC1534k.f4365x;
                    int i6 = (z4 ? 2 : 0) | (i5 & (-3));
                    menuItemC1534k.f4365x = i6;
                    if (i5 != i6) {
                        menuItemC1534k.f4355n.m3277o(false);
                    }
                }
            }
            menuC1533j.m3280r();
        } else {
            int i7 = (i3 & (-3)) | (z3 ? 2 : 0);
            this.f4365x = i7;
            if (i3 != i7) {
                this.f4355n.m3277o(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        m3286e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f4365x |= 16;
        } else {
            this.f4365x &= -17;
        }
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f4354m = 0;
        this.f4353l = drawable;
        this.f4364w = true;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4360s = colorStateList;
        this.f4362u = true;
        this.f4364w = true;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4361t = mode;
        this.f4363v = true;
        this.f4364w = true;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f4348g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        if (this.f4349h == c3) {
            return this;
        }
        this.f4349h = c3;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f4340A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f4357p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4) {
        this.f4349h = c3;
        this.f4351j = Character.toLowerCase(c4);
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
        int i4 = i3 & 3;
        if (i4 != 0 && i4 != 1 && i4 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f4366y = i3;
        MenuC1533j menuC1533j = this.f4355n;
        menuC1533j.f4330k = true;
        menuC1533j.m3277o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f4346e = charSequence;
        this.f4355n.m3277o(false);
        SubMenuC1543t subMenuC1543t = this.f4356o;
        if (subMenuC1543t != null) {
            subMenuC1543t.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4347f = charSequence;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        m3288g(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i3 = this.f4365x;
        int i4 = (z3 ? 0 : 8) | (i3 & (-9));
        this.f4365x = i4;
        if (i3 != i4) {
            MenuC1533j menuC1533j = this.f4355n;
            menuC1533j.f4327h = true;
            menuC1533j.m3277o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f4346e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i3) {
        if (this.f4351j == c3 && this.f4352k == i3) {
            return this;
        }
        this.f4351j = Character.toLowerCase(c3);
        this.f4352k = KeyEvent.normalizeMetaState(i3);
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i3) {
        if (this.f4349h == c3 && this.f4350i == i3) {
            return this;
        }
        this.f4349h = c3;
        this.f4350i = KeyEvent.normalizeMetaState(i3);
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4, int i3, int i4) {
        this.f4349h = c3;
        this.f4350i = KeyEvent.normalizeMetaState(i3);
        this.f4351j = Character.toLowerCase(c4);
        this.f4352k = KeyEvent.normalizeMetaState(i4);
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f4353l = null;
        this.f4354m = i3;
        this.f4364w = true;
        this.f4355n.m3277o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        setTitle(this.f4355n.f4320a.getString(i3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        int i4;
        Context context = this.f4355n.f4320a;
        View viewInflate = LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false);
        this.f4367z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i4 = this.f4342a) > 0) {
            viewInflate.setId(i4);
        }
        MenuC1533j menuC1533j = this.f4355n;
        menuC1533j.f4330k = true;
        menuC1533j.m3277o(true);
        return this;
    }
}
