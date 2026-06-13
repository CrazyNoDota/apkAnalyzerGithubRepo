package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0938k;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1245L {

    /* JADX INFO: renamed from: b */
    public static final C1296t f3289b = new C1296t(1);

    /* JADX INFO: renamed from: a */
    public final Object f3290a;

    public C1245L(C1281l c1281l) {
        AbstractC1234A.m2630a(c1281l, "output");
        this.f3290a = c1281l;
        c1281l.f3370f = this;
    }

    /* JADX INFO: renamed from: a */
    public void m2652a(int i3, boolean z3) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 0);
        c1281l.m2853k0(z3 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public void m2653b(int i3, AbstractC1275i abstractC1275i) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 2);
        c1281l.m2861s0(abstractC1275i.size());
        C1273h c1273h = (C1273h) abstractC1275i;
        c1281l.m2854l0(c1273h.f3346i, c1273h.mo2803l(), c1273h.size());
    }

    /* JADX INFO: renamed from: c */
    public void m2654c(int i3, double d3) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.getClass();
        c1281l.m2857o0(Double.doubleToRawLongBits(d3), i3);
    }

    /* JADX INFO: renamed from: d */
    public void m2655d(int i3, int i4) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 0);
        c1281l.m2859q0(i4);
    }

    /* JADX INFO: renamed from: e */
    public void m2656e(int i3, int i4) throws C0938k {
        ((C1281l) this.f3290a).m2855m0(i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public void m2657f(long j3, int i3) throws C0938k {
        ((C1281l) this.f3290a).m2857o0(j3, i3);
    }

    /* JADX INFO: renamed from: g */
    public void m2658g(int i3, float f2) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.getClass();
        c1281l.m2855m0(i3, Float.floatToRawIntBits(f2));
    }

    /* JADX INFO: renamed from: h */
    public void m2659h(int i3, Object obj, InterfaceC1264c0 interfaceC1264c0) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 3);
        interfaceC1264c0.mo2718h((AbstractC1259a) obj, c1281l.f3370f);
        c1281l.m2860r0(i3, 4);
    }

    /* JADX INFO: renamed from: i */
    public void m2660i(int i3, int i4) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 0);
        c1281l.m2859q0(i4);
    }

    /* JADX INFO: renamed from: j */
    public void m2661j(long j3, int i3) throws C0938k {
        ((C1281l) this.f3290a).m2862t0(j3, i3);
    }

    /* JADX INFO: renamed from: k */
    public void m2662k(int i3, Object obj, InterfaceC1264c0 interfaceC1264c0) throws C0938k {
        AbstractC1259a abstractC1259a = (AbstractC1259a) obj;
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 2);
        c1281l.m2861s0(abstractC1259a.mo2735b(interfaceC1264c0));
        interfaceC1264c0.mo2718h(abstractC1259a, c1281l.f3370f);
    }

    /* JADX INFO: renamed from: l */
    public void m2663l(int i3, int i4) throws C0938k {
        ((C1281l) this.f3290a).m2855m0(i3, i4);
    }

    /* JADX INFO: renamed from: m */
    public void m2664m(long j3, int i3) throws C0938k {
        ((C1281l) this.f3290a).m2857o0(j3, i3);
    }

    /* JADX INFO: renamed from: n */
    public void m2665n(int i3, int i4) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 0);
        c1281l.m2861s0((i4 >> 31) ^ (i4 << 1));
    }

    /* JADX INFO: renamed from: o */
    public void m2666o(long j3, int i3) throws C0938k {
        ((C1281l) this.f3290a).m2862t0((j3 >> 63) ^ (j3 << 1), i3);
    }

    /* JADX INFO: renamed from: p */
    public void m2667p(int i3, int i4) throws C0938k {
        C1281l c1281l = (C1281l) this.f3290a;
        c1281l.m2860r0(i3, 0);
        c1281l.m2861s0(i4);
    }

    /* JADX INFO: renamed from: q */
    public void m2668q(long j3, int i3) throws C0938k {
        ((C1281l) this.f3290a).m2862t0(j3, i3);
    }

    public C1245L() {
        InterfaceC1249P interfaceC1249P;
        try {
            interfaceC1249P = (InterfaceC1249P) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC1249P = f3289b;
        }
        InterfaceC1249P[] interfaceC1249PArr = {C1296t.f3395b, interfaceC1249P};
        C1244K c1244k = new C1244K();
        c1244k.f3288a = interfaceC1249PArr;
        Charset charset = AbstractC1234A.f3270a;
        this.f3290a = c1244k;
    }
}
