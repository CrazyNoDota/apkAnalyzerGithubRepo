package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0154s f2396b = new C0154s(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2397a;

    public E(C0148l c0148l) {
        AbstractC0159x.a(c0148l, "output");
        this.f2397a = c0148l;
        c0148l.f2500a = this;
    }

    public void a(int i3, boolean z3) {
        ((C0148l) this.f2397a).o1(i3, z3);
    }

    public void b(int i3, C0143g c0143g) {
        ((C0148l) this.f2397a).p1(i3, c0143g);
    }

    public void c(int i3, double d3) {
        C0148l c0148l = (C0148l) this.f2397a;
        c0148l.getClass();
        c0148l.t1(Double.doubleToRawLongBits(d3), i3);
    }

    public void d(int i3, int i4) {
        ((C0148l) this.f2397a).v1(i3, i4);
    }

    public void e(int i3, int i4) {
        ((C0148l) this.f2397a).r1(i3, i4);
    }

    public void f(long j3, int i3) {
        ((C0148l) this.f2397a).t1(j3, i3);
    }

    public void g(int i3, float f2) {
        C0148l c0148l = (C0148l) this.f2397a;
        c0148l.getClass();
        c0148l.r1(i3, Float.floatToRawIntBits(f2));
    }

    public void h(int i3, Object obj, V v3) {
        C0148l c0148l = (C0148l) this.f2397a;
        c0148l.z1(i3, 3);
        v3.f((AbstractC0137a) obj, c0148l.f2500a);
        c0148l.z1(i3, 4);
    }

    public void i(int i3, int i4) {
        ((C0148l) this.f2397a).v1(i3, i4);
    }

    public void j(long j3, int i3) {
        ((C0148l) this.f2397a).C1(j3, i3);
    }

    public void k(int i3, Object obj, V v3) {
        C0148l c0148l = (C0148l) this.f2397a;
        AbstractC0137a abstractC0137a = (AbstractC0137a) obj;
        c0148l.z1(i3, 2);
        c0148l.B1(abstractC0137a.a(v3));
        v3.f(abstractC0137a, c0148l.f2500a);
    }

    public void l(int i3, int i4) {
        ((C0148l) this.f2397a).r1(i3, i4);
    }

    public void m(long j3, int i3) {
        ((C0148l) this.f2397a).t1(j3, i3);
    }

    public void n(int i3, int i4) {
        ((C0148l) this.f2397a).A1(i3, (i4 >> 31) ^ (i4 << 1));
    }

    public void o(long j3, int i3) {
        ((C0148l) this.f2397a).C1((j3 >> 63) ^ (j3 << 1), i3);
    }

    public void p(int i3, int i4) {
        ((C0148l) this.f2397a).A1(i3, i4);
    }

    public void q(long j3, int i3) {
        ((C0148l) this.f2397a).C1(j3, i3);
    }

    public E() {
        S s3 = S.f2426c;
        K k3 = f2396b;
        try {
            k3 = (K) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
        }
        K[] kArr = {C0154s.f2534b, k3};
        D d3 = new D();
        d3.f2395a = kArr;
        Charset charset = AbstractC0159x.f2538a;
        this.f2397a = d3;
    }
}
