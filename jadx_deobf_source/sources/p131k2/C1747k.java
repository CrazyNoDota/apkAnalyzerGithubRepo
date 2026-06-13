package p131k2;

import android.content.Context;
import java.util.List;
import p003A2.AbstractC0011i;
import p034I2.InterfaceC0372u;
import p040K1.C0448c;
import p049N.C0544g;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1747k extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f4821j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1732K f4822k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f4823l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1747k(C1732K c1732k, List list, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4822k = c1732k;
        this.f4823l = list;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1747k(this.f4822k, this.f4823l, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1747k) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4821j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            Context context = this.f4822k.f4789f;
            if (context == null) {
                AbstractC0011i.m28g("context");
                throw null;
            }
            C0448c c0448cM3647a = AbstractC1733L.m3647a(context);
            C1746j c1746j = new C1746j(this.f4823l, null);
            this.f4821j = 1;
            obj = c0448cM3647a.mo895o(new C0544g(c1746j, null), this);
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
