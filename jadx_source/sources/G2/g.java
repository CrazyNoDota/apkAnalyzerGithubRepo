package G2;

import H2.k;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H2.c f442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f443b;

    public g(H2.c cVar, k kVar) {
        this.f442a = cVar;
        this.f443b = kVar;
    }

    @Override // G2.b
    public final Iterator iterator() {
        return new f(this);
    }
}
