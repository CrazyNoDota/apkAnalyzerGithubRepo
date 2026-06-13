package k2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class t extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0514o f4639k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C0514o c0514o, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f4639k = c0514o;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f4637i = obj;
        this.f4638j |= Integer.MIN_VALUE;
        return this.f4639k.b(null, this);
    }
}
