package p035J;

import p044L2.InterfaceC0484e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0419n extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f930j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0392O f931k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0419n(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f931k = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C0419n(this.f931k, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0419n) mo885c((InterfaceC0484e) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f930j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f930j = 1;
            if (C0392O.m888c(this.f931k, this) == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        return C1949h.f5410a;
    }
}
