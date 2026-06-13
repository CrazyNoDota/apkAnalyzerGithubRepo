package p035J;

import p042L.C0469b;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2081b;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2204q;

/* JADX INFO: renamed from: J.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0422q extends AbstractC2085f implements InterfaceC2204q {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f935j = 1;

    /* JADX INFO: renamed from: k */
    public int f936k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f937l;

    public /* synthetic */ C0422q(int i3, InterfaceC2042d interfaceC2042d) {
        super(i3, interfaceC2042d);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        switch (this.f935j) {
            case 0:
                EnumC2064a enumC2064a = EnumC2064a.f5641f;
                int i3 = this.f936k;
                if (i3 == 0) {
                    AbstractC0776a.m1422R(obj);
                    this.f936k = 1;
                    if (C0392O.m886a((C0392O) this.f937l, this) == enumC2064a) {
                        return enumC2064a;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0776a.m1422R(obj);
                }
                return C1949h.f5410a;
            default:
                EnumC2064a enumC2064a2 = EnumC2064a.f5641f;
                int i4 = this.f936k;
                if (i4 == 0) {
                    AbstractC0776a.m1422R(obj);
                    C0469b c0469b = (C0469b) this.f937l;
                    this.f936k = 1;
                    c0469b.getClass();
                    obj = C0469b.m968a(c0469b, this);
                    if (obj == enumC2064a2) {
                        return enumC2064a2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0776a.m1422R(obj);
                }
                return obj;
        }
    }

    /* JADX INFO: renamed from: p */
    public final Object m902p(Object obj, Object obj2, AbstractC2081b abstractC2081b) {
        switch (this.f935j) {
            case 0:
                return new C0422q((C0392O) this.f937l, abstractC2081b).mo884l(C1949h.f5410a);
            default:
                ((Boolean) obj2).getClass();
                C0422q c0422q = new C0422q(3, abstractC2081b);
                c0422q.f937l = (C0469b) obj;
                return c0422q.mo884l(C1949h.f5410a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422q(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(3, interfaceC2042d);
        this.f937l = c0392o;
    }
}
