package p048M2;

import p044L2.InterfaceC0484e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0537t extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1255j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1256k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC0484e f1257l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0537t(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1257l = interfaceC0484e;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0537t c0537t = new C0537t(this.f1257l, interfaceC2042d);
        c0537t.f1256k = obj;
        return c0537t;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0537t) mo885c(obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1255j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            Object obj2 = this.f1256k;
            this.f1255j = 1;
            if (this.f1257l.mo903b(obj2, this) == enumC2064a) {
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
