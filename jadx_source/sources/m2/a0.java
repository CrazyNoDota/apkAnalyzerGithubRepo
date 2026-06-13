package m2;

import I1.RunnableC0033h;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends WebViewClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f4953c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0588o f4954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4955b = false;

    public a0(C0588o c0588o) {
        this.f4954a = c0588o;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(final WebView webView, final String str, final boolean z3) {
        this.f4954a.f5001a.f(new Runnable() { // from class: m2.Y
            @Override // java.lang.Runnable
            public final void run() {
                C0590q c0590q = new C0590q(2);
                a0 a0Var = this.f4942f;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView2 = webView;
                A2.i.e(webView2, "webViewArg");
                String str2 = str;
                A2.i.e(str2, "urlArg");
                I1.E e = c0588o.f5001a;
                e.getClass();
                if (!((C0577d) e.f520h).d(a0Var)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", e.d(), (G0.f) null).o(AbstractC0646e.N(a0Var, webView2, str2, Boolean.valueOf(z3)), new C0568N(2, c0590q));
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f4954a.f5001a.f(new M1.b(this, webView, message, message2, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        this.f4954a.f5001a.f(new W(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.f4954a.f5001a.f(new W(this, webView, str, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f4954a.f5001a.f(new W(this, webView, str, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f4954a.f5001a.f(new W(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f4954a.f5001a.f(new RunnableC0033h(this, webView, clientCertRequest, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f4954a.f5001a.f(new M1.b(this, webView, webResourceRequest, webResourceError, 4));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f4954a.f5001a.f(new X(this, webView, httpAuthHandler, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f4954a.f5001a.f(new M1.b(this, webView, webResourceRequest, webResourceResponse, 5));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f4954a.f5001a.f(new X(this, webView, str, str2, str3));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f4954a.f5001a.f(new M1.b(this, webView, sslErrorHandler, sslError, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(final WebView webView, final float f2, final float f3) {
        this.f4954a.f5001a.f(new Runnable() { // from class: m2.Z
            @Override // java.lang.Runnable
            public final void run() {
                double d3 = f2;
                double d4 = f3;
                C0590q c0590q = new C0590q(2);
                a0 a0Var = this.f4946f;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView2 = webView;
                A2.i.e(webView2, "viewArg");
                I1.E e = c0588o.f5001a;
                e.getClass();
                if (!((C0577d) e.f520h).d(a0Var)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", e.d(), (G0.f) null).o(AbstractC0646e.N(a0Var, webView2, Double.valueOf(d3), Double.valueOf(d4)), new C0568N(1, c0590q));
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f4954a.f5001a.f(new RunnableC0033h(this, webView, webResourceRequest, 4));
        return webResourceRequest.isForMainFrame() && this.f4955b;
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }
}
