package p087Y0;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p084X0.AbstractC0830n;
import p084X0.InterfaceC0817a;
import p097b1.AbstractC1023a;
import p108e1.C1332h;
import p108e1.C1334j;
import p111f1.AbstractC1358m;
import p126j1.C1556B;
import p126j1.C1564J;
import p126j1.C1594h;
import p126j1.C1605m0;
import p126j1.C1611p0;
import p126j1.C1614r;
import p126j1.C1617s0;
import p126j1.C1621u0;
import p126j1.C1625x;

/* JADX INFO: renamed from: Y0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0837a {
    static {
        C0843g[] c0843gArr = {new C0843g(InterfaceC0817a.class, 0)};
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < 1; i3++) {
            C0843g c0843g = c0843gArr[i3];
            boolean zContainsKey = map.containsKey(c0843g.f2058a);
            Class cls = c0843g.f2058a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            map.put(cls, c0843g);
        }
        Class cls2 = c0843gArr[0].f2058a;
        Collections.unmodifiableMap(map);
        C0843g[] c0843gArr2 = {new C0843g(InterfaceC0817a.class, 3)};
        HashMap map2 = new HashMap();
        C0843g c0843g2 = c0843gArr2[0];
        boolean zContainsKey2 = map2.containsKey(c0843g2.f2058a);
        Class cls3 = c0843g2.f2058a;
        if (zContainsKey2) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
        }
        map2.put(cls3, c0843g2);
        Class cls4 = c0843gArr2[0].f2058a;
        Collections.unmodifiableMap(map2);
        C0843g[] c0843gArr3 = {new C0843g(InterfaceC0817a.class, 4)};
        HashMap map3 = new HashMap();
        C0843g c0843g3 = c0843gArr3[0];
        boolean zContainsKey3 = map3.containsKey(c0843g3.f2058a);
        Class cls5 = c0843g3.f2058a;
        if (zContainsKey3) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls5.getCanonicalName());
        }
        map3.put(cls5, c0843g3);
        Class cls6 = c0843gArr3[0].f2058a;
        Collections.unmodifiableMap(map3);
        C0843g[] c0843gArr4 = {new C0843g(InterfaceC0817a.class, 2)};
        HashMap map4 = new HashMap();
        C0843g c0843g4 = c0843gArr4[0];
        boolean zContainsKey4 = map4.containsKey(c0843g4.f2058a);
        Class cls7 = c0843g4.f2058a;
        if (zContainsKey4) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls7.getCanonicalName());
        }
        map4.put(cls7, c0843g4);
        Class cls8 = c0843gArr4[0].f2058a;
        Collections.unmodifiableMap(map4);
        C0843g[] c0843gArr5 = {new C0843g(InterfaceC0817a.class, 6)};
        HashMap map5 = new HashMap();
        C0843g c0843g5 = c0843gArr5[0];
        boolean zContainsKey5 = map5.containsKey(c0843g5.f2058a);
        Class cls9 = c0843g5.f2058a;
        if (zContainsKey5) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls9.getCanonicalName());
        }
        map5.put(cls9, c0843g5);
        Class cls10 = c0843gArr5[0].f2058a;
        Collections.unmodifiableMap(map5);
        C0843g[] c0843gArr6 = {new C0843g(InterfaceC0817a.class, 7)};
        HashMap map6 = new HashMap();
        C0843g c0843g6 = c0843gArr6[0];
        boolean zContainsKey6 = map6.containsKey(c0843g6.f2058a);
        Class cls11 = c0843g6.f2058a;
        if (zContainsKey6) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls11.getCanonicalName());
        }
        map6.put(cls11, c0843g6);
        Class cls12 = c0843gArr6[0].f2058a;
        Collections.unmodifiableMap(map6);
        C0843g[] c0843gArr7 = {new C0843g(InterfaceC0817a.class, 5)};
        HashMap map7 = new HashMap();
        C0843g c0843g7 = c0843gArr7[0];
        boolean zContainsKey7 = map7.containsKey(c0843g7.f2058a);
        Class cls13 = c0843g7.f2058a;
        if (zContainsKey7) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls13.getCanonicalName());
        }
        map7.put(cls13, c0843g7);
        Class cls14 = c0843gArr7[0].f2058a;
        Collections.unmodifiableMap(map7);
        C0843g[] c0843gArr8 = {new C0843g(InterfaceC0817a.class, 8)};
        HashMap map8 = new HashMap();
        C0843g c0843g8 = c0843gArr8[0];
        boolean zContainsKey8 = map8.containsKey(c0843g8.f2058a);
        Class cls15 = c0843g8.f2058a;
        if (zContainsKey8) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls15.getCanonicalName());
        }
        map8.put(cls15, c0843g8);
        Class cls16 = c0843gArr8[0].f2058a;
        Collections.unmodifiableMap(map8);
        int i4 = C1617s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            m1542a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1542a() {
        AbstractC0830n.m1540h(C0841e.f2057b);
        AbstractC1358m.m3040a();
        AbstractC0830n.m1538f(new C0845i(C1594h.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 0)}, 0), true);
        C1334j c1334j = AbstractC0848l.f2093a;
        C1332h c1332h = C1332h.f3492b;
        c1332h.m3005e(AbstractC0848l.f2093a);
        c1332h.m3004d(AbstractC0848l.f2094b);
        c1332h.m3003c(AbstractC0848l.f2095c);
        c1332h.m3002b(AbstractC0848l.f2096d);
        AbstractC0830n.m1538f(new C0845i(C1625x.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 3)}, 2), true);
        c1332h.m3005e(AbstractC0854r.f2109a);
        c1332h.m3004d(AbstractC0854r.f2110b);
        c1332h.m3003c(AbstractC0854r.f2111c);
        c1332h.m3002b(AbstractC0854r.f2112d);
        if (AbstractC1023a.f2899b.get()) {
            return;
        }
        AbstractC0830n.m1538f(new C0845i(C1614r.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 2)}, 1), true);
        c1332h.m3005e(AbstractC0851o.f2101a);
        c1332h.m3004d(AbstractC0851o.f2102b);
        c1332h.m3003c(AbstractC0851o.f2103c);
        c1332h.m3002b(AbstractC0851o.f2104d);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            AbstractC0830n.m1538f(new C0845i(C1556B.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 4)}, 3), true);
            c1332h.m3005e(AbstractC0857u.f2115a);
            c1332h.m3004d(AbstractC0857u.f2116b);
            c1332h.m3003c(AbstractC0857u.f2117c);
            c1332h.m3002b(AbstractC0857u.f2118d);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        AbstractC0830n.m1538f(new C0845i(C1564J.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 5)}, 4), true);
        C1334j c1334j2 = AbstractC0860x.f2119a;
        C1332h c1332h2 = C1332h.f3492b;
        c1332h2.m3005e(AbstractC0860x.f2119a);
        c1332h2.m3004d(AbstractC0860x.f2120b);
        c1332h2.m3003c(AbstractC0860x.f2121c);
        c1332h2.m3002b(AbstractC0860x.f2122d);
        AbstractC0830n.m1538f(new C0845i(C1605m0.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 6)}, 5), true);
        AbstractC0830n.m1538f(new C0845i(C1611p0.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 7)}, 6), true);
        AbstractC0830n.m1538f(new C0845i(C1621u0.class, new C0843g[]{new C0843g(InterfaceC0817a.class, 8)}, 7), true);
        c1332h2.m3005e(AbstractC0836B.f2049a);
        c1332h2.m3004d(AbstractC0836B.f2050b);
        c1332h2.m3003c(AbstractC0836B.f2051c);
        c1332h2.m3002b(AbstractC0836B.f2052d);
    }
}
