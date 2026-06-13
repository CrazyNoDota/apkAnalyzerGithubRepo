package k2;

import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0513n extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0514o f4617k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0513n(C0514o c0514o, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f4617k = c0514o;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f4615i = obj;
        this.f4616j |= Integer.MIN_VALUE;
        return this.f4617k.b(null, this);
    }
}
