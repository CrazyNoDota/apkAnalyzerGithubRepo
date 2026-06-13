package p113g0;

import android.app.Activity;
import p041K2.AbstractC0457i;
import p041K2.InterfaceC0464p;
import p045M.C0501b;
import p064R.ExecutorC0636d;
import p066R1.C0666m;
import p074T2.AbstractC0776a;
import p117h0.InterfaceC1390a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: g0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1371i extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f3612j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f3613k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1364b f3614l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Activity f3615m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1371i(C1364b c1364b, Activity activity, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f3614l = c1364b;
        this.f3615m = activity;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C1371i c1371i = new C1371i(this.f3614l, this.f3615m, interfaceC2042d);
        c1371i.f3613k = obj;
        return c1371i;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C1371i) mo885c((InterfaceC0464p) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f3612j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            InterfaceC0464p interfaceC0464p = (InterfaceC0464p) this.f3613k;
            C0666m c0666m = new C0666m(1, interfaceC0464p);
            C1364b c1364b = this.f3614l;
            ((InterfaceC1390a) c1364b.f3598g).mo3055b(this.f3615m, new ExecutorC0636d(), c0666m);
            C0501b c0501b = new C0501b(c1364b, 1, c0666m);
            this.f3612j = 1;
            if (AbstractC0457i.m958b(interfaceC0464p, c0501b, this) == enumC2064a) {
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
