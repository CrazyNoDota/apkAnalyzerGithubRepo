package m2;

import a.AbstractC0119a;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.http.SslError;
import android.util.Log;
import android.view.View;
import android.webkit.WebStorage;
import com.google.crypto.tink.shaded.protobuf.C0275d;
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
import n2.InterfaceC0607c;
import t1.C0688b;
import v1.C0709d;
import v1.C0710e;
import x0.C0725j;
import x0.C0726k;
import y0.C0736h;
import y0.InterfaceC0731c;
import y0.InterfaceC0732d;
import z0.InterfaceC0744b;

/* JADX INFO: renamed from: m2.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0560F implements b2.c, b2.d, InterfaceC0607c, p1.c, InterfaceC0744b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4888g;

    public /* synthetic */ C0560F(int i3, Object obj) {
        this.f4887f = i3;
        this.f4888g = obj;
    }

    @Override // n2.InterfaceC0607c
    public boolean a(View view) {
        int i3 = 0;
        while (true) {
            Class[] clsArr = (Class[]) this.f4888g;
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
    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        List listX;
        List listX2;
        List listX3;
        List listX4;
        switch (this.f4887f) {
            case 0:
                C0588o c0588o = (C0588o) this.f4888g;
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj2).longValue();
                Object obj3 = list.get(1);
                A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                try {
                    ((C0577d) c0588o.f5001a.f520h).a(jLongValue, new C0596w((String) obj3, c0588o));
                    listX = M0.a.v(null);
                    break;
                } catch (Throwable th) {
                    listX = T2.a.X(th);
                }
                gVar.f(listX);
                return;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                C0584k c0584k = (C0584k) this.f4888g;
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                int i3 = 0;
                Object obj4 = list2.get(0);
                A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslError");
                SslError sslError = (SslError) obj4;
                Object obj5 = list2.get(1);
                A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                EnumC0570P enumC0570P = (EnumC0570P) obj5;
                try {
                } catch (Throwable th2) {
                    listX2 = T2.a.X(th2);
                }
                switch (enumC0570P.ordinal()) {
                    case 0:
                        i3 = 4;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case 1:
                        i3 = 1;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case 2:
                        i3 = 2;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case 3:
                        i3 = 5;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case 4:
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case 5:
                        i3 = 3;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                    case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                        c0584k.f4989a.getClass();
                        throw new IllegalArgumentException(enumC0570P + " doesn't represent a native value.");
                    default:
                        i3 = -1;
                        listX2 = M0.a.v(Boolean.valueOf(sslError.hasError(i3)));
                        gVar.f(listX2);
                        return;
                }
            case 14:
                C0584k c0584k2 = (C0584k) this.f4888g;
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj6 = ((List) obj).get(0);
                A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj6).longValue(), WebStorage.getInstance());
                    listX3 = M0.a.v(null);
                    break;
                } catch (Throwable th3) {
                    listX3 = T2.a.X(th3);
                }
                gVar.f(listX3);
                return;
            default:
                C0588o c0588o2 = (C0588o) this.f4888g;
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj7 = ((List) obj).get(0);
                A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C0577d) c0588o2.f5001a.f520h).a(((Long) obj7).longValue(), new a0(c0588o2));
                    listX4 = M0.a.v(null);
                    break;
                } catch (Throwable th4) {
                    listX4 = T2.a.X(th4);
                }
                gVar.f(listX4);
                return;
        }
    }

    public C0275d c(Object obj) throws IOException {
        p0.b bVar = (p0.b) obj;
        p0.c cVar = (p0.c) this.f4888g;
        URL url = bVar.f5114a;
        String strG0 = AbstractC0119a.g0("CctTransportBackend");
        if (Log.isLoggable(strG0, 4)) {
            Log.i(strG0, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) bVar.f5114a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f5122g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.8 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = bVar.f5116c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    b0.o oVar = cVar.f5117a;
                    q0.i iVar = bVar.f5115b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C0709d c0709d = (C0709d) oVar.f2762g;
                    C0710e c0710e = new C0710e(bufferedWriter, c0709d.f5467a, c0709d.f5468b, c0709d.f5469c, c0709d.f5470d);
                    c0710e.f(iVar);
                    c0710e.h();
                    c0710e.f5472b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strG02 = AbstractC0119a.g0("CctTransportBackend");
                    if (Log.isLoggable(strG02, 4)) {
                        Log.i(strG02, String.format("Status Code: %d", numValueOf));
                    }
                    AbstractC0119a.n("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC0119a.n("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C0275d(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C0275d(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C0275d c0275d = new C0275d(responseCode, null, q0.m.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f5231a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c0275d;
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
            AbstractC0119a.Y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C0275d(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            AbstractC0119a.Y("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C0275d(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            AbstractC0119a.Y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C0275d(400, null, 0L);
        } catch (C0688b e5) {
            e = e5;
            AbstractC0119a.Y("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C0275d(400, null, 0L);
        }
    }

    @Override // p1.c
    public Object d(e1.n nVar) {
        switch (this.f4887f) {
            case 22:
                return this.f4888g;
            default:
                return new y1.c((Context) nVar.a(Context.class), ((m1.g) nVar.a(m1.g.class)).f(), nVar.b(p1.p.a(y1.d.class)), nVar.c(K1.b.class), (Executor) nVar.e((p1.p) this.f4888g));
        }
    }

    @Override // z0.InterfaceC0744b
    public Object e() {
        SQLiteDatabase sQLiteDatabaseA;
        Object obj = this.f4888g;
        switch (this.f4887f) {
            case 23:
                C0736h c0736h = (C0736h) ((InterfaceC0731c) obj);
                c0736h.getClass();
                int i3 = u0.a.e;
                I1.C c3 = new I1.C();
                c3.f513g = null;
                c3.f514h = new ArrayList();
                c3.f515i = null;
                c3.f512f = "";
                HashMap map = new HashMap();
                sQLiteDatabaseA = c0736h.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    u0.a aVar = (u0.a) C0736h.i(sQLiteDatabaseA.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new I1.r(c0736h, map, c3, 4));
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return aVar;
                } finally {
                }
            case 24:
                C0736h c0736h2 = (C0736h) ((InterfaceC0732d) obj);
                long jA = c0736h2.f5571g.a() - c0736h2.f5573i.f5561d;
                sQLiteDatabaseA = c0736h2.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jA)};
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            c0736h2.e(cursorRawQuery.getInt(0), u0.c.f5443h, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseA.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
            case 25:
                C0736h c0736h3 = (C0736h) ((C0725j) obj).f5533i;
                sQLiteDatabaseA = c0736h3.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    sQLiteDatabaseA.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseA.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c0736h3.f5571g.a()).execute();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                C0726k c0726k = (C0726k) obj;
                Iterator it = ((Iterable) ((C0736h) c0726k.f5535b).c(new C0568N(13))).iterator();
                while (it.hasNext()) {
                    c0726k.f5536c.a((r0.i) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f4887f) {
            case 1:
                boolean z3 = obj instanceof List;
                Object obj2 = ((C0581h) this.f4888g).f4986h;
                if (!z3) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance'.", "", "PermissionRequest", obj2);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj3 = list.get(0);
                        A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        Object obj4 = list.get(1);
                        A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj3, (String) obj4, (String) list.get(2)), "PermissionRequest", obj2);
                    }
                }
                break;
            case 2:
                boolean z4 = obj instanceof List;
                Object obj5 = ((C0581h) this.f4888g).f4986h;
                if (!z4) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance'.", "", "PrivateKey", obj5);
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj6 = list2.get(0);
                        A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list2.get(1);
                        A2.i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj6, (String) obj7, (String) list2.get(2)), "PrivateKey", obj5);
                    }
                }
                break;
            case 3:
                boolean z5 = obj instanceof List;
                Object obj8 = ((C0581h) this.f4888g).f4986h;
                if (!z5) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance'.", "", "SslCertificate", obj8);
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj9 = list3.get(0);
                        A2.i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list3.get(1);
                        A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj9, (String) obj10, (String) list3.get(2)), "SslCertificate", obj8);
                    }
                }
                break;
            case 4:
                boolean z6 = obj instanceof List;
                Object obj11 = ((C0581h) this.f4888g).f4986h;
                if (!z6) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance'.", "", "SslCertificateDName", obj11);
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj12 = list4.get(0);
                        A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list4.get(1);
                        A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj12, (String) obj13, (String) list4.get(2)), "SslCertificateDName", obj11);
                    }
                }
                break;
            case 5:
                boolean z7 = obj instanceof List;
                Object obj14 = ((C0581h) this.f4888g).f4986h;
                if (!z7) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance'.", "", "SslError", obj14);
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj15 = list5.get(0);
                        A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        Object obj16 = list5.get(1);
                        A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj15, (String) obj16, (String) list5.get(2)), "SslError", obj14);
                    }
                }
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
            case 14:
            case 17:
            default:
                boolean z8 = obj instanceof List;
                Object obj17 = ((C0581h) this.f4888g).f4986h;
                if (!z8) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance'.", "", "X509Certificate", obj17);
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj18 = list6.get(0);
                        A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list6.get(1);
                        A2.i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj18, (String) obj19, (String) list6.get(2)), "X509Certificate", obj17);
                    }
                }
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z9 = obj instanceof List;
                Object obj20 = ((C0581h) this.f4888g).f4986h;
                if (!z9) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance'.", "", "SslErrorHandler", obj20);
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj21 = list7.get(0);
                        A2.i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        Object obj22 = list7.get(1);
                        A2.i.c(obj22, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj21, (String) obj22, (String) list7.get(2)), "SslErrorHandler", obj20);
                    }
                }
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                boolean z10 = obj instanceof List;
                Object obj23 = ((C0581h) this.f4888g).f4986h;
                if (!z10) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance'.", "", "View", obj23);
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj24 = list8.get(0);
                        A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list8.get(1);
                        A2.i.c(obj25, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj24, (String) obj25, (String) list8.get(2)), "View", obj23);
                    }
                }
                break;
            case 9:
                boolean z11 = obj instanceof List;
                Object obj26 = ((C0581h) this.f4888g).f4986h;
                if (!z11) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance'.", "", "WebResourceError", obj26);
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj27 = list9.get(0);
                        A2.i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        Object obj28 = list9.get(1);
                        A2.i.c(obj28, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj27, (String) obj28, (String) list9.get(2)), "WebResourceError", obj26);
                    }
                }
                break;
            case 10:
                boolean z12 = obj instanceof List;
                Object obj29 = ((C0581h) this.f4888g).f4986h;
                if (!z12) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance'.", "", "WebResourceRequest", obj29);
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj30 = list10.get(0);
                        A2.i.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list10.get(1);
                        A2.i.c(obj31, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj30, (String) obj31, (String) list10.get(2)), "WebResourceRequest", obj29);
                    }
                }
                break;
            case 11:
                boolean z13 = obj instanceof List;
                Object obj32 = ((C0581h) this.f4888g).f4986h;
                if (!z13) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance'.", "", "WebResourceResponse", obj32);
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj33 = list11.get(0);
                        A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                        Object obj34 = list11.get(1);
                        A2.i.c(obj34, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj33, (String) obj34, (String) list11.get(2)), "WebResourceResponse", obj32);
                    }
                }
                break;
            case 12:
                boolean z14 = obj instanceof List;
                Object obj35 = ((C0581h) this.f4888g).f4986h;
                if (!z14) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance'.", "", "WebSettings", obj35);
                } else {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        Object obj36 = list12.get(0);
                        A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list12.get(1);
                        A2.i.c(obj37, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj36, (String) obj37, (String) list12.get(2)), "WebSettings", obj35);
                    }
                }
                break;
            case 13:
                boolean z15 = obj instanceof List;
                Object obj38 = ((C0581h) this.f4888g).f4986h;
                if (!z15) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance'.", "", "WebStorage", obj38);
                } else {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        Object obj39 = list13.get(0);
                        A2.i.c(obj39, "null cannot be cast to non-null type kotlin.String");
                        Object obj40 = list13.get(1);
                        A2.i.c(obj40, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj39, (String) obj40, (String) list13.get(2)), "WebStorage", obj38);
                    }
                }
                break;
            case 15:
                boolean z16 = obj instanceof List;
                Object obj41 = ((C0581h) this.f4888g).f4986h;
                if (!z16) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance'.", "", "WebView", obj41);
                } else {
                    List list14 = (List) obj;
                    if (list14.size() > 1) {
                        Object obj42 = list14.get(0);
                        A2.i.c(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list14.get(1);
                        A2.i.c(obj43, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj42, (String) obj43, (String) list14.get(2)), "WebView", obj41);
                    }
                }
                break;
            case 16:
                boolean z17 = obj instanceof List;
                Object obj44 = ((C0581h) this.f4888g).f4986h;
                if (!z17) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance'.", "", "WebViewClient", obj44);
                } else {
                    List list15 = (List) obj;
                    if (list15.size() > 1) {
                        Object obj45 = list15.get(0);
                        A2.i.c(obj45, "null cannot be cast to non-null type kotlin.String");
                        Object obj46 = list15.get(1);
                        A2.i.c(obj46, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj45, (String) obj46, (String) list15.get(2)), "WebViewClient", obj44);
                    }
                }
                break;
            case 18:
                boolean z18 = obj instanceof List;
                Object obj47 = ((C0581h) this.f4888g).f4986h;
                if (!z18) {
                    k.d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance'.", "", "WebViewPoint", obj47);
                } else {
                    List list16 = (List) obj;
                    if (list16.size() > 1) {
                        Object obj48 = list16.get(0);
                        A2.i.c(obj48, "null cannot be cast to non-null type kotlin.String");
                        Object obj49 = list16.get(1);
                        A2.i.c(obj49, "null cannot be cast to non-null type kotlin.String");
                        k.d0.i(new C0574a((String) obj48, (String) obj49, (String) list16.get(2)), "WebViewPoint", obj47);
                    }
                }
                break;
        }
    }
}
