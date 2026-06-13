package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.L */
/* JADX INFO: loaded from: classes.dex */
public final class C0389L extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f829j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f830k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0392O f831l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0389L(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f831l = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0389L c0389l = new C0389L(this.f831l, interfaceC2042d);
        c0389l.f830k = obj;
        return c0389l;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0389L) mo885c((C0394Q) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f829j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0394Q c0394q = (C0394Q) this.f830k;
            this.f829j = 1;
            if (C0392O.m887b(this.f831l, c0394q, this) == enumC2064a) {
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
