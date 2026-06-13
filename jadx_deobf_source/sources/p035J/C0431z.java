package p035J;

import p034I2.C0361l;
import p034I2.InterfaceC0372u;
import p044L2.InterfaceC0483d;
import p048M2.AbstractC0529l;
import p048M2.C0525h;
import p048M2.InterfaceC0527j;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.C2048j;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0431z extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f967j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0392O f968k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0431z(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f968k = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C0431z(this.f968k, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0431z) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f967j;
        C1949h c1949h = C1949h.f5410a;
        C0392O c0392o = this.f968k;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f967j = 1;
            Object objM866U = ((C0361l) c0392o.f851n.f547g).m866U(this);
            if (objM866U != enumC2064a) {
                objM866U = c1949h;
            }
            if (objM866U == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    AbstractC0776a.m1422R(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        InterfaceC0483d interfaceC0483d = c0392o.m891f().f881c;
        InterfaceC0483d interfaceC0483dM1066a = interfaceC0483d instanceof InterfaceC0527j ? AbstractC0529l.m1066a((InterfaceC0527j) interfaceC0483d, null, 0, 2, 1) : new C0525h(interfaceC0483d, C2048j.f5625f, 0, 2);
        C0430y c0430y = new C0430y(0, c0392o);
        this.f967j = 2;
        return interfaceC0483dM1066a.mo384g(c0430y, this) == enumC2064a ? enumC2064a : c1949h;
    }
}
