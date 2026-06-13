package g0;

import androidx.window.extensions.layout.WindowLayoutComponent;
import c0.C0186a;
import d0.AbstractC0302e;
import i0.C0359a;
import i0.C0361c;
import i0.C0362d;

/* JADX INFO: renamed from: g0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0325f extends A2.j implements z2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0325f f3453g = new C0325f(0);

    @Override // z2.a
    public final Object a() {
        WindowLayoutComponent windowLayoutComponentA;
        try {
            ClassLoader classLoader = InterfaceC0327h.class.getClassLoader();
            C0324e c0324e = classLoader != null ? new C0324e(classLoader, new C0186a(classLoader)) : null;
            if (c0324e == null || (windowLayoutComponentA = c0324e.a()) == null) {
                return null;
            }
            A2.i.d(classLoader, "loader");
            C0186a c0186a = new C0186a(classLoader);
            int iA = AbstractC0302e.a();
            return iA >= 2 ? new C0362d(windowLayoutComponentA) : iA == 1 ? new C0361c(windowLayoutComponentA, c0186a) : new C0359a();
        } catch (Throwable unused) {
            C0326g c0326g = C0326g.f3454a;
            return null;
        }
    }
}
