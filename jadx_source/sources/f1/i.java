package f1;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements X0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f3418a = new i();

    @Override // X0.m
    public final Class a() {
        return g.class;
    }

    @Override // X0.m
    public final Object b(C0.d dVar) throws GeneralSecurityException {
        if (((X0.k) dVar.f115g) == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = ((ConcurrentHashMap) dVar.f116h).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new h();
    }

    @Override // X0.m
    public final Class c() {
        return g.class;
    }
}
