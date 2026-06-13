package p111f1;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p084X0.AbstractC0830n;
import p084X0.InterfaceC0826j;
import p087Y0.C0843g;
import p097b1.AbstractC1023a;
import p108e1.C1331g;
import p108e1.C1332h;
import p108e1.C1334j;
import p126j1.C1582b;
import p126j1.C1617s0;

/* JADX INFO: renamed from: f1.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1358m {
    static {
        C0843g[] c0843gArr = {new C0843g(InterfaceC0826j.class, 11)};
        HashMap map = new HashMap();
        C0843g c0843g = c0843gArr[0];
        boolean zContainsKey = map.containsKey(c0843g.f2058a);
        Class cls = c0843g.f2058a;
        if (zContainsKey) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
        }
        map.put(cls, c0843g);
        Class cls2 = c0843gArr[0].f2058a;
        Collections.unmodifiableMap(map);
        int i3 = C1617s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            m3040a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3040a() {
        AbstractC0830n.m1540h(C1361p.f3587c);
        AbstractC0830n.m1540h(C1354i.f3571a);
        AbstractC0830n.m1538f(new C1348c(), true);
        C1334j c1334j = AbstractC1357l.f3578a;
        C1332h c1332h = C1332h.f3492b;
        c1332h.m3005e(AbstractC1357l.f3578a);
        c1332h.m3004d(AbstractC1357l.f3579b);
        c1332h.m3003c(AbstractC1357l.f3580c);
        c1332h.m3002b(AbstractC1357l.f3581d);
        C1331g c1331g = C1331g.f3490b;
        c1331g.m3000b(C1348c.f3547f);
        if (AbstractC1023a.f2899b.get()) {
            return;
        }
        AbstractC0830n.m1538f(new C1348c(C1582b.class, new C0843g[]{new C0843g(InterfaceC0826j.class, 10)}), true);
        c1332h.m3005e(AbstractC1351f.f3567a);
        c1332h.m3004d(AbstractC1351f.f3568b);
        c1332h.m3003c(AbstractC1351f.f3569c);
        c1332h.m3002b(AbstractC1351f.f3570d);
        c1331g.m3000b(C1348c.f3546e);
    }
}
