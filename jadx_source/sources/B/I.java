package B;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public final class I extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f35c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f36d = false;
    public static Constructor e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f37f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowInsets f38a = e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0697c f39b;

    private static WindowInsets e() {
        if (!f36d) {
            try {
                f35c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e3);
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
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e4);
            }
        }
        if (!f37f) {
            try {
                e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e5);
            }
            f37f = true;
        }
        Constructor constructor = e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e6);
            }
        }
        return null;
    }

    @Override // B.M
    public W b() {
        a();
        W wA = W.a(this.f38a, null);
        U u3 = wA.f57a;
        u3.n(null);
        u3.p(this.f39b);
        return wA;
    }

    @Override // B.M
    public void c(C0697c c0697c) {
        this.f39b = c0697c;
    }

    @Override // B.M
    public void d(C0697c c0697c) {
        WindowInsets windowInsets = this.f38a;
        if (windowInsets != null) {
            this.f38a = windowInsets.replaceSystemWindowInsets(c0697c.f5415a, c0697c.f5416b, c0697c.f5417c, c0697c.f5418d);
        }
    }
}
