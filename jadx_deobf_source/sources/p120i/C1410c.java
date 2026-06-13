package p120i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import p004B.AbstractC0055h;
import p124j.MenuItemC1534k;

/* JADX INFO: renamed from: i.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1410c {

    /* JADX INFO: renamed from: A */
    public CharSequence f3715A;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ C1411d f3718D;

    /* JADX INFO: renamed from: a */
    public final Menu f3719a;

    /* JADX INFO: renamed from: h */
    public boolean f3726h;

    /* JADX INFO: renamed from: i */
    public int f3727i;

    /* JADX INFO: renamed from: j */
    public int f3728j;

    /* JADX INFO: renamed from: k */
    public CharSequence f3729k;

    /* JADX INFO: renamed from: l */
    public CharSequence f3730l;

    /* JADX INFO: renamed from: m */
    public int f3731m;

    /* JADX INFO: renamed from: n */
    public char f3732n;

    /* JADX INFO: renamed from: o */
    public int f3733o;

    /* JADX INFO: renamed from: p */
    public char f3734p;

    /* JADX INFO: renamed from: q */
    public int f3735q;

    /* JADX INFO: renamed from: r */
    public int f3736r;

    /* JADX INFO: renamed from: s */
    public boolean f3737s;

    /* JADX INFO: renamed from: t */
    public boolean f3738t;

    /* JADX INFO: renamed from: u */
    public boolean f3739u;

    /* JADX INFO: renamed from: v */
    public int f3740v;

    /* JADX INFO: renamed from: w */
    public int f3741w;

    /* JADX INFO: renamed from: x */
    public String f3742x;

    /* JADX INFO: renamed from: y */
    public String f3743y;

    /* JADX INFO: renamed from: z */
    public CharSequence f3744z;

    /* JADX INFO: renamed from: B */
    public ColorStateList f3716B = null;

    /* JADX INFO: renamed from: C */
    public PorterDuff.Mode f3717C = null;

    /* JADX INFO: renamed from: b */
    public int f3720b = 0;

    /* JADX INFO: renamed from: c */
    public int f3721c = 0;

    /* JADX INFO: renamed from: d */
    public int f3722d = 0;

    /* JADX INFO: renamed from: e */
    public int f3723e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f3724f = true;

    /* JADX INFO: renamed from: g */
    public boolean f3725g = true;

    public C1410c(C1411d c1411d, Menu menu) {
        this.f3718D = c1411d;
        this.f3719a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3062a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f3718D.f3749c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3063b(MenuItem menuItem) {
        boolean z3 = false;
        menuItem.setChecked(this.f3737s).setVisible(this.f3738t).setEnabled(this.f3739u).setCheckable(this.f3736r >= 1).setTitleCondensed(this.f3730l).setIcon(this.f3731m);
        int i3 = this.f3740v;
        if (i3 >= 0) {
            menuItem.setShowAsAction(i3);
        }
        String str = this.f3743y;
        C1411d c1411d = this.f3718D;
        if (str != null) {
            if (c1411d.f3749c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c1411d.f3750d == null) {
                c1411d.f3750d = C1411d.m3064a(c1411d.f3749c);
            }
            Object obj = c1411d.f3750d;
            String str2 = this.f3743y;
            MenuItemOnMenuItemClickListenerC1409b menuItemOnMenuItemClickListenerC1409b = new MenuItemOnMenuItemClickListenerC1409b();
            menuItemOnMenuItemClickListenerC1409b.f3713a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC1409b.f3714b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC1409b.f3712c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC1409b);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        boolean z4 = menuItem instanceof MenuItemC1534k;
        if (z4) {
        }
        if (this.f3736r >= 2 && z4) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) menuItem;
            menuItemC1534k.f4365x = (menuItemC1534k.f4365x & (-5)) | 4;
        }
        String str3 = this.f3742x;
        if (str3 != null) {
            menuItem.setActionView((View) m3062a(str3, C1411d.f3745e, c1411d.f3747a));
            z3 = true;
        }
        int i4 = this.f3741w;
        if (i4 > 0) {
            if (z3) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i4);
            }
        }
        CharSequence charSequence = this.f3744z;
        boolean z5 = menuItem instanceof MenuItemC1534k;
        if (z5) {
            ((MenuItemC1534k) menuItem).m3286e(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0055h.m200h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f3715A;
        if (z5) {
            ((MenuItemC1534k) menuItem).m3288g(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0055h.m205m(menuItem, charSequence2);
        }
        char c3 = this.f3732n;
        int i5 = this.f3733o;
        if (z5) {
            ((MenuItemC1534k) menuItem).setAlphabeticShortcut(c3, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0055h.m199g(menuItem, c3, i5);
        }
        char c4 = this.f3734p;
        int i6 = this.f3735q;
        if (z5) {
            ((MenuItemC1534k) menuItem).setNumericShortcut(c4, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0055h.m203k(menuItem, c4, i6);
        }
        PorterDuff.Mode mode = this.f3717C;
        if (mode != null) {
            if (z5) {
                ((MenuItemC1534k) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0055h.m202j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f3716B;
        if (colorStateList != null) {
            if (z5) {
                ((MenuItemC1534k) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0055h.m201i(menuItem, colorStateList);
            }
        }
    }
}
