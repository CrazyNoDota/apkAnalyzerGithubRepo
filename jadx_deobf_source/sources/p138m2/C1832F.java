package p138m2;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.http.SslError;
import android.util.Log;
import android.view.View;
import android.webkit.WebStorage;
import com.google.crypto.tink.shaded.protobuf.C1265d;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p003A2.AbstractC0011i;
import p033I1.C0271C;
import p033I1.C0305r;
import p040K1.C0447b;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p091a.AbstractC0872a;
import p096b0.C1022o;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1027d;
import p108e1.C1338n;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p142n2.InterfaceC1890c;
import p148p0.C1923b;
import p148p0.C1924c;
import p149p1.C1940p;
import p149p1.InterfaceC1927c;
import p152q0.C1959i;
import p152q0.C1963m;
import p156r0.C2032i;
import p163t1.C2074b;
import p166u0.C2095a;
import p166u0.EnumC2097c;
import p170v1.C2114d;
import p170v1.C2115e;
import p176x0.C2142j;
import p176x0.C2143k;
import p179y0.C2163h;
import p179y0.InterfaceC2158c;
import p179y0.InterfaceC2159d;
import p180y1.C2168c;
import p180y1.C2169d;
import p182z0.InterfaceC2178b;
import p183z1.C2186g;

