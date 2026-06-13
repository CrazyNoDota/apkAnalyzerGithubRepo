package k2;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0489E extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4553j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N.e f4554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ double f4555l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0489E(N.e eVar, double d3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4554k = eVar;
        this.f4555l = d3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0489E c0489e = new C0489E(this.f4554k, this.f4555l, interfaceC0670d);
        c0489e.f4553j = obj;
        return c0489e;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        C0489E c0489e = (C0489E) c((N.b) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        c0489e.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        ((N.b) this.f4553j).d(this.f4554k, new Double(this.f4555l));
        return C0638h.f5170a;
    }
}
