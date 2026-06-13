package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.E */
/* JADX INFO: loaded from: classes.dex */
public final class C0897E {

    /* JADX INFO: renamed from: b */
    public static final C0954s f2514b = new C0954s(1);

    /* JADX INFO: renamed from: a */
    public final Object f2515a;

    public C0897E(C0940l c0940l) {
        AbstractC0959x.m2108a(c0940l, "output");
        this.f2515a = c0940l;
        c0940l.f2624a = this;
    }

    /* JADX INFO: renamed from: a */
    public void m1801a(int i3, boolean z3) {
        ((C0940l) this.f2515a).m2078o1(i3, z3);
    }

    /* JADX INFO: renamed from: b */
    public void m1802b(int i3, C0930g c0930g) {
        ((C0940l) this.f2515a).m2079p1(i3, c0930g);
    }

    /* JADX INFO: renamed from: c */
    public void m1803c(int i3, double d3) {
        C0940l c0940l = (C0940l) this.f2515a;
        c0940l.getClass();
        c0940l.m2083t1(Double.doubleToRawLongBits(d3), i3);
    }

    /* JADX INFO: renamed from: d */
    public void m1804d(int i3, int i4) {
        ((C0940l) this.f2515a).m2085v1(i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public void m1805e(int i3, int i4) {
        ((C0940l) this.f2515a).m2081r1(i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public void m1806f(long j3, int i3) {
        ((C0940l) this.f2515a).m2083t1(j3, i3);
    }

    /* JADX INFO: renamed from: g */
    public void m1807g(int i3, float f2) {
        C0940l c0940l = (C0940l) this.f2515a;
        c0940l.getClass();
        c0940l.m2081r1(i3, Float.floatToRawIntBits(f2));
    }

    /* JADX INFO: renamed from: h */
    public void m1808h(int i3, Object obj, InterfaceC0913V interfaceC0913V) {
        C0940l c0940l = (C0940l) this.f2515a;
        c0940l.m2089z1(i3, 3);
        interfaceC0913V.mo1850f((AbstractC0918a) obj, c0940l.f2624a);
        c0940l.m2089z1(i3, 4);
    }

    /* JADX INFO: renamed from: i */
    public void m1809i(int i3, int i4) {
        ((C0940l) this.f2515a).m2085v1(i3, i4);
    }

    /* JADX INFO: renamed from: j */
    public void m1810j(long j3, int i3) {
        ((C0940l) this.f2515a).m2067C1(j3, i3);
    }

    /* JADX INFO: renamed from: k */
    public void m1811k(int i3, Object obj, InterfaceC0913V interfaceC0913V) {
        C0940l c0940l = (C0940l) this.f2515a;
        AbstractC0918a abstractC0918a = (AbstractC0918a) obj;
        c0940l.m2089z1(i3, 2);
        c0940l.m2066B1(abstractC0918a.mo1929a(interfaceC0913V));
        interfaceC0913V.mo1850f(abstractC0918a, c0940l.f2624a);
    }

    /* JADX INFO: renamed from: l */
    public void m1812l(int i3, int i4) {
        ((C0940l) this.f2515a).m2081r1(i3, i4);
    }

    /* JADX INFO: renamed from: m */
    public void m1813m(long j3, int i3) {
        ((C0940l) this.f2515a).m2083t1(j3, i3);
    }

    /* JADX INFO: renamed from: n */
    public void m1814n(int i3, int i4) {
        ((C0940l) this.f2515a).m2065A1(i3, (i4 >> 31) ^ (i4 << 1));
    }

    /* JADX INFO: renamed from: o */
    public void m1815o(long j3, int i3) {
        ((C0940l) this.f2515a).m2067C1((j3 >> 63) ^ (j3 << 1), i3);
    }

    /* JADX INFO: renamed from: p */
    public void m1816p(int i3, int i4) {
        ((C0940l) this.f2515a).m2065A1(i3, i4);
    }

    /* JADX INFO: renamed from: q */
    public void m1817q(long j3, int i3) {
        ((C0940l) this.f2515a).m2067C1(j3, i3);
    }

    public C0897E() {
        C0910S c0910s = C0910S.f2545c;
        InterfaceC0903K interfaceC0903K = f2514b;
        try {
            interfaceC0903K = (InterfaceC0903K) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
        }
        InterfaceC0903K[] interfaceC0903KArr = {C0954s.f2659b, interfaceC0903K};
        C0896D c0896d = new C0896D();
        c0896d.f2513a = interfaceC0903KArr;
        Charset charset = AbstractC0959x.f2663a;
        this.f2515a = c0896d;
    }
}
