package J;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Serializable f758k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public A2.q f759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f760m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f761n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f762o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ O f763p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f764q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(O o3, t2.b bVar) {
        super(bVar);
        this.f763p = o3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f762o = obj;
        this.f764q |= Integer.MIN_VALUE;
        return O.e(this.f763p, false, this);
    }
}
