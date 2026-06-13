package B;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends U {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f41h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f42i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f43j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f44k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f45l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f46c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0697c[] f47d;
    public C0697c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public W f48f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0697c f49g;

    public N(W w, WindowInsets windowInsets) {
        super(w);
        this.e = null;
        this.f46c = windowInsets;
    }

    private C0697c r() {
        W w = this.f48f;
        return w != null ? w.f57a.g() : C0697c.e;
    }

    private C0697c s(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f41h) {
            u();
        }
        Method method = f42i;
        if (method != null && f43j != null && f44k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f44k.get(f45l.get(objInvoke));
                if (rect != null) {
                    return C0697c.a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void u() {
        try {
            f42i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f43j = cls;
            f44k = cls.getDeclaredField("mVisibleInsets");
            f45l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f44k.setAccessible(true);
            f45l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f41h = true;
    }

    @Override // B.U
    public void d(View view) {
        C0697c c0697cS = s(view);
        if (c0697cS == null) {
            c0697cS = C0697c.e;
        }
        v(c0697cS);
    }

    @Override // B.U
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f49g, ((N) obj).f49g);
        }
        return false;
    }

    @Override // B.U
    public final C0697c i() {
        if (this.e == null) {
            WindowInsets windowInsets = this.f46c;
            this.e = C0697c.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // B.U
    public boolean l() {
        return this.f46c.isRound();
    }

    @Override // B.U
    public boolean m(int i3) {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i3 & i4) != 0 && !t(i4)) {
                return false;
            }
        }
        return true;
    }

    @Override // B.U
    public void n(C0697c[] c0697cArr) {
        this.f47d = c0697cArr;
    }

    @Override // B.U
    public void o(W w) {
        this.f48f = w;
    }

    public C0697c q(int i3, boolean z3) {
        C0697c c0697cG;
        int i4;
        if (i3 == 1) {
            return z3 ? C0697c.a(0, Math.max(r().f5416b, i().f5416b), 0, 0) : C0697c.a(0, i().f5416b, 0, 0);
        }
        if (i3 == 2) {
            if (z3) {
                C0697c c0697cR = r();
                C0697c c0697cG2 = g();
                return C0697c.a(Math.max(c0697cR.f5415a, c0697cG2.f5415a), 0, Math.max(c0697cR.f5417c, c0697cG2.f5417c), Math.max(c0697cR.f5418d, c0697cG2.f5418d));
            }
            C0697c c0697cI = i();
            W w = this.f48f;
            c0697cG = w != null ? w.f57a.g() : null;
            int iMin = c0697cI.f5418d;
            if (c0697cG != null) {
                iMin = Math.min(iMin, c0697cG.f5418d);
            }
            return C0697c.a(c0697cI.f5415a, 0, c0697cI.f5417c, iMin);
        }
        C0697c c0697c = C0697c.e;
        if (i3 == 8) {
            C0697c[] c0697cArr = this.f47d;
            c0697cG = c0697cArr != null ? c0697cArr[3] : null;
            if (c0697cG != null) {
                return c0697cG;
            }
            C0697c c0697cI2 = i();
            C0697c c0697cR2 = r();
            int i5 = c0697cI2.f5418d;
            if (i5 > c0697cR2.f5418d) {
                return C0697c.a(0, 0, 0, i5);
            }
            C0697c c0697c2 = this.f49g;
            return (c0697c2 == null || c0697c2.equals(c0697c) || (i4 = this.f49g.f5418d) <= c0697cR2.f5418d) ? c0697c : C0697c.a(0, 0, 0, i4);
        }
        if (i3 == 16) {
            return h();
        }
        if (i3 == 32) {
            return f();
        }
        if (i3 == 64) {
            return j();
        }
        if (i3 != 128) {
            return c0697c;
        }
        W w3 = this.f48f;
        C0006g c0006gE = w3 != null ? w3.f57a.e() : e();
        if (c0006gE == null) {
            return c0697c;
        }
        int i6 = Build.VERSION.SDK_INT;
        return C0697c.a(i6 >= 28 ? AbstractC0005f.d(c0006gE.f71a) : 0, i6 >= 28 ? AbstractC0005f.f(c0006gE.f71a) : 0, i6 >= 28 ? AbstractC0005f.e(c0006gE.f71a) : 0, i6 >= 28 ? AbstractC0005f.c(c0006gE.f71a) : 0);
    }

    public boolean t(int i3) {
        if (i3 != 1 && i3 != 2) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 8 && i3 != 128) {
                return true;
            }
        }
        return !q(i3, false).equals(C0697c.e);
    }

    public void v(C0697c c0697c) {
        this.f49g = c0697c;
    }
}
