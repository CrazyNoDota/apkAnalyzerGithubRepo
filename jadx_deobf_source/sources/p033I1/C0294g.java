package p033I1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Trace;
import com.google.firebase.FirebaseCommonRegistrar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p004B.C0050c;
import p013D0.C0136g;
import p024G0.C0214f;
import p040K1.C0446a;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p047M1.C0515c;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0799c;
import p091a.AbstractC0872a;
import p096b0.C1022o;
import p098b2.C1024a;
import p098b2.InterfaceC1027d;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p108e1.C1338n;
import p115g2.C1383g;
import p119h2.C1398f;
import p123i2.C1421C;
import p123i2.C1422D;
import p123i2.C1423E;
import p123i2.C1425G;
import p123i2.C1427b;
import p123i2.C1429d;
import p123i2.C1437l;
import p123i2.C1438m;
import p123i2.C1439n;
import p123i2.C1442q;
import p123i2.C1443r;
import p123i2.C1444s;
import p123i2.EnumC1419A;
import p123i2.EnumC1445t;
import p131k2.C1744h;
import p136m0.C1800h;
import p136m0.C1802j;
import p136m0.C1803k;
import p136m0.C1804l;
import p136m0.C1805m;
import p136m0.C1807o;
import p143o.C1892b;
import p144o0.EnumC1906d;
import p149p1.C1925a;
import p149p1.InterfaceC1927c;
import p156r0.C2032i;
import p166u0.EnumC2097c;
import p176x0.C2142j;
import p179y0.C2156a;
import p179y0.C2157b;
import p179y0.C2162g;
import p179y0.C2163h;
import p179y0.InterfaceC2161f;
import p180y1.C2169d;
import p182z0.InterfaceC2178b;

