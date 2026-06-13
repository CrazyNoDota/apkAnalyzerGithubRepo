package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p002A1.InterfaceC0002a;
import p004B.C0050c;
import p010C1.InterfaceC0117e;
import p040K1.C0447b;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p137m1.C1825g;
import p144o0.InterfaceC1908f;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.InterfaceC1926b;
import p177x1.InterfaceC2146c;
import p180y1.InterfaceC2171f;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(InterfaceC1926b interfaceC1926b) {
        return new FirebaseMessaging((C1825g) interfaceC1926b.mo3010a(C1825g.class), (InterfaceC0002a) interfaceC1926b.mo3010a(InterfaceC0002a.class), interfaceC1926b.mo3012c(C0447b.class), interfaceC1926b.mo3012c(InterfaceC2171f.class), (InterfaceC0117e) interfaceC1926b.mo3010a(InterfaceC0117e.class), (InterfaceC1908f) interfaceC1926b.mo3010a(InterfaceC1908f.class), (InterfaceC2146c) interfaceC1926b.mo3010a(InterfaceC2146c.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        C0878d c0878dM3795a = C1925a.m3795a(FirebaseMessaging.class);
        c0878dM3795a.f2159c = LIBRARY_NAME;
        c0878dM3795a.m1705a(C1932h.m3802a(C1825g.class));
        c0878dM3795a.m1705a(new C1932h(InterfaceC0002a.class, 0, 0));
        c0878dM3795a.m1705a(new C1932h(C0447b.class, 0, 1));
        c0878dM3795a.m1705a(new C1932h(InterfaceC2171f.class, 0, 1));
        c0878dM3795a.m1705a(new C1932h(InterfaceC1908f.class, 0, 0));
        c0878dM3795a.m1705a(C1932h.m3802a(InterfaceC0117e.class));
        c0878dM3795a.m1705a(C1932h.m3802a(InterfaceC2146c.class));
        c0878dM3795a.f2162f = new C0050c(5);
        if (c0878dM3795a.f2157a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        c0878dM3795a.f2157a = 1;
        return Arrays.asList(c0878dM3795a.m1706b(), AbstractC0872a.m1660l(LIBRARY_NAME, "23.4.1"));
    }
}
