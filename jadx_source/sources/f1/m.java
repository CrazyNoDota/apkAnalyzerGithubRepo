package f1;

import b1.AbstractC0183a;
import j1.C0428b;
import j1.s0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    static {
        Y0.g[] gVarArr = {new Y0.g(X0.j.class, 11)};
        HashMap map = new HashMap();
        Y0.g gVar = gVarArr[0];
        boolean zContainsKey = map.containsKey(gVar.f1965a);
        Class cls = gVar.f1965a;
        if (zContainsKey) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
        }
        map.put(cls, gVar);
        Class cls2 = gVarArr[0].f1965a;
        Collections.unmodifiableMap(map);
        int i3 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        X0.n.h(p.f3433c);
        X0.n.h(i.f3418a);
        X0.n.f(new c(), true);
        e1.j jVar = l.f3424a;
        e1.h hVar = e1.h.f3343b;
        hVar.e(l.f3424a);
        hVar.d(l.f3425b);
        hVar.c(l.f3426c);
        hVar.b(l.f3427d);
        e1.g gVar = e1.g.f3341b;
        gVar.b(c.f3395f);
        if (AbstractC0183a.f2764b.get()) {
            return;
        }
        X0.n.f(new c(C0428b.class, new Y0.g[]{new Y0.g(X0.j.class, 10)}), true);
        hVar.e(f.f3414a);
        hVar.d(f.f3415b);
        hVar.c(f.f3416c);
        hVar.b(f.f3417d);
        gVar.b(c.e);
    }
}
