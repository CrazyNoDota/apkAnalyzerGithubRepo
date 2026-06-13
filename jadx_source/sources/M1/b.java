package M1;

import G0.f;
import G0.o;
import I1.C;
import I1.E;
import I1.RunnableC0033h;
import W0.i;
import android.net.http.SslError;
import android.os.Looper;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import g2.C0336c;
import g2.k;
import g2.l;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.HashMap;
import k.d0;
import m1.g;
import m1.h;
import m2.C0557C;
import m2.C0568N;
import m2.C0577d;
import m2.C0588o;
import m2.C0590q;
import m2.a0;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1159j;

    public /* synthetic */ b(C0336c c0336c, k kVar, String str, i iVar) {
        this.f1155f = 1;
        this.f1157h = c0336c;
        this.f1158i = kVar;
        this.f1156g = str;
        this.f1159j = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = 2;
        Object obj = this.f1159j;
        Object obj2 = this.f1158i;
        Object obj3 = this.f1156g;
        Object obj4 = this.f1157h;
        switch (this.f1155f) {
            case 0:
                ((c) ((c) obj4).f1161b).a((String) obj3, (String) obj2, obj);
                break;
            case 1:
                k kVar = (k) obj2;
                i iVar = (i) obj;
                HashMap map = C0336c.f3474h;
                C0336c c0336c = (C0336c) obj4;
                c0336c.getClass();
                try {
                    String str = kVar.f3488a;
                    o.d(str, "ApiKey must be set.");
                    String str2 = kVar.f3489b;
                    o.d(str2, "ApplicationId must be set.");
                    String str3 = kVar.f3492f;
                    String str4 = kVar.f3490c;
                    String str5 = kVar.f3491d;
                    h hVar = new h(str2, str, str3, kVar.f3495i, str4, kVar.f3493g, str5);
                    try {
                        Looper.prepare();
                        break;
                    } catch (Exception unused) {
                    }
                    String str6 = kVar.e;
                    String str7 = (String) obj3;
                    if (str6 != null) {
                        C0336c.f3474h.put(str7, str6);
                    }
                    g gVarI = g.i(c0336c.f3475f, str7, hVar);
                    i iVar2 = new i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0033h(c0336c, gVarI, iVar2, 1));
                    iVar.b((l) M0.a.b(iVar2.f1900a));
                } catch (Exception e) {
                    iVar.a(e);
                    return;
                }
                break;
            case 2:
                C0590q c0590q = new C0590q(i3);
                a0 a0Var = (a0) obj4;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView = (WebView) obj3;
                A2.i.e(webView, "viewArg");
                Message message = (Message) obj2;
                A2.i.e(message, "dontResendArg");
                Message message2 = (Message) obj;
                A2.i.e(message2, "resendArg");
                E e3 = c0588o.f5001a;
                e3.getClass();
                if (!((C0577d) e3.f520h).d(a0Var)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", "");
                } else {
                    new C((b2.g) e3.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", e3.d(), (f) null).o(AbstractC0646e.N(a0Var, webView, message, message2), new C0557C(29, c0590q));
                }
                break;
            case 3:
                C0590q c0590q2 = new C0590q(i3);
                a0 a0Var2 = (a0) obj4;
                C0588o c0588o2 = a0Var2.f4954a;
                c0588o2.getClass();
                WebView webView2 = (WebView) obj3;
                A2.i.e(webView2, "viewArg");
                SslErrorHandler sslErrorHandler = (SslErrorHandler) obj2;
                A2.i.e(sslErrorHandler, "handlerArg");
                SslError sslError = (SslError) obj;
                A2.i.e(sslError, "errorArg");
                E e4 = c0588o2.f5001a;
                e4.getClass();
                if (!((C0577d) e4.f520h).d(a0Var2)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C((b2.g) e4.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", e4.d(), (f) null).o(AbstractC0646e.N(a0Var2, webView2, sslErrorHandler, sslError), new C0568N(0, c0590q2));
                }
                break;
            case 4:
                C0590q c0590q3 = new C0590q(i3);
                a0 a0Var3 = (a0) obj4;
                C0588o c0588o3 = a0Var3.f4954a;
                c0588o3.getClass();
                WebView webView3 = (WebView) obj3;
                A2.i.e(webView3, "webViewArg");
                WebResourceRequest webResourceRequest = (WebResourceRequest) obj2;
                A2.i.e(webResourceRequest, "requestArg");
                WebResourceError webResourceError = (WebResourceError) obj;
                A2.i.e(webResourceError, "errorArg");
                E e5 = c0588o3.f5001a;
                e5.getClass();
                if (!((C0577d) e5.f520h).d(a0Var3)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C((b2.g) e5.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", e5.d(), (f) null).o(AbstractC0646e.N(a0Var3, webView3, webResourceRequest, webResourceError), new C0557C(26, c0590q3));
                }
                break;
            default:
                C0590q c0590q4 = new C0590q(i3);
                a0 a0Var4 = (a0) obj4;
                C0588o c0588o4 = a0Var4.f4954a;
                c0588o4.getClass();
                WebView webView4 = (WebView) obj3;
                A2.i.e(webView4, "webViewArg");
                WebResourceRequest webResourceRequest2 = (WebResourceRequest) obj2;
                A2.i.e(webResourceRequest2, "requestArg");
                WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
                A2.i.e(webResourceResponse, "responseArg");
                E e6 = c0588o4.f5001a;
                e6.getClass();
                if (!((C0577d) e6.f520h).d(a0Var4)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", "");
                } else {
                    new C((b2.g) e6.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", e6.d(), (f) null).o(AbstractC0646e.N(a0Var4, webView4, webResourceRequest2, webResourceResponse), new C0557C(19, c0590q4));
                }
                break;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f1155f = i3;
        this.f1157h = obj;
        this.f1156g = obj2;
        this.f1158i = obj3;
        this.f1159j = obj4;
    }
}