/* JADX INFO: renamed from: m2.F */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1832F implements InterfaceC1026c, InterfaceC1027d, InterfaceC1890c, InterfaceC1927c, InterfaceC2178b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5118f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f5119g;

    public /* synthetic */ C1832F(int i3, Object obj) {
        this.f5118f = i3;
        this.f5119g = obj;
    }

    @Override // p142n2.InterfaceC1890c
    /* JADX INFO: renamed from: a */
    public boolean mo3749a(View view) {
        int i3 = 0;
        while (true) {
            Class[] clsArr = (Class[]) this.f5119g;
            if (i3 >= clsArr.length) {
                return false;
            }
            if (clsArr[i3].isInstance(view)) {
                return true;
            }
            i3++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        List listM1428X;
        List listM1428X2;
        List listM1428X3;
        List listM1428X4;
        switch (this.f5118f) {
            case 0:
                C1871o c1871o = (C1871o) this.f5119g;
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj2).longValue();
                Object obj3 = list.get(1);
                AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                try {
                    ((C1858d) c1871o.f5234a.f554h).m3751a(jLongValue, new C1879w((String) obj3, c1871o));
                    listM1428X = AbstractC0511a.m1037v(null);
                    break;
                } catch (Throwable th) {
                    listM1428X = AbstractC0776a.m1428X(th);
                }
                c2186g.mo747f(listM1428X);
                return;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                C1867k c1867k = (C1867k) this.f5119g;
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                int i3 = 0;
                Object obj4 = list2.get(0);
                AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslError");
                SslError sslError = (SslError) obj4;
                Object obj5 = list2.get(1);
                AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                EnumC1842P enumC1842P = (EnumC1842P) obj5;
                try {
                } catch (Throwable th2) {
                    listM1428X2 = AbstractC0776a.m1428X(th2);
                }
                switch (enumC1842P.ordinal()) {
                    case 0:
                        i3 = 4;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case 1:
                        i3 = 1;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case 2:
                        i3 = 2;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case 3:
                        i3 = 5;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case 4:
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case 5:
                        i3 = 3;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                    case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                        c1867k.f5222a.getClass();
                        throw new IllegalArgumentException(enumC1842P + " doesn't represent a native value.");
                    default:
                        i3 = -1;
                        listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(sslError.hasError(i3)));
                        c2186g.mo747f(listM1428X2);
                        return;
                }
            case 14:
                C1867k c1867k2 = (C1867k) this.f5119g;
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj6 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj6).longValue(), WebStorage.getInstance());
                    listM1428X3 = AbstractC0511a.m1037v(null);
                    break;
                } catch (Throwable th3) {
                    listM1428X3 = AbstractC0776a.m1428X(th3);
                }
                c2186g.mo747f(listM1428X3);
                return;
            default:
                C1871o c1871o2 = (C1871o) this.f5119g;
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj7 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C1858d) c1871o2.f5234a.f554h).m3751a(((Long) obj7).longValue(), new C1853a0(c1871o2));
                    listM1428X4 = AbstractC0511a.m1037v(null);
                    break;
                } catch (Throwable th4) {
                    listM1428X4 = AbstractC0776a.m1428X(th4);
                }
                c2186g.mo747f(listM1428X4);
                return;
        }
    }

    /* JADX INFO: renamed from: c */
    public C1265d m3750c(Object obj) throws IOException {
        C1923b c1923b = (C1923b) obj;
        C1924c c1924c = (C1924c) this.f5119g;
        URL url = c1923b.f5351a;
        String strM1651g0 = AbstractC0872a.m1651g0("CctTransportBackend");
        if (Log.isLoggable(strM1651g0, 4)) {
            Log.i(strM1651g0, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) c1923b.f5351a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1924c.f5360g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.8 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = c1923b.f5353c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C1022o c1022o = c1924c.f5354a;
                    C1959i c1959i = c1923b.f5352b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C2114d c2114d = (C2114d) c1022o.f2897g;
                    C2115e c2115e = new C2115e(bufferedWriter, c2114d.f5723a, c2114d.f5724b, c2114d.f5725c, c2114d.f5726d);
                    c2115e.m3969f(c1959i);
                    c2115e.m3971h();
                    c2115e.f5728b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strM1651g02 = AbstractC0872a.m1651g0("CctTransportBackend");
                    if (Log.isLoggable(strM1651g02, 4)) {
                        Log.i(strM1651g02, String.format("Status Code: %d", numValueOf));
                    }
                    AbstractC0872a.m1664n("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC0872a.m1664n("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C1265d(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C1265d(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C1265d c1265d = new C1265d(responseCode, null, C1963m.m3809a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f5477a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c1265d;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            e = e;
            AbstractC0872a.m1640Y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1265d(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            AbstractC0872a.m1640Y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1265d(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            AbstractC0872a.m1640Y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1265d(400, null, 0L);
        } catch (C2074b e5) {
            e = e5;
            AbstractC0872a.m1640Y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1265d(400, null, 0L);
        }
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        switch (this.f5118f) {
            case 22:
                return this.f5119g;
            default:
                return new C2168c((Context) c1338n.mo3010a(Context.class), ((C1825g) c1338n.mo3010a(C1825g.class)).m3744f(), c1338n.mo3011b(C1940p.m3806a(C2169d.class)), c1338n.mo3012c(C0447b.class), (Executor) c1338n.mo3014e((C1940p) this.f5119g));
        }
    }

    @Override // p182z0.InterfaceC2178b
    /* JADX INFO: renamed from: e */
    public Object mo746e() {
        SQLiteDatabase sQLiteDatabaseM3992a;
        Object obj = this.f5119g;
        switch (this.f5118f) {
            case 23:
                C2163h c2163h = (C2163h) ((InterfaceC2158c) obj);
                c2163h.getClass();
                int i3 = C2095a.f5691e;
                C0271C c0271c = new C0271C();
                c0271c.f547g = null;
                c0271c.f548h = new ArrayList();
                c0271c.f549i = null;
                c0271c.f546f = "";
                HashMap map = new HashMap();
                sQLiteDatabaseM3992a = c2163h.m3992a();
                sQLiteDatabaseM3992a.beginTransaction();
                try {
                    C2095a c2095a = (C2095a) C2163h.m3991i(sQLiteDatabaseM3992a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C0305r(c2163h, map, c0271c, 4));
                    sQLiteDatabaseM3992a.setTransactionSuccessful();
                    return c2095a;
                } finally {
                }
            case 24:
                C2163h c2163h2 = (C2163h) ((InterfaceC2159d) obj);
                long jMo0a = c2163h2.f5834g.mo0a() - c2163h2.f5836i.f5823d;
                sQLiteDatabaseM3992a = c2163h2.m3992a();
                sQLiteDatabaseM3992a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jMo0a)};
                    Cursor cursorRawQuery = sQLiteDatabaseM3992a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            c2163h2.m3995e(cursorRawQuery.getInt(0), EnumC2097c.f5698h, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseM3992a.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseM3992a.setTransactionSuccessful();
                    sQLiteDatabaseM3992a.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
            case 25:
                C2163h c2163h3 = (C2163h) ((C2142j) obj).f5793i;
                sQLiteDatabaseM3992a = c2163h3.m3992a();
                sQLiteDatabaseM3992a.beginTransaction();
                try {
                    sQLiteDatabaseM3992a.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM3992a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c2163h3.f5834g.mo0a()).execute();
                    sQLiteDatabaseM3992a.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                C2143k c2143k = (C2143k) obj;
                Iterator it = ((Iterable) ((C2163h) c2143k.f5795b).m3993c(new C1840N(13))).iterator();
                while (it.hasNext()) {
                    c2143k.f5796c.m3985a((C2032i) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f5118f) {
            case 1:
                boolean z3 = obj instanceof List;
                Object obj2 = ((C1864h) this.f5119g).f5219h;
                if (!z3) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance'.", "", "PermissionRequest", obj2);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj3 = list.get(0);
                        AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                        Object obj4 = list.get(1);
                        AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj3, (String) obj4, (String) list.get(2)), "PermissionRequest", obj2);
                    }
                }
                break;
            case 2:
                boolean z4 = obj instanceof List;
                Object obj5 = ((C1864h) this.f5119g).f5219h;
                if (!z4) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance'.", "", "PrivateKey", obj5);
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj6 = list2.get(0);
                        AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list2.get(1);
                        AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj6, (String) obj7, (String) list2.get(2)), "PrivateKey", obj5);
                    }
                }
                break;
            case 3:
                boolean z5 = obj instanceof List;
                Object obj8 = ((C1864h) this.f5119g).f5219h;
                if (!z5) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance'.", "", "SslCertificate", obj8);
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj9 = list3.get(0);
                        AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list3.get(1);
                        AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj9, (String) obj10, (String) list3.get(2)), "SslCertificate", obj8);
                    }
                }
                break;
            case 4:
                boolean z6 = obj instanceof List;
                Object obj11 = ((C1864h) this.f5119g).f5219h;
                if (!z6) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance'.", "", "SslCertificateDName", obj11);
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj12 = list4.get(0);
                        AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list4.get(1);
                        AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj12, (String) obj13, (String) list4.get(2)), "SslCertificateDName", obj11);
                    }
                }
                break;
            case 5:
                boolean z7 = obj instanceof List;
                Object obj14 = ((C1864h) this.f5119g).f5219h;
                if (!z7) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance'.", "", "SslError", obj14);
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj15 = list5.get(0);
                        AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                        Object obj16 = list5.get(1);
                        AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj15, (String) obj16, (String) list5.get(2)), "SslError", obj14);
                    }
                }
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
            case 14:
            case 17:
            default:
                boolean z8 = obj instanceof List;
                Object obj17 = ((C1864h) this.f5119g).f5219h;
                if (!z8) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance'.", "", "X509Certificate", obj17);
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj18 = list6.get(0);
                        AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list6.get(1);
                        AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj18, (String) obj19, (String) list6.get(2)), "X509Certificate", obj17);
                    }
                }
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z9 = obj instanceof List;
                Object obj20 = ((C1864h) this.f5119g).f5219h;
                if (!z9) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance'.", "", "SslErrorHandler", obj20);
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj21 = list7.get(0);
                        AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type kotlin.String");
                        Object obj22 = list7.get(1);
                        AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj21, (String) obj22, (String) list7.get(2)), "SslErrorHandler", obj20);
                    }
                }
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                boolean z10 = obj instanceof List;
                Object obj23 = ((C1864h) this.f5119g).f5219h;
                if (!z10) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance'.", "", "View", obj23);
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj24 = list8.get(0);
                        AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list8.get(1);
                        AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj24, (String) obj25, (String) list8.get(2)), "View", obj23);
                    }
                }
                break;
            case 9:
                boolean z11 = obj instanceof List;
                Object obj26 = ((C1864h) this.f5119g).f5219h;
                if (!z11) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance'.", "", "WebResourceError", obj26);
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj27 = list9.get(0);
                        AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.String");
                        Object obj28 = list9.get(1);
                        AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj27, (String) obj28, (String) list9.get(2)), "WebResourceError", obj26);
                    }
                }
                break;
            case 10:
                boolean z12 = obj instanceof List;
                Object obj29 = ((C1864h) this.f5119g).f5219h;
                if (!z12) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance'.", "", "WebResourceRequest", obj29);
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj30 = list10.get(0);
                        AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list10.get(1);
                        AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj30, (String) obj31, (String) list10.get(2)), "WebResourceRequest", obj29);
                    }
                }
                break;
            case 11:
                boolean z13 = obj instanceof List;
                Object obj32 = ((C1864h) this.f5119g).f5219h;
                if (!z13) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance'.", "", "WebResourceResponse", obj32);
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj33 = list11.get(0);
                        AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                        Object obj34 = list11.get(1);
                        AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj33, (String) obj34, (String) list11.get(2)), "WebResourceResponse", obj32);
                    }
                }
                break;
            case 12:
                boolean z14 = obj instanceof List;
                Object obj35 = ((C1864h) this.f5119g).f5219h;
                if (!z14) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance'.", "", "WebSettings", obj35);
                } else {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        Object obj36 = list12.get(0);
                        AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list12.get(1);
                        AbstractC0011i.m24c(obj37, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj36, (String) obj37, (String) list12.get(2)), "WebSettings", obj35);
                    }
                }
                break;
            case 13:
                boolean z15 = obj instanceof List;
                Object obj38 = ((C1864h) this.f5119g).f5219h;
                if (!z15) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance'.", "", "WebStorage", obj38);
                } else {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        Object obj39 = list13.get(0);
                        AbstractC0011i.m24c(obj39, "null cannot be cast to non-null type kotlin.String");
                        Object obj40 = list13.get(1);
                        AbstractC0011i.m24c(obj40, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj39, (String) obj40, (String) list13.get(2)), "WebStorage", obj38);
                    }
                }
                break;
            case 15:
                boolean z16 = obj instanceof List;
                Object obj41 = ((C1864h) this.f5119g).f5219h;
                if (!z16) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance'.", "", "WebView", obj41);
                } else {
                    List list14 = (List) obj;
                    if (list14.size() > 1) {
                        Object obj42 = list14.get(0);
                        AbstractC0011i.m24c(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list14.get(1);
                        AbstractC0011i.m24c(obj43, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj42, (String) obj43, (String) list14.get(2)), "WebView", obj41);
                    }
                }
                break;
            case 16:
                boolean z17 = obj instanceof List;
                Object obj44 = ((C1864h) this.f5119g).f5219h;
                if (!z17) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance'.", "", "WebViewClient", obj44);
                } else {
                    List list15 = (List) obj;
                    if (list15.size() > 1) {
                        Object obj45 = list15.get(0);
                        AbstractC0011i.m24c(obj45, "null cannot be cast to non-null type kotlin.String");
                        Object obj46 = list15.get(1);
                        AbstractC0011i.m24c(obj46, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj45, (String) obj46, (String) list15.get(2)), "WebViewClient", obj44);
                    }
                }
                break;
            case 18:
                boolean z18 = obj instanceof List;
                Object obj47 = ((C1864h) this.f5119g).f5219h;
                if (!z18) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance'.", "", "WebViewPoint", obj47);
                } else {
                    List list16 = (List) obj;
                    if (list16.size() > 1) {
                        Object obj48 = list16.get(0);
                        AbstractC0011i.m24c(obj48, "null cannot be cast to non-null type kotlin.String");
                        Object obj49 = list16.get(1);
                        AbstractC0011i.m24c(obj49, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj48, (String) obj49, (String) list16.get(2)), "WebViewPoint", obj47);
                    }
                }
                break;
        }
    }
}
