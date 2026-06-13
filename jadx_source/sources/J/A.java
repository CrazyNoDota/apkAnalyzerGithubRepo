package J;

/* JADX INFO: loaded from: classes.dex */
public final class A extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O f737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f741m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(O o3, t2.b bVar) {
        super(bVar);
        this.f740l = o3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f739k = obj;
        this.f741m |= Integer.MIN_VALUE;
        return this.f740l.g(this);
    }
}
