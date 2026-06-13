package p131k2;

import android.content.Context;
import p003A2.AbstractC0011i;
import p034I2.InterfaceC0372u;
import p040K1.C0448c;
import p049N.C0542e;
import p049N.C0544g;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1727F extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f4770j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f4771k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1732K f4772l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ double f4773m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1727F(String str, C1732K c1732k, double d3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4771k = str;
        this.f4772l = c1732k;
        this.f4773m = d3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1727F(this.f4771k, this.f4772l, this.f4773m, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1727F) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4770j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0542e c0542e = new C0542e(this.f4771k);
            Context context = this.f4772l.f4789f;
            if (context == null) {
                AbstractC0011i.m28g("context");
                throw null;
            }
            C0448c c0448cM3647a = AbstractC1733L.m3647a(context);
            C1726E c1726e = new C1726E(c0542e, this.f4773m, null);
            this.f4770j = 1;
            if (c0448cM3647a.mo895o(new C0544g(c1726e, null), this) == enumC2064a) {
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
