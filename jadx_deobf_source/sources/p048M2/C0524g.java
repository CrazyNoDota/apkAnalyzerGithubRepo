package p048M2;

import p044L2.InterfaceC0484e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0524g extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1235j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1236k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0525h f1237l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0524g(C0525h c0525h, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1237l = c0525h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0524g c0524g = new C0524g(this.f1237l, interfaceC2042d);
        c0524g.f1236k = obj;
        return c0524g;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0524g) mo885c((InterfaceC0484e) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1235j;
        C1949h c1949h = C1949h.f5410a;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            InterfaceC0484e interfaceC0484e = (InterfaceC0484e) this.f1236k;
            this.f1235j = 1;
            Object objMo384g = this.f1237l.f1238i.mo384g(interfaceC0484e, this);
            if (objMo384g != enumC2064a) {
                objMo384g = c1949h;
            }
            if (objMo384g == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        return c1949h;
    }
}
