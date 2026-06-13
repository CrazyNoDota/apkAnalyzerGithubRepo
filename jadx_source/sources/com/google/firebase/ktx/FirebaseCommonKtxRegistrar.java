package com.google.firebase.ktx;

import H1.a;
import I2.AbstractC0062s;
import a2.C0125d;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import o1.InterfaceC0625a;
import o1.b;
import o1.c;
import o1.d;
import p1.C0630a;
import p1.h;
import p1.p;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        C0125d c0125dB = C0630a.b(new p(InterfaceC0625a.class, AbstractC0062s.class));
        c0125dB.a(new h(new p(InterfaceC0625a.class, Executor.class), 1, 0));
        c0125dB.f2062f = a.f457g;
        C0630a c0630aB = c0125dB.b();
        C0125d c0125dB2 = C0630a.b(new p(c.class, AbstractC0062s.class));
        c0125dB2.a(new h(new p(c.class, Executor.class), 1, 0));
        c0125dB2.f2062f = a.f458h;
        C0630a c0630aB2 = c0125dB2.b();
        C0125d c0125dB3 = C0630a.b(new p(b.class, AbstractC0062s.class));
        c0125dB3.a(new h(new p(b.class, Executor.class), 1, 0));
        c0125dB3.f2062f = a.f459i;
        C0630a c0630aB3 = c0125dB3.b();
        C0125d c0125dB4 = C0630a.b(new p(d.class, AbstractC0062s.class));
        c0125dB4.a(new h(new p(d.class, Executor.class), 1, 0));
        c0125dB4.f2062f = a.f460j;
        return AbstractC0646e.N(c0630aB, c0630aB2, c0630aB3, c0125dB4.b());
    }
}
