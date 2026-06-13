package p034I2;

import p003A2.AbstractC0011i;
import p052N2.AbstractC0553a;
import p052N2.C0572t;
import p150p2.C1944c;
import p157r2.C2043e;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.AbstractC2085f;

/* JADX INFO: renamed from: I2.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0360k0 extends C0572t {

    /* JADX INFO: renamed from: j */
    public final ThreadLocal f748j;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0360k0(InterfaceC2047i interfaceC2047i, AbstractC2085f abstractC2085f) {
        C0362l0 c0362l0 = C0362l0.f749f;
        super(abstractC2085f, interfaceC2047i.mo832n(c0362l0) == null ? interfaceC2047i.mo830d(c0362l0) : interfaceC2047i);
        this.f748j = new ThreadLocal();
        InterfaceC2047i interfaceC2047i2 = abstractC2085f.f5662g;
        AbstractC0011i.m23b(interfaceC2047i2);
        if (interfaceC2047i2.mo832n(C2043e.f5624f) instanceof AbstractC0370s) {
            return;
        }
        Object objM1092m = AbstractC0553a.m1092m(interfaceC2047i, null);
        AbstractC0553a.m1086g(interfaceC2047i, objM1092m);
        m865Y(interfaceC2047i, objM1092m);
    }

    /* JADX INFO: renamed from: X */
    public final boolean m864X() {
        boolean z3 = this.threadLocalIsSet && this.f748j.get() == null;
        this.f748j.remove();
        return !z3;
    }

    /* JADX INFO: renamed from: Y */
    public final void m865Y(InterfaceC2047i interfaceC2047i, Object obj) {
        this.threadLocalIsSet = true;
        this.f748j.set(new C1944c(interfaceC2047i, obj));
    }

    @Override // p052N2.C0572t, p034I2.C0340a0
    /* JADX INFO: renamed from: r */
    public final void mo770r(Object obj) {
        if (this.threadLocalIsSet) {
            C1944c c1944c = (C1944c) this.f748j.get();
            if (c1944c != null) {
                AbstractC0553a.m1086g((InterfaceC2047i) c1944c.f5403f, c1944c.f5404g);
            }
            this.f748j.remove();
        }
        Object objM876h = AbstractC0374w.m876h(obj);
        InterfaceC2042d interfaceC2042d = this.f1323i;
        InterfaceC2047i interfaceC2047iMo809h = interfaceC2042d.mo809h();
        Object objM1092m = AbstractC0553a.m1092m(interfaceC2047iMo809h, null);
        C0360k0 c0360k0M881m = objM1092m != AbstractC0553a.f1288f ? AbstractC0374w.m881m(interfaceC2042d, interfaceC2047iMo809h, objM1092m) : null;
        try {
            this.f1323i.mo811m(objM876h);
        } finally {
            if (c0360k0M881m == null || c0360k0M881m.m864X()) {
                AbstractC0553a.m1086g(interfaceC2047iMo809h, objM1092m);
            }
        }
    }
}
