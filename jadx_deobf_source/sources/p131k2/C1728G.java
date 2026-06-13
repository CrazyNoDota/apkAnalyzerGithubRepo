package p131k2;

import p034I2.InterfaceC0372u;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1728G extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f4774j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1732K f4775k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f4776l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f4777m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1728G(C1732K c1732k, String str, String str2, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4775k = c1732k;
        this.f4776l = str;
        this.f4777m = str2;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1728G(this.f4775k, this.f4776l, this.f4777m, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1728G) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4774j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f4774j = 1;
            if (C1732K.m3630r(this.f4775k, this.f4776l, this.f4777m, this) == enumC2064a) {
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
