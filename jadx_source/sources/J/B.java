package J;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class B extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O f742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z f743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ O f746m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f747n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(O o3, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f746m = o3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f745l = obj;
        this.f747n |= Integer.MIN_VALUE;
        return O.d(this.f746m, false, this);
    }
}
