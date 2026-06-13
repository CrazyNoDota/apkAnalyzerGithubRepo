package p101c1;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p084X0.AbstractC0830n;
import p084X0.InterfaceC0819c;
import p087Y0.C0843g;
import p087Y0.C0845i;
import p097b1.AbstractC1023a;
import p108e1.C1332h;
import p108e1.C1334j;
import p126j1.C1560F;
import p126j1.C1617s0;

/* JADX INFO: renamed from: c1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1050e {
    static {
        C0843g[] c0843gArr = {new C0843g(InterfaceC0819c.class, 9)};
        HashMap map = new HashMap();
        for (C0843g c0843g : c0843gArr) {
            boolean zContainsKey = map.containsKey(c0843g.f2058a);
            Class cls = c0843g.f2058a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            map.put(cls, c0843g);
        }
        if (c0843gArr.length > 0) {
            Class cls2 = c0843gArr[0].f2058a;
        }
        Collections.unmodifiableMap(map);
        int i3 = C1617s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            m2261a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2261a() {
        AbstractC0830n.m1540h(C1052g.f2937b);
        if (AbstractC1023a.f2899b.get()) {
            return;
        }
        AbstractC0830n.m1538f(new C0845i(C1560F.class, new C0843g[]{new C0843g(InterfaceC0819c.class, 9)}, 8), true);
        C1334j c1334j = AbstractC1049d.f2928a;
        C1332h c1332h = C1332h.f3492b;
        c1332h.m3005e(AbstractC1049d.f2928a);
        c1332h.m3004d(AbstractC1049d.f2929b);
        c1332h.m3003c(AbstractC1049d.f2930c);
        c1332h.m3002b(AbstractC1049d.f2931d);
    }
}
