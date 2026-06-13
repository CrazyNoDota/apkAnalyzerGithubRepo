package p113g0;

import androidx.window.extensions.layout.WindowLayoutComponent;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p100c0.C1045a;
import p104d0.AbstractC1315e;
import p121i0.C1412a;
import p121i0.C1414c;
import p121i0.C1415d;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: g0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1368f extends AbstractC0012j implements InterfaceC2188a {

    /* JADX INFO: renamed from: g */
    public static final C1368f f3607g = new C1368f(0);

    @Override // p184z2.InterfaceC2188a
    /* JADX INFO: renamed from: a */
    public final Object mo901a() {
        WindowLayoutComponent windowLayoutComponentM3042a;
        try {
            ClassLoader classLoader = InterfaceC1370h.class.getClassLoader();
            C1367e c1367e = classLoader != null ? new C1367e(classLoader, new C1045a(classLoader)) : null;
            if (c1367e == null || (windowLayoutComponentM3042a = c1367e.m3042a()) == null) {
                return null;
            }
            AbstractC0011i.m25d(classLoader, "loader");
            C1045a c1045a = new C1045a(classLoader);
            int iM2976a = AbstractC1315e.m2976a();
            return iM2976a >= 2 ? new C1415d(windowLayoutComponentM3042a) : iM2976a == 1 ? new C1414c(windowLayoutComponentM3042a, c1045a) : new C1412a();
        } catch (Throwable unused) {
            C1369g c1369g = C1369g.f3608a;
            return null;
        }
    }
}
