package p035J;

import p034I2.InterfaceC0372u;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.H */
/* JADX INFO: loaded from: classes.dex */
public final class C0385H extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f819j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0392O f820k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0385H(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f820k = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C0385H(this.f820k, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0385H) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f819j;
        C0392O c0392o = this.f820k;
        try {
            if (i3 == 0) {
                AbstractC0776a.m1422R(obj);
                if (c0392o.f850m.m389l() instanceof C0393P) {
                    return c0392o.f850m.m389l();
                }
                this.f819j = 1;
                if (c0392o.m892g(this) == enumC2064a) {
                    return enumC2064a;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0776a.m1422R(obj);
                    return (AbstractC0402Z) obj;
                }
                AbstractC0776a.m1422R(obj);
            }
            this.f819j = 2;
            obj = C0392O.m889d(c0392o, false, this);
            if (obj == enumC2064a) {
                return enumC2064a;
            }
            return (AbstractC0402Z) obj;
        } catch (Throwable th) {
            return new C0395S(th, -1);
        }
    }
}
