package p131k2;

import android.content.Context;
import p003A2.AbstractC0011i;
import p003A2.C0019q;
import p034I2.InterfaceC0372u;
import p035J.InterfaceC0413h;
import p044L2.AbstractC0497r;
import p049N.C0542e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1755s extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public C0019q f4847j;

    /* JADX INFO: renamed from: k */
    public int f4848k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f4849l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1732K f4850m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0019q f4851n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755s(String str, C1732K c1732k, C0019q c0019q, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4849l = str;
        this.f4850m = c1732k;
        this.f4851n = c0019q;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        return new C1755s(this.f4849l, this.f4850m, this.f4851n, interfaceC2042d);
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1755s) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        C0019q c0019q;
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f4848k;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0542e c0542e = new C0542e(this.f4849l);
            C1732K c1732k = this.f4850m;
            Context context = c1732k.f4789f;
            if (context == null) {
                AbstractC0011i.m28g("context");
                throw null;
            }
            C1744h c1744h = new C1744h(((InterfaceC0413h) AbstractC1733L.m3647a(context).f1015g).getData(), c0542e, c1732k, 1);
            C0019q c0019q2 = this.f4851n;
            this.f4847j = c0019q2;
            this.f4848k = 1;
            Object objM978c = AbstractC0497r.m978c(c1744h, this);
            if (objM978c == enumC2064a) {
                return enumC2064a;
            }
            c0019q = c0019q2;
            obj = objM978c;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0019q = this.f4847j;
            AbstractC0776a.m1422R(obj);
        }
        c0019q.f22f = obj;
        return C1949h.f5410a;
    }
}
