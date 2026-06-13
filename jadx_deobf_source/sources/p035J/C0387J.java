package p035J;

import java.util.concurrent.atomic.AtomicInteger;
import p008C.C0087k;
import p033I1.C0271C;
import p034I2.AbstractC0374w;
import p034I2.C0361l;
import p034I2.InterfaceC0372u;
import p041K2.C0450b;
import p041K2.C0455g;
import p041K2.C0456h;
import p041K2.C0460l;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.J */
/* JADX INFO: loaded from: classes.dex */
public final class C0387J extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f824j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f825k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0392O f826l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC2085f f827m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0387J(C0392O c0392o, InterfaceC2203p interfaceC2203p, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f826l = c0392o;
        this.f827m = (AbstractC2085f) interfaceC2203p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0387J c0387j = new C0387J(this.f826l, this.f827m, interfaceC2042d);
        c0387j.f825k = obj;
        return c0387j;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0387J) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f824j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            InterfaceC0372u interfaceC0372u = (InterfaceC0372u) this.f825k;
            C0361l c0361l = new C0361l(true);
            c0361l.m819H(null);
            C0392O c0392o = this.f826l;
            C0394Q c0394q = new C0394Q(this.f827m, c0361l, c0392o.f850m.m389l(), interfaceC0372u.mo810j());
            C0271C c0271c = c0392o.f854q;
            Object objMo940i = ((C0450b) c0271c.f548h).mo940i(c0394q);
            if (objMo940i instanceof C0455g) {
                C0455g c0455g = objMo940i instanceof C0455g ? (C0455g) objMo940i : null;
                Throwable th = c0455g != null ? c0455g.f1053a : null;
                if (th == null) {
                    throw new C0460l("Channel was closed normally");
                }
                throw th;
            }
            if (objMo940i instanceof C0456h) {
                throw new IllegalStateException("Check failed.");
            }
            if (((AtomicInteger) ((C0087k) c0271c.f549i).f107g).getAndIncrement() == 0) {
                AbstractC0374w.m875g((InterfaceC0372u) c0271c.f546f, new C0397U(c0271c, null));
            }
            this.f824j = 1;
            obj = c0361l.m866U(this);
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
