package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p004B.C0050c;
import p040K1.C0446a;
import p040K1.C0447b;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p137m1.C1825g;
import p138m2.C1832F;
import p145o1.InterfaceC1909a;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.C1940p;
import p150p2.C1943b;
import p180y1.C2168c;
import p180y1.C2169d;
import p180y1.InterfaceC2170e;
import p180y1.InterfaceC2171f;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static String m2940a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        C0878d c0878dM3795a = C1925a.m3795a(C0447b.class);
        c0878dM3795a.m1705a(new C1932h(C0446a.class, 2, 0));
        c0878dM3795a.f2162f = new C0050c(7);
        arrayList.add(c0878dM3795a.m1706b());
        C1940p c1940p = new C1940p(InterfaceC1909a.class, Executor.class);
        C0878d c0878d = new C0878d(C2168c.class, new Class[]{InterfaceC2170e.class, InterfaceC2171f.class});
        c0878d.m1705a(C1932h.m3802a(Context.class));
        c0878d.m1705a(C1932h.m3802a(C1825g.class));
        c0878d.m1705a(new C1932h(C2169d.class, 2, 0));
        c0878d.m1705a(new C1932h(C0447b.class, 1, 1));
        c0878d.m1705a(new C1932h(c1940p, 1, 0));
        c0878d.f2162f = new C1832F(27, c1940p);
        arrayList.add(c0878d.m1706b());
        arrayList.add(AbstractC0872a.m1660l("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC0872a.m1660l("fire-core", "20.4.3"));
        arrayList.add(AbstractC0872a.m1660l("device-name", m2940a(Build.PRODUCT)));
        arrayList.add(AbstractC0872a.m1660l("device-model", m2940a(Build.DEVICE)));
        arrayList.add(AbstractC0872a.m1660l("device-brand", m2940a(Build.BRAND)));
        arrayList.add(AbstractC0872a.m1643b0("android-target-sdk", new C0050c(24)));
        arrayList.add(AbstractC0872a.m1643b0("android-min-sdk", new C0050c(25)));
        arrayList.add(AbstractC0872a.m1643b0("android-platform", new C0050c(26)));
        arrayList.add(AbstractC0872a.m1643b0("android-installer", new C0050c(27)));
        try {
            C1943b.f5401g.getClass();
            str = "1.9.24";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(AbstractC0872a.m1660l("kotlin", str));
        }
        return arrayList;
    }
}
