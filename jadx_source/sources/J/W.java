package J;

/* JADX INFO: loaded from: classes.dex */
public final class W extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Q2.d f831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y f834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f835m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Y y2, t2.b bVar) {
        super(bVar);
        this.f834l = y2;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f833k = obj;
        this.f835m |= Integer.MIN_VALUE;
        return this.f834l.c(null, this);
    }
}
