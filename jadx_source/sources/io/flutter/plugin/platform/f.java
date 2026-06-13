package io.flutter.plugin.platform;

import B.X;
import B.Y;
import B.Z;
import R1.AbstractActivityC0099d;
import a2.C0125d;
import android.os.Build;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0099d f3851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1.g f3852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractActivityC0099d f3853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0125d f3854d;
    public int e;

    public f(AbstractActivityC0099d abstractActivityC0099d, z1.g gVar, AbstractActivityC0099d abstractActivityC0099d2) {
        n nVar = new n(1, this);
        this.f3851a = abstractActivityC0099d;
        this.f3852b = gVar;
        gVar.f5613h = nVar;
        this.f3853c = abstractActivityC0099d2;
        this.e = 1280;
    }

    public final void a(C0125d c0125d) {
        Window window = this.f3851a.getWindow();
        window.getDecorView();
        int i3 = Build.VERSION.SDK_INT;
        T2.a z3 = i3 >= 30 ? new Z(window) : i3 >= 26 ? new Y(window) : new X(window);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i5 = c0125d.f2058a;
        if (i5 != 0) {
            int iB = M.j.b(i5);
            if (iB == 0) {
                z3.K(false);
            } else if (iB == 1) {
                z3.K(true);
            }
        }
        Integer num = (Integer) c0125d.f2060c;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = (Boolean) c0125d.f2062f;
        if (bool != null && i4 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i4 >= 26) {
            int i6 = c0125d.f2059b;
            if (i6 != 0) {
                int iB2 = M.j.b(i6);
                if (iB2 == 0) {
                    z3.J(false);
                } else if (iB2 == 1) {
                    z3.J(true);
                }
            }
            Integer num2 = (Integer) c0125d.f2061d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = (Integer) c0125d.e;
        if (num3 != null && i4 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) c0125d.f2063g;
        if (bool2 != null && i4 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f3854d = c0125d;
    }

    public final void b() {
        this.f3851a.getWindow().getDecorView().setSystemUiVisibility(this.e);
        C0125d c0125d = this.f3854d;
        if (c0125d != null) {
            a(c0125d);
        }
    }
}
