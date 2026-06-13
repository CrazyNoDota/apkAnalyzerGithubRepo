package I2;

import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class X extends V {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0 f678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Y f679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0054j f680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f681m;

    public X(a0 a0Var, Y y2, C0054j c0054j, Object obj) {
        this.f678j = a0Var;
        this.f679k = y2;
        this.f680l = c0054j;
        this.f681m = obj;
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        o((Throwable) obj);
        return C0638h.f5170a;
    }

    @Override // I2.V
    public final void o(Throwable th) {
        C0054j c0054j = this.f680l;
        a0 a0Var = this.f678j;
        a0Var.getClass();
        C0054j c0054jM = a0.M(c0054j);
        Y y2 = this.f679k;
        Object obj = this.f681m;
        if (c0054jM != null) {
            while (AbstractC0066w.e(c0054jM.f705j, false, new X(a0Var, y2, c0054jM, obj), 1) == c0.f695f) {
                c0054jM = a0.M(c0054jM);
                if (c0054jM == null) {
                }
            }
            return;
        }
        a0Var.q(a0Var.z(y2, obj));
    }
}
