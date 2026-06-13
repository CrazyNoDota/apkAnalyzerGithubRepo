package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: J.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0427v extends AbstractC2085f implements InterfaceC2199l {

    /* JADX INFO: renamed from: j */
    public int f952j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0384G f953k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0427v(C0384G c0384g, InterfaceC2042d interfaceC2042d) {
        super(1, interfaceC2042d);
        this.f953k = c0384g;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        return new C0427v(this.f953k, (InterfaceC2042d) obj).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f952j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f952j = 1;
            obj = this.f953k.mo32j(this);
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
