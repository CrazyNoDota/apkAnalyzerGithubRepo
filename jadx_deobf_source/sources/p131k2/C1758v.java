package p131k2;

import java.util.List;
import p034I2.InterfaceC0372u;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1758v extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f4860j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1732K f4861k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f4862l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1758v(C1732K c1732k, List list, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4861k = c1732k;
        this.f4862l = list;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1758v(this.f4861k, this.f4862l, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1758v) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4860j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f4860j = 1;
            obj = C1732K.m3631s(this.f4861k, this.f4862l, this);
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
