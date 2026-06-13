package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p004B.C0050c;
import p010C1.C0116d;
import p010C1.InterfaceC0117e;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p137m1.C1825g;
import p138m2.C1832F;
import p145o1.InterfaceC1909a;
import p145o1.InterfaceC1910b;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.C1940p;
import p149p1.InterfaceC1926b;
import p153q1.ExecutorC1983j;
import p180y1.C2169d;
import p180y1.InterfaceC2170e;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC0117e lambda$getComponents$0(InterfaceC1926b interfaceC1926b) {
        return new C0116d((C1825g) interfaceC1926b.mo3010a(C1825g.class), interfaceC1926b.mo3012c(InterfaceC2170e.class), (ExecutorService) interfaceC1926b.mo3014e(new C1940p(InterfaceC1909a.class, ExecutorService.class)), new ExecutorC1983j((Executor) interfaceC1926b.mo3014e(new C1940p(InterfaceC1910b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        C0878d c0878dM3795a = C1925a.m3795a(InterfaceC0117e.class);
        c0878dM3795a.f2159c = LIBRARY_NAME;
        c0878dM3795a.m1705a(C1932h.m3802a(C1825g.class));
        c0878dM3795a.m1705a(new C1932h(InterfaceC2170e.class, 0, 1));
        c0878dM3795a.m1705a(new C1932h(new C1940p(InterfaceC1909a.class, ExecutorService.class), 1, 0));
        c0878dM3795a.m1705a(new C1932h(new C1940p(InterfaceC1910b.class, Executor.class), 1, 0));
        c0878dM3795a.f2162f = new C0050c(2);
        C1925a c1925aM1706b = c0878dM3795a.m1706b();
        C2169d c2169d = new C2169d(0);
        C0878d c0878dM3795a2 = C1925a.m3795a(C2169d.class);
        c0878dM3795a2.f2158b = 1;
        c0878dM3795a2.f2162f = new C1832F(22, c2169d);
        return Arrays.asList(c1925aM1706b, c0878dM3795a2.m1706b(), AbstractC0872a.m1660l(LIBRARY_NAME, "17.2.0"));
    }
}
