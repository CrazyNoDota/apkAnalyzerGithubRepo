package p084X0;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p003A2.AbstractC0010h;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: X0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0821e {

    /* JADX INFO: renamed from: b */
    public static final Logger f2024b = Logger.getLogger(C0821e.class.getName());

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f2025a;

    public C0821e(C0821e c0821e) {
        this.f2025a = new ConcurrentHashMap(c0821e.f2025a);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C0820d m1519a(String str) {
        if (!this.f2025a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (C0820d) this.f2025a.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m1520b(AbstractC1328d abstractC1328d) {
        int iMo1548k = abstractC1328d.mo1548k();
        if (!(iMo1548k != 1 ? AbstractC0010h.m10e(iMo1548k) : AbstractC0010h.m9d(iMo1548k))) {
            throw new GeneralSecurityException("failed to register key manager " + abstractC1328d.getClass() + " as it is not FIPS compatible.");
        }
        m1521c(new C0820d(abstractC1328d));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m1521c(C0820d c0820d) {
        try {
            AbstractC1328d abstractC1328d = c0820d.f2023a;
            Class cls = (Class) abstractC1328d.f3485b;
            if (!((Map) abstractC1328d.f3486c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1328d.toString() + " does not support primitive class " + cls.getName());
            }
            String strMo1549l = abstractC1328d.mo1549l();
            C0820d c0820d2 = (C0820d) this.f2025a.get(strMo1549l);
            if (c0820d2 != null && !c0820d2.f2023a.getClass().equals(c0820d.f2023a.getClass())) {
                f2024b.warning("Attempted overwrite of a registered key manager for key type ".concat(strMo1549l));
                throw new GeneralSecurityException("typeUrl (" + strMo1549l + ") is already registered with " + c0820d2.f2023a.getClass().getName() + ", cannot be re-registered with " + c0820d.f2023a.getClass().getName());
            }
            this.f2025a.putIfAbsent(strMo1549l, c0820d);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0821e() {
        this.f2025a = new ConcurrentHashMap();
    }
}
