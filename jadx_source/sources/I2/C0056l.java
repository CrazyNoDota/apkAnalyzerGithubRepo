package I2;

/* JADX INFO: renamed from: I2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056l extends a0 implements InterfaceC0055k {
    public final Object U(t2.f fVar) throws Throwable {
        Object objE;
        do {
            objE = E();
            if (!(objE instanceof M)) {
                if (objE instanceof C0058n) {
                    throw ((C0058n) objE).f714a;
                }
                return AbstractC0066w.l(objE);
            }
        } while (R(objE) < 0);
        W w = new W(M0.a.u(fVar), this);
        w.v();
        w.x(new E(I(false, true, new P(1, w))));
        return w.u();
    }
}
