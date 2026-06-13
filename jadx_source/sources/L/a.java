package L;

import R2.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f1019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b f1021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1022m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, t2.b bVar2) {
        super(bVar2);
        this.f1021l = bVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1020k = obj;
        this.f1022m |= Integer.MIN_VALUE;
        return b.a(this.f1021l, this);
    }
}
