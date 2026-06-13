package io.flutter.plugin.platform;

import android.os.Build;
import android.view.Window;
import p004B.C0045X;
import p004B.C0046Y;
import p004B.C0047Z;
import p045M.AbstractC0509j;
import p066R1.AbstractActivityC0657d;
import p074T2.AbstractC0776a;
import p094a2.C0878d;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1484f {

    /* JADX INFO: renamed from: a */
    public final AbstractActivityC0657d f4029a;

    /* JADX INFO: renamed from: b */
    public final C2186g f4030b;

    /* JADX INFO: renamed from: c */
    public final AbstractActivityC0657d f4031c;

    /* JADX INFO: renamed from: d */
    public C0878d f4032d;

    /* JADX INFO: renamed from: e */
    public int f4033e;

    public C1484f(AbstractActivityC0657d abstractActivityC0657d, C2186g c2186g, AbstractActivityC0657d abstractActivityC0657d2) {
        C1492n c1492n = new C1492n(1, this);
        this.f4029a = abstractActivityC0657d;
        this.f4030b = c2186g;
        c2186g.f5877h = c1492n;
        this.f4031c = abstractActivityC0657d2;
        this.f4033e = 1280;
    }

    /* JADX INFO: renamed from: a */
    public final void m3142a(C0878d c0878d) {
        Window window = this.f4029a.getWindow();
        window.getDecorView();
        int i3 = Build.VERSION.SDK_INT;
        AbstractC0776a c0047z = i3 >= 30 ? new C0047Z(window) : i3 >= 26 ? new C0046Y(window) : new C0045X(window);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i5 = c0878d.f2157a;
        if (i5 != 0) {
            int iM989b = AbstractC0509j.m989b(i5);
            if (iM989b == 0) {
                c0047z.mo143K(false);
            } else if (iM989b == 1) {
                c0047z.mo143K(true);
            }
        }
        Integer num = (Integer) c0878d.f2159c;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = (Boolean) c0878d.f2162f;
        if (bool != null && i4 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i4 >= 26) {
            int i6 = c0878d.f2158b;
            if (i6 != 0) {
                int iM989b2 = AbstractC0509j.m989b(i6);
                if (iM989b2 == 0) {
                    c0047z.mo144J(false);
                } else if (iM989b2 == 1) {
                    c0047z.mo144J(true);
                }
            }
            Integer num2 = (Integer) c0878d.f2160d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = (Integer) c0878d.f2161e;
        if (num3 != null && i4 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) c0878d.f2163g;
        if (bool2 != null && i4 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f4032d = c0878d;
    }

    /* JADX INFO: renamed from: b */
    public final void m3143b() {
        this.f4029a.getWindow().getDecorView().setSystemUiVisibility(this.f4033e);
        C0878d c0878d = this.f4032d;
        if (c0878d != null) {
            m3142a(c0878d);
        }
    }
}
