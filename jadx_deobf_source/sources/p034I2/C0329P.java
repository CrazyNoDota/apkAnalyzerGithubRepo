package p034I2;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.P */
/* JADX INFO: loaded from: classes.dex */
public final class C0329P extends AbstractC0334V {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f712j;

    /* JADX INFO: renamed from: k */
    public final Object f713k;

    public /* synthetic */ C0329P(int i3, Object obj) {
        this.f712j = i3;
        this.f713k = obj;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo32j(Object obj) {
        switch (this.f712j) {
            case 0:
                mo789o((Throwable) obj);
                break;
            default:
                mo789o((Throwable) obj);
                break;
        }
        return C1949h.f5410a;
    }

    @Override // p034I2.AbstractC0334V
    /* JADX INFO: renamed from: o */
    public final void mo789o(Throwable th) {
        switch (this.f712j) {
            case 0:
                ((InterfaceC2199l) this.f713k).mo32j(th);
                break;
            default:
                Object objM817E = m794n().m817E();
                boolean z3 = objM817E instanceof C0365n;
                C0335W c0335w = (C0335W) this.f713k;
                if (!z3) {
                    c0335w.mo811m(AbstractC0374w.m880l(objM817E));
                } else {
                    c0335w.mo811m(AbstractC0776a.m1445l(((C0365n) objM817E).f756a));
                }
                break;
        }
    }
}
