package p034I2;

import p150p2.C1949h;

/* JADX INFO: renamed from: I2.X */
/* JADX INFO: loaded from: classes.dex */
public final class C0336X extends AbstractC0334V {

    /* JADX INFO: renamed from: j */
    public final C0340a0 f718j;

    /* JADX INFO: renamed from: k */
    public final C0337Y f719k;

    /* JADX INFO: renamed from: l */
    public final C0357j f720l;

    /* JADX INFO: renamed from: m */
    public final Object f721m;

    public C0336X(C0340a0 c0340a0, C0337Y c0337y, C0357j c0357j, Object obj) {
        this.f718j = c0340a0;
        this.f719k = c0337y;
        this.f720l = c0357j;
        this.f721m = obj;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo32j(Object obj) {
        mo789o((Throwable) obj);
        return C1949h.f5410a;
    }

    @Override // p034I2.AbstractC0334V
    /* JADX INFO: renamed from: o */
    public final void mo789o(Throwable th) {
        C0357j c0357j = this.f720l;
        C0340a0 c0340a0 = this.f718j;
        c0340a0.getClass();
        C0357j c0357jM813M = C0340a0.m813M(c0357j);
        C0337Y c0337y = this.f719k;
        Object obj = this.f721m;
        if (c0357jM813M != null) {
            while (AbstractC0374w.m873e(c0357jM813M.f746j, false, new C0336X(c0340a0, c0337y, c0357jM813M, obj), 1) == C0344c0.f736f) {
                c0357jM813M = C0340a0.m813M(c0357jM813M);
                if (c0357jM813M == null) {
                }
            }
            return;
        }
        c0340a0.mo769q(c0340a0.m840z(c0337y, obj));
    }
}
