package e1;

import I1.C;
import c1.C0187a;
import j1.X;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f3343b = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f3344a = new AtomicReference(new r(new C(8)));

    public final X0.b a(n nVar) {
        AtomicReference atomicReference = this.f3344a;
        r rVar = (r) atomicReference.get();
        rVar.getClass();
        l1.a aVar = (l1.a) nVar.f3354b;
        if (!rVar.f3364b.containsKey(new p(n.class, aVar))) {
            try {
                C0187a c0187a = new C0187a();
                ((X) nVar.f3356d).ordinal();
                return c0187a;
            } catch (GeneralSecurityException e) {
                throw new H0.b("Creating a LegacyProtoKey failed", e);
            }
        }
        r rVar2 = (r) atomicReference.get();
        rVar2.getClass();
        p pVar = new p(n.class, aVar);
        HashMap map = rVar2.f3364b;
        if (map.containsKey(pVar)) {
            return ((C0312a) map.get(pVar)).f3331b.e(nVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + pVar + " available");
    }

    public final synchronized void b(C0312a c0312a) {
        C c3 = new C((r) this.f3344a.get());
        c3.j(c0312a);
        this.f3344a.set(new r(c3));
    }

    public final synchronized void c(C0313b c0313b) {
        C c3 = new C((r) this.f3344a.get());
        c3.k(c0313b);
        this.f3344a.set(new r(c3));
    }

    public final synchronized void d(i iVar) {
        C c3 = new C((r) this.f3344a.get());
        c3.l(iVar);
        this.f3344a.set(new r(c3));
    }

    public final synchronized void e(j jVar) {
        C c3 = new C((r) this.f3344a.get());
        c3.m(jVar);
        this.f3344a.set(new r(c3));
    }
}
