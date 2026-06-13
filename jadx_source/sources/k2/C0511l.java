package k2;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0511l extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N.e f4610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4611l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0511l(N.e eVar, String str, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4610k = eVar;
        this.f4611l = str;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0511l c0511l = new C0511l(this.f4610k, this.f4611l, interfaceC0670d);
        c0511l.f4609j = obj;
        return c0511l;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        C0511l c0511l = (C0511l) c((N.b) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        c0511l.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        ((N.b) this.f4609j).d(this.f4610k, this.f4611l);
        return C0638h.f5170a;
    }
}
