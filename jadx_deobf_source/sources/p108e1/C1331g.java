package p108e1;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p084X0.InterfaceC0829m;
import p098b2.C1024a;

/* JADX INFO: renamed from: e1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1331g {

    /* JADX INFO: renamed from: b */
    public static final C1331g f3490b = new C1331g();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f3491a = new AtomicReference(new C1337m(new C1024a(5)));

    /* JADX INFO: renamed from: a */
    public final Class m2999a(Class cls) {
        HashMap map = ((C1337m) this.f3491a.get()).f3501b;
        if (map.containsKey(cls)) {
            return ((InterfaceC0829m) map.get(cls)).mo1530a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m3000b(C1335k c1335k) {
        C1024a c1024a = new C1024a((C1337m) this.f3491a.get());
        c1024a.m2234x(c1335k);
        this.f3491a.set(new C1337m(c1024a));
    }
}