/* JADX INFO: renamed from: I1.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0294g implements InterfaceC0799c, InterfaceC0797a, InterfaceC1927c, InterfaceC1027d, InterfaceC2178b, InterfaceC2161f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f636f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f637g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f638h;

    public /* synthetic */ C0294g(Object obj, int i3, Object obj2) {
        this.f636f = i3;
        this.f637g = obj;
        this.f638h = obj2;
    }

    /* JADX INFO: renamed from: a */
    public void m744a(C1800h c1800h, ArrayList arrayList) {
        C1439n c1439n;
        C1437l c1437l;
        ArrayList arrayList2;
        Iterator it;
        C1439n c1439n2;
        ArrayList arrayList3;
        C1438m c1438m;
        C1425G c1425g = (C1425G) this.f637g;
        c1425g.getClass();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1805m c1805m = (C1805m) it2.next();
            c1425g.f3794k.put(c1805m.f5034c, c1805m);
        }
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C1805m c1805m2 = (C1805m) it3.next();
            String str = c1805m2.f5036e;
            EnumC1445t enumC1445tM1017H = AbstractC0511a.m1017H(c1805m2.f5035d);
            C1802j c1802jM3729a = c1805m2.m3729a();
            if (c1802jM3729a == null) {
                c1439n = null;
            } else {
                Long lValueOf = Long.valueOf(c1802jM3729a.f5015b);
                c1439n = new C1439n();
                c1439n.f3836a = lValueOf;
                String str2 = c1802jM3729a.f5014a;
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c1439n.f3837b = str2;
                String str3 = c1802jM3729a.f5016c;
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c1439n.f3838c = str3;
            }
            ArrayList arrayList5 = c1805m2.f5041j;
            if (arrayList5 == null) {
                c1437l = c1437lM1034s;
                arrayList2 = arrayList4;
                it = it3;
                c1439n2 = c1439n;
                arrayList3 = null;
            } else {
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    C1804l c1804l = (C1804l) it4.next();
                    String str4 = c1804l.f5027b;
                    ArrayList arrayList7 = c1804l.f5030e;
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it5 = it3;
                    Iterator it6 = c1804l.f5029d.f1779a.iterator();
                    while (it6.hasNext()) {
                        Iterator it7 = it6;
                        C1803k c1803k = (C1803k) it6.next();
                        Iterator it8 = it4;
                        String str5 = c1803k.f5020a;
                        C1437l c1437l2 = c1437lM1034s;
                        Long lValueOf2 = Long.valueOf(c1803k.f5021b);
                        ArrayList arrayList9 = arrayList4;
                        Long lValueOf3 = Long.valueOf(c1803k.f5024e);
                        C1439n c1439n3 = c1439n;
                        int i3 = c1803k.f5025f;
                        EnumC1419A enumC1419A = i3 != 1 ? i3 != 2 ? EnumC1419A.f3767i : EnumC1419A.f3765g : EnumC1419A.f3766h;
                        C1442q c1442q = new C1442q();
                        c1442q.f3842a = lValueOf3;
                        c1442q.f3843b = enumC1419A;
                        c1442q.f3844c = lValueOf2;
                        String str6 = c1803k.f5023d;
                        if (str6 == null) {
                            throw new IllegalStateException("Nonnull field \"billingPeriod\" is null.");
                        }
                        c1442q.f3845d = str6;
                        if (str5 == null) {
                            throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                        }
                        c1442q.f3846e = str5;
                        String str7 = c1803k.f5022c;
                        if (str7 == null) {
                            throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                        }
                        c1442q.f3847f = str7;
                        arrayList8.add(c1442q);
                        it4 = it8;
                        it6 = it7;
                        c1437lM1034s = c1437l2;
                        arrayList4 = arrayList9;
                        c1439n = c1439n3;
                    }
                    C1437l c1437l3 = c1437lM1034s;
                    ArrayList arrayList10 = arrayList4;
                    Iterator it9 = it4;
                    C1439n c1439n4 = c1439n;
                    if (c1804l.f5031f == null) {
                        c1438m = null;
                    } else {
                        Long lValueOf4 = Long.valueOf(r0.f83b);
                        Long lValueOf5 = Long.valueOf(r0.f84c);
                        c1438m = new C1438m();
                        c1438m.f3834a = lValueOf4;
                        c1438m.f3835b = lValueOf5;
                    }
                    C1421C c1421c = new C1421C();
                    String str8 = c1804l.f5026a;
                    if (str8 == null) {
                        throw new IllegalStateException("Nonnull field \"basePlanId\" is null.");
                    }
                    c1421c.f3773a = str8;
                    c1421c.f3774b = str4;
                    String str9 = c1804l.f5028c;
                    if (str9 == null) {
                        throw new IllegalStateException("Nonnull field \"offerToken\" is null.");
                    }
                    c1421c.f3775c = str9;
                    if (arrayList7 == null) {
                        throw new IllegalStateException("Nonnull field \"offerTags\" is null.");
                    }
                    c1421c.f3776d = arrayList7;
                    c1421c.f3777e = arrayList8;
                    c1421c.f3778f = c1438m;
                    arrayList6.add(c1421c);
                    it3 = it5;
                    it4 = it9;
                    c1437lM1034s = c1437l3;
                    arrayList4 = arrayList10;
                    c1439n = c1439n4;
                }
                c1437l = c1437lM1034s;
                arrayList2 = arrayList4;
                it = it3;
                c1439n2 = c1439n;
                arrayList3 = arrayList6;
            }
            C1443r c1443r = new C1443r();
            String str10 = c1805m2.f5038g;
            if (str10 == null) {
                throw new IllegalStateException("Nonnull field \"description\" is null.");
            }
            c1443r.f3848a = str10;
            String str11 = c1805m2.f5037f;
            if (str11 == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            c1443r.f3849b = str11;
            String str12 = c1805m2.f5034c;
            if (str12 == null) {
                throw new IllegalStateException("Nonnull field \"productId\" is null.");
            }
            c1443r.f3850c = str12;
            c1443r.f3851d = enumC1445tM1017H;
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"title\" is null.");
            }
            c1443r.f3852e = str;
            c1443r.f3853f = c1439n2;
            c1443r.f3854g = arrayList3;
            ArrayList arrayList11 = arrayList2;
            arrayList11.add(c1443r);
            it3 = it;
            arrayList4 = arrayList11;
            c1437lM1034s = c1437l;
        }
        C1444s c1444s = new C1444s();
        c1444s.f3855a = c1437lM1034s;
        c1444s.f3856b = arrayList4;
        ((C1383g) this.f638h).m3049a(c1444s);
    }

    @Override // p179y0.InterfaceC2161f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C2163h c2163h = (C2163h) this.f637g;
        C2156a c2156a = c2163h.f5836i;
        int i3 = c2156a.f5821b;
        C2032i c2032i = (C2032i) this.f638h;
        ArrayList arrayListM3994d = c2163h.m3994d(sQLiteDatabase, c2032i, i3);
        for (EnumC1906d enumC1906d : EnumC1906d.values()) {
            if (enumC1906d != c2032i.f5599c) {
                int size = c2156a.f5821b - arrayListM3994d.size();
                if (size <= 0) {
                    break;
                }
                C1744h c1744hM3894a = C2032i.m3894a();
                c1744hM3894a.m3663x(c2032i.f5597a);
                if (enumC1906d == null) {
                    throw new NullPointerException("Null priority");
                }
                c1744hM3894a.f4816i = enumC1906d;
                c1744hM3894a.f4815h = c2032i.f5598b;
                arrayListM3994d.addAll(c2163h.m3994d(sQLiteDatabase, c1744hM3894a.m3658r(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i4 = 0; i4 < arrayListM3994d.size(); i4++) {
            sb.append(((C2157b) arrayListM3994d.get(i4)).f5825a);
            if (i4 < arrayListM3994d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j3 = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j3));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j3), hashSet);
                }
                hashSet.add(new C2162g(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListM3994d.listIterator();
        while (listIterator.hasNext()) {
            C2157b c2157b = (C2157b) listIterator.next();
            if (map.containsKey(Long.valueOf(c2157b.f5825a))) {
                C1338n c1338nM3893c = c2157b.f5827c.m3893c();
                long j4 = c2157b.f5825a;
                for (C2162g c2162g : (Set) map.get(Long.valueOf(j4))) {
                    c1338nM3893c.m3016g(c2162g.f5830a, c2162g.f5831b);
                }
                listIterator.set(new C2157b(j4, c2157b.f5826b, c1338nM3893c.m3017i()));
            }
        }
        return arrayListM3994d;
    }

    /* JADX INFO: renamed from: b */
    public void m745b(C1024a c1024a) {
        List listEmptyList;
        ((C2169d) this.f637g).getClass();
        JSONObject jSONObject = (JSONObject) c1024a.f2902g;
        String strOptString = jSONObject.optString("externalTransactionToken");
        String strOptString2 = jSONObject.optString("originalExternalTransactionId");
        if (strOptString2.isEmpty()) {
            strOptString2 = null;
        }
        ArrayList<C1807o> arrayList = (ArrayList) c1024a.f2903h;
        if (arrayList.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (C1807o c1807o : arrayList) {
                String str = c1807o.f5045a;
                EnumC1445t enumC1445tM1017H = AbstractC0511a.m1017H(c1807o.f5046b);
                C1423E c1423e = new C1423E();
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                c1423e.f3782a = str;
                c1423e.f3783b = c1807o.f5047c;
                c1423e.f3784c = enumC1445tM1017H;
                arrayList2.add(c1423e);
            }
            listEmptyList = arrayList2;
        }
        C1422D c1422d = new C1422D();
        c1422d.f3779a = strOptString2;
        if (strOptString == null) {
            throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
        }
        c1422d.f3780b = strOptString;
        if (listEmptyList == null) {
            throw new IllegalStateException("Nonnull field \"products\" is null.");
        }
        c1422d.f3781c = listEmptyList;
        C0214f c0214f = new C0214f(12);
        C1022o c1022o = (C1022o) this.f638h;
        c1022o.getClass();
        new C0271C((InterfaceC1030g) c1022o.f2897g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling", (InterfaceC1035l) C1429d.f3800d, (C0214f) null).m699o(new ArrayList(Collections.singletonList(c1422d)), new C0294g(c0214f, 9, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"));
    }

    @Override // p081W0.InterfaceC0799c
    /* JADX INFO: renamed from: c */
    public void mo428c(AbstractC0804h abstractC0804h) {
        switch (this.f636f) {
            case 0:
                ((AbstractServiceC0296i) this.f637g).m748a((Intent) this.f638h);
                break;
            default:
                ((C1398f) this.f637g).getClass();
                boolean zMo1493f = abstractC0804h.mo1493f();
                C0515c c0515c = (C0515c) this.f638h;
                if (!zMo1493f) {
                    Exception excMo1489b = abstractC0804h.mo1489b();
                    String message = excMo1489b != null ? excMo1489b.getMessage() : null;
                    HashMap map = new HashMap();
                    map.put("code", "unknown");
                    if (excMo1489b != null) {
                        map.put("message", excMo1489b.getMessage());
                    } else {
                        map.put("message", "An unknown error has occurred.");
                    }
                    c0515c.mo1060a("firebase_messaging", message, map);
                } else {
                    c0515c.mo1061b(abstractC0804h.mo1490c());
                }
                break;
        }
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        String strValueOf;
        switch (this.f636f) {
            case 2:
                Context context = (Context) c1338n.mo3010a(Context.class);
                switch (((C0050c) this.f638h).f67f) {
                    case 24:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        strValueOf = applicationInfo == null ? "" : String.valueOf(applicationInfo.targetSdkVersion);
                        break;
                    case 25:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        strValueOf = applicationInfo2 == null ? "" : String.valueOf(applicationInfo2.minSdkVersion);
                        break;
                    case 26:
                        strValueOf = !context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? !context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "embedded" : "" : "auto" : "watch" : "tv";
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        strValueOf = installerPackageName == null ? "" : FirebaseCommonRegistrar.m2940a(installerPackageName);
                        break;
                }
                return new C0446a((String) this.f637g, strValueOf);
            default:
                String str = (String) this.f637g;
                C1925a c1925a = (C1925a) this.f638h;
                try {
                    Trace.beginSection(str);
                    return c1925a.f5366f.mo154d(c1338n);
                } finally {
                    Trace.endSection();
                }
        }
    }

    @Override // p182z0.InterfaceC2178b
    /* JADX INFO: renamed from: e */
    public Object mo746e() {
        switch (this.f636f) {
            case 11:
                C2163h c2163h = (C2163h) ((C2142j) this.f637g).f5787c;
                c2163h.getClass();
                Iterable iterable = (Iterable) this.f638h;
                if (iterable.iterator().hasNext()) {
                    c2163h.m3992a().compileStatement("DELETE FROM events WHERE _id in " + C2163h.m3990h(iterable)).execute();
                    break;
                }
                break;
            default:
                C2142j c2142j = (C2142j) this.f637g;
                c2142j.getClass();
                Iterator it = ((HashMap) this.f638h).entrySet().iterator();
                while (it.hasNext()) {
                    ((C2163h) c2142j.f5793i).m3995e(((Integer) r2.getValue()).intValue(), EnumC2097c.f5702l, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f636f) {
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z3 = obj instanceof List;
                C0136g c0136g = (C0136g) this.f637g;
                if (!z3) {
                    c0136g.m493e(AbstractC0872a.m1662m((String) this.f638h));
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        c0136g.m493e(new C1427b((String) list.get(0), (String) list.get(1), list.get(2)));
                    }
                }
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                boolean z4 = obj instanceof List;
                C0214f c0214f = (C0214f) this.f637g;
                if (!z4) {
                    c0214f.m619i(AbstractC0872a.m1662m((String) this.f638h));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        c0214f.m619i(new C1427b((String) list2.get(0), (String) list2.get(1), list2.get(2)));
                    }
                }
                break;
            default:
                boolean z5 = obj instanceof List;
                C0214f c0214f2 = (C0214f) this.f637g;
                if (!z5) {
                    c0214f2.m619i(AbstractC0872a.m1662m((String) this.f638h));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        c0214f2.m619i(new C1427b((String) list3.get(0), (String) list3.get(1), list3.get(2)));
                    }
                }
                break;
        }
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        C0299l c0299l = (C0299l) this.f637g;
        String str = (String) this.f638h;
        synchronized (c0299l) {
            ((C1892b) c0299l.f656b).remove(str);
        }
        return abstractC0804h;
    }
}
