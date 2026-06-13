package k2;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0486B extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N.e f4543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4544l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486B(N.e eVar, boolean z3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4543k = eVar;
        this.f4544l = z3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0486B c0486b = new C0486B(this.f4543k, this.f4544l, interfaceC0670d);
        c0486b.f4542j = obj;
        return c0486b;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        C0486B c0486b = (C0486B) c((N.b) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        c0486b.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        T2.a.R(obj);
        ((N.b) this.f4542j).d(this.f4543k, Boolean.valueOf(this.f4544l));
        return C0638h.f5170a;
    }
}
