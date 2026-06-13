package J;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0087s f897k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0087s c0087s, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f897k = c0087s;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f895i = obj;
        this.f896j |= Integer.MIN_VALUE;
        return this.f897k.b(null, this);
    }
}
