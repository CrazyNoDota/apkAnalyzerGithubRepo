package m2;

import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4936f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f4937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WebView f4938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f4939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f4940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4941k;

    public /* synthetic */ X(a0 a0Var, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f4937g = a0Var;
        this.f4938h = webView;
        this.f4941k = httpAuthHandler;
        this.f4939i = str;
        this.f4940j = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4936f) {
            case 0:
                C0590q c0590q = new C0590q(2);
                a0 a0Var = this.f4937g;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView = this.f4938h;
                A2.i.e(webView, "viewArg");
                String str = this.f4939i;
                A2.i.e(str, "realmArg");
                String str2 = (String) this.f4941k;
                A2.i.e(str2, "argsArg");
                I1.E e = c0588o.f5001a;
                e.getClass();
                if (!((C0577d) e.f520h).d(a0Var)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", e.d(), (G0.f) null).o(AbstractC0646e.N(a0Var, webView, str, this.f4940j, str2), new C0557C(21, c0590q));
                }
                break;
            default:
                C0590q c0590q2 = new C0590q(2);
                a0 a0Var2 = this.f4937g;
                C0588o c0588o2 = a0Var2.f4954a;
                c0588o2.getClass();
                WebView webView2 = this.f4938h;
                A2.i.e(webView2, "webViewArg");
                HttpAuthHandler httpAuthHandler = (HttpAuthHandler) this.f4941k;
                A2.i.e(httpAuthHandler, "handlerArg");
                String str3 = this.f4939i;
                A2.i.e(str3, "hostArg");
                String str4 = this.f4940j;
                A2.i.e(str4, "realmArg");
                I1.E e3 = c0588o2.f5001a;
                e3.getClass();
                if (!((C0577d) e3.f520h).d(a0Var2)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e3.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", e3.d(), (G0.f) null).o(AbstractC0646e.N(a0Var2, webView2, httpAuthHandler, str3, str4), new C0557C(28, c0590q2));
                }
                break;
        }
    }

    public /* synthetic */ X(a0 a0Var, WebView webView, String str, String str2, String str3) {
        this.f4937g = a0Var;
        this.f4938h = webView;
        this.f4939i = str;
        this.f4940j = str2;
        this.f4941k = str3;
    }
}
