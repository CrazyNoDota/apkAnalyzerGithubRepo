package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: J.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0085p extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f891k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0085p(Z z3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f891k = z3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0085p c0085p = new C0085p(this.f891k, interfaceC0670d);
        c0085p.f890j = obj;
        return c0085p;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0085p) c((Z) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        Z z3 = (Z) this.f890j;
        return Boolean.valueOf((z3 instanceof C0072c) && z3.f839a <= this.f891k.f839a);
    }
}
