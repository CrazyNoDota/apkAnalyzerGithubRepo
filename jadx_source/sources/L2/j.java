package L2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class j extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z1.g f1091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z1.g f1092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f1093m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public M2.n f1094n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z1.g gVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1091k = gVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1089i = obj;
        this.f1090j |= Integer.MIN_VALUE;
        return this.f1091k.g(null, this);
    }
}
