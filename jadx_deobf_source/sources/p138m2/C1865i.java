package p138m2;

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
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.C0304q;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.C1040q;
import p098b2.InterfaceC1030g;
import p150p2.AbstractC1946e;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1865i extends C1854b {

    /* JADX INFO: renamed from: d */
    public final C0273E f5220d;

    public C1865i(C0273E c0273e) {
        AbstractC0011i.m26e(c0273e, "registrar");
        this.f5220d = c0273e;
    }

    /* JADX INFO: renamed from: l */
    public static final void m3757l(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    @Override // p138m2.C1854b, p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public final Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "buffer");
        if (b3 != -128) {
            return super.mo2255f(b3, byteBuffer);
        }
        Object objM2254e = m2254e(byteBuffer);
        AbstractC0011i.m24c(objM2254e, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objM2254e).longValue();
        Object objM3755e = ((C1858d) this.f5220d.f554h).m3755e(jLongValue);
        if (objM3755e == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + jLongValue);
        }
        return objM3755e;
    }

    @Override // p138m2.C1854b, p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public final void mo2256k(C1040q c1040q, Object obj) {
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof EnumC1875s) || (obj instanceof EnumC1868l) || (obj instanceof EnumC1881y) || (obj instanceof EnumC1842P) || (obj instanceof EnumC1880x) || obj == null) {
            super.mo2256k(c1040q, obj);
            return;
        }
        boolean z3 = obj instanceof WebResourceRequest;
        C0273E c0273e = this.f5220d;
        if (z3) {
            c0273e.getClass();
            WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
            C1864h c1864h = new C1864h(7, obj);
            C1858d c1858d = (C1858d) c0273e.f554h;
            if (!c1858d.m3754d(webResourceRequest)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d.m3752b(webResourceRequest)), webResourceRequest.getUrl().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame()), Boolean.valueOf(webResourceRequest.isRedirect()), Boolean.valueOf(webResourceRequest.hasGesture()), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders() == null ? Collections.emptyMap() : webResourceRequest.getRequestHeaders()), new C1832F(10, c1864h));
            }
        } else if (obj instanceof WebResourceResponse) {
            c0273e.getClass();
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            C1864h c1864h2 = new C1864h(18, obj);
            C1858d c1858d2 = (C1858d) c0273e.f554h;
            if (!c1858d2.m3754d(webResourceResponse)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d2.m3752b(webResourceResponse)), Long.valueOf(webResourceResponse.getStatusCode())), new C1832F(11, c1864h2));
            }
        } else if (obj instanceof WebResourceError) {
            c0273e.getClass();
            WebResourceError webResourceError = (WebResourceError) obj;
            C1864h c1864h3 = new C1864h(20, obj);
            C1858d c1858d3 = (C1858d) c0273e.f554h;
            if (!c1858d3.m3754d(webResourceError)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d3.m3752b(webResourceError)), Long.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString()), new C1832F(9, c1864h3));
            }
        } else if (obj instanceof C1857c0) {
            c0273e.getClass();
            C1857c0 c1857c0 = (C1857c0) obj;
            C1864h c1864h4 = new C1864h(21, obj);
            C1858d c1858d4 = (C1858d) c0273e.f554h;
            if (!c1858d4.m3754d(c1857c0)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d4.m3752b(c1857c0)), Long.valueOf(c1857c0.f5191a), Long.valueOf(c1857c0.f5192b)), new C1832F(18, c1864h4));
            }
        } else if (obj instanceof ConsoleMessage) {
            c0273e.getClass();
            ConsoleMessage consoleMessage = (ConsoleMessage) obj;
            C1864h c1864h5 = new C1864h(22, obj);
            C1858d c1858d5 = (C1858d) c0273e.f554h;
            if (!c1858d5.m3754d(consoleMessage)) {
                long jM3752b = c1858d5.m3752b(consoleMessage);
                long jLineNumber = consoleMessage.lineNumber();
                String strMessage = consoleMessage.message();
                int i3 = AbstractC1869m.f5231a[consoleMessage.messageLevel().ordinal()];
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(jM3752b), Long.valueOf(jLineNumber), strMessage, i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? EnumC1868l.f5228l : EnumC1868l.f5223g : EnumC1868l.f5224h : EnumC1868l.f5227k : EnumC1868l.f5225i : EnumC1868l.f5226j, consoleMessage.sourceId()), new C0304q(22, c1864h5));
            }
        } else if (obj instanceof CookieManager) {
            c0273e.getClass();
            CookieManager cookieManager = (CookieManager) obj;
            C1864h c1864h6 = new C1864h(23, obj);
            C1858d c1858d6 = (C1858d) c0273e.f554h;
            if (!c1858d6.m3754d(cookieManager)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d6.m3752b(cookieManager))), new C0304q(23, c1864h6));
            }
        } else if (obj instanceof WebView) {
            c0273e.getClass();
            WebView webView = (WebView) obj;
            C1864h c1864h7 = new C1864h(24, obj);
            C1858d c1858d7 = (C1858d) c0273e.f554h;
            if (!c1858d7.m3754d(webView)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d7.m3752b(webView))), new C1832F(15, c1864h7));
            }
        } else if (obj instanceof WebSettings) {
            c0273e.getClass();
            WebSettings webSettings = (WebSettings) obj;
            C1864h c1864h8 = new C1864h(25, obj);
            C1858d c1858d8 = (C1858d) c0273e.f554h;
            if (!c1858d8.m3754d(webSettings)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d8.m3752b(webSettings))), new C1832F(12, c1864h8));
            }
        } else if (obj instanceof C1879w) {
            c0273e.getClass();
            if (!((C1858d) c0273e.f554h).m3754d((C1879w) obj)) {
                m3757l("JavaScriptChannel", obj, AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("new-instance-error", "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof WebViewClient) {
            c0273e.getClass();
            WebViewClient webViewClient = (WebViewClient) obj;
            C1864h c1864h9 = new C1864h(0, obj);
            C1858d c1858d9 = (C1858d) c0273e.f554h;
            if (!c1858d9.m3754d(webViewClient)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d9.m3752b(webViewClient))), new C1832F(16, c1864h9));
            }
        } else if (obj instanceof DownloadListener) {
            c0273e.getClass();
            if (!((C1858d) c0273e.f554h).m3754d((DownloadListener) obj)) {
                m3757l("DownloadListener", obj, AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("new-instance-error", "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof C1847V) {
            c0273e.getClass();
            if (!((C1858d) c0273e.f554h).m3754d((C1847V) obj)) {
                m3757l("WebChromeClient", obj, AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("new-instance-error", "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof C1876t) {
            c0273e.getClass();
            C1876t c1876t = (C1876t) obj;
            C1864h c1864h10 = new C1864h(1, obj);
            C1858d c1858d10 = (C1858d) c0273e.f554h;
            if (!c1858d10.m3754d(c1876t)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d10.m3752b(c1876t))), new C0304q(27, c1864h10));
            }
        } else if (obj instanceof WebStorage) {
            c0273e.getClass();
            WebStorage webStorage = (WebStorage) obj;
            C1864h c1864h11 = new C1864h(2, obj);
            C1858d c1858d11 = (C1858d) c0273e.f554h;
            if (!c1858d11.m3754d(webStorage)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d11.m3752b(webStorage))), new C1832F(13, c1864h11));
            }
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            c0273e.getClass();
            WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj;
            C1864h c1864h12 = new C1864h(3, obj);
            C1858d c1858d12 = (C1858d) c0273e.f554h;
            if (!c1858d12.m3754d(fileChooserParams)) {
                long jM3752b2 = c1858d12.m3752b(fileChooserParams);
                boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
                List listAsList = Arrays.asList(fileChooserParams.getAcceptTypes());
                int mode = fileChooserParams.getMode();
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(jM3752b2), Boolean.valueOf(zIsCaptureEnabled), listAsList, mode != 0 ? mode != 1 ? mode != 3 ? EnumC1875s.f5246j : EnumC1875s.f5245i : EnumC1875s.f5244h : EnumC1875s.f5243g, fileChooserParams.getFilenameHint()), new C0304q(26, c1864h12));
            }
        } else if (obj instanceof PermissionRequest) {
            c0273e.getClass();
            PermissionRequest permissionRequest = (PermissionRequest) obj;
            C1864h c1864h13 = new C1864h(4, obj);
            C1858d c1858d13 = (C1858d) c0273e.f554h;
            if (!c1858d13.m3754d(permissionRequest)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d13.m3752b(permissionRequest)), Arrays.asList(permissionRequest.getResources())), new C1832F(1, c1864h13));
            }
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            c0273e.getClass();
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
            C1864h c1864h14 = new C1864h(5, obj);
            C1858d c1858d14 = (C1858d) c0273e.f554h;
            if (!c1858d14.m3754d(customViewCallback)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d14.m3752b(customViewCallback))), new C0304q(24, c1864h14));
            }
        } else if (obj instanceof View) {
            c0273e.getClass();
            View view = (View) obj;
            C1864h c1864h15 = new C1864h(6, obj);
            C1858d c1858d15 = (C1858d) c0273e.f554h;
            if (!c1858d15.m3754d(view)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d15.m3752b(view))), new C1832F(8, c1864h15));
            }
        } else if (obj instanceof GeolocationPermissions.Callback) {
            c0273e.getClass();
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
            C1864h c1864h16 = new C1864h(8, obj);
            C1858d c1858d16 = (C1858d) c0273e.f554h;
            if (!c1858d16.m3754d(callback)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d16.m3752b(callback))), new C0304q(28, c1864h16));
            }
        } else if (obj instanceof HttpAuthHandler) {
            c0273e.getClass();
            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
            C1864h c1864h17 = new C1864h(9, obj);
            C1858d c1858d17 = (C1858d) c0273e.f554h;
            if (!c1858d17.m3754d(httpAuthHandler)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d17.m3752b(httpAuthHandler))), new C0304q(29, c1864h17));
            }
        } else if (obj instanceof Message) {
            c0273e.getClass();
            Message message = (Message) obj;
            C1864h c1864h18 = new C1864h(10, obj);
            C1858d c1858d18 = (C1858d) c0273e.f554h;
            if (!c1858d18.m3754d(message)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d18.m3752b(message))), new C0304q(19, c1864h18));
            }
        } else if (obj instanceof ClientCertRequest) {
            c0273e.getClass();
            ClientCertRequest clientCertRequest = (ClientCertRequest) obj;
            C1864h c1864h19 = new C1864h(11, obj);
            C1858d c1858d19 = (C1858d) c0273e.f554h;
            if (!c1858d19.m3754d(clientCertRequest)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d19.m3752b(clientCertRequest))), new C0304q(21, c1864h19));
            }
        } else if (obj instanceof PrivateKey) {
            c0273e.getClass();
            PrivateKey privateKey = (PrivateKey) obj;
            C1864h c1864h20 = new C1864h(12, obj);
            C1858d c1858d20 = (C1858d) c0273e.f554h;
            if (!c1858d20.m3754d(privateKey)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d20.m3752b(privateKey))), new C1832F(2, c1864h20));
            }
        } else if (obj instanceof X509Certificate) {
            c0273e.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            C1864h c1864h21 = new C1864h(13, obj);
            C1858d c1858d21 = (C1858d) c0273e.f554h;
            if (!c1858d21.m3754d(x509Certificate)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d21.m3752b(x509Certificate))), new C1832F(19, c1864h21));
            }
        } else if (obj instanceof SslErrorHandler) {
            c0273e.getClass();
            SslErrorHandler sslErrorHandler = (SslErrorHandler) obj;
            C1864h c1864h22 = new C1864h(14, obj);
            C1858d c1858d22 = (C1858d) c0273e.f554h;
            if (!c1858d22.m3754d(sslErrorHandler)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d22.m3752b(sslErrorHandler))), new C1832F(7, c1864h22));
            }
        } else if (obj instanceof SslError) {
            c0273e.getClass();
            SslError sslError = (SslError) obj;
            C1864h c1864h23 = new C1864h(15, obj);
            C1858d c1858d23 = (C1858d) c0273e.f554h;
            if (!c1858d23.m3754d(sslError)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(Long.valueOf(c1858d23.m3752b(sslError)), sslError.getCertificate(), sslError.getUrl()), new C1832F(5, c1864h23));
            }
        } else if (obj instanceof SslCertificate.DName) {
            c0273e.getClass();
            SslCertificate.DName dName = (SslCertificate.DName) obj;
            C1864h c1864h24 = new C1864h(16, obj);
            C1858d c1858d24 = (C1858d) c0273e.f554h;
            if (!c1858d24.m3754d(dName)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d24.m3752b(dName))), new C1832F(4, c1864h24));
            }
        } else if (obj instanceof SslCertificate) {
            c0273e.getClass();
            SslCertificate sslCertificate = (SslCertificate) obj;
            C1864h c1864h25 = new C1864h(17, obj);
            C1858d c1858d25 = (C1858d) c0273e.f554h;
            if (!c1858d25.m3754d(sslCertificate)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d25.m3752b(sslCertificate))), new C1832F(3, c1864h25));
            }
        } else if (obj instanceof Certificate) {
            c0273e.getClass();
            Certificate certificate = (Certificate) obj;
            C1864h c1864h26 = new C1864h(19, obj);
            C1858d c1858d26 = (C1858d) c0273e.f554h;
            if (!c1858d26.m3754d(certificate)) {
                new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(Long.valueOf(c1858d26.m3752b(certificate))), new C0304q(20, c1864h26));
            }
        }
        if (!((C1858d) c0273e.f554h).m3754d(obj)) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
        }
        c1040q.write(128);
        C1858d c1858d27 = (C1858d) c0273e.f554h;
        c1858d27.m3756f();
        Long l3 = (Long) c1858d27.f5194b.get(new C1856c(obj));
        if (l3 != null) {
            c1858d27.f5196d.put(l3, obj);
        }
        mo2256k(c1040q, l3);
    }
}
