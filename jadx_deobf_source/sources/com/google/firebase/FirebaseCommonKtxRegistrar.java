package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import p034I2.AbstractC0370s;
import p094a2.C0878d;
import p137m1.C1820b;
import p145o1.InterfaceC1909a;
import p145o1.InterfaceC1910b;
import p145o1.InterfaceC1911c;
import p145o1.InterfaceC1912d;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.C1940p;
import p154q2.AbstractC1989e;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        C0878d c0878dM3796b = C1925a.m3796b(new C1940p(InterfaceC1909a.class, AbstractC0370s.class));
        c0878dM3796b.m1705a(new C1932h(new C1940p(InterfaceC1909a.class, Executor.class), 1, 0));
        c0878dM3796b.f2162f = C1820b.f5078g;
        C1925a c1925aM1706b = c0878dM3796b.m1706b();
        C0878d c0878dM3796b2 = C1925a.m3796b(new C1940p(InterfaceC1911c.class, AbstractC0370s.class));
        c0878dM3796b2.m1705a(new C1932h(new C1940p(InterfaceC1911c.class, Executor.class), 1, 0));
        c0878dM3796b2.f2162f = C1820b.f5079h;
        C1925a c1925aM1706b2 = c0878dM3796b2.m1706b();
        C0878d c0878dM3796b3 = C1925a.m3796b(new C1940p(InterfaceC1910b.class, AbstractC0370s.class));
        c0878dM3796b3.m1705a(new C1932h(new C1940p(InterfaceC1910b.class, Executor.class), 1, 0));
        c0878dM3796b3.f2162f = C1820b.f5080i;
        C1925a c1925aM1706b3 = c0878dM3796b3.m1706b();
        C0878d c0878dM3796b4 = C1925a.m3796b(new C1940p(InterfaceC1912d.class, AbstractC0370s.class));
        c0878dM3796b4.m1705a(new C1932h(new C1940p(InterfaceC1912d.class, Executor.class), 1, 0));
        c0878dM3796b4.f2162f = C1820b.f5081j;
        return AbstractC1989e.m3823N(c1925aM1706b, c1925aM1706b2, c1925aM1706b3, c0878dM3796b4.m1706b());
    }
}
