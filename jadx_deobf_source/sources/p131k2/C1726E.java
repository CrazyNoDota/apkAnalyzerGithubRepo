package p131k2;

import p049N.C0539b;
import p049N.C0542e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1726E extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f4767j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0542e f4768k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ double f4769l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1726E(C0542e c0542e, double d3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4768k = c0542e;
        this.f4769l = d3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C1726E c1726e = new C1726E(this.f4768k, this.f4769l, interfaceC2042d);
        c1726e.f4767j = obj;
        return c1726e;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws Throwable {
        C1726E c1726e = (C1726E) mo885c((C0539b) obj, (InterfaceC2042d) obj2);
        C1949h c1949h = C1949h.f5410a;
        c1726e.mo884l(c1949h);
        return c1949h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        AbstractC0776a.m1422R(obj);
        ((C0539b) this.f4767j).m1073d(this.f4768k, new Double(this.f4769l));
        return C1949h.f5410a;
    }
}
