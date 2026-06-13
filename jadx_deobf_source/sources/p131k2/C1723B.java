package p131k2;

import p049N.C0539b;
import p049N.C0542e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1723B extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f4756j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0542e f4757k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f4758l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723B(C0542e c0542e, boolean z3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4757k = c0542e;
        this.f4758l = z3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C1723B c1723b = new C1723B(this.f4757k, this.f4758l, interfaceC2042d);
        c1723b.f4756j = obj;
        return c1723b;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws Throwable {
        C1723B c1723b = (C1723B) mo885c((C0539b) obj, (InterfaceC2042d) obj2);
        C1949h c1949h = C1949h.f5410a;
        c1723b.mo884l(c1949h);
        return c1949h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        AbstractC0776a.m1422R(obj);
        ((C0539b) this.f4756j).m1073d(this.f4757k, Boolean.valueOf(this.f4758l));
        return C1949h.f5410a;
    }
}
