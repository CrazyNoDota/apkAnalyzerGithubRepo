package p087Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p045M.C0510k;
import p056P.AbstractC0602b;
import p084X0.InterfaceC0826j;
import p108e1.AbstractC1328d;
import p108e1.C1327c;
import p111f1.C1348c;
import p126j1.C1555A;
import p126j1.C1556B;
import p126j1.C1558D;
import p126j1.C1559E;
import p126j1.C1560F;
import p126j1.C1561G;
import p126j1.C1562H;
import p126j1.C1563I;
import p126j1.C1564J;
import p126j1.C1566L;
import p126j1.C1570P;
import p126j1.C1571Q;
import p126j1.C1573T;
import p126j1.C1575V;
import p126j1.C1592g;
import p126j1.C1594h;
import p126j1.C1598j;
import p126j1.C1600k;
import p126j1.C1602l;
import p126j1.C1603l0;
import p126j1.C1605m0;
import p126j1.C1606n;
import p126j1.C1607n0;
import p126j1.C1609o0;
import p126j1.C1610p;
import p126j1.C1611p0;
import p126j1.C1612q;
import p126j1.C1613q0;
import p126j1.C1614r;
import p126j1.C1618t;
import p126j1.C1619t0;
import p126j1.C1621u0;
import p126j1.C1622v;
import p126j1.C1623v0;
import p126j1.C1624w;
import p126j1.C1625x;
import p126j1.C1627z;
import p126j1.EnumC1569O;
import p130k1.AbstractC1720o;
import p130k1.AbstractC1721p;
import p130k1.InterfaceC1717l;

