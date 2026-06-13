package f1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class p implements X0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f3431a = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3432b = {0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f3433c = new p();

    @Override // X0.m
    public final Class a() {
        return X0.j.class;
    }

    @Override // X0.m
    public final Object b(C0.d dVar) throws GeneralSecurityException {
        Iterator it = ((ConcurrentHashMap) dVar.f116h).values().iterator();
        while (it.hasNext()) {
            for (X0.k kVar : (List) it.next()) {
                X0.b bVar = kVar.f1948h;
                if (bVar instanceof n) {
                    n nVar = (n) bVar;
                    byte[] bArr = kVar.f1944c;
                    l1.a aVarA = l1.a.a(bArr == null ? null : Arrays.copyOf(bArr, bArr.length));
                    if (!aVarA.equals(nVar.b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + nVar.c() + " has wrong output prefix (" + nVar.b() + ") instead of (" + aVarA + ")");
                    }
                }
            }
        }
        return new o(dVar);
    }

    @Override // X0.m
    public final Class c() {
        return X0.j.class;
    }
}
