package com.google.firebase.iid;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p002A1.InterfaceC0002a;
import p010C1.InterfaceC0117e;
import p040K1.C0447b;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p137m1.C1825g;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.InterfaceC1926b;
import p180y1.InterfaceC2171f;
import p183z1.C2184e;
import p183z1.C2185f;

/* JADX INFO: loaded from: classes.dex */
public final class Registrar implements ComponentRegistrar {
    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(InterfaceC1926b interfaceC1926b) {
        return new FirebaseInstanceId((C1825g) interfaceC1926b.mo3010a(C1825g.class), interfaceC1926b.mo3012c(C0447b.class), interfaceC1926b.mo3012c(InterfaceC2171f.class), (InterfaceC0117e) interfaceC1926b.mo3010a(InterfaceC0117e.class));
    }

    public static final /* synthetic */ InterfaceC0002a lambda$getComponents$1$Registrar(InterfaceC1926b interfaceC1926b) {
        return new C2185f((FirebaseInstanceId) interfaceC1926b.mo3010a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        C0878d c0878dM3795a = C1925a.m3795a(FirebaseInstanceId.class);
        c0878dM3795a.m1705a(C1932h.m3802a(C1825g.class));
        c0878dM3795a.m1705a(new C1932h(C0447b.class, 0, 1));
        c0878dM3795a.m1705a(new C1932h(InterfaceC2171f.class, 0, 1));
        c0878dM3795a.m1705a(C1932h.m3802a(InterfaceC0117e.class));
        c0878dM3795a.f2162f = C2184e.f5868g;
        if (c0878dM3795a.f2157a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        c0878dM3795a.f2157a = 1;
        C1925a c1925aM1706b = c0878dM3795a.m1706b();
        C0878d c0878dM3795a2 = C1925a.m3795a(InterfaceC0002a.class);
        c0878dM3795a2.m1705a(C1932h.m3802a(FirebaseInstanceId.class));
        c0878dM3795a2.f2162f = C2184e.f5869h;
        return Arrays.asList(c1925aM1706b, c0878dM3795a2.m1706b(), AbstractC0872a.m1660l("fire-iid", "21.1.0"));
    }
}
