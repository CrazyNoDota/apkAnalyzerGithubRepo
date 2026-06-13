package X0;

import e1.AbstractC0315d;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f1933b = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f1934a;

    public e(e eVar) {
        this.f1934a = new ConcurrentHashMap(eVar.f1934a);
    }

    public final synchronized d a(String str) {
        if (!this.f1934a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (d) this.f1934a.get(str);
    }

    public final synchronized void b(AbstractC0315d abstractC0315d) {
        int iK = abstractC0315d.k();
        if (!(iK != 1 ? A2.h.e(iK) : A2.h.d(iK))) {
            throw new GeneralSecurityException("failed to register key manager " + abstractC0315d.getClass() + " as it is not FIPS compatible.");
        }
        c(new d(abstractC0315d));
    }

    public final synchronized void c(d dVar) {
        try {
            AbstractC0315d abstractC0315d = dVar.f1932a;
            Class cls = (Class) abstractC0315d.f3336b;
            if (!((Map) abstractC0315d.f3337c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC0315d.toString() + " does not support primitive class " + cls.getName());
            }
            String strL = abstractC0315d.l();
            d dVar2 = (d) this.f1934a.get(strL);
            if (dVar2 != null && !dVar2.f1932a.getClass().equals(dVar.f1932a.getClass())) {
                f1933b.warning("Attempted overwrite of a registered key manager for key type ".concat(strL));
                throw new GeneralSecurityException("typeUrl (" + strL + ") is already registered with " + dVar2.f1932a.getClass().getName() + ", cannot be re-registered with " + dVar.f1932a.getClass().getName());
            }
            this.f1934a.putIfAbsent(strL, dVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e() {
        this.f1934a = new ConcurrentHashMap();
    }
}
