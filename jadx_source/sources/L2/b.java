package L2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K2.p f1067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f1069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1070l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, t2.b bVar) {
        super(bVar);
        this.f1069k = cVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1068j = obj;
        this.f1070l |= Integer.MIN_VALUE;
        return this.f1069k.a(null, this);
    }
}
