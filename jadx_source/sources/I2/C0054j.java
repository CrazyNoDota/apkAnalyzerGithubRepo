package I2;

import p2.C0638h;

/* JADX INFO: renamed from: I2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0054j extends T implements InterfaceC0053i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0 f705j;

    public C0054j(a0 a0Var) {
        this.f705j = a0Var;
    }

    @Override // I2.InterfaceC0053i
    public final boolean e(Throwable th) {
        return n().w(th);
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        o((Throwable) obj);
        return C0638h.f5170a;
    }

    @Override // I2.V
    public final void o(Throwable th) {
        this.f705j.s(n());
    }
}
