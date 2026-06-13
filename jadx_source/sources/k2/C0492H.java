package k2;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0492H extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N.e f4565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f4566l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0492H(N.e eVar, long j3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4565k = eVar;
        this.f4566l = j3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0492H c0492h = new C0492H(this.f4565k, this.f4566l, interfaceC0670d);
        c0492h.f4564j = obj;
        return c0492h;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        C0492H c0492h = (C0492H) c((N.b) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        c0492h.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        ((N.b) this.f4564j).d(this.f4565k, new Long(this.f4566l));
        return C0638h.f5170a;
    }
}
