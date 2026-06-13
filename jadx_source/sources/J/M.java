package J;

/* JADX INFO: loaded from: classes.dex */
public final class M extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public A2.o f789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f792l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(O o3, t2.b bVar) {
        super(bVar);
        this.f791k = o3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f790j = obj;
        this.f792l |= Integer.MIN_VALUE;
        return this.f791k.i(null, false, this);
    }
}
