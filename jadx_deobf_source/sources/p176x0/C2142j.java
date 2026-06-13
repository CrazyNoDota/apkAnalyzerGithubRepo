package p176x0;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.C1265d;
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
import p001A0.InterfaceC0001a;
import p033I1.C0294g;
import p091a.AbstractC0872a;
import p108e1.C1338n;
import p128k.AbstractC1664d0;
import p128k.C1694s0;
import p131k2.C1744h;
import p138m2.C1832F;
import p144o0.C1905c;
import p148p0.C1922a;
import p148p0.C1923b;
import p148p0.C1924c;
import p152q0.C1958h;
import p152q0.C1959i;
import p152q0.C1960j;
import p152q0.C1961k;
import p152q0.C1962l;
import p152q0.C1964n;
import p152q0.EnumC1970t;
import p152q0.EnumC1971u;
import p152q0.EnumC1973w;
import p153q1.C1975b;
import p156r0.AbstractC2036m;
import p156r0.C2031h;
import p156r0.C2032i;
import p156r0.C2034k;
import p159s0.C2057a;
import p159s0.C2062f;
import p159s0.InterfaceC2063g;
import p166u0.C2095a;
import p179y0.C2157b;
import p179y0.C2163h;
import p179y0.InterfaceC2158c;
import p179y0.InterfaceC2159d;
import p182z0.InterfaceC2178b;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: x0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2142j {

    /* JADX INFO: renamed from: a */
    public final Context f5785a;

    /* JADX INFO: renamed from: b */
    public final C2062f f5786b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2159d f5787c;

    /* JADX INFO: renamed from: d */
    public final C2136d f5788d;

    /* JADX INFO: renamed from: e */
    public final Executor f5789e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2179c f5790f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC0001a f5791g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0001a f5792h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2158c f5793i;

    public C2142j(Context context, C2062f c2062f, InterfaceC2159d interfaceC2159d, C2136d c2136d, Executor executor, InterfaceC2179c interfaceC2179c, InterfaceC0001a interfaceC0001a, InterfaceC0001a interfaceC0001a2, InterfaceC2158c interfaceC2158c) {
        this.f5785a = context;
        this.f5786b = c2062f;
        this.f5787c = interfaceC2159d;
        this.f5788d = c2136d;
        this.f5789e = executor;
        this.f5790f = interfaceC2179c;
        this.f5791g = interfaceC0001a;
        this.f5792h = interfaceC0001a2;
        this.f5793i = interfaceC2158c;
    }

    /* JADX INFO: renamed from: a */
    public final void m3986a(C2032i c2032i, int i3) {
        InterfaceC2063g interfaceC2063g;
        C2057a c2057a;
        String str;
        C2057a c2057a2;
        int i4;
        C1265d c1265dM3750c;
        String str2;
        Integer numValueOf;
        String str3;
        C1694s0 c1694s0;
        int i5;
        final C2142j c2142j = this;
        final C2032i c2032i2 = c2032i;
        final int i6 = 1;
        final int i7 = 0;
        InterfaceC2063g interfaceC2063gM3912a = c2142j.f5786b.m3912a(c2032i2.f5597a);
        long jMax = 0;
        while (true) {
            InterfaceC2178b interfaceC2178b = new InterfaceC2178b(c2142j) { // from class: x0.h

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C2142j f5780g;

                {
                    this.f5780g = c2142j;
                }

                @Override // p182z0.InterfaceC2178b
                /* JADX INFO: renamed from: e */
                public final Object mo746e() {
                    Boolean bool;
                    switch (i7) {
                        case 0:
                            C2032i c2032i3 = c2032i2;
                            C2163h c2163h = (C2163h) this.f5780g.f5787c;
                            SQLiteDatabase sQLiteDatabaseM3992a = c2163h.m3992a();
                            sQLiteDatabaseM3992a.beginTransaction();
                            try {
                                Long lM3989b = C2163h.m3989b(sQLiteDatabaseM3992a, c2032i3);
                                if (lM3989b == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c2163h.m3992a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM3989b.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM3992a.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseM3992a.endTransaction();
                            }
                        default:
                            C2163h c2163h2 = (C2163h) this.f5780g.f5787c;
                            c2163h2.getClass();
                            return (Iterable) c2163h2.m3993c(new C0294g(c2163h2, 13, c2032i2));
                    }
                }
            };
            C2163h c2163h = (C2163h) c2142j.f5790f;
            if (!((Boolean) c2163h.m3996g(interfaceC2178b)).booleanValue()) {
                c2163h.m3996g(new C2141i(jMax, c2142j, c2032i2));
                return;
            }
            Iterable iterable = (Iterable) c2163h.m3996g(new InterfaceC2178b(c2142j) { // from class: x0.h

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C2142j f5780g;

                {
                    this.f5780g = c2142j;
                }

                @Override // p182z0.InterfaceC2178b
                /* JADX INFO: renamed from: e */
                public final Object mo746e() {
                    Boolean bool;
                    switch (i6) {
                        case 0:
                            C2032i c2032i3 = c2032i2;
                            C2163h c2163h2 = (C2163h) this.f5780g.f5787c;
                            SQLiteDatabase sQLiteDatabaseM3992a = c2163h2.m3992a();
                            sQLiteDatabaseM3992a.beginTransaction();
                            try {
                                Long lM3989b = C2163h.m3989b(sQLiteDatabaseM3992a, c2032i3);
                                if (lM3989b == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c2163h2.m3992a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM3989b.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM3992a.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseM3992a.endTransaction();
                            }
                        default:
                            C2163h c2163h22 = (C2163h) this.f5780g.f5787c;
                            c2163h22.getClass();
                            return (Iterable) c2163h22.m3993c(new C0294g(c2163h22, 13, c2032i2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            byte[] bArr = c2032i2.f5598b;
            if (interfaceC2063gM3912a == null) {
                AbstractC0872a.m1664n("Uploader", "Unknown backend for %s, deleting event batch for it...", c2032i2);
                c2057a2 = new C2057a(-1L, 3);
                interfaceC2063g = interfaceC2063gM3912a;
            } else {
                ArrayList<C2031h> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2157b) it.next()).f5827c);
                }
                String str4 = "proto";
                if ((bArr != null ? i6 : i7) != 0) {
                    InterfaceC2158c interfaceC2158c = c2142j.f5793i;
                    Objects.requireNonNull(interfaceC2158c);
                    C2095a c2095a = (C2095a) c2163h.m3996g(new C1832F(23, interfaceC2158c));
                    C1338n c1338n = new C1338n();
                    c1338n.f3506e = new HashMap();
                    c1338n.f3504c = Long.valueOf(c2142j.f5791g.mo0a());
                    c1338n.f3505d = Long.valueOf(c2142j.f5792h.mo0a());
                    c1338n.f3502a = "GDT_CLIENT_METRICS";
                    C1905c c1905c = new C1905c("proto");
                    c2095a.getClass();
                    C1744h c1744h = AbstractC2036m.f5609a;
                    c1744h.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c1744h.m3661u(c2095a, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c1338n.f3503b = new C2034k(c1905c, byteArrayOutputStream.toByteArray());
                    arrayList.add(((C1924c) interfaceC2063gM3912a).m3794a(c1338n.m3017i()));
                }
                C1924c c1924c = (C1924c) interfaceC2063gM3912a;
                HashMap map = new HashMap();
                for (C2031h c2031h : arrayList) {
                    String str5 = c2031h.f5591a;
                    if (map.containsKey(str5)) {
                        ((List) map.get(str5)).add(c2031h);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c2031h);
                        map.put(str5, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    C2031h c2031h2 = (C2031h) ((List) entry.getValue()).get(0);
                    EnumC1973w enumC1973w = EnumC1973w.f5486f;
                    long jMo0a = c1924c.f5359f.mo0a();
                    long jMo0a2 = c1924c.f5358e.mo0a();
                    C1960j c1960j = new C1960j(new C1958h(Integer.valueOf(c2031h2.m3892b("sdk-version")), c2031h2.m3891a("model"), c2031h2.m3891a("hardware"), c2031h2.m3891a("device"), c2031h2.m3891a("product"), c2031h2.m3891a("os-uild"), c2031h2.m3891a("manufacturer"), c2031h2.m3891a("fingerprint"), c2031h2.m3891a("locale"), c2031h2.m3891a("country"), c2031h2.m3891a("mcc_mnc"), c2031h2.m3891a("application_build")));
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
                        C2031h c2031h3 = (C2031h) it3.next();
                        InterfaceC2063g interfaceC2063g2 = interfaceC2063gM3912a;
                        C2034k c2034k = c2031h3.f5593c;
                        Iterator it5 = it3;
                        C1905c c1905c2 = c2034k.f5606a;
                        boolean zEquals = c1905c2.equals(new C1905c(str4));
                        byte[] bArr2 = c2034k.f5607b;
                        if (zEquals) {
                            c1694s0 = new C1694s0();
                            c1694s0.f4681i = bArr2;
                            str3 = str4;
                        } else {
                            str3 = str4;
                            if (c1905c2.equals(new C1905c("json"))) {
                                String str6 = new String(bArr2, Charset.forName("UTF-8"));
                                C1694s0 c1694s02 = new C1694s0();
                                c1694s02.f4682j = str6;
                                c1694s0 = c1694s02;
                            } else {
                                String strM1651g0 = AbstractC0872a.m1651g0("CctTransportBackend");
                                if (Log.isLoggable(strM1651g0, 5)) {
                                    Log.w(strM1651g0, "Received event of unsupported encoding " + c1905c2 + ". Skipping...");
                                }
                                it3 = it5;
                                it2 = it4;
                                interfaceC2063gM3912a = interfaceC2063g2;
                                str4 = str3;
                            }
                        }
                        c1694s0.f4678f = Long.valueOf(c2031h3.f5594d);
                        c1694s0.f4680h = Long.valueOf(c2031h3.f5595e);
                        String str7 = (String) c2031h3.f5596f.get("tz-offset");
                        c1694s0.f4683k = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        c1694s0.f4684l = new C1964n((EnumC1971u) EnumC1971u.f5484f.get(c2031h3.m3892b("net-type")), (EnumC1970t) EnumC1970t.f5482f.get(c2031h3.m3892b("mobile-subtype")));
                        Integer num = c2031h3.f5592b;
                        if (num != null) {
                            c1694s0.f4679g = num;
                        }
                        String strM3551a = ((Long) c1694s0.f4678f) == null ? " eventTimeMs" : "";
                        if (((Long) c1694s0.f4680h) == null) {
                            strM3551a = strM3551a.concat(" eventUptimeMs");
                        }
                        if (((Long) c1694s0.f4683k) == null) {
                            strM3551a = AbstractC1664d0.m3551a(strM3551a, " timezoneOffsetSeconds");
                        }
                        if (!strM3551a.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strM3551a));
                        }
                        arrayList4.add(new C1961k(((Long) c1694s0.f4678f).longValue(), (Integer) c1694s0.f4679g, ((Long) c1694s0.f4680h).longValue(), (byte[]) c1694s0.f4681i, (String) c1694s0.f4682j, ((Long) c1694s0.f4683k).longValue(), (C1964n) c1694s0.f4684l));
                        it3 = it5;
                        it2 = it4;
                        interfaceC2063gM3912a = interfaceC2063g2;
                        str4 = str3;
                    }
                    arrayList3.add(new C1962l(jMo0a, jMo0a2, c1960j, numValueOf, str2, arrayList4));
                    it2 = it2;
                    interfaceC2063gM3912a = interfaceC2063gM3912a;
                    str4 = str4;
                }
                interfaceC2063g = interfaceC2063gM3912a;
                C1959i c1959i = new C1959i(arrayList3);
                URL urlM3793b = c1924c.f5357d;
                if (bArr != null) {
                    try {
                        C1922a c1922aM3792a = C1922a.m3792a(bArr);
                        str = c1922aM3792a.f5350b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = c1922aM3792a.f5349a;
                        if (str8 != null) {
                            urlM3793b = C1924c.m3793b(str8);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c2057a = new C2057a(-1L, 3);
                    }
                } else {
                    str = null;
                }
                try {
                    C1923b c1923b = new C1923b(urlM3793b, c1959i, str);
                    C1832F c1832f = new C1832F(21, c1924c);
                    int i8 = 5;
                    do {
                        c1265dM3750c = c1832f.m3750c(c1923b);
                        URL url = (URL) c1265dM3750c.f3332c;
                        if (url != null) {
                            AbstractC0872a.m1664n("CctTransportBackend", "Following redirect to: %s", url);
                            c1923b = new C1923b(url, c1923b.f5352b, c1923b.f5353c);
                        } else {
                            c1923b = null;
                        }
                        if (c1923b == null) {
                            break;
                        } else {
                            i8--;
                        }
                    } while (i8 >= 1);
                    int i9 = c1265dM3750c.f3330a;
                    if (i9 == 200) {
                        c2057a2 = new C2057a(c1265dM3750c.f3331b, 1);
                    } else {
                        if (i9 >= 500 || i9 == 404) {
                            c2057a = new C2057a(-1L, 2);
                        } else if (i9 == 400) {
                            try {
                                c2057a = new C2057a(-1L, 4);
                            } catch (IOException e) {
                                e = e;
                                AbstractC0872a.m1640Y("CctTransportBackend", "Could not make request to the backend", e);
                                i4 = 2;
                                c2057a2 = new C2057a(-1L, 2);
                            }
                        } else {
                            c2057a = new C2057a(-1L, 3);
                        }
                        c2057a2 = c2057a;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            }
            i4 = 2;
            int i10 = c2057a2.f5627a;
            if (i10 == i4) {
                c2163h.m3996g(new C1975b(this, iterable, c2032i, jMax));
                this.f5788d.m3985a(c2032i, i3 + 1, true);
                return;
            }
            c2163h.m3996g(new C0294g(this, 11, iterable));
            if (i10 == 1) {
                jMax = Math.max(jMax, c2057a2.f5628b);
                if (bArr != null) {
                    c2163h.m3996g(new C1832F(25, this));
                }
            } else {
                if (i10 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it6 = iterable.iterator();
                    while (it6.hasNext()) {
                        String str9 = ((C2157b) it6.next()).f5827c.f5591a;
                        if (map2.containsKey(str9)) {
                            map2.put(str9, Integer.valueOf(((Integer) map2.get(str9)).intValue() + 1));
                        } else {
                            map2.put(str9, 1);
                        }
                    }
                    i5 = 1;
                    c2163h.m3996g(new C0294g(this, 12, map2));
                }
                i6 = i5;
                c2032i2 = c2032i;
                i7 = 0;
                c2142j = this;
                interfaceC2063gM3912a = interfaceC2063g;
            }
            i5 = 1;
            i6 = i5;
            c2032i2 = c2032i;
            i7 = 0;
            c2142j = this;
            interfaceC2063gM3912a = interfaceC2063g;
        }
    }
}
