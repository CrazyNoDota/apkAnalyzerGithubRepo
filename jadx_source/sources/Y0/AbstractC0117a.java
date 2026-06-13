package Y0;

import b1.AbstractC0183a;
import j1.C0423B;
import j1.C0434h;
import j1.C0449x;
import j1.J;
import j1.m0;
import j1.p0;
import j1.s0;
import j1.u0;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: Y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0117a {
    static {
        g[] gVarArr = {new g(X0.a.class, 0)};
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < 1; i3++) {
            g gVar = gVarArr[i3];
            boolean zContainsKey = map.containsKey(gVar.f1965a);
            Class cls = gVar.f1965a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            map.put(cls, gVar);
        }
        Class cls2 = gVarArr[0].f1965a;
        Collections.unmodifiableMap(map);
        g[] gVarArr2 = {new g(X0.a.class, 3)};
        HashMap map2 = new HashMap();
        g gVar2 = gVarArr2[0];
        boolean zContainsKey2 = map2.containsKey(gVar2.f1965a);
        Class cls3 = gVar2.f1965a;
        if (zContainsKey2) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
        }
        map2.put(cls3, gVar2);
        Class cls4 = gVarArr2[0].f1965a;
        Collections.unmodifiableMap(map2);
        g[] gVarArr3 = {new g(X0.a.class, 4)};
        HashMap map3 = new HashMap();
        g gVar3 = gVarArr3[0];
        boolean zContainsKey3 = map3.containsKey(gVar3.f1965a);
        Class cls5 = gVar3.f1965a;
        if (zContainsKey3) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls5.getCanonicalName());
        }
        map3.put(cls5, gVar3);
        Class cls6 = gVarArr3[0].f1965a;
        Collections.unmodifiableMap(map3);
        g[] gVarArr4 = {new g(X0.a.class, 2)};
        HashMap map4 = new HashMap();
        g gVar4 = gVarArr4[0];
        boolean zContainsKey4 = map4.containsKey(gVar4.f1965a);
        Class cls7 = gVar4.f1965a;
        if (zContainsKey4) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls7.getCanonicalName());
        }
        map4.put(cls7, gVar4);
        Class cls8 = gVarArr4[0].f1965a;
        Collections.unmodifiableMap(map4);
        g[] gVarArr5 = {new g(X0.a.class, 6)};
        HashMap map5 = new HashMap();
        g gVar5 = gVarArr5[0];
        boolean zContainsKey5 = map5.containsKey(gVar5.f1965a);
        Class cls9 = gVar5.f1965a;
        if (zContainsKey5) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls9.getCanonicalName());
        }
        map5.put(cls9, gVar5);
        Class cls10 = gVarArr5[0].f1965a;
        Collections.unmodifiableMap(map5);
        g[] gVarArr6 = {new g(X0.a.class, 7)};
        HashMap map6 = new HashMap();
        g gVar6 = gVarArr6[0];
        boolean zContainsKey6 = map6.containsKey(gVar6.f1965a);
        Class cls11 = gVar6.f1965a;
        if (zContainsKey6) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls11.getCanonicalName());
        }
        map6.put(cls11, gVar6);
        Class cls12 = gVarArr6[0].f1965a;
        Collections.unmodifiableMap(map6);
        g[] gVarArr7 = {new g(X0.a.class, 5)};
        HashMap map7 = new HashMap();
        g gVar7 = gVarArr7[0];
        boolean zContainsKey7 = map7.containsKey(gVar7.f1965a);
        Class cls13 = gVar7.f1965a;
        if (zContainsKey7) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls13.getCanonicalName());
        }
        map7.put(cls13, gVar7);
        Class cls14 = gVarArr7[0].f1965a;
        Collections.unmodifiableMap(map7);
        g[] gVarArr8 = {new g(X0.a.class, 8)};
        HashMap map8 = new HashMap();
        g gVar8 = gVarArr8[0];
        boolean zContainsKey8 = map8.containsKey(gVar8.f1965a);
        Class cls15 = gVar8.f1965a;
        if (zContainsKey8) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls15.getCanonicalName());
        }
        map8.put(cls15, gVar8);
        Class cls16 = gVarArr8[0].f1965a;
        Collections.unmodifiableMap(map8);
        int i4 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        X0.n.h(e.f1964b);
        f1.m.a();
        X0.n.f(new i(C0434h.class, new g[]{new g(X0.a.class, 0)}, 0), true);
        e1.j jVar = l.f1997a;
        e1.h hVar = e1.h.f3343b;
        hVar.e(l.f1997a);
        hVar.d(l.f1998b);
        hVar.c(l.f1999c);
        hVar.b(l.f2000d);
        X0.n.f(new i(C0449x.class, new g[]{new g(X0.a.class, 3)}, 2), true);
        hVar.e(r.f2011a);
        hVar.d(r.f2012b);
        hVar.c(r.f2013c);
        hVar.b(r.f2014d);
        if (AbstractC0183a.f2764b.get()) {
            return;
        }
        X0.n.f(new i(j1.r.class, new g[]{new g(X0.a.class, 2)}, 1), true);
        hVar.e(o.f2004a);
        hVar.d(o.f2005b);
        hVar.c(o.f2006c);
        hVar.b(o.f2007d);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            X0.n.f(new i(C0423B.class, new g[]{new g(X0.a.class, 4)}, 3), true);
            hVar.e(u.f2017a);
            hVar.d(u.f2018b);
            hVar.c(u.f2019c);
            hVar.b(u.f2020d);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        X0.n.f(new i(J.class, new g[]{new g(X0.a.class, 5)}, 4), true);
        e1.j jVar2 = x.f2021a;
        e1.h hVar2 = e1.h.f3343b;
        hVar2.e(x.f2021a);
        hVar2.d(x.f2022b);
        hVar2.c(x.f2023c);
        hVar2.b(x.f2024d);
        X0.n.f(new i(m0.class, new g[]{new g(X0.a.class, 6)}, 5), true);
        X0.n.f(new i(p0.class, new g[]{new g(X0.a.class, 7)}, 6), true);
        X0.n.f(new i(u0.class, new g[]{new g(X0.a.class, 8)}, 7), true);
        hVar2.e(B.f1956a);
        hVar2.d(B.f1957b);
        hVar2.c(B.f1958c);
        hVar2.b(B.f1959d);
    }
}
