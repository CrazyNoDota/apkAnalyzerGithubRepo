package i;

import B.AbstractC0007h;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import j.MenuItemC0411k;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: i.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0358c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f3558A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final /* synthetic */ d f3561D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f3562a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f3571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f3572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f3574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f3576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3582v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f3583x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f3584y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f3585z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f3559B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public PorterDuff.Mode f3560C = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3563b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3564c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3565d = 0;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3566f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3567g = true;

    public C0358c(d dVar, Menu menu) {
        this.f3561D = dVar;
        this.f3562a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f3561D.f3589c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z3 = false;
        menuItem.setChecked(this.f3579s).setVisible(this.f3580t).setEnabled(this.f3581u).setCheckable(this.f3578r >= 1).setTitleCondensed(this.f3572l).setIcon(this.f3573m);
        int i3 = this.f3582v;
        if (i3 >= 0) {
            menuItem.setShowAsAction(i3);
        }
        String str = this.f3584y;
        d dVar = this.f3561D;
        if (str != null) {
            if (dVar.f3589c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (dVar.f3590d == null) {
                dVar.f3590d = d.a(dVar.f3589c);
            }
            Object obj = dVar.f3590d;
            String str2 = this.f3584y;
            MenuItemOnMenuItemClickListenerC0357b menuItemOnMenuItemClickListenerC0357b = new MenuItemOnMenuItemClickListenerC0357b();
            menuItemOnMenuItemClickListenerC0357b.f3556a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC0357b.f3557b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC0357b.f3555c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC0357b);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        boolean z4 = menuItem instanceof MenuItemC0411k;
        if (z4) {
        }
        if (this.f3578r >= 2 && z4) {
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) menuItem;
            menuItemC0411k.f4171x = (menuItemC0411k.f4171x & (-5)) | 4;
        }
        String str3 = this.f3583x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, d.e, dVar.f3587a));
            z3 = true;
        }
        int i4 = this.w;
        if (i4 > 0) {
            if (z3) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i4);
            }
        }
        CharSequence charSequence = this.f3585z;
        boolean z5 = menuItem instanceof MenuItemC0411k;
        if (z5) {
            ((MenuItemC0411k) menuItem).e(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0007h.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f3558A;
        if (z5) {
            ((MenuItemC0411k) menuItem).g(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0007h.m(menuItem, charSequence2);
        }
        char c3 = this.f3574n;
        int i5 = this.f3575o;
        if (z5) {
            ((MenuItemC0411k) menuItem).setAlphabeticShortcut(c3, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0007h.g(menuItem, c3, i5);
        }
        char c4 = this.f3576p;
        int i6 = this.f3577q;
        if (z5) {
            ((MenuItemC0411k) menuItem).setNumericShortcut(c4, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0007h.k(menuItem, c4, i6);
        }
        PorterDuff.Mode mode = this.f3560C;
        if (mode != null) {
            if (z5) {
                ((MenuItemC0411k) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0007h.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f3559B;
        if (colorStateList != null) {
            if (z5) {
                ((MenuItemC0411k) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0007h.i(menuItem, colorStateList);
            }
        }
    }
}
