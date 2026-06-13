package p041K2;

import p003A2.AbstractC0010h;
import p003A2.AbstractC0020r;
import p028H0.C0248b;
import p034I2.InterfaceC0364m0;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: K2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0461m extends C0450b {

    /* JADX INFO: renamed from: q */
    public final int f1058q;

    public C0461m(int i3, int i4, InterfaceC2199l interfaceC2199l) {
        super(i3, interfaceC2199l);
        this.f1058q = i4;
        if (i4 != 1) {
            if (i3 < 1) {
                throw new IllegalArgumentException(AbstractC0010h.m14i(i3, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC0020r.m34a(C0450b.class).m4b() + " instead").toString());
        }
    }

    /* JADX INFO: renamed from: D */
    public final Object m966D(Object obj, boolean z3) {
        C0458j c0458j;
        InterfaceC2199l interfaceC2199l;
        C0248b c0248bM1080a;
        C1949h c1949h = C1949h.f5410a;
        if (this.f1058q == 3) {
            Object objMo940i = super.mo940i(obj);
            if (!(objMo940i instanceof C0456h) || (objMo940i instanceof C0455g)) {
                return objMo940i;
            }
            if (!z3 || (interfaceC2199l = this.f1029g) == null || (c0248bM1080a = AbstractC0553a.m1080a(interfaceC2199l, obj, null)) == null) {
                return c1949h;
            }
            throw c0248bM1080a;
        }
        Object obj2 = AbstractC0452d.f1034d;
        C0458j c0458j2 = (C0458j) C0450b.f1023l.get(this);
        while (true) {
            long andIncrement = C0450b.f1019h.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zM948r = m948r(andIncrement, false);
            int i3 = AbstractC0452d.f1032b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            if (c0458j2.f1325h != j5) {
                C0458j c0458jM927b = C0450b.m927b(this, j5, c0458j2);
                if (c0458jM927b != null) {
                    c0458j = c0458jM927b;
                } else if (zM948r) {
                    return new C0455g(m946o());
                }
            } else {
                c0458j = c0458j2;
            }
            int iM929d = C0450b.m929d(this, c0458j, i4, obj, j3, obj2, zM948r);
            if (iM929d == 0) {
                c0458j.m1094a();
                return c1949h;
            }
            if (iM929d == 1) {
                return c1949h;
            }
            if (iM929d == 2) {
                if (zM948r) {
                    c0458j.m1115h();
                    return new C0455g(m946o());
                }
                InterfaceC0364m0 interfaceC0364m0 = obj2 instanceof InterfaceC0364m0 ? (InterfaceC0364m0) obj2 : null;
                if (interfaceC0364m0 != null) {
                    interfaceC0364m0.mo850a(c0458j, i4 + i3);
                }
                m939h((c0458j.f1325h * j4) + ((long) i4));
                return c1949h;
            }
            if (iM929d == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM929d == 4) {
                if (j3 < C0450b.f1020i.get(this)) {
                    c0458j.m1094a();
                }
                return new C0455g(m946o());
            }
            if (iM929d == 5) {
                c0458j.m1094a();
            }
            c0458j2 = c0458j;
        }
    }

    @Override // p041K2.C0450b, p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: i */
    public final Object mo940i(Object obj) {
        return m966D(obj, false);
    }

    @Override // p041K2.C0450b, p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: l */
    public final Object mo943l(Object obj, InterfaceC2042d interfaceC2042d) throws Throwable {
        C0248b c0248bM1080a;
        if (!(m966D(obj, true) instanceof C0455g)) {
            return C1949h.f5410a;
        }
        InterfaceC2199l interfaceC2199l = this.f1029g;
        if (interfaceC2199l == null || (c0248bM1080a = AbstractC0553a.m1080a(interfaceC2199l, obj, null)) == null) {
            throw m946o();
        }
        AbstractC0511a.m1023a(c0248bM1080a, m946o());
        throw c0248bM1080a;
    }

    @Override // p041K2.C0450b
    /* JADX INFO: renamed from: t */
    public final boolean mo950t() {
        return this.f1058q == 2;
    }
}
