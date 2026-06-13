package L2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class h extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f1084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f1085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f1086m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1084k = iVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1082i = obj;
        this.f1083j |= Integer.MIN_VALUE;
        return this.f1084k.g(null, this);
    }
}
