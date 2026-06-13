package p047M1;

import android.net.http.SslError;
import android.os.Looper;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.HashMap;
import p003A2.AbstractC0011i;
import p024G0.AbstractC0223o;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.RunnableC0295h;
import p046M0.AbstractC0511a;
import p081W0.C0805i;
import p098b2.InterfaceC1030g;
import p115g2.C1379c;
import p115g2.C1387k;
import p115g2.C1388l;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p137m1.C1826h;
import p138m2.C1829C;
import p138m2.C1840N;
import p138m2.C1853a0;
import p138m2.C1858d;
import p138m2.C1871o;
import p138m2.C1873q;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: M1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0514b implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1205f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f1206g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f1207h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f1208i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1209j;

    public /* synthetic */ RunnableC0514b(C1379c c1379c, C1387k c1387k, String str, C0805i c0805i) {
        this.f1205f = 1;
        this.f1207h = c1379c;
        this.f1208i = c1387k;
        this.f1206g = str;
        this.f1209j = c0805i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = 2;
        Object obj = this.f1209j;
        Object obj2 = this.f1208i;
        Object obj3 = this.f1206g;
        Object obj4 = this.f1207h;
        switch (this.f1205f) {
            case 0:
                ((C0515c) ((C0515c) obj4).f1211b).mo1060a((String) obj3, (String) obj2, obj);
                break;
            case 1:
                C1387k c1387k = (C1387k) obj2;
                C0805i c0805i = (C0805i) obj;
                HashMap map = C1379c.f3628h;
                C1379c c1379c = (C1379c) obj4;
                c1379c.getClass();
                try {
                    String str = c1387k.f3642a;
                    AbstractC0223o.m634d(str, "ApiKey must be set.");
                    String str2 = c1387k.f3643b;
                    AbstractC0223o.m634d(str2, "ApplicationId must be set.");
                    String str3 = c1387k.f3647f;
                    String str4 = c1387k.f3644c;
                    String str5 = c1387k.f3645d;
                    C1826h c1826h = new C1826h(str2, str, str3, c1387k.f3650i, str4, c1387k.f3648g, str5);
                    try {
                        Looper.prepare();
                        break;
                    } catch (Exception unused) {
                    }
                    String str6 = c1387k.f3646e;
                    String str7 = (String) obj3;
                    if (str6 != null) {
                        C1379c.f3628h.put(str7, str6);
                    }
                    C1825g c1825gM3741i = C1825g.m3741i(c1379c.f3629f, str7, c1826h);
                    C0805i c0805i2 = new C0805i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0295h(c1379c, c1825gM3741i, c0805i2, 1));
                    c0805i.m1495b((C1388l) AbstractC0511a.m1024b(c0805i2.f1990a));
                } catch (Exception e) {
                    c0805i.m1494a(e);
                    return;
                }
                break;
            case 2:
                C1873q c1873q = new C1873q(i3);
                C1853a0 c1853a0 = (C1853a0) obj4;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView = (WebView) obj3;
                AbstractC0011i.m26e(webView, "viewArg");
                Message message = (Message) obj2;
                AbstractC0011i.m26e(message, "dontResendArg");
                Message message2 = (Message) obj;
                AbstractC0011i.m26e(message2, "resendArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView, message, message2), new C1829C(29, c1873q));
                }
                break;
            case 3:
                C1873q c1873q2 = new C1873q(i3);
                C1853a0 c1853a02 = (C1853a0) obj4;
                C1871o c1871o2 = c1853a02.f5186a;
                c1871o2.getClass();
                WebView webView2 = (WebView) obj3;
                AbstractC0011i.m26e(webView2, "viewArg");
                SslErrorHandler sslErrorHandler = (SslErrorHandler) obj2;
                AbstractC0011i.m26e(sslErrorHandler, "handlerArg");
                SslError sslError = (SslError) obj;
                AbstractC0011i.m26e(sslError, "errorArg");
                C0273E c0273e2 = c1871o2.f5234a;
                c0273e2.getClass();
                if (!((C1858d) c0273e2.f554h).m3754d(c1853a02)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e2.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", c0273e2.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a02, webView2, sslErrorHandler, sslError), new C1840N(0, c1873q2));
                }
                break;
            case 4:
                C1873q c1873q3 = new C1873q(i3);
                C1853a0 c1853a03 = (C1853a0) obj4;
                C1871o c1871o3 = c1853a03.f5186a;
                c1871o3.getClass();
                WebView webView3 = (WebView) obj3;
                AbstractC0011i.m26e(webView3, "webViewArg");
                WebResourceRequest webResourceRequest = (WebResourceRequest) obj2;
                AbstractC0011i.m26e(webResourceRequest, "requestArg");
                WebResourceError webResourceError = (WebResourceError) obj;
                AbstractC0011i.m26e(webResourceError, "errorArg");
                C0273E c0273e3 = c1871o3.f5234a;
                c0273e3.getClass();
                if (!((C1858d) c0273e3.f554h).m3754d(c1853a03)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e3.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", c0273e3.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a03, webView3, webResourceRequest, webResourceError), new C1829C(26, c1873q3));
                }
                break;
            default:
                C1873q c1873q4 = new C1873q(i3);
                C1853a0 c1853a04 = (C1853a0) obj4;
                C1871o c1871o4 = c1853a04.f5186a;
                c1871o4.getClass();
                WebView webView4 = (WebView) obj3;
                AbstractC0011i.m26e(webView4, "webViewArg");
                WebResourceRequest webResourceRequest2 = (WebResourceRequest) obj2;
                AbstractC0011i.m26e(webResourceRequest2, "requestArg");
                WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
                AbstractC0011i.m26e(webResourceResponse, "responseArg");
                C0273E c0273e4 = c1871o4.f5234a;
                c0273e4.getClass();
                if (!((C1858d) c0273e4.f554h).m3754d(c1853a04)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e4.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", c0273e4.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a04, webView4, webResourceRequest2, webResourceResponse), new C1829C(19, c1873q4));
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0514b(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f1205f = i3;
        this.f1207h = obj;
        this.f1206g = obj2;
        this.f1208i = obj3;
        this.f1209j = obj4;
    }
}
