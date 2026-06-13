package p123i2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p098b2.C1040q;
import p098b2.C1041r;

/* JADX INFO: renamed from: i2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1429d extends C1041r {

    /* JADX INFO: renamed from: d */
    public static final C1429d f3800d = new C1429d();

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public final Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        switch (b3) {
            case -127:
                Object objM2254e = m2254e(byteBuffer);
                if (objM2254e == null) {
                    return null;
                }
                return EnumC1436k.values()[((Long) objM2254e).intValue()];
            case -126:
                Object objM2254e2 = m2254e(byteBuffer);
                if (objM2254e2 == null) {
                    return null;
                }
                return EnumC1420B.values()[((Long) objM2254e2).intValue()];
            case -125:
                Object objM2254e3 = m2254e(byteBuffer);
                if (objM2254e3 == null) {
                    return null;
                }
                return EnumC1445t.values()[((Long) objM2254e3).intValue()];
            case -124:
                Object objM2254e4 = m2254e(byteBuffer);
                if (objM2254e4 == null) {
                    return null;
                }
                return EnumC1432g.values()[((Long) objM2254e4).intValue()];
            case -123:
                Object objM2254e5 = m2254e(byteBuffer);
                if (objM2254e5 == null) {
                    return null;
                }
                return EnumC1433h.values()[((Long) objM2254e5).intValue()];
            case -122:
                Object objM2254e6 = m2254e(byteBuffer);
                if (objM2254e6 == null) {
                    return null;
                }
                return EnumC1449x.values()[((Long) objM2254e6).intValue()];
            case -121:
                Object objM2254e7 = m2254e(byteBuffer);
                if (objM2254e7 == null) {
                    return null;
                }
                return EnumC1419A.values()[((Long) objM2254e7).intValue()];
            case -120:
                ArrayList arrayList = (ArrayList) m2254e(byteBuffer);
                C1451z c1451z = new C1451z();
                String str = (String) arrayList.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"productId\" is null.");
                }
                c1451z.f3891a = str;
                EnumC1445t enumC1445t = (EnumC1445t) arrayList.get(1);
                if (enumC1445t == null) {
                    throw new IllegalStateException("Nonnull field \"productType\" is null.");
                }
                c1451z.f3892b = enumC1445t;
                return c1451z;
            case -119:
                ArrayList arrayList2 = (ArrayList) m2254e(byteBuffer);
                C1430e c1430e = new C1430e();
                c1430e.f3801a = (String) arrayList2.get(0);
                c1430e.f3802b = (String) arrayList2.get(1);
                return c1430e;
            case -118:
                ArrayList arrayList3 = (ArrayList) m2254e(byteBuffer);
                C1437l c1437l = new C1437l();
                EnumC1436k enumC1436k = (EnumC1436k) arrayList3.get(0);
                if (enumC1436k == null) {
                    throw new IllegalStateException("Nonnull field \"responseCode\" is null.");
                }
                c1437l.f3832a = enumC1436k;
                String str2 = (String) arrayList3.get(1);
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"debugMessage\" is null.");
                }
                c1437l.f3833b = str2;
                return c1437l;
            case -117:
                ArrayList arrayList4 = (ArrayList) m2254e(byteBuffer);
                C1439n c1439n = new C1439n();
                Long l3 = (Long) arrayList4.get(0);
                if (l3 == null) {
                    throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
                }
                c1439n.f3836a = l3;
                String str3 = (String) arrayList4.get(1);
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c1439n.f3837b = str3;
                String str4 = (String) arrayList4.get(2);
                if (str4 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c1439n.f3838c = str4;
                return c1439n;
            case -116:
                ArrayList arrayList5 = (ArrayList) m2254e(byteBuffer);
                C1443r c1443r = new C1443r();
                String str5 = (String) arrayList5.get(0);
                if (str5 == null) {
                    throw new IllegalStateException("Nonnull field \"description\" is null.");
                }
                c1443r.f3848a = str5;
                String str6 = (String) arrayList5.get(1);
                if (str6 == null) {
                    throw new IllegalStateException("Nonnull field \"name\" is null.");
                }
                c1443r.f3849b = str6;
                String str7 = (String) arrayList5.get(2);
                if (str7 == null) {
                    throw new IllegalStateException("Nonnull field \"productId\" is null.");
                }
                c1443r.f3850c = str7;
                EnumC1445t enumC1445t2 = (EnumC1445t) arrayList5.get(3);
                if (enumC1445t2 == null) {
                    throw new IllegalStateException("Nonnull field \"productType\" is null.");
                }
                c1443r.f3851d = enumC1445t2;
                String str8 = (String) arrayList5.get(4);
                if (str8 == null) {
                    throw new IllegalStateException("Nonnull field \"title\" is null.");
                }
                c1443r.f3852e = str8;
                c1443r.f3853f = (C1439n) arrayList5.get(5);
                c1443r.f3854g = (List) arrayList5.get(6);
                return c1443r;
            case -115:
                ArrayList arrayList6 = (ArrayList) m2254e(byteBuffer);
                C1444s c1444s = new C1444s();
                C1437l c1437l2 = (C1437l) arrayList6.get(0);
                if (c1437l2 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c1444s.f3855a = c1437l2;
                List list = (List) arrayList6.get(1);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"productDetails\" is null.");
                }
                c1444s.f3856b = list;
                return c1444s;
            case -114:
                ArrayList arrayList7 = (ArrayList) m2254e(byteBuffer);
                C1431f c1431f = new C1431f();
                C1437l c1437l3 = (C1437l) arrayList7.get(0);
                if (c1437l3 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c1431f.f3803a = c1437l3;
                String str9 = (String) arrayList7.get(1);
                if (str9 == null) {
                    throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                }
                c1431f.f3804b = str9;
                return c1431f;
            case -113:
                ArrayList arrayList8 = (ArrayList) m2254e(byteBuffer);
                C1434i c1434i = new C1434i();
                C1437l c1437l4 = (C1437l) arrayList8.get(0);
                if (c1437l4 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c1434i.f3809a = c1437l4;
                String str10 = (String) arrayList8.get(1);
                if (str10 == null) {
                    throw new IllegalStateException("Nonnull field \"countryCode\" is null.");
                }
                c1434i.f3810b = str10;
                return c1434i;
            case -112:
                ArrayList arrayList9 = (ArrayList) m2254e(byteBuffer);
                C1435j c1435j = new C1435j();
                String str11 = (String) arrayList9.get(0);
                if (str11 == null) {
                    throw new IllegalStateException("Nonnull field \"product\" is null.");
                }
                c1435j.f3811a = str11;
                EnumC1420B enumC1420B = (EnumC1420B) arrayList9.get(1);
                if (enumC1420B == null) {
                    throw new IllegalStateException("Nonnull field \"replacementMode\" is null.");
                }
                c1435j.f3812b = enumC1420B;
                c1435j.f3813c = (String) arrayList9.get(2);
                c1435j.f3814d = (String) arrayList9.get(3);
                c1435j.f3815e = (String) arrayList9.get(4);
                c1435j.f3816f = (String) arrayList9.get(5);
                c1435j.f3817g = (String) arrayList9.get(6);
                return c1435j;
            case -111:
                ArrayList arrayList10 = (ArrayList) m2254e(byteBuffer);
                C1442q c1442q = new C1442q();
                Long l4 = (Long) arrayList10.get(0);
                if (l4 == null) {
                    throw new IllegalStateException("Nonnull field \"billingCycleCount\" is null.");
                }
                c1442q.f3842a = l4;
                EnumC1419A enumC1419A = (EnumC1419A) arrayList10.get(1);
                if (enumC1419A == null) {
                    throw new IllegalStateException("Nonnull field \"recurrenceMode\" is null.");
                }
                c1442q.f3843b = enumC1419A;
                Long l5 = (Long) arrayList10.get(2);
                if (l5 == null) {
                    throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
                }
                c1442q.f3844c = l5;
                String str12 = (String) arrayList10.get(3);
                if (str12 == null) {
                    throw new IllegalStateException("Nonnull field \"billingPeriod\" is null.");
                }
                c1442q.f3845d = str12;
                String str13 = (String) arrayList10.get(4);
                if (str13 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c1442q.f3846e = str13;
                String str14 = (String) arrayList10.get(5);
                if (str14 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c1442q.f3847f = str14;
                return c1442q;
            case -110:
                ArrayList arrayList11 = (ArrayList) m2254e(byteBuffer);
                C1446u c1446u = new C1446u();
                c1446u.f3861a = (String) arrayList11.get(0);
                String str15 = (String) arrayList11.get(1);
                if (str15 == null) {
                    throw new IllegalStateException("Nonnull field \"packageName\" is null.");
                }
                c1446u.f3862b = str15;
                Long l6 = (Long) arrayList11.get(2);
                if (l6 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
                }
                c1446u.f3863c = l6;
                String str16 = (String) arrayList11.get(3);
                if (str16 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c1446u.f3864d = str16;
                String str17 = (String) arrayList11.get(4);
                if (str17 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c1446u.f3865e = str17;
                List list2 = (List) arrayList11.get(5);
                if (list2 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c1446u.f3866f = list2;
                Boolean bool = (Boolean) arrayList11.get(6);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"isAutoRenewing\" is null.");
                }
                c1446u.f3867g = bool;
                String str18 = (String) arrayList11.get(7);
                if (str18 == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c1446u.f3868h = str18;
                String str19 = (String) arrayList11.get(8);
                if (str19 == null) {
                    throw new IllegalStateException("Nonnull field \"developerPayload\" is null.");
                }
                c1446u.f3869i = str19;
                Boolean bool2 = (Boolean) arrayList11.get(9);
                if (bool2 == null) {
                    throw new IllegalStateException("Nonnull field \"isAcknowledged\" is null.");
                }
                c1446u.f3870j = bool2;
                Long l7 = (Long) arrayList11.get(10);
                if (l7 == null) {
                    throw new IllegalStateException("Nonnull field \"quantity\" is null.");
                }
                c1446u.f3871k = l7;
                EnumC1449x enumC1449x = (EnumC1449x) arrayList11.get(11);
                if (enumC1449x == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseState\" is null.");
                }
                c1446u.f3872l = enumC1449x;
                c1446u.f3873m = (C1430e) arrayList11.get(12);
                c1446u.f3874n = (C1440o) arrayList11.get(13);
                return c1446u;
            case -109:
                ArrayList arrayList12 = (ArrayList) m2254e(byteBuffer);
                C1440o c1440o = new C1440o();
                List list3 = (List) arrayList12.get(0);
                if (list3 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c1440o.f3839a = list3;
                String str20 = (String) arrayList12.get(1);
                if (str20 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c1440o.f3840b = str20;
                return c1440o;
            case -108:
                ArrayList arrayList13 = (ArrayList) m2254e(byteBuffer);
                C1447v c1447v = new C1447v();
                Long l8 = (Long) arrayList13.get(0);
                if (l8 == null) {
                    throw new IllegalStateException("Nonnull field \"quantity\" is null.");
                }
                c1447v.f3875a = l8;
                Long l9 = (Long) arrayList13.get(1);
                if (l9 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
                }
                c1447v.f3876b = l9;
                c1447v.f3877c = (String) arrayList13.get(2);
                String str21 = (String) arrayList13.get(3);
                if (str21 == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c1447v.f3878d = str21;
                String str22 = (String) arrayList13.get(4);
                if (str22 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c1447v.f3879e = str22;
                String str23 = (String) arrayList13.get(5);
                if (str23 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c1447v.f3880f = str23;
                List list4 = (List) arrayList13.get(6);
                if (list4 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c1447v.f3881g = list4;
                return c1447v;
            case -107:
                ArrayList arrayList14 = (ArrayList) m2254e(byteBuffer);
                C1448w c1448w = new C1448w();
                C1437l c1437l5 = (C1437l) arrayList14.get(0);
                if (c1437l5 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c1448w.f3882a = c1437l5;
                List list5 = (List) arrayList14.get(1);
                if (list5 == null) {
                    throw new IllegalStateException("Nonnull field \"purchases\" is null.");
                }
                c1448w.f3883b = list5;
                return c1448w;
            case -106:
                ArrayList arrayList15 = (ArrayList) m2254e(byteBuffer);
                C1450y c1450y = new C1450y();
                C1437l c1437l6 = (C1437l) arrayList15.get(0);
                if (c1437l6 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c1450y.f3889a = c1437l6;
                List list6 = (List) arrayList15.get(1);
                if (list6 == null) {
                    throw new IllegalStateException("Nonnull field \"purchases\" is null.");
                }
                c1450y.f3890b = list6;
                return c1450y;
            case -105:
                ArrayList arrayList16 = (ArrayList) m2254e(byteBuffer);
                C1421C c1421c = new C1421C();
                String str24 = (String) arrayList16.get(0);
                if (str24 == null) {
                    throw new IllegalStateException("Nonnull field \"basePlanId\" is null.");
                }
                c1421c.f3773a = str24;
                c1421c.f3774b = (String) arrayList16.get(1);
                String str25 = (String) arrayList16.get(2);
                if (str25 == null) {
                    throw new IllegalStateException("Nonnull field \"offerToken\" is null.");
                }
                c1421c.f3775c = str25;
                List list7 = (List) arrayList16.get(3);
                if (list7 == null) {
                    throw new IllegalStateException("Nonnull field \"offerTags\" is null.");
                }
                c1421c.f3776d = list7;
                List list8 = (List) arrayList16.get(4);
                if (list8 == null) {
                    throw new IllegalStateException("Nonnull field \"pricingPhases\" is null.");
                }
                c1421c.f3777e = list8;
                c1421c.f3778f = (C1438m) arrayList16.get(5);
                return c1421c;
            case -104:
                ArrayList arrayList17 = (ArrayList) m2254e(byteBuffer);
                C1422D c1422d = new C1422D();
                c1422d.f3779a = (String) arrayList17.get(0);
                String str26 = (String) arrayList17.get(1);
                if (str26 == null) {
                    throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                }
                c1422d.f3780b = str26;
                List list9 = (List) arrayList17.get(2);
                if (list9 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c1422d.f3781c = list9;
                return c1422d;
            case -103:
                ArrayList arrayList18 = (ArrayList) m2254e(byteBuffer);
                C1423E c1423e = new C1423E();
                String str27 = (String) arrayList18.get(0);
                if (str27 == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                c1423e.f3782a = str27;
                c1423e.f3783b = (String) arrayList18.get(1);
                EnumC1445t enumC1445t3 = (EnumC1445t) arrayList18.get(2);
                if (enumC1445t3 == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                c1423e.f3784c = enumC1445t3;
                return c1423e;
            case -102:
                ArrayList arrayList19 = (ArrayList) m2254e(byteBuffer);
                C1438m c1438m = new C1438m();
                Long l10 = (Long) arrayList19.get(0);
                if (l10 == null) {
                    throw new IllegalStateException("Nonnull field \"commitmentPaymentsCount\" is null.");
                }
                c1438m.f3834a = l10;
                Long l11 = (Long) arrayList19.get(1);
                if (l11 == null) {
                    throw new IllegalStateException("Nonnull field \"subsequentCommitmentPaymentsCount\" is null.");
                }
                c1438m.f3835b = l11;
                return c1438m;
            case -101:
                ArrayList arrayList20 = (ArrayList) m2254e(byteBuffer);
                C1441p c1441p = new C1441p();
                Boolean bool3 = (Boolean) arrayList20.get(0);
                if (bool3 == null) {
                    throw new IllegalStateException("Nonnull field \"enablePrepaidPlans\" is null.");
                }
                c1441p.f3841a = bool3;
                return c1441p;
            default:
                return super.mo2255f(b3, byteBuffer);
        }
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public final void mo2256k(C1040q c1040q, Object obj) {
        if (obj instanceof EnumC1436k) {
            c1040q.write(129);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1436k) obj).f3831f) : null);
            return;
        }
        if (obj instanceof EnumC1420B) {
            c1040q.write(130);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1420B) obj).f3772f) : null);
            return;
        }
        if (obj instanceof EnumC1445t) {
            c1040q.write(131);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1445t) obj).f3860f) : null);
            return;
        }
        if (obj instanceof EnumC1432g) {
            c1040q.write(132);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1432g) obj).f3806f) : null);
            return;
        }
        if (obj instanceof EnumC1433h) {
            c1040q.write(133);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1433h) obj).f3808f) : null);
            return;
        }
        if (obj instanceof EnumC1449x) {
            c1040q.write(134);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1449x) obj).f3888f) : null);
            return;
        }
        if (obj instanceof EnumC1419A) {
            c1040q.write(135);
            mo2256k(c1040q, obj != null ? Integer.valueOf(((EnumC1419A) obj).f3769f) : null);
            return;
        }
        if (obj instanceof C1451z) {
            c1040q.write(136);
            C1451z c1451z = (C1451z) obj;
            c1451z.getClass();
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(c1451z.f3891a);
            arrayList.add(c1451z.f3892b);
            mo2256k(c1040q, arrayList);
            return;
        }
        if (obj instanceof C1430e) {
            c1040q.write(137);
            C1430e c1430e = (C1430e) obj;
            c1430e.getClass();
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(c1430e.f3801a);
            arrayList2.add(c1430e.f3802b);
            mo2256k(c1040q, arrayList2);
            return;
        }
        if (obj instanceof C1437l) {
            c1040q.write(138);
            C1437l c1437l = (C1437l) obj;
            c1437l.getClass();
            ArrayList arrayList3 = new ArrayList(2);
            arrayList3.add(c1437l.f3832a);
            arrayList3.add(c1437l.f3833b);
            mo2256k(c1040q, arrayList3);
            return;
        }
        if (obj instanceof C1439n) {
            c1040q.write(139);
            C1439n c1439n = (C1439n) obj;
            c1439n.getClass();
            ArrayList arrayList4 = new ArrayList(3);
            arrayList4.add(c1439n.f3836a);
            arrayList4.add(c1439n.f3837b);
            arrayList4.add(c1439n.f3838c);
            mo2256k(c1040q, arrayList4);
            return;
        }
        if (obj instanceof C1443r) {
            c1040q.write(140);
            C1443r c1443r = (C1443r) obj;
            c1443r.getClass();
            ArrayList arrayList5 = new ArrayList(7);
            arrayList5.add(c1443r.f3848a);
            arrayList5.add(c1443r.f3849b);
            arrayList5.add(c1443r.f3850c);
            arrayList5.add(c1443r.f3851d);
            arrayList5.add(c1443r.f3852e);
            arrayList5.add(c1443r.f3853f);
            arrayList5.add(c1443r.f3854g);
            mo2256k(c1040q, arrayList5);
            return;
        }
        if (obj instanceof C1444s) {
            c1040q.write(141);
            C1444s c1444s = (C1444s) obj;
            c1444s.getClass();
            ArrayList arrayList6 = new ArrayList(2);
            arrayList6.add(c1444s.f3855a);
            arrayList6.add(c1444s.f3856b);
            mo2256k(c1040q, arrayList6);
            return;
        }
        if (obj instanceof C1431f) {
            c1040q.write(142);
            C1431f c1431f = (C1431f) obj;
            c1431f.getClass();
            ArrayList arrayList7 = new ArrayList(2);
            arrayList7.add(c1431f.f3803a);
            arrayList7.add(c1431f.f3804b);
            mo2256k(c1040q, arrayList7);
            return;
        }
        if (obj instanceof C1434i) {
            c1040q.write(143);
            C1434i c1434i = (C1434i) obj;
            c1434i.getClass();
            ArrayList arrayList8 = new ArrayList(2);
            arrayList8.add(c1434i.f3809a);
            arrayList8.add(c1434i.f3810b);
            mo2256k(c1040q, arrayList8);
            return;
        }
        if (obj instanceof C1435j) {
            c1040q.write(144);
            C1435j c1435j = (C1435j) obj;
            c1435j.getClass();
            ArrayList arrayList9 = new ArrayList(7);
            arrayList9.add(c1435j.f3811a);
            arrayList9.add(c1435j.f3812b);
            arrayList9.add(c1435j.f3813c);
            arrayList9.add(c1435j.f3814d);
            arrayList9.add(c1435j.f3815e);
            arrayList9.add(c1435j.f3816f);
            arrayList9.add(c1435j.f3817g);
            mo2256k(c1040q, arrayList9);
            return;
        }
        if (obj instanceof C1442q) {
            c1040q.write(145);
            C1442q c1442q = (C1442q) obj;
            c1442q.getClass();
            ArrayList arrayList10 = new ArrayList(6);
            arrayList10.add(c1442q.f3842a);
            arrayList10.add(c1442q.f3843b);
            arrayList10.add(c1442q.f3844c);
            arrayList10.add(c1442q.f3845d);
            arrayList10.add(c1442q.f3846e);
            arrayList10.add(c1442q.f3847f);
            mo2256k(c1040q, arrayList10);
            return;
        }
        if (obj instanceof C1446u) {
            c1040q.write(146);
            C1446u c1446u = (C1446u) obj;
            c1446u.getClass();
            ArrayList arrayList11 = new ArrayList(14);
            arrayList11.add(c1446u.f3861a);
            arrayList11.add(c1446u.f3862b);
            arrayList11.add(c1446u.f3863c);
            arrayList11.add(c1446u.f3864d);
            arrayList11.add(c1446u.f3865e);
            arrayList11.add(c1446u.f3866f);
            arrayList11.add(c1446u.f3867g);
            arrayList11.add(c1446u.f3868h);
            arrayList11.add(c1446u.f3869i);
            arrayList11.add(c1446u.f3870j);
            arrayList11.add(c1446u.f3871k);
            arrayList11.add(c1446u.f3872l);
            arrayList11.add(c1446u.f3873m);
            arrayList11.add(c1446u.f3874n);
            mo2256k(c1040q, arrayList11);
            return;
        }
        if (obj instanceof C1440o) {
            c1040q.write(147);
            C1440o c1440o = (C1440o) obj;
            c1440o.getClass();
            ArrayList arrayList12 = new ArrayList(2);
            arrayList12.add(c1440o.f3839a);
            arrayList12.add(c1440o.f3840b);
            mo2256k(c1040q, arrayList12);
            return;
        }
        if (obj instanceof C1447v) {
            c1040q.write(148);
            C1447v c1447v = (C1447v) obj;
            c1447v.getClass();
            ArrayList arrayList13 = new ArrayList(7);
            arrayList13.add(c1447v.f3875a);
            arrayList13.add(c1447v.f3876b);
            arrayList13.add(c1447v.f3877c);
            arrayList13.add(c1447v.f3878d);
            arrayList13.add(c1447v.f3879e);
            arrayList13.add(c1447v.f3880f);
            arrayList13.add(c1447v.f3881g);
            mo2256k(c1040q, arrayList13);
            return;
        }
        if (obj instanceof C1448w) {
            c1040q.write(149);
            C1448w c1448w = (C1448w) obj;
            c1448w.getClass();
            ArrayList arrayList14 = new ArrayList(2);
            arrayList14.add(c1448w.f3882a);
            arrayList14.add(c1448w.f3883b);
            mo2256k(c1040q, arrayList14);
            return;
        }
        if (obj instanceof C1450y) {
            c1040q.write(150);
            C1450y c1450y = (C1450y) obj;
            c1450y.getClass();
            ArrayList arrayList15 = new ArrayList(2);
            arrayList15.add(c1450y.f3889a);
            arrayList15.add(c1450y.f3890b);
            mo2256k(c1040q, arrayList15);
            return;
        }
        if (obj instanceof C1421C) {
            c1040q.write(151);
            C1421C c1421c = (C1421C) obj;
            c1421c.getClass();
            ArrayList arrayList16 = new ArrayList(6);
            arrayList16.add(c1421c.f3773a);
            arrayList16.add(c1421c.f3774b);
            arrayList16.add(c1421c.f3775c);
            arrayList16.add(c1421c.f3776d);
            arrayList16.add(c1421c.f3777e);
            arrayList16.add(c1421c.f3778f);
            mo2256k(c1040q, arrayList16);
            return;
        }
        if (obj instanceof C1422D) {
            c1040q.write(152);
            C1422D c1422d = (C1422D) obj;
            c1422d.getClass();
            ArrayList arrayList17 = new ArrayList(3);
            arrayList17.add(c1422d.f3779a);
            arrayList17.add(c1422d.f3780b);
            arrayList17.add(c1422d.f3781c);
            mo2256k(c1040q, arrayList17);
            return;
        }
        if (obj instanceof C1423E) {
            c1040q.write(153);
            C1423E c1423e = (C1423E) obj;
            c1423e.getClass();
            ArrayList arrayList18 = new ArrayList(3);
            arrayList18.add(c1423e.f3782a);
            arrayList18.add(c1423e.f3783b);
            arrayList18.add(c1423e.f3784c);
            mo2256k(c1040q, arrayList18);
            return;
        }
        if (obj instanceof C1438m) {
            c1040q.write(154);
            C1438m c1438m = (C1438m) obj;
            c1438m.getClass();
            ArrayList arrayList19 = new ArrayList(2);
            arrayList19.add(c1438m.f3834a);
            arrayList19.add(c1438m.f3835b);
            mo2256k(c1040q, arrayList19);
            return;
        }
        if (!(obj instanceof C1441p)) {
            super.mo2256k(c1040q, obj);
            return;
        }
        c1040q.write(155);
        C1441p c1441p = (C1441p) obj;
        c1441p.getClass();
        ArrayList arrayList20 = new ArrayList(1);
        arrayList20.add(c1441p.f3841a);
        mo2256k(c1040q, arrayList20);
    }
}
