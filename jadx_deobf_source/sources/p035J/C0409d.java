package p035J;

import java.util.List;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0409d extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f889j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f890k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f891l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0409d(List list, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f891l = list;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0409d c0409d = new C0409d(this.f891l, interfaceC2042d);
        c0409d.f890k = obj;
        return c0409d;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0409d) mo885c((C0416k) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f889j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0416k c0416k = (C0416k) this.f890k;
            this.f889j = 1;
            if (AbstractC0776a.m1431a(this.f891l, c0416k, this) == enumC2064a) {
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
