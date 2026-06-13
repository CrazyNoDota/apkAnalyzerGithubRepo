package p004B;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p165u.C2088c;

/* JADX INFO: renamed from: B.N */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0036N extends C0042U {

    /* JADX INFO: renamed from: h */
    public static boolean f42h = false;

    /* JADX INFO: renamed from: i */
    public static Method f43i;

    /* JADX INFO: renamed from: j */
    public static Class f44j;

    /* JADX INFO: renamed from: k */
    public static Field f45k;

    /* JADX INFO: renamed from: l */
    public static Field f46l;

    /* JADX INFO: renamed from: c */
    public final WindowInsets f47c;

    /* JADX INFO: renamed from: d */
    public C2088c[] f48d;

    /* JADX INFO: renamed from: e */
    public C2088c f49e;

    /* JADX INFO: renamed from: f */
    public C0044W f50f;

    /* JADX INFO: renamed from: g */
    public C2088c f51g;

    public AbstractC0036N(C0044W c0044w, WindowInsets windowInsets) {
        super(c0044w);
        this.f49e = null;
        this.f47c = windowInsets;
    }

    /* JADX INFO: renamed from: r */
    private C2088c m89r() {
        C0044W c0044w = this.f50f;
        return c0044w != null ? c0044w.f59a.mo103g() : C2088c.f5668e;
    }

    /* JADX INFO: renamed from: s */
    private C2088c m90s(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f42h) {
            m91u();
        }
        Method method = f43i;
        if (method != null && f44j != null && f45k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f45k.get(f46l.get(objInvoke));
                if (rect != null) {
                    return C2088c.m3930a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static void m91u() {
        try {
            f43i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f44j = cls;
            f45k = cls.getDeclaredField("mVisibleInsets");
            f46l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f45k.setAccessible(true);
            f46l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f42h = true;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: d */
    public void mo92d(View view) {
        C2088c c2088cM90s = m90s(view);
        if (c2088cM90s == null) {
            c2088cM90s = C2088c.f5668e;
        }
        m100v(c2088cM90s);
    }

    @Override // p004B.C0042U
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f51g, ((AbstractC0036N) obj).f51g);
        }
        return false;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: i */
    public final C2088c mo93i() {
        if (this.f49e == null) {
            WindowInsets windowInsets = this.f47c;
            this.f49e = C2088c.m3930a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f49e;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: l */
    public boolean mo94l() {
        return this.f47c.isRound();
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: m */
    public boolean mo95m(int i3) {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i3 & i4) != 0 && !m99t(i4)) {
                return false;
            }
        }
        return true;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: n */
    public void mo96n(C2088c[] c2088cArr) {
        this.f48d = c2088cArr;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: o */
    public void mo97o(C0044W c0044w) {
        this.f50f = c0044w;
    }

    /* JADX INFO: renamed from: q */
    public C2088c m98q(int i3, boolean z3) {
        C2088c c2088cMo103g;
        int i4;
        if (i3 == 1) {
            return z3 ? C2088c.m3930a(0, Math.max(m89r().f5670b, mo93i().f5670b), 0, 0) : C2088c.m3930a(0, mo93i().f5670b, 0, 0);
        }
        if (i3 == 2) {
            if (z3) {
                C2088c c2088cM89r = m89r();
                C2088c c2088cMo103g2 = mo103g();
                return C2088c.m3930a(Math.max(c2088cM89r.f5669a, c2088cMo103g2.f5669a), 0, Math.max(c2088cM89r.f5671c, c2088cMo103g2.f5671c), Math.max(c2088cM89r.f5672d, c2088cMo103g2.f5672d));
            }
            C2088c c2088cMo93i = mo93i();
            C0044W c0044w = this.f50f;
            c2088cMo103g = c0044w != null ? c0044w.f59a.mo103g() : null;
            int iMin = c2088cMo93i.f5672d;
            if (c2088cMo103g != null) {
                iMin = Math.min(iMin, c2088cMo103g.f5672d);
            }
            return C2088c.m3930a(c2088cMo93i.f5669a, 0, c2088cMo93i.f5671c, iMin);
        }
        C2088c c2088c = C2088c.f5668e;
        if (i3 == 8) {
            C2088c[] c2088cArr = this.f48d;
            c2088cMo103g = c2088cArr != null ? c2088cArr[3] : null;
            if (c2088cMo103g != null) {
                return c2088cMo103g;
            }
            C2088c c2088cMo93i2 = mo93i();
            C2088c c2088cM89r2 = m89r();
            int i5 = c2088cMo93i2.f5672d;
            if (i5 > c2088cM89r2.f5672d) {
                return C2088c.m3930a(0, 0, 0, i5);
            }
            C2088c c2088c2 = this.f51g;
            return (c2088c2 == null || c2088c2.equals(c2088c) || (i4 = this.f51g.f5672d) <= c2088cM89r2.f5672d) ? c2088c : C2088c.m3930a(0, 0, 0, i4);
        }
        if (i3 == 16) {
            return mo109h();
        }
        if (i3 == 32) {
            return mo108f();
        }
        if (i3 == 64) {
            return mo110j();
        }
        if (i3 != 128) {
            return c2088c;
        }
        C0044W c0044w2 = this.f50f;
        C0054g c0054gMo107e = c0044w2 != null ? c0044w2.f59a.mo107e() : mo107e();
        if (c0054gMo107e == null) {
            return c2088c;
        }
        int i6 = Build.VERSION.SDK_INT;
        return C2088c.m3930a(i6 >= 28 ? AbstractC0053f.m190d(c0054gMo107e.f76a) : 0, i6 >= 28 ? AbstractC0053f.m192f(c0054gMo107e.f76a) : 0, i6 >= 28 ? AbstractC0053f.m191e(c0054gMo107e.f76a) : 0, i6 >= 28 ? AbstractC0053f.m189c(c0054gMo107e.f76a) : 0);
    }

    /* JADX INFO: renamed from: t */
    public boolean m99t(int i3) {
        if (i3 != 1 && i3 != 2) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 8 && i3 != 128) {
                return true;
            }
        }
        return !m98q(i3, false).equals(C2088c.f5668e);
    }

    /* JADX INFO: renamed from: v */
    public void m100v(C2088c c2088c) {
        this.f51g = c2088c;
    }
}
