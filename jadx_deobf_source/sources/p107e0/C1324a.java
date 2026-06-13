package p107e0;

import p034I2.InterfaceC0372u;
import p035J.C0430y;
import p044L2.InterfaceC0483d;
import p066R1.C0666m;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: e0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1324a extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f3476j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC0483d f3477k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0666m f3478l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1324a(InterfaceC0483d interfaceC0483d, C0666m c0666m, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f3477k = interfaceC0483d;
        this.f3478l = c0666m;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1324a(this.f3477k, this.f3478l, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1324a) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f3476j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0430y c0430y = new C0430y(2, this.f3478l);
            this.f3476j = 1;
            if (this.f3477k.mo384g(c0430y, this) == enumC2064a) {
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
