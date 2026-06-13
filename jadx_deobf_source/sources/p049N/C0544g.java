package p049N;

import java.util.LinkedHashMap;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: N.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0544g extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1267j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1268k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC2085f f1269l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0544g(InterfaceC2203p interfaceC2203p, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1269l = (AbstractC2085f) interfaceC2203p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0544g c0544g = new C0544g(this.f1269l, interfaceC2042d);
        c0544g.f1268k = obj;
        return c0544g;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0544g) mo885c((C0539b) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1267j;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0539b c0539b = (C0539b) this.f1268k;
            AbstractC0776a.m1422R(obj);
            return c0539b;
        }
        AbstractC0776a.m1422R(obj);
        C0539b c0539b2 = new C0539b(new LinkedHashMap(((C0539b) this.f1268k).m1070a()), false);
        this.f1268k = c0539b2;
        this.f1267j = 1;
        return this.f1269l.mo664i(c0539b2, this) == enumC2064a ? enumC2064a : c0539b2;
    }
}
