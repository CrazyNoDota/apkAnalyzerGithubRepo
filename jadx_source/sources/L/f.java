package L;

/* JADX INFO: loaded from: classes.dex */
public final class f extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f1034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f1035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f1037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f1038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1039n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, t2.b bVar) {
        super(bVar);
        this.f1038m = hVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1037l = obj;
        this.f1039n |= Integer.MIN_VALUE;
        return this.f1038m.a(null, this);
    }
}
