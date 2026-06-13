package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class X extends t2.f implements z2.p {
    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new X(2, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        X x2 = (X) c((L2.e) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        x2.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        return C0638h.f5170a;
    }
}
