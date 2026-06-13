package J;

/* JADX INFO: loaded from: classes.dex */
public final class T extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I1.C f818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Q2.a f819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f820k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I1.C f821l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f822m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(I1.C c3, t2.b bVar) {
        super(bVar);
        this.f821l = c3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f820k = obj;
        this.f822m |= Integer.MIN_VALUE;
        return this.f821l.n(this);
    }
}
