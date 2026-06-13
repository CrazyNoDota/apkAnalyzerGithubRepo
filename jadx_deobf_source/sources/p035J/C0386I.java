package p035J;

import p034I2.InterfaceC0372u;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0386I extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f821j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC2085f f822k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0407c f823l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0386I(InterfaceC2203p interfaceC2203p, C0407c c0407c, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f822k = (AbstractC2085f) interfaceC2203p;
        this.f823l = c0407c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C0386I(this.f822k, this.f823l, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0386I) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f821j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            Object obj2 = this.f823l.f885b;
            this.f821j = 1;
            obj = this.f822k.mo664i(obj2, this);
            if (obj == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        return obj;
    }
}
