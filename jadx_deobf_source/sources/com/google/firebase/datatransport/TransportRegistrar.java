package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p138m2.C1840N;
import p144o0.InterfaceC1908f;
import p148p0.C1922a;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.InterfaceC1926b;
import p156r0.C2038o;

/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1908f lambda$getComponents$0(InterfaceC1926b interfaceC1926b) {
        C2038o.m3897b((Context) interfaceC1926b.mo3010a(Context.class));
        return C2038o.m3896a().m3898c(C1922a.f5348f);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        C0878d c0878dM3795a = C1925a.m3795a(InterfaceC1908f.class);
        c0878dM3795a.f2159c = LIBRARY_NAME;
        c0878dM3795a.m1705a(C1932h.m3802a(Context.class));
        c0878dM3795a.f2162f = new C1840N(12);
        return Arrays.asList(c0878dM3795a.m1706b(), AbstractC0872a.m1660l(LIBRARY_NAME, "18.1.7"));
    }
}
