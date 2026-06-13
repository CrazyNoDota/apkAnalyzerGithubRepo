package p111f1;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p009C0.C0098d;
import p084X0.C0827k;
import p084X0.InterfaceC0829m;

/* JADX INFO: renamed from: f1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1354i implements InterfaceC0829m {

    /* JADX INFO: renamed from: a */
    public static final C1354i f3571a = new C1354i();

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: a */
    public final Class mo1530a() {
        return InterfaceC1352g.class;
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: b */
    public final Object mo1531b(C0098d c0098d) throws GeneralSecurityException {
        if (((C0827k) c0098d.f124g) == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = ((ConcurrentHashMap) c0098d.f125h).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new C1353h();
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: c */
    public final Class mo1532c() {
        return InterfaceC1352g.class;
    }
}
