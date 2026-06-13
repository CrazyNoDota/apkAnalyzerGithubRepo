package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1944c;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: J.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0380C extends AbstractC2085f implements InterfaceC2199l {

    /* JADX INFO: renamed from: j */
    public Throwable f791j;

    /* JADX INFO: renamed from: k */
    public int f792k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0392O f793l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0380C(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(1, interfaceC2042d);
        this.f793l = c0392o;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        return new C0380C(this.f793l, (InterfaceC2042d) obj).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        Throwable th;
        AbstractC0402Z c0395s;
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f792k;
        C0392O c0392o = this.f793l;
        try {
        } catch (Throwable th2) {
            C0401Y c0401yM891f = c0392o.m891f();
            this.f791j = th2;
            this.f792k = 2;
            Integer numM896a = c0401yM891f.m896a();
            if (numM896a == enumC2064a) {
                return enumC2064a;
            }
            th = th2;
            obj = numM896a;
        }
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f792k = 1;
            obj = C0392O.m890e(c0392o, true, this);
            if (obj == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = this.f791j;
                AbstractC0776a.m1422R(obj);
                c0395s = new C0395S(th, ((Number) obj).intValue());
                return new C1944c(c0395s, Boolean.TRUE);
            }
            AbstractC0776a.m1422R(obj);
        }
        c0395s = (AbstractC0402Z) obj;
        return new C1944c(c0395s, Boolean.TRUE);
    }
}
