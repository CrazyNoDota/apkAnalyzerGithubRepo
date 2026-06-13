package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: J.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0084o extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f889j;

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0084o c0084o = new C0084o(2, interfaceC0670d);
        c0084o.f889j = obj;
        return c0084o;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0084o) c((Z) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        return Boolean.valueOf(!(((Z) this.f889j) instanceof P));
    }
}
