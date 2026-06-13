package L;

import R2.n;

/* JADX INFO: loaded from: classes.dex */
public final class i extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R2.h f1052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R2.h f1053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f1054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f1055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f1056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1057n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, t2.b bVar) {
        super(bVar);
        this.f1056m = jVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1055l = obj;
        this.f1057n |= Integer.MIN_VALUE;
        return this.f1056m.b(null, this);
    }
}
