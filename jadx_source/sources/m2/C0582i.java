package m2;

import I1.C0042q;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p2.AbstractC0635e;
import q2.AbstractC0646e;

/* JADX INFO: renamed from: m2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0582i extends C0575b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I1.E f4987d;

    public C0582i(I1.E e) {
        A2.i.e(e, "registrar");
        this.f4987d = e;
    }

    public static final void l(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    @Override // m2.C0575b, b2.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        A2.i.e(byteBuffer, "buffer");
        if (b3 != -128) {
            return super.f(b3, byteBuffer);
        }
        Object objE = e(byteBuffer);
        A2.i.c(objE, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objE).longValue();
        Object objE2 = ((C0577d) this.f4987d.f520h).e(jLongValue);
        if (objE2 == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + jLongValue);
        }
        return objE2;
    }

    @Override // m2.C0575b, b2.r
    public final void k(b2.q qVar, Object obj) {
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof EnumC0592s) || (obj instanceof EnumC0585l) || (obj instanceof EnumC0598y) || (obj instanceof EnumC0570P) || (obj instanceof EnumC0597x) || obj == null) {
            super.k(qVar, obj);
            return;
        }
        boolean z3 = obj instanceof WebResourceRequest;
        I1.E e = this.f4987d;
        if (z3) {
            e.getClass();
            WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
            C0581h c0581h = new C0581h(7, obj);
            C0577d c0577d = (C0577d) e.f520h;
            if (!c0577d.d(webResourceRequest)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d.b(webResourceRequest)), webResourceRequest.getUrl().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame()), Boolean.valueOf(webResourceRequest.isRedirect()), Boolean.valueOf(webResourceRequest.hasGesture()), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders() == null ? Collections.emptyMap() : webResourceRequest.getRequestHeaders()), new C0560F(10, c0581h));
            }
        } else if (obj instanceof WebResourceResponse) {
            e.getClass();
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            C0581h c0581h2 = new C0581h(18, obj);
            C0577d c0577d2 = (C0577d) e.f520h;
            if (!c0577d2.d(webResourceResponse)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d2.b(webResourceResponse)), Long.valueOf(webResourceResponse.getStatusCode())), new C0560F(11, c0581h2));
            }
        } else if (obj instanceof WebResourceError) {
            e.getClass();
            WebResourceError webResourceError = (WebResourceError) obj;
            C0581h c0581h3 = new C0581h(20, obj);
            C0577d c0577d3 = (C0577d) e.f520h;
            if (!c0577d3.d(webResourceError)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d3.b(webResourceError)), Long.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString()), new C0560F(9, c0581h3));
            }
        } else if (obj instanceof c0) {
            e.getClass();
            c0 c0Var = (c0) obj;
            C0581h c0581h4 = new C0581h(21, obj);
            C0577d c0577d4 = (C0577d) e.f520h;
            if (!c0577d4.d(c0Var)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d4.b(c0Var)), Long.valueOf(c0Var.f4959a), Long.valueOf(c0Var.f4960b)), new C0560F(18, c0581h4));
            }
        } else if (obj instanceof ConsoleMessage) {
            e.getClass();
            ConsoleMessage consoleMessage = (ConsoleMessage) obj;
            C0581h c0581h5 = new C0581h(22, obj);
            C0577d c0577d5 = (C0577d) e.f520h;
            if (!c0577d5.d(consoleMessage)) {
                long jB = c0577d5.b(consoleMessage);
                long jLineNumber = consoleMessage.lineNumber();
                String strMessage = consoleMessage.message();
                int i3 = AbstractC0586m.f4998a[consoleMessage.messageLevel().ordinal()];
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(jB), Long.valueOf(jLineNumber), strMessage, i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? EnumC0585l.f4995l : EnumC0585l.f4990g : EnumC0585l.f4991h : EnumC0585l.f4994k : EnumC0585l.f4992i : EnumC0585l.f4993j, consoleMessage.sourceId()), new C0042q(22, c0581h5));
            }
        } else if (obj instanceof CookieManager) {
            e.getClass();
            CookieManager cookieManager = (CookieManager) obj;
            C0581h c0581h6 = new C0581h(23, obj);
            C0577d c0577d6 = (C0577d) e.f520h;
            if (!c0577d6.d(cookieManager)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d6.b(cookieManager))), new C0042q(23, c0581h6));
            }
        } else if (obj instanceof WebView) {
            e.getClass();
            WebView webView = (WebView) obj;
            C0581h c0581h7 = new C0581h(24, obj);
            C0577d c0577d7 = (C0577d) e.f520h;
            if (!c0577d7.d(webView)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d7.b(webView))), new C0560F(15, c0581h7));
            }
        } else if (obj instanceof WebSettings) {
            e.getClass();
            WebSettings webSettings = (WebSettings) obj;
            C0581h c0581h8 = new C0581h(25, obj);
            C0577d c0577d8 = (C0577d) e.f520h;
            if (!c0577d8.d(webSettings)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d8.b(webSettings))), new C0560F(12, c0581h8));
            }
        } else if (obj instanceof C0596w) {
            e.getClass();
            if (!((C0577d) e.f520h).d((C0596w) obj)) {
                l("JavaScriptChannel", obj, AbstractC0635e.a(T2.a.l(new C0574a("new-instance-error", "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof WebViewClient) {
            e.getClass();
            WebViewClient webViewClient = (WebViewClient) obj;
            C0581h c0581h9 = new C0581h(0, obj);
            C0577d c0577d9 = (C0577d) e.f520h;
            if (!c0577d9.d(webViewClient)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d9.b(webViewClient))), new C0560F(16, c0581h9));
            }
        } else if (obj instanceof DownloadListener) {
            e.getClass();
            if (!((C0577d) e.f520h).d((DownloadListener) obj)) {
                l("DownloadListener", obj, AbstractC0635e.a(T2.a.l(new C0574a("new-instance-error", "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof V) {
            e.getClass();
            if (!((C0577d) e.f520h).d((V) obj)) {
                l("WebChromeClient", obj, AbstractC0635e.a(T2.a.l(new C0574a("new-instance-error", "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof C0593t) {
            e.getClass();
            C0593t c0593t = (C0593t) obj;
            C0581h c0581h10 = new C0581h(1, obj);
            C0577d c0577d10 = (C0577d) e.f520h;
            if (!c0577d10.d(c0593t)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d10.b(c0593t))), new C0042q(27, c0581h10));
            }
        } else if (obj instanceof WebStorage) {
            e.getClass();
            WebStorage webStorage = (WebStorage) obj;
            C0581h c0581h11 = new C0581h(2, obj);
            C0577d c0577d11 = (C0577d) e.f520h;
            if (!c0577d11.d(webStorage)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d11.b(webStorage))), new C0560F(13, c0581h11));
            }
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            e.getClass();
            WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj;
            C0581h c0581h12 = new C0581h(3, obj);
            C0577d c0577d12 = (C0577d) e.f520h;
            if (!c0577d12.d(fileChooserParams)) {
                long jB2 = c0577d12.b(fileChooserParams);
                boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
                List listAsList = Arrays.asList(fileChooserParams.getAcceptTypes());
                int mode = fileChooserParams.getMode();
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(jB2), Boolean.valueOf(zIsCaptureEnabled), listAsList, mode != 0 ? mode != 1 ? mode != 3 ? EnumC0592s.f5013j : EnumC0592s.f5012i : EnumC0592s.f5011h : EnumC0592s.f5010g, fileChooserParams.getFilenameHint()), new C0042q(26, c0581h12));
            }
        } else if (obj instanceof PermissionRequest) {
            e.getClass();
            PermissionRequest permissionRequest = (PermissionRequest) obj;
            C0581h c0581h13 = new C0581h(4, obj);
            C0577d c0577d13 = (C0577d) e.f520h;
            if (!c0577d13.d(permissionRequest)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d13.b(permissionRequest)), Arrays.asList(permissionRequest.getResources())), new C0560F(1, c0581h13));
            }
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            e.getClass();
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
            C0581h c0581h14 = new C0581h(5, obj);
            C0577d c0577d14 = (C0577d) e.f520h;
            if (!c0577d14.d(customViewCallback)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d14.b(customViewCallback))), new C0042q(24, c0581h14));
            }
        } else if (obj instanceof View) {
            e.getClass();
            View view = (View) obj;
            C0581h c0581h15 = new C0581h(6, obj);
            C0577d c0577d15 = (C0577d) e.f520h;
            if (!c0577d15.d(view)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d15.b(view))), new C0560F(8, c0581h15));
            }
        } else if (obj instanceof GeolocationPermissions.Callback) {
            e.getClass();
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
            C0581h c0581h16 = new C0581h(8, obj);
            C0577d c0577d16 = (C0577d) e.f520h;
            if (!c0577d16.d(callback)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d16.b(callback))), new C0042q(28, c0581h16));
            }
        } else if (obj instanceof HttpAuthHandler) {
            e.getClass();
            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
            C0581h c0581h17 = new C0581h(9, obj);
            C0577d c0577d17 = (C0577d) e.f520h;
            if (!c0577d17.d(httpAuthHandler)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d17.b(httpAuthHandler))), new C0042q(29, c0581h17));
            }
        } else if (obj instanceof Message) {
            e.getClass();
            Message message = (Message) obj;
            C0581h c0581h18 = new C0581h(10, obj);
            C0577d c0577d18 = (C0577d) e.f520h;
            if (!c0577d18.d(message)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d18.b(message))), new C0042q(19, c0581h18));
            }
        } else if (obj instanceof ClientCertRequest) {
            e.getClass();
            ClientCertRequest clientCertRequest = (ClientCertRequest) obj;
            C0581h c0581h19 = new C0581h(11, obj);
            C0577d c0577d19 = (C0577d) e.f520h;
            if (!c0577d19.d(clientCertRequest)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d19.b(clientCertRequest))), new C0042q(21, c0581h19));
            }
        } else if (obj instanceof PrivateKey) {
            e.getClass();
            PrivateKey privateKey = (PrivateKey) obj;
            C0581h c0581h20 = new C0581h(12, obj);
            C0577d c0577d20 = (C0577d) e.f520h;
            if (!c0577d20.d(privateKey)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d20.b(privateKey))), new C0560F(2, c0581h20));
            }
        } else if (obj instanceof X509Certificate) {
            e.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            C0581h c0581h21 = new C0581h(13, obj);
            C0577d c0577d21 = (C0577d) e.f520h;
            if (!c0577d21.d(x509Certificate)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d21.b(x509Certificate))), new C0560F(19, c0581h21));
            }
        } else if (obj instanceof SslErrorHandler) {
            e.getClass();
            SslErrorHandler sslErrorHandler = (SslErrorHandler) obj;
            C0581h c0581h22 = new C0581h(14, obj);
            C0577d c0577d22 = (C0577d) e.f520h;
            if (!c0577d22.d(sslErrorHandler)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d22.b(sslErrorHandler))), new C0560F(7, c0581h22));
            }
        } else if (obj instanceof SslError) {
            e.getClass();
            SslError sslError = (SslError) obj;
            C0581h c0581h23 = new C0581h(15, obj);
            C0577d c0577d23 = (C0577d) e.f520h;
            if (!c0577d23.d(sslError)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", e.d(), (G0.f) null).o(AbstractC0646e.N(Long.valueOf(c0577d23.b(sslError)), sslError.getCertificate(), sslError.getUrl()), new C0560F(5, c0581h23));
            }
        } else if (obj instanceof SslCertificate.DName) {
            e.getClass();
            SslCertificate.DName dName = (SslCertificate.DName) obj;
            C0581h c0581h24 = new C0581h(16, obj);
            C0577d c0577d24 = (C0577d) e.f520h;
            if (!c0577d24.d(dName)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d24.b(dName))), new C0560F(4, c0581h24));
            }
        } else if (obj instanceof SslCertificate) {
            e.getClass();
            SslCertificate sslCertificate = (SslCertificate) obj;
            C0581h c0581h25 = new C0581h(17, obj);
            C0577d c0577d25 = (C0577d) e.f520h;
            if (!c0577d25.d(sslCertificate)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d25.b(sslCertificate))), new C0560F(3, c0581h25));
            }
        } else if (obj instanceof Certificate) {
            e.getClass();
            Certificate certificate = (Certificate) obj;
            C0581h c0581h26 = new C0581h(19, obj);
            C0577d c0577d26 = (C0577d) e.f520h;
            if (!c0577d26.d(certificate)) {
                new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", e.d(), (G0.f) null).o(M0.a.v(Long.valueOf(c0577d26.b(certificate))), new C0042q(20, c0581h26));
            }
        }
        if (!((C0577d) e.f520h).d(obj)) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
        }
        qVar.write(128);
        C0577d c0577d27 = (C0577d) e.f520h;
        c0577d27.f();
        Long l3 = (Long) c0577d27.f4962b.get(new C0576c(obj));
        if (l3 != null) {
            c0577d27.f4964d.put(l3, obj);
        }
        k(qVar, l3);
    }
}
