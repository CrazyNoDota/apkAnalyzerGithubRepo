package I2;

import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class P extends V {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f673k;

    public /* synthetic */ P(int i3, Object obj) {
        this.f672j = i3;
        this.f673k = obj;
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        switch (this.f672j) {
            case 0:
                o((Throwable) obj);
                break;
            default:
                o((Throwable) obj);
                break;
        }
        return C0638h.f5170a;
    }

    @Override // I2.V
    public final void o(Throwable th) {
        switch (this.f672j) {
            case 0:
                ((z2.l) this.f673k).j(th);
                break;
            default:
                Object objE = n().E();
                boolean z3 = objE instanceof C0058n;
                W w = (W) this.f673k;
                if (!z3) {
                    w.m(AbstractC0066w.l(objE));
                } else {
                    w.m(T2.a.l(((C0058n) objE).f714a));
                }
                break;
        }
    }
}
