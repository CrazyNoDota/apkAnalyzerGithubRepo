package p131k2;

import java.util.List;
import p034I2.InterfaceC0372u;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1749m extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f4827j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1732K f4828k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f4829l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1749m(C1732K c1732k, List list, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4828k = c1732k;
        this.f4829l = list;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1749m(this.f4828k, this.f4829l, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1749m) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4827j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f4827j = 1;
            obj = C1732K.m3631s(this.f4828k, this.f4829l, this);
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
