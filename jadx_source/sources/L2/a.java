package L2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public M2.n f1063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C.k f1065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1066l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C.k kVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1065k = kVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1064j = obj;
        this.f1066l |= Integer.MIN_VALUE;
        return this.f1065k.g(null, this);
    }
}
