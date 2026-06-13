package p034I2;

import p046M0.AbstractC0511a;
import p164t2.AbstractC2085f;

/* JADX INFO: renamed from: I2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0361l extends C0340a0 implements InterfaceC0359k {
    /* JADX INFO: renamed from: U */
    public final Object m866U(AbstractC2085f abstractC2085f) throws Throwable {
        Object objM817E;
        do {
            objM817E = m817E();
            if (!(objM817E instanceof InterfaceC0326M)) {
                if (objM817E instanceof C0365n) {
                    throw ((C0365n) objM817E).f756a;
                }
                return AbstractC0374w.m880l(objM817E);
            }
        } while (m827R(objM817E) < 0);
        C0335W c0335w = new C0335W(AbstractC0511a.m1036u(abstractC2085f), this);
        c0335w.m859v();
        c0335w.m861x(new C0318E(m820I(false, true, new C0329P(1, c0335w))));
        return c0335w.m858u();
    }
}
