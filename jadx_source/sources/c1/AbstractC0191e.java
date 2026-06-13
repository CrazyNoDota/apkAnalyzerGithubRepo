package c1;

import X0.n;
import Y0.i;
import b1.AbstractC0183a;
import e1.h;
import e1.j;
import j1.F;
import j1.s0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: renamed from: c1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0191e {
    static {
        Y0.g[] gVarArr = {new Y0.g(X0.c.class, 9)};
        HashMap map = new HashMap();
        for (Y0.g gVar : gVarArr) {
            boolean zContainsKey = map.containsKey(gVar.f1965a);
            Class cls = gVar.f1965a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            map.put(cls, gVar);
        }
        if (gVarArr.length > 0) {
            Class cls2 = gVarArr[0].f1965a;
        }
        Collections.unmodifiableMap(map);
        int i3 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        n.h(C0193g.f2801b);
        if (AbstractC0183a.f2764b.get()) {
            return;
        }
        n.f(new i(F.class, new Y0.g[]{new Y0.g(X0.c.class, 9)}, 8), true);
        j jVar = AbstractC0190d.f2793a;
        h hVar = h.f3343b;
        hVar.e(AbstractC0190d.f2793a);
        hVar.d(AbstractC0190d.f2794b);
        hVar.c(AbstractC0190d.f2795c);
        hVar.b(AbstractC0190d.f2796d);
    }
}
