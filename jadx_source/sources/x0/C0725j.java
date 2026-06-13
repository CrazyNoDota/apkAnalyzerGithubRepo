package x0;

import I1.C0032g;
import a.AbstractC0119a;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.C0275d;
import e1.n;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import k.d0;
import k.s0;
import k2.C0507h;
import m2.C0560F;
import o0.C0622c;
import p0.C0629a;
import q0.l;
import q0.t;
import q0.u;
import q0.w;
import r0.m;
import y0.C0730b;
import y0.C0736h;
import y0.InterfaceC0731c;
import y0.InterfaceC0732d;
import z0.InterfaceC0744b;
import z0.InterfaceC0745c;

/* JADX INFO: renamed from: x0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0725j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0.f f5527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0732d f5528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0719d f5529d;
    public final Executor e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0745c f5530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A0.a f5531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0.a f5532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0731c f5533i;

    public C0725j(Context context, s0.f fVar, InterfaceC0732d interfaceC0732d, C0719d c0719d, Executor executor, InterfaceC0745c interfaceC0745c, A0.a aVar, A0.a aVar2, InterfaceC0731c interfaceC0731c) {
        this.f5526a = context;
        this.f5527b = fVar;
        this.f5528c = interfaceC0732d;
        this.f5529d = c0719d;
        this.e = executor;
        this.f5530f = interfaceC0745c;
        this.f5531g = aVar;
        this.f5532h = aVar2;
        this.f5533i = interfaceC0731c;
    }

    public final void a(r0.i iVar, int i3) {
        s0.g gVar;
        s0.a aVar;
        String str;
        s0.a aVar2;
        int i4;
        C0275d c0275dC;
        String str2;
        Integer numValueOf;
        String str3;
        s0 s0Var;
        int i5;
        final C0725j c0725j = this;
        final r0.i iVar2 = iVar;
        final int i6 = 1;
        final int i7 = 0;
        s0.g gVarA = c0725j.f5527b.a(iVar2.f5346a);
        long jMax = 0;
        while (true) {
            InterfaceC0744b interfaceC0744b = new InterfaceC0744b(c0725j) { // from class: x0.h

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0725j f5521g;

                {
                    this.f5521g = c0725j;
                }

                @Override // z0.InterfaceC0744b
                public final Object e() {
                    Boolean bool;
                    switch (i7) {
                        case 0:
                            r0.i iVar3 = iVar2;
                            C0736h c0736h = (C0736h) this.f5521g.f5528c;
                            SQLiteDatabase sQLiteDatabaseA = c0736h.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = C0736h.b(sQLiteDatabaseA, iVar3);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c0736h.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseA.endTransaction();
                            }
                        default:
                            C0736h c0736h2 = (C0736h) this.f5521g.f5528c;
                            c0736h2.getClass();
                            return (Iterable) c0736h2.c(new C0032g(c0736h2, 13, iVar2));
                    }
                }
            };
            C0736h c0736h = (C0736h) c0725j.f5530f;
            if (!((Boolean) c0736h.g(interfaceC0744b)).booleanValue()) {
                c0736h.g(new C0724i(jMax, c0725j, iVar2));
                return;
            }
            Iterable iterable = (Iterable) c0736h.g(new InterfaceC0744b(c0725j) { // from class: x0.h

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0725j f5521g;

                {
                    this.f5521g = c0725j;
                }

                @Override // z0.InterfaceC0744b
                public final Object e() {
                    Boolean bool;
                    switch (i6) {
                        case 0:
                            r0.i iVar3 = iVar2;
                            C0736h c0736h2 = (C0736h) this.f5521g.f5528c;
                            SQLiteDatabase sQLiteDatabaseA = c0736h2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = C0736h.b(sQLiteDatabaseA, iVar3);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c0736h2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseA.endTransaction();
                            }
                        default:
                            C0736h c0736h22 = (C0736h) this.f5521g.f5528c;
                            c0736h22.getClass();
                            return (Iterable) c0736h22.c(new C0032g(c0736h22, 13, iVar2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            byte[] bArr = iVar2.f5347b;
            if (gVarA == null) {
                AbstractC0119a.n("Uploader", "Unknown backend for %s, deleting event batch for it...", iVar2);
                aVar2 = new s0.a(-1L, 3);
                gVar = gVarA;
            } else {
                ArrayList<r0.h> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0730b) it.next()).f5564c);
                }
                String str4 = "proto";
                if ((bArr != null ? i6 : i7) != 0) {
                    InterfaceC0731c interfaceC0731c = c0725j.f5533i;
                    Objects.requireNonNull(interfaceC0731c);
                    u0.a aVar3 = (u0.a) c0736h.g(new C0560F(23, interfaceC0731c));
                    n nVar = new n();
                    nVar.e = new HashMap();
                    nVar.f3355c = Long.valueOf(c0725j.f5531g.a());
                    nVar.f3356d = Long.valueOf(c0725j.f5532h.a());
                    nVar.f3353a = "GDT_CLIENT_METRICS";
                    C0622c c0622c = new C0622c("proto");
                    aVar3.getClass();
                    C0507h c0507h = m.f5358a;
                    c0507h.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c0507h.u(aVar3, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    nVar.f3354b = new r0.k(c0622c, byteArrayOutputStream.toByteArray());
                    arrayList.add(((p0.c) gVarA).a(nVar.i()));
                }
                p0.c cVar = (p0.c) gVarA;
                HashMap map = new HashMap();
                for (r0.h hVar : arrayList) {
                    String str5 = hVar.f5341a;
                    if (map.containsKey(str5)) {
                        ((List) map.get(str5)).add(hVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hVar);
                        map.put(str5, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    r0.h hVar2 = (r0.h) ((List) entry.getValue()).get(0);
                    w wVar = w.f5240f;
                    long jA = cVar.f5121f.a();
                    long jA2 = cVar.e.a();
                    q0.j jVar = new q0.j(new q0.h(Integer.valueOf(hVar2.b("sdk-version")), hVar2.a("model"), hVar2.a("hardware"), hVar2.a("device"), hVar2.a("product"), hVar2.a("os-uild"), hVar2.a("manufacturer"), hVar2.a("fingerprint"), hVar2.a("locale"), hVar2.a("country"), hVar2.a("mcc_mnc"), hVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = ((List) entry.getValue()).iterator();
                    while (it3.hasNext()) {
                        Iterator it4 = it2;
                        r0.h hVar3 = (r0.h) it3.next();
                        s0.g gVar2 = gVarA;
                        r0.k kVar = hVar3.f5343c;
                        Iterator it5 = it3;
                        C0622c c0622c2 = kVar.f5355a;
                        boolean zEquals = c0622c2.equals(new C0622c(str4));
                        byte[] bArr2 = kVar.f5356b;
                        if (zEquals) {
                            s0Var = new s0();
                            s0Var.f4470i = bArr2;
                            str3 = str4;
                        } else {
                            str3 = str4;
                            if (c0622c2.equals(new C0622c("json"))) {
                                String str6 = new String(bArr2, Charset.forName("UTF-8"));
                                s0 s0Var2 = new s0();
                                s0Var2.f4471j = str6;
                                s0Var = s0Var2;
                            } else {
                                String strG0 = AbstractC0119a.g0("CctTransportBackend");
                                if (Log.isLoggable(strG0, 5)) {
                                    Log.w(strG0, "Received event of unsupported encoding " + c0622c2 + ". Skipping...");
                                }
                                it3 = it5;
                                it2 = it4;
                                gVarA = gVar2;
                                str4 = str3;
                            }
                        }
                        s0Var.f4467f = Long.valueOf(hVar3.f5344d);
                        s0Var.f4469h = Long.valueOf(hVar3.e);
                        String str7 = (String) hVar3.f5345f.get("tz-offset");
                        s0Var.f4472k = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        s0Var.f4473l = new q0.n((u) u.f5238f.get(hVar3.b("net-type")), (t) t.f5236f.get(hVar3.b("mobile-subtype")));
                        Integer num = hVar3.f5342b;
                        if (num != null) {
                            s0Var.f4468g = num;
                        }
                        String strA = ((Long) s0Var.f4467f) == null ? " eventTimeMs" : "";
                        if (((Long) s0Var.f4469h) == null) {
                            strA = strA.concat(" eventUptimeMs");
                        }
                        if (((Long) s0Var.f4472k) == null) {
                            strA = d0.a(strA, " timezoneOffsetSeconds");
                        }
                        if (!strA.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strA));
                        }
                        arrayList4.add(new q0.k(((Long) s0Var.f4467f).longValue(), (Integer) s0Var.f4468g, ((Long) s0Var.f4469h).longValue(), (byte[]) s0Var.f4470i, (String) s0Var.f4471j, ((Long) s0Var.f4472k).longValue(), (q0.n) s0Var.f4473l));
                        it3 = it5;
                        it2 = it4;
                        gVarA = gVar2;
                        str4 = str3;
                    }
                    arrayList3.add(new l(jA, jA2, jVar, numValueOf, str2, arrayList4));
                    it2 = it2;
                    gVarA = gVarA;
                    str4 = str4;
                }
                gVar = gVarA;
                q0.i iVar3 = new q0.i(arrayList3);
                URL urlB = cVar.f5120d;
                if (bArr != null) {
                    try {
                        C0629a c0629aA = C0629a.a(bArr);
                        str = c0629aA.f5113b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = c0629aA.f5112a;
                        if (str8 != null) {
                            urlB = p0.c.b(str8);
                        }
                    } catch (IllegalArgumentException unused3) {
                        aVar = new s0.a(-1L, 3);
                    }
                } else {
                    str = null;
                }
                try {
                    p0.b bVar = new p0.b(urlB, iVar3, str);
                    C0560F c0560f = new C0560F(21, cVar);
                    int i8 = 5;
                    do {
                        c0275dC = c0560f.c(bVar);
                        URL url = (URL) c0275dC.f3189c;
                        if (url != null) {
                            AbstractC0119a.n("CctTransportBackend", "Following redirect to: %s", url);
                            bVar = new p0.b(url, bVar.f5115b, bVar.f5116c);
                        } else {
                            bVar = null;
                        }
                        if (bVar == null) {
                            break;
                        } else {
                            i8--;
                        }
                    } while (i8 >= 1);
                    int i9 = c0275dC.f3187a;
                    if (i9 == 200) {
                        aVar2 = new s0.a(c0275dC.f3188b, 1);
                    } else {
                        if (i9 >= 500 || i9 == 404) {
                            aVar = new s0.a(-1L, 2);
                        } else if (i9 == 400) {
                            try {
                                aVar = new s0.a(-1L, 4);
                            } catch (IOException e) {
                                e = e;
                                AbstractC0119a.Y("CctTransportBackend", "Could not make request to the backend", e);
                                i4 = 2;
                                aVar2 = new s0.a(-1L, 2);
                            }
                        } else {
                            aVar = new s0.a(-1L, 3);
                        }
                        aVar2 = aVar;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            }
            i4 = 2;
            int i10 = aVar2.f5375a;
            if (i10 == i4) {
                c0736h.g(new q1.b(this, iterable, iVar, jMax));
                this.f5529d.a(iVar, i3 + 1, true);
                return;
            }
            c0736h.g(new C0032g(this, 11, iterable));
            if (i10 == 1) {
                jMax = Math.max(jMax, aVar2.f5376b);
                if (bArr != null) {
                    c0736h.g(new C0560F(25, this));
                }
            } else {
                if (i10 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it6 = iterable.iterator();
                    while (it6.hasNext()) {
                        String str9 = ((C0730b) it6.next()).f5564c.f5341a;
                        if (map2.containsKey(str9)) {
                            map2.put(str9, Integer.valueOf(((Integer) map2.get(str9)).intValue() + 1));
                        } else {
                            map2.put(str9, 1);
                        }
                    }
                    i5 = 1;
                    c0736h.g(new C0032g(this, 12, map2));
                }
                i6 = i5;
                iVar2 = iVar;
                i7 = 0;
                c0725j = this;
                gVarA = gVar;
            }
            i5 = 1;
            i6 = i5;
            iVar2 = iVar;
            i7 = 0;
            c0725j = this;
            gVarA = gVar;
        }
    }
}
