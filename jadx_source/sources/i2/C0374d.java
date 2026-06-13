package i2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: i2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374d extends b2.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0374d f3638d = new C0374d();

    @Override // b2.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        switch (b3) {
            case -127:
                Object objE = e(byteBuffer);
                if (objE == null) {
                    return null;
                }
                return EnumC0381k.values()[((Long) objE).intValue()];
            case -126:
                Object objE2 = e(byteBuffer);
                if (objE2 == null) {
                    return null;
                }
                return EnumC0365B.values()[((Long) objE2).intValue()];
            case -125:
                Object objE3 = e(byteBuffer);
                if (objE3 == null) {
                    return null;
                }
                return EnumC0390t.values()[((Long) objE3).intValue()];
            case -124:
                Object objE4 = e(byteBuffer);
                if (objE4 == null) {
                    return null;
                }
                return EnumC0377g.values()[((Long) objE4).intValue()];
            case -123:
                Object objE5 = e(byteBuffer);
                if (objE5 == null) {
                    return null;
                }
                return EnumC0378h.values()[((Long) objE5).intValue()];
            case -122:
                Object objE6 = e(byteBuffer);
                if (objE6 == null) {
                    return null;
                }
                return EnumC0394x.values()[((Long) objE6).intValue()];
            case -121:
                Object objE7 = e(byteBuffer);
                if (objE7 == null) {
                    return null;
                }
                return EnumC0364A.values()[((Long) objE7).intValue()];
            case -120:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                C0396z c0396z = new C0396z();
                String str = (String) arrayList.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"productId\" is null.");
                }
                c0396z.f3724a = str;
                EnumC0390t enumC0390t = (EnumC0390t) arrayList.get(1);
                if (enumC0390t == null) {
                    throw new IllegalStateException("Nonnull field \"productType\" is null.");
                }
                c0396z.f3725b = enumC0390t;
                return c0396z;
            case -119:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                C0375e c0375e = new C0375e();
                c0375e.f3639a = (String) arrayList2.get(0);
                c0375e.f3640b = (String) arrayList2.get(1);
                return c0375e;
            case -118:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                C0382l c0382l = new C0382l();
                EnumC0381k enumC0381k = (EnumC0381k) arrayList3.get(0);
                if (enumC0381k == null) {
                    throw new IllegalStateException("Nonnull field \"responseCode\" is null.");
                }
                c0382l.f3669a = enumC0381k;
                String str2 = (String) arrayList3.get(1);
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"debugMessage\" is null.");
                }
                c0382l.f3670b = str2;
                return c0382l;
            case -117:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                C0384n c0384n = new C0384n();
                Long l3 = (Long) arrayList4.get(0);
                if (l3 == null) {
                    throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
                }
                c0384n.f3673a = l3;
                String str3 = (String) arrayList4.get(1);
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c0384n.f3674b = str3;
                String str4 = (String) arrayList4.get(2);
                if (str4 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c0384n.f3675c = str4;
                return c0384n;
            case -116:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                C0388r c0388r = new C0388r();
                String str5 = (String) arrayList5.get(0);
                if (str5 == null) {
                    throw new IllegalStateException("Nonnull field \"description\" is null.");
                }
                c0388r.f3684a = str5;
                String str6 = (String) arrayList5.get(1);
                if (str6 == null) {
                    throw new IllegalStateException("Nonnull field \"name\" is null.");
                }
                c0388r.f3685b = str6;
                String str7 = (String) arrayList5.get(2);
                if (str7 == null) {
                    throw new IllegalStateException("Nonnull field \"productId\" is null.");
                }
                c0388r.f3686c = str7;
                EnumC0390t enumC0390t2 = (EnumC0390t) arrayList5.get(3);
                if (enumC0390t2 == null) {
                    throw new IllegalStateException("Nonnull field \"productType\" is null.");
                }
                c0388r.f3687d = enumC0390t2;
                String str8 = (String) arrayList5.get(4);
                if (str8 == null) {
                    throw new IllegalStateException("Nonnull field \"title\" is null.");
                }
                c0388r.e = str8;
                c0388r.f3688f = (C0384n) arrayList5.get(5);
                c0388r.f3689g = (List) arrayList5.get(6);
                return c0388r;
            case -115:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                C0389s c0389s = new C0389s();
                C0382l c0382l2 = (C0382l) arrayList6.get(0);
                if (c0382l2 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c0389s.f3690a = c0382l2;
                List list = (List) arrayList6.get(1);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"productDetails\" is null.");
                }
                c0389s.f3691b = list;
                return c0389s;
            case -114:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                C0376f c0376f = new C0376f();
                C0382l c0382l3 = (C0382l) arrayList7.get(0);
                if (c0382l3 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c0376f.f3641a = c0382l3;
                String str9 = (String) arrayList7.get(1);
                if (str9 == null) {
                    throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                }
                c0376f.f3642b = str9;
                return c0376f;
            case -113:
                ArrayList arrayList8 = (ArrayList) e(byteBuffer);
                C0379i c0379i = new C0379i();
                C0382l c0382l4 = (C0382l) arrayList8.get(0);
                if (c0382l4 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c0379i.f3647a = c0382l4;
                String str10 = (String) arrayList8.get(1);
                if (str10 == null) {
                    throw new IllegalStateException("Nonnull field \"countryCode\" is null.");
                }
                c0379i.f3648b = str10;
                return c0379i;
            case -112:
                ArrayList arrayList9 = (ArrayList) e(byteBuffer);
                C0380j c0380j = new C0380j();
                String str11 = (String) arrayList9.get(0);
                if (str11 == null) {
                    throw new IllegalStateException("Nonnull field \"product\" is null.");
                }
                c0380j.f3649a = str11;
                EnumC0365B enumC0365B = (EnumC0365B) arrayList9.get(1);
                if (enumC0365B == null) {
                    throw new IllegalStateException("Nonnull field \"replacementMode\" is null.");
                }
                c0380j.f3650b = enumC0365B;
                c0380j.f3651c = (String) arrayList9.get(2);
                c0380j.f3652d = (String) arrayList9.get(3);
                c0380j.e = (String) arrayList9.get(4);
                c0380j.f3653f = (String) arrayList9.get(5);
                c0380j.f3654g = (String) arrayList9.get(6);
                return c0380j;
            case -111:
                ArrayList arrayList10 = (ArrayList) e(byteBuffer);
                C0387q c0387q = new C0387q();
                Long l4 = (Long) arrayList10.get(0);
                if (l4 == null) {
                    throw new IllegalStateException("Nonnull field \"billingCycleCount\" is null.");
                }
                c0387q.f3679a = l4;
                EnumC0364A enumC0364A = (EnumC0364A) arrayList10.get(1);
                if (enumC0364A == null) {
                    throw new IllegalStateException("Nonnull field \"recurrenceMode\" is null.");
                }
                c0387q.f3680b = enumC0364A;
                Long l5 = (Long) arrayList10.get(2);
                if (l5 == null) {
                    throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
                }
                c0387q.f3681c = l5;
                String str12 = (String) arrayList10.get(3);
                if (str12 == null) {
                    throw new IllegalStateException("Nonnull field \"billingPeriod\" is null.");
                }
                c0387q.f3682d = str12;
                String str13 = (String) arrayList10.get(4);
                if (str13 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c0387q.e = str13;
                String str14 = (String) arrayList10.get(5);
                if (str14 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c0387q.f3683f = str14;
                return c0387q;
            case -110:
                ArrayList arrayList11 = (ArrayList) e(byteBuffer);
                C0391u c0391u = new C0391u();
                c0391u.f3696a = (String) arrayList11.get(0);
                String str15 = (String) arrayList11.get(1);
                if (str15 == null) {
                    throw new IllegalStateException("Nonnull field \"packageName\" is null.");
                }
                c0391u.f3697b = str15;
                Long l6 = (Long) arrayList11.get(2);
                if (l6 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
                }
                c0391u.f3698c = l6;
                String str16 = (String) arrayList11.get(3);
                if (str16 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c0391u.f3699d = str16;
                String str17 = (String) arrayList11.get(4);
                if (str17 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c0391u.e = str17;
                List list2 = (List) arrayList11.get(5);
                if (list2 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c0391u.f3700f = list2;
                Boolean bool = (Boolean) arrayList11.get(6);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"isAutoRenewing\" is null.");
                }
                c0391u.f3701g = bool;
                String str18 = (String) arrayList11.get(7);
                if (str18 == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c0391u.f3702h = str18;
                String str19 = (String) arrayList11.get(8);
                if (str19 == null) {
                    throw new IllegalStateException("Nonnull field \"developerPayload\" is null.");
                }
                c0391u.f3703i = str19;
                Boolean bool2 = (Boolean) arrayList11.get(9);
                if (bool2 == null) {
                    throw new IllegalStateException("Nonnull field \"isAcknowledged\" is null.");
                }
                c0391u.f3704j = bool2;
                Long l7 = (Long) arrayList11.get(10);
                if (l7 == null) {
                    throw new IllegalStateException("Nonnull field \"quantity\" is null.");
                }
                c0391u.f3705k = l7;
                EnumC0394x enumC0394x = (EnumC0394x) arrayList11.get(11);
                if (enumC0394x == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseState\" is null.");
                }
                c0391u.f3706l = enumC0394x;
                c0391u.f3707m = (C0375e) arrayList11.get(12);
                c0391u.f3708n = (C0385o) arrayList11.get(13);
                return c0391u;
            case -109:
                ArrayList arrayList12 = (ArrayList) e(byteBuffer);
                C0385o c0385o = new C0385o();
                List list3 = (List) arrayList12.get(0);
                if (list3 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c0385o.f3676a = list3;
                String str20 = (String) arrayList12.get(1);
                if (str20 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c0385o.f3677b = str20;
                return c0385o;
            case -108:
                ArrayList arrayList13 = (ArrayList) e(byteBuffer);
                C0392v c0392v = new C0392v();
                Long l8 = (Long) arrayList13.get(0);
                if (l8 == null) {
                    throw new IllegalStateException("Nonnull field \"quantity\" is null.");
                }
                c0392v.f3709a = l8;
                Long l9 = (Long) arrayList13.get(1);
                if (l9 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
                }
                c0392v.f3710b = l9;
                c0392v.f3711c = (String) arrayList13.get(2);
                String str21 = (String) arrayList13.get(3);
                if (str21 == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c0392v.f3712d = str21;
                String str22 = (String) arrayList13.get(4);
                if (str22 == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c0392v.e = str22;
                String str23 = (String) arrayList13.get(5);
                if (str23 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c0392v.f3713f = str23;
                List list4 = (List) arrayList13.get(6);
                if (list4 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c0392v.f3714g = list4;
                return c0392v;
            case -107:
                ArrayList arrayList14 = (ArrayList) e(byteBuffer);
                C0393w c0393w = new C0393w();
                C0382l c0382l5 = (C0382l) arrayList14.get(0);
                if (c0382l5 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c0393w.f3715a = c0382l5;
                List list5 = (List) arrayList14.get(1);
                if (list5 == null) {
                    throw new IllegalStateException("Nonnull field \"purchases\" is null.");
                }
                c0393w.f3716b = list5;
                return c0393w;
            case -106:
                ArrayList arrayList15 = (ArrayList) e(byteBuffer);
                C0395y c0395y = new C0395y();
                C0382l c0382l6 = (C0382l) arrayList15.get(0);
                if (c0382l6 == null) {
                    throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
                }
                c0395y.f3722a = c0382l6;
                List list6 = (List) arrayList15.get(1);
                if (list6 == null) {
                    throw new IllegalStateException("Nonnull field \"purchases\" is null.");
                }
                c0395y.f3723b = list6;
                return c0395y;
            case -105:
                ArrayList arrayList16 = (ArrayList) e(byteBuffer);
                C0366C c0366c = new C0366C();
                String str24 = (String) arrayList16.get(0);
                if (str24 == null) {
                    throw new IllegalStateException("Nonnull field \"basePlanId\" is null.");
                }
                c0366c.f3612a = str24;
                c0366c.f3613b = (String) arrayList16.get(1);
                String str25 = (String) arrayList16.get(2);
                if (str25 == null) {
                    throw new IllegalStateException("Nonnull field \"offerToken\" is null.");
                }
                c0366c.f3614c = str25;
                List list7 = (List) arrayList16.get(3);
                if (list7 == null) {
                    throw new IllegalStateException("Nonnull field \"offerTags\" is null.");
                }
                c0366c.f3615d = list7;
                List list8 = (List) arrayList16.get(4);
                if (list8 == null) {
                    throw new IllegalStateException("Nonnull field \"pricingPhases\" is null.");
                }
                c0366c.e = list8;
                c0366c.f3616f = (C0383m) arrayList16.get(5);
                return c0366c;
            case -104:
                ArrayList arrayList17 = (ArrayList) e(byteBuffer);
                C0367D c0367d = new C0367D();
                c0367d.f3617a = (String) arrayList17.get(0);
                String str26 = (String) arrayList17.get(1);
                if (str26 == null) {
                    throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
                }
                c0367d.f3618b = str26;
                List list9 = (List) arrayList17.get(2);
                if (list9 == null) {
                    throw new IllegalStateException("Nonnull field \"products\" is null.");
                }
                c0367d.f3619c = list9;
                return c0367d;
            case -103:
                ArrayList arrayList18 = (ArrayList) e(byteBuffer);
                C0368E c0368e = new C0368E();
                String str27 = (String) arrayList18.get(0);
                if (str27 == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                c0368e.f3620a = str27;
                c0368e.f3621b = (String) arrayList18.get(1);
                EnumC0390t enumC0390t3 = (EnumC0390t) arrayList18.get(2);
                if (enumC0390t3 == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                c0368e.f3622c = enumC0390t3;
                return c0368e;
            case -102:
                ArrayList arrayList19 = (ArrayList) e(byteBuffer);
                C0383m c0383m = new C0383m();
                Long l10 = (Long) arrayList19.get(0);
                if (l10 == null) {
                    throw new IllegalStateException("Nonnull field \"commitmentPaymentsCount\" is null.");
                }
                c0383m.f3671a = l10;
                Long l11 = (Long) arrayList19.get(1);
                if (l11 == null) {
                    throw new IllegalStateException("Nonnull field \"subsequentCommitmentPaymentsCount\" is null.");
                }
                c0383m.f3672b = l11;
                return c0383m;
            case -101:
                ArrayList arrayList20 = (ArrayList) e(byteBuffer);
                C0386p c0386p = new C0386p();
                Boolean bool3 = (Boolean) arrayList20.get(0);
                if (bool3 == null) {
                    throw new IllegalStateException("Nonnull field \"enablePrepaidPlans\" is null.");
                }
                c0386p.f3678a = bool3;
                return c0386p;
            default:
                return super.f(b3, byteBuffer);
        }
    }

    @Override // b2.r
    public final void k(b2.q qVar, Object obj) {
        if (obj instanceof EnumC0381k) {
            qVar.write(129);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0381k) obj).f3668f) : null);
            return;
        }
        if (obj instanceof EnumC0365B) {
            qVar.write(130);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0365B) obj).f3611f) : null);
            return;
        }
        if (obj instanceof EnumC0390t) {
            qVar.write(131);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0390t) obj).f3695f) : null);
            return;
        }
        if (obj instanceof EnumC0377g) {
            qVar.write(132);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0377g) obj).f3644f) : null);
            return;
        }
        if (obj instanceof EnumC0378h) {
            qVar.write(133);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0378h) obj).f3646f) : null);
            return;
        }
        if (obj instanceof EnumC0394x) {
            qVar.write(134);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0394x) obj).f3721f) : null);
            return;
        }
        if (obj instanceof EnumC0364A) {
            qVar.write(135);
            k(qVar, obj != null ? Integer.valueOf(((EnumC0364A) obj).f3608f) : null);
            return;
        }
        if (obj instanceof C0396z) {
            qVar.write(136);
            C0396z c0396z = (C0396z) obj;
            c0396z.getClass();
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(c0396z.f3724a);
            arrayList.add(c0396z.f3725b);
            k(qVar, arrayList);
            return;
        }
        if (obj instanceof C0375e) {
            qVar.write(137);
            C0375e c0375e = (C0375e) obj;
            c0375e.getClass();
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(c0375e.f3639a);
            arrayList2.add(c0375e.f3640b);
            k(qVar, arrayList2);
            return;
        }
        if (obj instanceof C0382l) {
            qVar.write(138);
            C0382l c0382l = (C0382l) obj;
            c0382l.getClass();
            ArrayList arrayList3 = new ArrayList(2);
            arrayList3.add(c0382l.f3669a);
            arrayList3.add(c0382l.f3670b);
            k(qVar, arrayList3);
            return;
        }
        if (obj instanceof C0384n) {
            qVar.write(139);
            C0384n c0384n = (C0384n) obj;
            c0384n.getClass();
            ArrayList arrayList4 = new ArrayList(3);
            arrayList4.add(c0384n.f3673a);
            arrayList4.add(c0384n.f3674b);
            arrayList4.add(c0384n.f3675c);
            k(qVar, arrayList4);
            return;
        }
        if (obj instanceof C0388r) {
            qVar.write(140);
            C0388r c0388r = (C0388r) obj;
            c0388r.getClass();
            ArrayList arrayList5 = new ArrayList(7);
            arrayList5.add(c0388r.f3684a);
            arrayList5.add(c0388r.f3685b);
            arrayList5.add(c0388r.f3686c);
            arrayList5.add(c0388r.f3687d);
            arrayList5.add(c0388r.e);
            arrayList5.add(c0388r.f3688f);
            arrayList5.add(c0388r.f3689g);
            k(qVar, arrayList5);
            return;
        }
        if (obj instanceof C0389s) {
            qVar.write(141);
            C0389s c0389s = (C0389s) obj;
            c0389s.getClass();
            ArrayList arrayList6 = new ArrayList(2);
            arrayList6.add(c0389s.f3690a);
            arrayList6.add(c0389s.f3691b);
            k(qVar, arrayList6);
            return;
        }
        if (obj instanceof C0376f) {
            qVar.write(142);
            C0376f c0376f = (C0376f) obj;
            c0376f.getClass();
            ArrayList arrayList7 = new ArrayList(2);
            arrayList7.add(c0376f.f3641a);
            arrayList7.add(c0376f.f3642b);
            k(qVar, arrayList7);
            return;
        }
        if (obj instanceof C0379i) {
            qVar.write(143);
            C0379i c0379i = (C0379i) obj;
            c0379i.getClass();
            ArrayList arrayList8 = new ArrayList(2);
            arrayList8.add(c0379i.f3647a);
            arrayList8.add(c0379i.f3648b);
            k(qVar, arrayList8);
            return;
        }
        if (obj instanceof C0380j) {
            qVar.write(144);
            C0380j c0380j = (C0380j) obj;
            c0380j.getClass();
            ArrayList arrayList9 = new ArrayList(7);
            arrayList9.add(c0380j.f3649a);
            arrayList9.add(c0380j.f3650b);
            arrayList9.add(c0380j.f3651c);
            arrayList9.add(c0380j.f3652d);
            arrayList9.add(c0380j.e);
            arrayList9.add(c0380j.f3653f);
            arrayList9.add(c0380j.f3654g);
            k(qVar, arrayList9);
            return;
        }
        if (obj instanceof C0387q) {
            qVar.write(145);
            C0387q c0387q = (C0387q) obj;
            c0387q.getClass();
            ArrayList arrayList10 = new ArrayList(6);
            arrayList10.add(c0387q.f3679a);
            arrayList10.add(c0387q.f3680b);
            arrayList10.add(c0387q.f3681c);
            arrayList10.add(c0387q.f3682d);
            arrayList10.add(c0387q.e);
            arrayList10.add(c0387q.f3683f);
            k(qVar, arrayList10);
            return;
        }
        if (obj instanceof C0391u) {
            qVar.write(146);
            C0391u c0391u = (C0391u) obj;
            c0391u.getClass();
            ArrayList arrayList11 = new ArrayList(14);
            arrayList11.add(c0391u.f3696a);
            arrayList11.add(c0391u.f3697b);
            arrayList11.add(c0391u.f3698c);
            arrayList11.add(c0391u.f3699d);
            arrayList11.add(c0391u.e);
            arrayList11.add(c0391u.f3700f);
            arrayList11.add(c0391u.f3701g);
            arrayList11.add(c0391u.f3702h);
            arrayList11.add(c0391u.f3703i);
            arrayList11.add(c0391u.f3704j);
            arrayList11.add(c0391u.f3705k);
            arrayList11.add(c0391u.f3706l);
            arrayList11.add(c0391u.f3707m);
            arrayList11.add(c0391u.f3708n);
            k(qVar, arrayList11);
            return;
        }
        if (obj instanceof C0385o) {
            qVar.write(147);
            C0385o c0385o = (C0385o) obj;
            c0385o.getClass();
            ArrayList arrayList12 = new ArrayList(2);
            arrayList12.add(c0385o.f3676a);
            arrayList12.add(c0385o.f3677b);
            k(qVar, arrayList12);
            return;
        }
        if (obj instanceof C0392v) {
            qVar.write(148);
            C0392v c0392v = (C0392v) obj;
            c0392v.getClass();
            ArrayList arrayList13 = new ArrayList(7);
            arrayList13.add(c0392v.f3709a);
            arrayList13.add(c0392v.f3710b);
            arrayList13.add(c0392v.f3711c);
            arrayList13.add(c0392v.f3712d);
            arrayList13.add(c0392v.e);
            arrayList13.add(c0392v.f3713f);
            arrayList13.add(c0392v.f3714g);
            k(qVar, arrayList13);
            return;
        }
        if (obj instanceof C0393w) {
            qVar.write(149);
            C0393w c0393w = (C0393w) obj;
            c0393w.getClass();
            ArrayList arrayList14 = new ArrayList(2);
            arrayList14.add(c0393w.f3715a);
            arrayList14.add(c0393w.f3716b);
            k(qVar, arrayList14);
            return;
        }
        if (obj instanceof C0395y) {
            qVar.write(150);
            C0395y c0395y = (C0395y) obj;
            c0395y.getClass();
            ArrayList arrayList15 = new ArrayList(2);
            arrayList15.add(c0395y.f3722a);
            arrayList15.add(c0395y.f3723b);
            k(qVar, arrayList15);
            return;
        }
        if (obj instanceof C0366C) {
            qVar.write(151);
            C0366C c0366c = (C0366C) obj;
            c0366c.getClass();
            ArrayList arrayList16 = new ArrayList(6);
            arrayList16.add(c0366c.f3612a);
            arrayList16.add(c0366c.f3613b);
            arrayList16.add(c0366c.f3614c);
            arrayList16.add(c0366c.f3615d);
            arrayList16.add(c0366c.e);
            arrayList16.add(c0366c.f3616f);
            k(qVar, arrayList16);
            return;
        }
        if (obj instanceof C0367D) {
            qVar.write(152);
            C0367D c0367d = (C0367D) obj;
            c0367d.getClass();
            ArrayList arrayList17 = new ArrayList(3);
            arrayList17.add(c0367d.f3617a);
            arrayList17.add(c0367d.f3618b);
            arrayList17.add(c0367d.f3619c);
            k(qVar, arrayList17);
            return;
        }
        if (obj instanceof C0368E) {
            qVar.write(153);
            C0368E c0368e = (C0368E) obj;
            c0368e.getClass();
            ArrayList arrayList18 = new ArrayList(3);
            arrayList18.add(c0368e.f3620a);
            arrayList18.add(c0368e.f3621b);
            arrayList18.add(c0368e.f3622c);
            k(qVar, arrayList18);
            return;
        }
        if (obj instanceof C0383m) {
            qVar.write(154);
            C0383m c0383m = (C0383m) obj;
            c0383m.getClass();
            ArrayList arrayList19 = new ArrayList(2);
            arrayList19.add(c0383m.f3671a);
            arrayList19.add(c0383m.f3672b);
            k(qVar, arrayList19);
            return;
        }
        if (!(obj instanceof C0386p)) {
            super.k(qVar, obj);
            return;
        }
        qVar.write(155);
        C0386p c0386p = (C0386p) obj;
        c0386p.getClass();
        ArrayList arrayList20 = new ArrayList(1);
        arrayList20.add(c0386p.f3678a);
        k(qVar, arrayList20);
    }
}
