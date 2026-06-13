package e1;

import b2.C0184a;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f3341b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f3342a = new AtomicReference(new m(new C0184a(5)));

    public final Class a(Class cls) {
        HashMap map = ((m) this.f3342a.get()).f3352b;
        if (map.containsKey(cls)) {
            return ((X0.m) map.get(cls)).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public final synchronized void b(k kVar) {
        C0184a c0184a = new C0184a((m) this.f3342a.get());
        c0184a.x(kVar);
        this.f3342a.set(new m(c0184a));
    }
}
