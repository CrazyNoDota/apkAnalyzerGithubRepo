package p108e1;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p028H0.C0248b;
import p033I1.C0271C;
import p084X0.AbstractC0818b;
import p101c1.C1046a;
import p126j1.EnumC1577X;
import p133l1.C1767a;

/* JADX INFO: renamed from: e1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1332h {

    /* JADX INFO: renamed from: b */
    public static final C1332h f3492b = new C1332h();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f3493a = new AtomicReference(new C1342r(new C0271C(8)));

    /* JADX INFO: renamed from: a */
    public final AbstractC0818b m3001a(C1338n c1338n) {
        AtomicReference atomicReference = this.f3493a;
        C1342r c1342r = (C1342r) atomicReference.get();
        c1342r.getClass();
        C1767a c1767a = (C1767a) c1338n.f3503b;
        if (!c1342r.f3514b.containsKey(new C1340p(C1338n.class, c1767a))) {
            try {
                C1046a c1046a = new C1046a();
                ((EnumC1577X) c1338n.f3505d).ordinal();
                return c1046a;
            } catch (GeneralSecurityException e) {
                throw new C0248b("Creating a LegacyProtoKey failed", e);
            }
        }
        C1342r c1342r2 = (C1342r) atomicReference.get();
        c1342r2.getClass();
        C1340p c1340p = new C1340p(C1338n.class, c1767a);
        HashMap map = c1342r2.f3514b;
        if (map.containsKey(c1340p)) {
            return ((C1325a) map.get(c1340p)).f3480b.m155e(c1338n);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + c1340p + " available");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m3002b(C1325a c1325a) {
        C0271C c0271c = new C0271C((C1342r) this.f3493a.get());
        c0271c.m694j(c1325a);
        this.f3493a.set(new C1342r(c0271c));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m3003c(C1326b c1326b) {
        C0271C c0271c = new C0271C((C1342r) this.f3493a.get());
        c0271c.m695k(c1326b);
        this.f3493a.set(new C1342r(c0271c));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m3004d(C1333i c1333i) {
        C0271C c0271c = new C0271C((C1342r) this.f3493a.get());
        c0271c.m696l(c1333i);
        this.f3493a.set(new C1342r(c0271c));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m3005e(C1334j c1334j) {
        C0271C c0271c = new C0271C((C1342r) this.f3493a.get());
        c0271c.m697m(c1334j);
        this.f3493a.set(new C1342r(c0271c));
    }
}
