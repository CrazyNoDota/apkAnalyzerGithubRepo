package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0420o extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f932j;

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0420o c0420o = new C0420o(2, interfaceC2042d);
        c0420o.f932j = obj;
        return c0420o;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0420o) mo885c((AbstractC0402Z) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        AbstractC0776a.m1422R(obj);
        return Boolean.valueOf(!(((AbstractC0402Z) this.f932j) instanceof C0393P));
    }
}
