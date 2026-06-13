package k2;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class w extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0495K f4648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set f4649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map f4650k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Iterator f4651l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public N.e f4652m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f4653n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0495K f4654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4655p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(C0495K c0495k, t2.b bVar) {
        super(bVar);
        this.f4654o = c0495k;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f4653n = obj;
        this.f4655p |= Integer.MIN_VALUE;
        return C0495K.s(this.f4654o, null, this);
    }
}
