package k2;

import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0517r extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ L2.l f4631k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0517r(L2.l lVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f4631k = lVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f4629i = obj;
        this.f4630j |= Integer.MIN_VALUE;
        return this.f4631k.b(null, this);
    }
}
