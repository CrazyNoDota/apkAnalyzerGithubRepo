package J;

/* JADX INFO: loaded from: classes.dex */
public final class V extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Q2.d f827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y f829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f830m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Y y2, t2.b bVar) {
        super(bVar);
        this.f829l = y2;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f828k = obj;
        this.f830m |= Integer.MIN_VALUE;
        return this.f829l.b(null, this);
    }
}
