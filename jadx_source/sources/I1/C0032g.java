package I1;

import B.C0002c;
import a.AbstractC0119a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Trace;
import b2.C0184a;
import com.google.firebase.FirebaseCommonRegistrar;
import g2.C0340g;
import h2.C0349f;
import i2.C0366C;
import i2.C0367D;
import i2.C0368E;
import i2.C0370G;
import i2.C0372b;
import i2.C0374d;
import i2.C0382l;
import i2.C0383m;
import i2.C0384n;
import i2.C0387q;
import i2.C0388r;
import i2.C0389s;
import i2.EnumC0364A;
import i2.EnumC0390t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k2.C0507h;
import m0.C0547h;
import m0.C0549j;
import o.C0609b;
import o0.EnumC0623d;
import org.json.JSONObject;
import p1.C0630a;
import x0.C0725j;
import y0.C0729a;
import y0.C0730b;
import y0.C0735g;
import y0.C0736h;
import y0.InterfaceC0734f;
import z0.InterfaceC0744b;

/* JADX INFO: renamed from: I1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0032g implements W0.c, W0.a, p1.c, b2.d, InterfaceC0744b, InterfaceC0734f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f600h;

    public /* synthetic */ C0032g(Object obj, int i3, Object obj2) {
        this.f598f = i3;
        this.f599g = obj;
        this.f600h = obj2;
    }

    public void a(C0547h c0547h, ArrayList arrayList) {
        C0384n c0384n;
        C0382l c0382l;
        ArrayList arrayList2;
        Iterator it;
        C0384n c0384n2;
        ArrayList arrayList3;
        C0383m c0383m;
        C0370G c0370g = (C0370G) this.f599g;
        c0370g.getClass();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m0.m mVar = (m0.m) it2.next();
            c0370g.f3632k.put(mVar.f4808c, mVar);
        }
        C0382l c0382lS = M0.a.s(c0547h);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m0.m mVar2 = (m0.m) it3.next();
            String str = mVar2.e;
            EnumC0390t enumC0390tH = M0.a.H(mVar2.f4809d);
            C0549j c0549jA = mVar2.a();
            if (c0549jA == null) {
                c0384n = null;
            } else {
                Long lValueOf = Long.valueOf(c0549jA.f4792b);
                c0384n = new C0384n();
                c0384n.f3673a = lValueOf;
                String str2 = c0549jA.f4791a;
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                }
                c0384n.f3674b = str2;
                String str3 = c0549jA.f4793c;
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                }
                c0384n.f3675c = str3;
            }
            ArrayList arrayList5 = mVar2.f4814j;
            if (arrayList5 == null) {
                c0382l = c0382lS;
                arrayList2 = arrayList4;
                it = it3;
                c0384n2 = c0384n;
                arrayList3 = null;
            } else {
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    m0.l lVar = (m0.l) it4.next();
                    String str4 = lVar.f4802b;
                    ArrayList arrayList7 = lVar.e;
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it5 = it3;
                    Iterator it6 = lVar.f4804d.f1702a.iterator();
                    while (it6.hasNext()) {
                        Iterator it7 = it6;
                        m0.k kVar = (m0.k) it6.next();
                        Iterator it8 = it4;
                        String str5 = kVar.f4796a;
                        C0382l c0382l2 = c0382lS;
                        Long lValueOf2 = Long.valueOf(kVar.f4797b);
                        ArrayList arrayList9 = arrayList4;
                        Long lValueOf3 = Long.valueOf(kVar.e);
                        C0384n c0384n3 = c0384n;
                        int i3 = kVar.f4800f;
                        EnumC0364A enumC0364A = i3 != 1 ? i3 != 2 ? EnumC0364A.f3606i : EnumC0364A.f3604g : EnumC0364A.f3605h;
                        C0387q c0387q = new C0387q();
                        c0387q.f3679a = lValueOf3;
                        c0387q.f3680b = enumC0364A;
                        c0387q.f3681c = lValueOf2;
                        String str6 = kVar.f4799d;
                        if (str6 == null) {
                            throw new IllegalStateException("Nonnull field \"billingPeriod\" is null.");
                        }
                        c0387q.f3682d = str6;
                        if (str5 == null) {
                            throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
                        }
                        c0387q.e = str5;
                        String str7 = kVar.f4798c;
                        if (str7 == null) {
                            throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
                        }
                        c0387q.f3683f = str7;
                        arrayList8.add(c0387q);
                        it4 = it8;
                        it6 = it7;
                        c0382lS = c0382l2;
                        arrayList4 = arrayList9;
                        c0384n = c0384n3;
                    }
                    C0382l c0382l3 = c0382lS;
                    ArrayList arrayList10 = arrayList4;
                    Iterator it9 = it4;
                    C0384n c0384n4 = c0384n;
                    if (lVar.f4805f == null) {
                        c0383m = null;
                    } else {
                        Long lValueOf4 = Long.valueOf(r0.f77b);
                        Long lValueOf5 = Long.valueOf(r0.f78c);
                        c0383m = new C0383m();
                        c0383m.f3671a = lValueOf4;
                        c0383m.f3672b = lValueOf5;
                    }
                    C0366C c0366c = new C0366C();
                    String str8 = lVar.f4801a;
                    if (str8 == null) {
                        throw new IllegalStateException("Nonnull field \"basePlanId\" is null.");
                    }
                    c0366c.f3612a = str8;
                    c0366c.f3613b = str4;
                    String str9 = lVar.f4803c;
                    if (str9 == null) {
                        throw new IllegalStateException("Nonnull field \"offerToken\" is null.");
                    }
                    c0366c.f3614c = str9;
                    if (arrayList7 == null) {
                        throw new IllegalStateException("Nonnull field \"offerTags\" is null.");
                    }
                    c0366c.f3615d = arrayList7;
                    c0366c.e = arrayList8;
                    c0366c.f3616f = c0383m;
                    arrayList6.add(c0366c);
                    it3 = it5;
                    it4 = it9;
                    c0382lS = c0382l3;
                    arrayList4 = arrayList10;
                    c0384n = c0384n4;
                }
                c0382l = c0382lS;
                arrayList2 = arrayList4;
                it = it3;
                c0384n2 = c0384n;
                arrayList3 = arrayList6;
            }
            C0388r c0388r = new C0388r();
            String str10 = mVar2.f4811g;
            if (str10 == null) {
                throw new IllegalStateException("Nonnull field \"description\" is null.");
            }
            c0388r.f3684a = str10;
            String str11 = mVar2.f4810f;
            if (str11 == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            c0388r.f3685b = str11;
            String str12 = mVar2.f4808c;
            if (str12 == null) {
                throw new IllegalStateException("Nonnull field \"productId\" is null.");
            }
            c0388r.f3686c = str12;
            c0388r.f3687d = enumC0390tH;
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"title\" is null.");
            }
            c0388r.e = str;
            c0388r.f3688f = c0384n2;
            c0388r.f3689g = arrayList3;
            ArrayList arrayList11 = arrayList2;
            arrayList11.add(c0388r);
            it3 = it;
            arrayList4 = arrayList11;
            c0382lS = c0382l;
        }
        C0389s c0389s = new C0389s();
        c0389s.f3690a = c0382lS;
        c0389s.f3691b = arrayList4;
        ((C0340g) this.f600h).a(c0389s);
    }

    @Override // y0.InterfaceC0734f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C0736h c0736h = (C0736h) this.f599g;
        C0729a c0729a = c0736h.f5573i;
        int i3 = c0729a.f5559b;
        r0.i iVar = (r0.i) this.f600h;
        ArrayList arrayListD = c0736h.d(sQLiteDatabase, iVar, i3);
        for (EnumC0623d enumC0623d : EnumC0623d.values()) {
            if (enumC0623d != iVar.f5348c) {
                int size = c0729a.f5559b - arrayListD.size();
                if (size <= 0) {
                    break;
                }
                C0507h c0507hA = r0.i.a();
                c0507hA.x(iVar.f5346a);
                if (enumC0623d == null) {
                    throw new NullPointerException("Null priority");
                }
                c0507hA.f4601i = enumC0623d;
                c0507hA.f4600h = iVar.f5347b;
                arrayListD.addAll(c0736h.d(sQLiteDatabase, c0507hA.r(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i4 = 0; i4 < arrayListD.size(); i4++) {
            sb.append(((C0730b) arrayListD.get(i4)).f5562a);
            if (i4 < arrayListD.size() - 1) {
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
                hashSet.add(new C0735g(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListD.listIterator();
        while (listIterator.hasNext()) {
            C0730b c0730b = (C0730b) listIterator.next();
            if (map.containsKey(Long.valueOf(c0730b.f5562a))) {
                e1.n nVarC = c0730b.f5564c.c();
                long j4 = c0730b.f5562a;
                for (C0735g c0735g : (Set) map.get(Long.valueOf(j4))) {
                    nVarC.g(c0735g.f5567a, c0735g.f5568b);
                }
                listIterator.set(new C0730b(j4, c0730b.f5563b, nVarC.i()));
            }
        }
        return arrayListD;
    }

    public void b(C0184a c0184a) {
        List listEmptyList;
        ((y1.d) this.f599g).getClass();
        JSONObject jSONObject = (JSONObject) c0184a.f2767g;
        String strOptString = jSONObject.optString("externalTransactionToken");
        String strOptString2 = jSONObject.optString("originalExternalTransactionId");
        if (strOptString2.isEmpty()) {
            strOptString2 = null;
        }
        ArrayList<m0.o> arrayList = (ArrayList) c0184a.f2768h;
        if (arrayList.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (m0.o oVar : arrayList) {
                String str = oVar.f4818a;
                EnumC0390t enumC0390tH = M0.a.H(oVar.f4819b);
                C0368E c0368e = new C0368E();
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                c0368e.f3620a = str;
                c0368e.f3621b = oVar.f4820c;
                c0368e.f3622c = enumC0390tH;
                arrayList2.add(c0368e);
            }
            listEmptyList = arrayList2;
        }
        C0367D c0367d = new C0367D();
        c0367d.f3617a = strOptString2;
        if (strOptString == null) {
            throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
        }
        c0367d.f3618b = strOptString;
        if (listEmptyList == null) {
            throw new IllegalStateException("Nonnull field \"products\" is null.");
        }
        c0367d.f3619c = listEmptyList;
        G0.f fVar = new G0.f(12);
        b0.o oVar2 = (b0.o) this.f600h;
        oVar2.getClass();
        new C((b2.g) oVar2.f2762g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling", (b2.l) C0374d.f3638d, (G0.f) null).o(new ArrayList(Collections.singletonList(c0367d)), new C0032g(fVar, 9, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"));
    }

    @Override // W0.c
    public void c(W0.h hVar) {
        switch (this.f598f) {
            case 0:
                ((AbstractServiceC0034i) this.f599g).a((Intent) this.f600h);
                break;
            default:
                ((C0349f) this.f599g).getClass();
                boolean zF = hVar.f();
                M1.c cVar = (M1.c) this.f600h;
                if (!zF) {
                    Exception excB = hVar.b();
                    String message = excB != null ? excB.getMessage() : null;
                    HashMap map = new HashMap();
                    map.put("code", "unknown");
                    if (excB != null) {
                        map.put("message", excB.getMessage());
                    } else {
                        map.put("message", "An unknown error has occurred.");
                    }
                    cVar.a("firebase_messaging", message, map);
                } else {
                    cVar.b(hVar.c());
                }
                break;
        }
    }

    @Override // p1.c
    public Object d(e1.n nVar) {
        String strValueOf;
        switch (this.f598f) {
            case 2:
                Context context = (Context) nVar.a(Context.class);
                switch (((C0002c) this.f600h).f63f) {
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
                        strValueOf = installerPackageName == null ? "" : FirebaseCommonRegistrar.a(installerPackageName);
                        break;
                }
                return new K1.a((String) this.f599g, strValueOf);
            default:
                String str = (String) this.f599g;
                C0630a c0630a = (C0630a) this.f600h;
                try {
                    Trace.beginSection(str);
                    return c0630a.f5127f.d(nVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    @Override // z0.InterfaceC0744b
    public Object e() {
        switch (this.f598f) {
            case 11:
                C0736h c0736h = (C0736h) ((C0725j) this.f599g).f5528c;
                c0736h.getClass();
                Iterable iterable = (Iterable) this.f600h;
                if (iterable.iterator().hasNext()) {
                    c0736h.a().compileStatement("DELETE FROM events WHERE _id in " + C0736h.h(iterable)).execute();
                    break;
                }
                break;
            default:
                C0725j c0725j = (C0725j) this.f599g;
                c0725j.getClass();
                Iterator it = ((HashMap) this.f600h).entrySet().iterator();
                while (it.hasNext()) {
                    ((C0736h) c0725j.f5533i).e(((Integer) r2.getValue()).intValue(), u0.c.f5447l, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f598f) {
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z3 = obj instanceof List;
                D0.g gVar = (D0.g) this.f599g;
                if (!z3) {
                    gVar.e(AbstractC0119a.m((String) this.f600h));
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        gVar.e(new C0372b((String) list.get(0), (String) list.get(1), list.get(2)));
                    }
                }
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                boolean z4 = obj instanceof List;
                G0.f fVar = (G0.f) this.f599g;
                if (!z4) {
                    fVar.i(AbstractC0119a.m((String) this.f600h));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        fVar.i(new C0372b((String) list2.get(0), (String) list2.get(1), list2.get(2)));
                    }
                }
                break;
            default:
                boolean z5 = obj instanceof List;
                G0.f fVar2 = (G0.f) this.f599g;
                if (!z5) {
                    fVar2.i(AbstractC0119a.m((String) this.f600h));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        fVar2.i(new C0372b((String) list3.get(0), (String) list3.get(1), list3.get(2)));
                    }
                }
                break;
        }
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        C0037l c0037l = (C0037l) this.f599g;
        String str = (String) this.f600h;
        synchronized (c0037l) {
            ((C0609b) c0037l.f618b).remove(str);
        }
        return hVar;
    }
}