/* JADX INFO: renamed from: Y0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0844h extends AbstractC0602b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2060b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1328d f2061c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, byte b3, boolean z3) {
        super(C1607n0.class);
        this.f2061c = c0845i;
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: b */
    public final AbstractC1259a mo1147b(AbstractC1259a abstractC1259a) {
        switch (this.f2060b) {
            case 0:
                C1598j c1598j = (C1598j) abstractC1259a;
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
                Collections.unmodifiableMap(map);
                C1606n c1606nM3447A = c1598j.m3447A();
                C1600k c1600kM3461F = C1602l.m3461F();
                C1610p c1610pM3478C = c1606nM3447A.m3478C();
                c1600kM3461F.m2919e();
                C1602l.m3463z((C1602l) c1600kM3461F.f3398g, c1610pM3478C);
                byte[] bArrM3626a = AbstractC1720o.m3626a(c1606nM3447A.m3477B());
                C1273h c1273hM2809i = AbstractC1275i.m2809i(bArrM3626a, 0, bArrM3626a.length);
                c1600kM3461F.m2919e();
                C1602l.m3459A((C1602l) c1600kM3461F.f3398g, c1273hM2809i);
                c1600kM3461F.m2919e();
                C1602l.m3462y((C1602l) c1600kM3461F.f3398g);
                C1602l c1602l = (C1602l) c1600kM3461F.m2916b();
                C0843g[] c0843gArr2 = {new C0843g(InterfaceC0826j.class, 11)};
                HashMap map2 = new HashMap();
                for (C0843g c0843g2 : c0843gArr2) {
                    boolean zContainsKey2 = map2.containsKey(c0843g2.f2058a);
                    Class cls3 = c0843g2.f2058a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, c0843g2);
                }
                if (c0843gArr2.length > 0) {
                    Class cls4 = c0843gArr2[0].f2058a;
                }
                Collections.unmodifiableMap(map2);
                C1573T c1573tM3448B = c1598j.m3448B();
                C1570P c1570pM3361F = C1571Q.m3361F();
                c1570pM3361F.m2919e();
                C1571Q.m3363y((C1571Q) c1570pM3361F.f3398g);
                C1575V c1575vM3374C = c1573tM3448B.m3374C();
                c1570pM3361F.m2919e();
                C1571Q.m3364z((C1571Q) c1570pM3361F.f3398g, c1575vM3374C);
                byte[] bArrM3626a2 = AbstractC1720o.m3626a(c1573tM3448B.m3373B());
                C1273h c1273hM2809i2 = AbstractC1275i.m2809i(bArrM3626a2, 0, bArrM3626a2.length);
                c1570pM3361F.m2919e();
                C1571Q.m3359A((C1571Q) c1570pM3361F.f3398g, c1273hM2809i2);
                C1571Q c1571q = (C1571Q) c1570pM3361F.m2916b();
                C1592g c1592gM3436E = C1594h.m3436E();
                c1592gM3436E.m2919e();
                C1594h.m3439z((C1594h) c1592gM3436E.f3398g, c1602l);
                c1592gM3436E.m2919e();
                C1594h.m3435A((C1594h) c1592gM3436E.f3398g, c1571q);
                ((C0845i) this.f2061c).getClass();
                c1592gM3436E.m2919e();
                C1594h.m3438y((C1594h) c1592gM3436E.f3398g);
                return (C1594h) c1592gM3436E.m2916b();
            case 1:
                C1618t c1618t = (C1618t) abstractC1259a;
                C1612q c1612qM3498E = C1614r.m3498E();
                byte[] bArrM3626a3 = AbstractC1720o.m3626a(c1618t.m3511A());
                C1273h c1273hM2809i3 = AbstractC1275i.m2809i(bArrM3626a3, 0, bArrM3626a3.length);
                c1612qM3498E.m2919e();
                C1614r.m3497A((C1614r) c1612qM3498E.f3398g, c1273hM2809i3);
                C1622v c1622vM3512B = c1618t.m3512B();
                c1612qM3498E.m2919e();
                C1614r.m3501z((C1614r) c1612qM3498E.f3398g, c1622vM3512B);
                ((C0845i) this.f2061c).getClass();
                c1612qM3498E.m2919e();
                C1614r.m3500y((C1614r) c1612qM3498E.f3398g);
                return (C1614r) c1612qM3498E.m2916b();
            case 2:
                C1624w c1624wM3525C = C1625x.m3525C();
                byte[] bArrM3626a4 = AbstractC1720o.m3626a(((C1627z) abstractC1259a).m3534z());
                C1273h c1273hM2809i4 = AbstractC1275i.m2809i(bArrM3626a4, 0, bArrM3626a4.length);
                c1624wM3525C.m2919e();
                C1625x.m3528z((C1625x) c1624wM3525C.f3398g, c1273hM2809i4);
                ((C0845i) this.f2061c).getClass();
                c1624wM3525C.m2919e();
                C1625x.m3527y((C1625x) c1624wM3525C.f3398g);
                return (C1625x) c1624wM3525C.m2916b();
            case 3:
                C1555A c1555aM3325C = C1556B.m3325C();
                byte[] bArrM3626a5 = AbstractC1720o.m3626a(((C1558D) abstractC1259a).m3334z());
                C1273h c1273hM2809i5 = AbstractC1275i.m2809i(bArrM3626a5, 0, bArrM3626a5.length);
                c1555aM3325C.m2919e();
                C1556B.m3328z((C1556B) c1555aM3325C.f3398g, c1273hM2809i5);
                ((C0845i) this.f2061c).getClass();
                c1555aM3325C.m2919e();
                C1556B.m3327y((C1556B) c1555aM3325C.f3398g);
                return (C1556B) c1555aM3325C.m2916b();
            case 4:
                C1563I c1563iM3345C = C1564J.m3345C();
                ((C0845i) this.f2061c).getClass();
                c1563iM3345C.m2919e();
                C1564J.m3347y((C1564J) c1563iM3345C.f3398g);
                byte[] bArrM3626a6 = AbstractC1720o.m3626a(32);
                C1273h c1273hM2809i6 = AbstractC1275i.m2809i(bArrM3626a6, 0, bArrM3626a6.length);
                c1563iM3345C.m2919e();
                C1564J.m3348z((C1564J) c1563iM3345C.f3398g, c1273hM2809i6);
                return (C1564J) c1563iM3345C.m2916b();
            case 5:
                C1603l0 c1603l0M3467C = C1605m0.m3467C();
                c1603l0M3467C.m2919e();
                C1605m0.m3470z((C1605m0) c1603l0M3467C.f3398g, (C1607n0) abstractC1259a);
                ((C0845i) this.f2061c).getClass();
                c1603l0M3467C.m2919e();
                C1605m0.m3469y((C1605m0) c1603l0M3467C.f3398g);
                return (C1605m0) c1603l0M3467C.m2916b();
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                C1609o0 c1609o0M3486C = C1611p0.m3486C();
                c1609o0M3486C.m2919e();
                C1611p0.m3489z((C1611p0) c1609o0M3486C.f3398g, (C1613q0) abstractC1259a);
                ((C0845i) this.f2061c).getClass();
                c1609o0M3486C.m2919e();
                C1611p0.m3488y((C1611p0) c1609o0M3486C.f3398g);
                return (C1611p0) c1609o0M3486C.m2916b();
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                C1619t0 c1619t0M3513C = C1621u0.m3513C();
                ((C0845i) this.f2061c).getClass();
                c1619t0M3513C.m2919e();
                C1621u0.m3515y((C1621u0) c1619t0M3513C.f3398g);
                byte[] bArrM3626a7 = AbstractC1720o.m3626a(32);
                C1273h c1273hM2809i7 = AbstractC1275i.m2809i(bArrM3626a7, 0, bArrM3626a7.length);
                c1619t0M3513C.m2919e();
                C1621u0.m3516z((C1621u0) c1619t0M3513C.f3398g, c1273hM2809i7);
                return (C1621u0) c1619t0M3513C.m2916b();
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                C1559E c1559eM3335C = C1560F.m3335C();
                byte[] bArrM3626a8 = AbstractC1720o.m3626a(((C1562H) abstractC1259a).m3344z());
                C1273h c1273hM2809i8 = AbstractC1275i.m2809i(bArrM3626a8, 0, bArrM3626a8.length);
                c1559eM3335C.m2919e();
                C1560F.m3338z((C1560F) c1559eM3335C.f3398g, c1273hM2809i8);
                ((C0845i) this.f2061c).getClass();
                c1559eM3335C.m2919e();
                C1560F.m3337y((C1560F) c1559eM3335C.f3398g);
                return (C1560F) c1559eM3335C.m2916b();
            default:
                C1573T c1573t = (C1573T) abstractC1259a;
                C1570P c1570pM3361F2 = C1571Q.m3361F();
                ((C1348c) this.f2061c).getClass();
                c1570pM3361F2.m2919e();
                C1571Q.m3363y((C1571Q) c1570pM3361F2.f3398g);
                C1575V c1575vM3374C2 = c1573t.m3374C();
                c1570pM3361F2.m2919e();
                C1571Q.m3364z((C1571Q) c1570pM3361F2.f3398g, c1575vM3374C2);
                byte[] bArrM3626a9 = AbstractC1720o.m3626a(c1573t.m3373B());
                C1273h c1273hM2809i9 = AbstractC1275i.m2809i(bArrM3626a9, 0, bArrM3626a9.length);
                c1570pM3361F2.m2919e();
                C1571Q.m3359A((C1571Q) c1570pM3361F2.f3398g, c1273hM2809i9);
                return (C1571Q) c1570pM3361F2.m2916b();
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: j */
    public Map mo1154j() {
        switch (this.f2060b) {
            case 0:
                HashMap map = new HashMap();
                map.put("AES128_CTR_HMAC_SHA256", C0845i.m1545t(16, 16, 1));
                map.put("AES128_CTR_HMAC_SHA256_RAW", C0845i.m1545t(16, 16, 3));
                map.put("AES256_CTR_HMAC_SHA256", C0845i.m1545t(32, 32, 1));
                map.put("AES256_CTR_HMAC_SHA256_RAW", C0845i.m1545t(32, 32, 3));
                return Collections.unmodifiableMap(map);
            case 1:
                HashMap map2 = new HashMap();
                map2.put("AES128_EAX", C0845i.m1544s(16, 1));
                map2.put("AES128_EAX_RAW", C0845i.m1544s(16, 3));
                map2.put("AES256_EAX", C0845i.m1544s(32, 1));
                map2.put("AES256_EAX_RAW", C0845i.m1544s(32, 3));
                return Collections.unmodifiableMap(map2);
            case 2:
                HashMap map3 = new HashMap();
                map3.put("AES128_GCM", C0845i.m1546u(16, 1));
                map3.put("AES128_GCM_RAW", C0845i.m1546u(16, 3));
                map3.put("AES256_GCM", C0845i.m1546u(32, 1));
                map3.put("AES256_GCM_RAW", C0845i.m1546u(32, 3));
                return Collections.unmodifiableMap(map3);
            case 3:
                HashMap map4 = new HashMap();
                map4.put("AES128_GCM_SIV", C0845i.m1547v(16, 1));
                map4.put("AES128_GCM_SIV_RAW", C0845i.m1547v(16, 3));
                map4.put("AES256_GCM_SIV", C0845i.m1547v(32, 1));
                map4.put("AES256_GCM_SIV_RAW", C0845i.m1547v(32, 3));
                return Collections.unmodifiableMap(map4);
            case 4:
                HashMap map5 = new HashMap();
                map5.put("CHACHA20_POLY1305", new C1327c(C1566L.m3351y(), 1));
                map5.put("CHACHA20_POLY1305_RAW", new C1327c(C1566L.m3351y(), 3));
                return Collections.unmodifiableMap(map5);
            case 5:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                return super.mo1154j();
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                HashMap map6 = new HashMap();
                map6.put("XCHACHA20_POLY1305", new C1327c(C1623v0.m3523y(), 1));
                map6.put("XCHACHA20_POLY1305_RAW", new C1327c(C1623v0.m3523y(), 3));
                return Collections.unmodifiableMap(map6);
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                HashMap map7 = new HashMap();
                C1561G c1561gM3341A = C1562H.m3341A();
                c1561gM3341A.m2919e();
                C1562H.m3343y((C1562H) c1561gM3341A.f3398g);
                map7.put("AES256_SIV", new C1327c((C1562H) c1561gM3341A.m2916b(), 1));
                C1561G c1561gM3341A2 = C1562H.m3341A();
                c1561gM3341A2.m2919e();
                C1562H.m3343y((C1562H) c1561gM3341A2.f3398g);
                map7.put("AES256_SIV_RAW", new C1327c((C1562H) c1561gM3341A2.m2916b(), 3));
                return Collections.unmodifiableMap(map7);
            case 9:
                HashMap map8 = new HashMap();
                EnumC1569O enumC1569O = EnumC1569O.f4425j;
                map8.put("HMAC_SHA256_128BITTAG", C1348c.m3032s(32, 16, enumC1569O, 1));
                map8.put("HMAC_SHA256_128BITTAG_RAW", C1348c.m3032s(32, 16, enumC1569O, 3));
                map8.put("HMAC_SHA256_256BITTAG", C1348c.m3032s(32, 32, enumC1569O, 1));
                map8.put("HMAC_SHA256_256BITTAG_RAW", C1348c.m3032s(32, 32, enumC1569O, 3));
                EnumC1569O enumC1569O2 = EnumC1569O.f4426k;
                map8.put("HMAC_SHA512_128BITTAG", C1348c.m3032s(64, 16, enumC1569O2, 1));
                map8.put("HMAC_SHA512_128BITTAG_RAW", C1348c.m3032s(64, 16, enumC1569O2, 3));
                map8.put("HMAC_SHA512_256BITTAG", C1348c.m3032s(64, 32, enumC1569O2, 1));
                map8.put("HMAC_SHA512_256BITTAG_RAW", C1348c.m3032s(64, 32, enumC1569O2, 3));
                map8.put("HMAC_SHA512_512BITTAG", C1348c.m3032s(64, 64, enumC1569O2, 1));
                map8.put("HMAC_SHA512_512BITTAG_RAW", C1348c.m3032s(64, 64, enumC1569O2, 3));
                return Collections.unmodifiableMap(map8);
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: k */
    public final AbstractC1259a mo1155k(AbstractC1275i abstractC1275i) {
        switch (this.f2060b) {
            case 0:
                return C1598j.m3444D(abstractC1275i, C1287o.m2884a());
            case 1:
                return C1618t.m3508D(abstractC1275i, C1287o.m2884a());
            case 2:
                return C1627z.m3532B(abstractC1275i, C1287o.m2884a());
            case 3:
                return C1558D.m3332B(abstractC1275i, C1287o.m2884a());
            case 4:
                return C1566L.m3352z(abstractC1275i, C1287o.m2884a());
            case 5:
                return C1607n0.m3479A(abstractC1275i, C1287o.m2884a());
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return C1613q0.m3492C(abstractC1275i, C1287o.m2884a());
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return C1623v0.m3524z(abstractC1275i, C1287o.m2884a());
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return C1562H.m3342B(abstractC1275i, C1287o.m2884a());
            default:
                return C1573T.m3370E(abstractC1275i, C1287o.m2884a());
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: l */
    public final void mo1156l(AbstractC1259a abstractC1259a) throws GeneralSecurityException {
        switch (this.f2060b) {
            case 0:
                C1598j c1598j = (C1598j) abstractC1259a;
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
                Collections.unmodifiableMap(map);
                C1606n c1606nM3447A = c1598j.m3447A();
                AbstractC1721p.m3627a(c1606nM3447A.m3477B());
                C1610p c1610pM3478C = c1606nM3447A.m3478C();
                if (c1610pM3478C.m3485A() < 12 || c1610pM3478C.m3485A() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                C0843g[] c0843gArr2 = {new C0843g(InterfaceC0826j.class, 11)};
                HashMap map2 = new HashMap();
                for (C0843g c0843g2 : c0843gArr2) {
                    boolean zContainsKey2 = map2.containsKey(c0843g2.f2058a);
                    Class cls3 = c0843g2.f2058a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, c0843g2);
                }
                if (c0843gArr2.length > 0) {
                    Class cls4 = c0843gArr2[0].f2058a;
                }
                Collections.unmodifiableMap(map2);
                C1573T c1573tM3448B = c1598j.m3448B();
                if (c1573tM3448B.m3373B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                C1348c.m3034u(c1573tM3448B.m3374C());
                AbstractC1721p.m3627a(c1598j.m3447A().m3477B());
                return;
            case 1:
                C1618t c1618t = (C1618t) abstractC1259a;
                AbstractC1721p.m3627a(c1618t.m3511A());
                if (c1618t.m3512B().m3522A() != 12 && c1618t.m3512B().m3522A() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                AbstractC1721p.m3627a(((C1627z) abstractC1259a).m3534z());
                return;
            case 3:
                AbstractC1721p.m3627a(((C1558D) abstractC1259a).m3334z());
                return;
            case 4:
                return;
            case 5:
                return;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                C1613q0 c1613q0 = (C1613q0) abstractC1259a;
                if (c1613q0.m3494A().isEmpty() || !c1613q0.m3495B()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                C1562H c1562h = (C1562H) abstractC1259a;
                if (c1562h.m3344z() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + c1562h.m3344z() + ". Valid keys must have 64 bytes.");
            default:
                C1573T c1573t = (C1573T) abstractC1259a;
                if (c1573t.m3373B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                C1348c.m3034u(c1573t.m3374C());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, byte b3, byte b4) {
        super(C1613q0.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, char c3) {
        super(C1627z.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, byte b3) {
        super(C1618t.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, int i3) {
        super(C1558D.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, short s3) {
        super(C1566L.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, byte b3, char c3) {
        super(C1623v0.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i, byte b3, int i3) {
        super(C1562H.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C0845i c0845i) {
        super(C1598j.class);
        this.f2061c = c0845i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0844h(C1348c c1348c) {
        super(C1573T.class);
        this.f2061c = c1348c;
    }
}
