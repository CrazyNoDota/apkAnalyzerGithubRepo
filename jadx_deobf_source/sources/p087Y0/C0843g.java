package p087Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p009C0.C0098d;
import p009C0.C0110p;
import p045M.C0510k;
import p084X0.AbstractC0825i;
import p084X0.InterfaceC0826j;
import p093a1.C0874a;
import p126j1.C1556B;
import p126j1.C1560F;
import p126j1.C1564J;
import p126j1.C1571Q;
import p126j1.C1582b;
import p126j1.C1594h;
import p126j1.C1602l;
import p126j1.C1605m0;
import p126j1.C1611p0;
import p126j1.C1614r;
import p126j1.C1621u0;
import p126j1.C1625x;
import p126j1.EnumC1569O;
import p130k1.C1706a;
import p130k1.C1707b;
import p130k1.C1708c;
import p130k1.C1709d;
import p130k1.C1712g;
import p130k1.C1719n;
import p130k1.InterfaceC1717l;

/* JADX INFO: renamed from: Y0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0843g {

    /* JADX INFO: renamed from: a */
    public final Class f2058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2059b;

    public C0843g(Class cls, int i3) {
        this.f2059b = i3;
        this.f2058a = cls;
    }

    /* JADX INFO: renamed from: a */
    public final Object m1543a(AbstractC1259a abstractC1259a) throws GeneralSecurityException {
        switch (this.f2059b) {
            case 0:
                C1594h c1594h = (C1594h) abstractC1259a;
                C0843g[] c0843gArr = {new C0843g(InterfaceC1717l.class, 1)};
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
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                C1602l c1602lM3440B = c1594h.m3440B();
                C0843g c0843g2 = (C0843g) mapUnmodifiableMap.get(InterfaceC1717l.class);
                if (c0843g2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + InterfaceC1717l.class.getCanonicalName() + " not supported.");
                }
                InterfaceC1717l interfaceC1717l = (InterfaceC1717l) c0843g2.m1543a(c1602lM3440B);
                C0843g[] c0843gArr2 = {new C0843g(InterfaceC0826j.class, 11)};
                HashMap map2 = new HashMap();
                for (C0843g c0843g3 : c0843gArr2) {
                    boolean zContainsKey2 = map2.containsKey(c0843g3.f2058a);
                    Class cls3 = c0843g3.f2058a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, c0843g3);
                }
                if (c0843gArr2.length > 0) {
                    Class cls4 = c0843gArr2[0].f2058a;
                }
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
                C1571Q c1571qM3441C = c1594h.m3441C();
                C0843g c0843g4 = (C0843g) mapUnmodifiableMap2.get(InterfaceC0826j.class);
                if (c0843g4 != null) {
                    return new C1712g(interfaceC1717l, (InterfaceC0826j) c0843g4.m1543a(c1571qM3441C), c1594h.m3441C().m3366D().m3380C());
                }
                throw new IllegalArgumentException("Requested primitive class " + InterfaceC0826j.class.getCanonicalName() + " not supported.");
            case 1:
                C1602l c1602l = (C1602l) abstractC1259a;
                return new C1706a(c1602l.m3464C().m2810k(), c1602l.m3465D().m3485A());
            case 2:
                C1614r c1614r = (C1614r) abstractC1259a;
                return new C1707b(c1614r.m3502B().m2810k(), c1614r.m3503C().m3522A());
            case 3:
                return new C1708c(((C1625x) abstractC1259a).m3529A().m2810k(), 0);
            case 4:
                return new C0874a(((C1556B) abstractC1259a).m3329A().m2810k());
            case 5:
                return new C1708c(((C1564J) abstractC1259a).m3349A().m2810k(), 1);
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                String strM3481z = ((C1605m0) abstractC1259a).m3471A().m3481z();
                return AbstractC0825i.m1527a(strM3481z).m2985c(strM3481z);
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                C1611p0 c1611p0 = (C1611p0) abstractC1259a;
                String strM3494A = c1611p0.m3490A().m3494A();
                return new C0861y(c1611p0.m3490A().m3496z(), AbstractC0825i.m1527a(strM3494A).m2985c(strM3494A));
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return new C1708c(((C1621u0) abstractC1259a).m3517A().m2810k(), 2);
            case 9:
                return new C1709d(((C1560F) abstractC1259a).m3339A().m2810k());
            case 10:
                C1582b c1582b = (C1582b) abstractC1259a;
                return new C1719n(new C0098d(c1582b.m3395B().m2810k()), c1582b.m3396C().m3415A());
            default:
                C1571Q c1571q = (C1571Q) abstractC1259a;
                EnumC1569O enumC1569OM3379B = c1571q.m3366D().m3379B();
                SecretKeySpec secretKeySpec = new SecretKeySpec(c1571q.m3365C().m2810k(), "HMAC");
                int iM3380C = c1571q.m3366D().m3380C();
                int iOrdinal = enumC1569OM3379B.ordinal();
                if (iOrdinal == 1) {
                    return new C1719n(new C0110p("HMACSHA1", secretKeySpec), iM3380C);
                }
                if (iOrdinal == 2) {
                    return new C1719n(new C0110p("HMACSHA384", secretKeySpec), iM3380C);
                }
                if (iOrdinal == 3) {
                    return new C1719n(new C0110p("HMACSHA256", secretKeySpec), iM3380C);
                }
                if (iOrdinal == 4) {
                    return new C1719n(new C0110p("HMACSHA512", secretKeySpec), iM3380C);
                }
                if (iOrdinal == 5) {
                    return new C1719n(new C0110p("HMACSHA224", secretKeySpec), iM3380C);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}
