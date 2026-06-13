package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0147k;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0290t f3147b = new C0290t(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3148a;

    public L(C0283l c0283l) {
        A.a(c0283l, "output");
        this.f3148a = c0283l;
        c0283l.f3224f = this;
    }

    public void a(int i3, boolean z3) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 0);
        c0283l.k0(z3 ? (byte) 1 : (byte) 0);
    }

    public void b(int i3, AbstractC0280i abstractC0280i) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 2);
        c0283l.s0(abstractC0280i.size());
        C0279h c0279h = (C0279h) abstractC0280i;
        c0283l.l0(c0279h.f3202i, c0279h.l(), c0279h.size());
    }

    public void c(int i3, double d3) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.getClass();
        c0283l.o0(Double.doubleToRawLongBits(d3), i3);
    }

    public void d(int i3, int i4) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 0);
        c0283l.q0(i4);
    }

    public void e(int i3, int i4) throws C0147k {
        ((C0283l) this.f3148a).m0(i3, i4);
    }

    public void f(long j3, int i3) throws C0147k {
        ((C0283l) this.f3148a).o0(j3, i3);
    }

    public void g(int i3, float f2) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.getClass();
        c0283l.m0(i3, Float.floatToRawIntBits(f2));
    }

    public void h(int i3, Object obj, c0 c0Var) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 3);
        c0Var.h((AbstractC0272a) obj, c0283l.f3224f);
        c0283l.r0(i3, 4);
    }

    public void i(int i3, int i4) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 0);
        c0283l.q0(i4);
    }

    public void j(long j3, int i3) throws C0147k {
        ((C0283l) this.f3148a).t0(j3, i3);
    }

    public void k(int i3, Object obj, c0 c0Var) throws C0147k {
        AbstractC0272a abstractC0272a = (AbstractC0272a) obj;
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 2);
        c0283l.s0(abstractC0272a.b(c0Var));
        c0Var.h(abstractC0272a, c0283l.f3224f);
    }

    public void l(int i3, int i4) throws C0147k {
        ((C0283l) this.f3148a).m0(i3, i4);
    }

    public void m(long j3, int i3) throws C0147k {
        ((C0283l) this.f3148a).o0(j3, i3);
    }

    public void n(int i3, int i4) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 0);
        c0283l.s0((i4 >> 31) ^ (i4 << 1));
    }

    public void o(long j3, int i3) throws C0147k {
        ((C0283l) this.f3148a).t0((j3 >> 63) ^ (j3 << 1), i3);
    }

    public void p(int i3, int i4) throws C0147k {
        C0283l c0283l = (C0283l) this.f3148a;
        c0283l.r0(i3, 0);
        c0283l.s0(i4);
    }

    public void q(long j3, int i3) throws C0147k {
        ((C0283l) this.f3148a).t0(j3, i3);
    }

    public L() {
        P p3;
        try {
            p3 = (P) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            p3 = f3147b;
        }
        P[] pArr = {C0290t.f3248b, p3};
        K k3 = new K();
        k3.f3146a = pArr;
        Charset charset = A.f3128a;
        this.f3148a = k3;
    }
}
