package p035J;

import p044L2.InterfaceC0484e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.X */
/* JADX INFO: loaded from: classes.dex */
public final class C0400X extends AbstractC2085f implements InterfaceC2203p {
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C0400X(2, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws Throwable {
        C0400X c0400x = (C0400X) mo885c((InterfaceC0484e) obj, (InterfaceC2042d) obj2);
        C1949h c1949h = C1949h.f5410a;
        c0400x.mo884l(c1949h);
        return c1949h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        AbstractC0776a.m1422R(obj);
        return C1949h.f5410a;
    }
}
