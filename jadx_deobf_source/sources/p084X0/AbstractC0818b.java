package p084X0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: X0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0818b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f2022a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static C0823g m1516a(String str) throws GeneralSecurityException {
        Map mapUnmodifiableMap;
        AtomicReference atomicReference = AbstractC0830n.f2043a;
        synchronized (AbstractC0830n.class) {
            mapUnmodifiableMap = Collections.unmodifiableMap(AbstractC0830n.f2046d);
        }
        C0823g c0823g = (C0823g) mapUnmodifiableMap.get(str);
        if (c0823g != null) {
            return c0823g;
        }
        throw new GeneralSecurityException("cannot find key template: ".concat(str));
    }
}
