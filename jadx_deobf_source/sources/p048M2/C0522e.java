package p048M2;

import p041K2.InterfaceC0464p;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0522e extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1229j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1230k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC0523f f1231l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0522e(AbstractC0523f abstractC0523f, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1231l = abstractC0523f;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0522e c0522e = new C0522e(this.f1231l, interfaceC2042d);
        c0522e.f1230k = obj;
        return c0522e;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0522e) mo885c((InterfaceC0464p) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1229j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            InterfaceC0464p interfaceC0464p = (InterfaceC0464p) this.f1230k;
            this.f1229j = 1;
            if (this.f1231l.mo972a(interfaceC0464p, this) == enumC2064a) {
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
