package p004B;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p165u.C2088c;

/* JADX INFO: renamed from: B.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0031I extends AbstractC0035M {

    /* JADX INFO: renamed from: c */
    public static Field f35c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f36d = false;

    /* JADX INFO: renamed from: e */
    public static Constructor f37e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f38f = false;

    /* JADX INFO: renamed from: a */
    public WindowInsets f39a = m54e();

    /* JADX INFO: renamed from: b */
    public C2088c f40b;

    /* JADX INFO: renamed from: e */
    private static WindowInsets m54e() {
        if (!f36d) {
            try {
                f35c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            f36d = true;
        }
        Field field = f35c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f38f) {
            try {
                f37e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f38f = true;
        }
        Constructor constructor = f37e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: b */
    public C0044W mo55b() {
        m88a();
        C0044W c0044wM142a = C0044W.m142a(this.f39a, null);
        C0042U c0042u = c0044wM142a.f59a;
        c0042u.mo96n(null);
        c0042u.mo105p(this.f40b);
        return c0044wM142a;
    }

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: c */
    public void mo56c(C2088c c2088c) {
        this.f40b = c2088c;
    }

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: d */
    public void mo57d(C2088c c2088c) {
        WindowInsets windowInsets = this.f39a;
        if (windowInsets != null) {
            this.f39a = windowInsets.replaceSystemWindowInsets(c2088c.f5669a, c2088c.f5670b, c2088c.f5671c, c2088c.f5672d);
        }
    }
}
