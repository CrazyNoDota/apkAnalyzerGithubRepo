package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0421p extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f933j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC0402Z f934k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0421p(AbstractC0402Z abstractC0402Z, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f934k = abstractC0402Z;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0421p c0421p = new C0421p(this.f934k, interfaceC2042d);
        c0421p.f933j = obj;
        return c0421p;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0421p) mo885c((AbstractC0402Z) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        AbstractC0776a.m1422R(obj);
        AbstractC0402Z abstractC0402Z = (AbstractC0402Z) this.f933j;
        return Boolean.valueOf((abstractC0402Z instanceof C0407c) && abstractC0402Z.f882a <= this.f934k.f882a);
    }
}
