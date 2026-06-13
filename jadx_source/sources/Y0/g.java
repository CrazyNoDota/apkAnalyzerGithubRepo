package Y0;

import a1.C0121a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import j1.C0423B;
import j1.C0428b;
import j1.C0434h;
import j1.C0438l;
import j1.C0449x;
import j1.F;
import j1.J;
import j1.O;
import j1.Q;
import j1.m0;
import j1.p0;
import j1.u0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import k1.C0482a;
import k1.C0483b;
import k1.C0484c;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1966b;

    public g(Class cls, int i3) {
        this.f1966b = i3;
        this.f1965a = cls;
    }

    public final Object a(AbstractC0272a abstractC0272a) throws GeneralSecurityException {
        switch (this.f1966b) {
            case 0:
                C0434h c0434h = (C0434h) abstractC0272a;
                g[] gVarArr = {new g(k1.l.class, 1)};
                HashMap map = new HashMap();
                for (g gVar : gVarArr) {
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
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                C0438l c0438lB = c0434h.B();
                g gVar2 = (g) mapUnmodifiableMap.get(k1.l.class);
                if (gVar2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + k1.l.class.getCanonicalName() + " not supported.");
                }
                k1.l lVar = (k1.l) gVar2.a(c0438lB);
                g[] gVarArr2 = {new g(X0.j.class, 11)};
                HashMap map2 = new HashMap();
                for (g gVar3 : gVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(gVar3.f1965a);
                    Class cls3 = gVar3.f1965a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, gVar3);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1965a;
                }
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
                Q qC = c0434h.C();
                g gVar4 = (g) mapUnmodifiableMap2.get(X0.j.class);
                if (gVar4 != null) {
                    return new k1.g(lVar, (X0.j) gVar4.a(qC), c0434h.C().D().C());
                }
                throw new IllegalArgumentException("Requested primitive class " + X0.j.class.getCanonicalName() + " not supported.");
            case 1:
                C0438l c0438l = (C0438l) abstractC0272a;
                return new C0482a(c0438l.C().k(), c0438l.D().A());
            case 2:
                j1.r rVar = (j1.r) abstractC0272a;
                return new C0483b(rVar.B().k(), rVar.C().A());
            case 3:
                return new C0484c(((C0449x) abstractC0272a).A().k(), 0);
            case 4:
                return new C0121a(((C0423B) abstractC0272a).A().k());
            case 5:
                return new C0484c(((J) abstractC0272a).A().k(), 1);
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                String strZ = ((m0) abstractC0272a).A().z();
                return X0.i.a(strZ).c(strZ);
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                p0 p0Var = (p0) abstractC0272a;
                String strA = p0Var.A().A();
                return new y(p0Var.A().z(), X0.i.a(strA).c(strA));
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return new C0484c(((u0) abstractC0272a).A().k(), 2);
            case 9:
                return new k1.d(((F) abstractC0272a).A().k());
            case 10:
                C0428b c0428b = (C0428b) abstractC0272a;
                return new k1.n(new C0.d(c0428b.B().k()), c0428b.C().A());
            default:
                Q q3 = (Q) abstractC0272a;
                O oB = q3.D().B();
                SecretKeySpec secretKeySpec = new SecretKeySpec(q3.C().k(), "HMAC");
                int iC = q3.D().C();
                int iOrdinal = oB.ordinal();
                if (iOrdinal == 1) {
                    return new k1.n(new C0.p("HMACSHA1", secretKeySpec), iC);
                }
                if (iOrdinal == 2) {
                    return new k1.n(new C0.p("HMACSHA384", secretKeySpec), iC);
                }
                if (iOrdinal == 3) {
                    return new k1.n(new C0.p("HMACSHA256", secretKeySpec), iC);
                }
                if (iOrdinal == 4) {
                    return new k1.n(new C0.p("HMACSHA512", secretKeySpec), iC);
                }
                if (iOrdinal == 5) {
                    return new k1.n(new C0.p("HMACSHA224", secretKeySpec), iC);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}
