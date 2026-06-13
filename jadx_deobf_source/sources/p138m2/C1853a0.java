package p138m2;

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
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.RunnableC0295h;
import p047M1.RunnableC0514b;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1853a0 extends WebViewClient {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f5185c = 0;

    /* JADX INFO: renamed from: a */
    public final C1871o f5186a;

    /* JADX INFO: renamed from: b */
    public boolean f5187b = false;

    public C1853a0(C1871o c1871o) {
        this.f5186a = c1871o;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(final WebView webView, final String str, final boolean z3) {
        this.f5186a.f5234a.m706f(new Runnable() { // from class: m2.Y
            @Override // java.lang.Runnable
            public final void run() {
                C1873q c1873q = new C1873q(2);
                C1853a0 c1853a0 = this.f5174f;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView2 = webView;
                AbstractC0011i.m26e(webView2, "webViewArg");
                String str2 = str;
                AbstractC0011i.m26e(str2, "urlArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView2, str2, Boolean.valueOf(z3)), new C1840N(2, c1873q));
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f5186a.f5234a.m706f(new RunnableC0514b(this, webView, message, message2, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        this.f5186a.f5234a.m706f(new RunnableC1848W(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.f5186a.f5234a.m706f(new RunnableC1848W(this, webView, str, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f5186a.f5234a.m706f(new RunnableC1848W(this, webView, str, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f5186a.f5234a.m706f(new RunnableC1848W(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f5186a.f5234a.m706f(new RunnableC0295h(this, webView, clientCertRequest, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f5186a.f5234a.m706f(new RunnableC0514b(this, webView, webResourceRequest, webResourceError, 4));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f5186a.f5234a.m706f(new RunnableC1849X(this, webView, httpAuthHandler, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f5186a.f5234a.m706f(new RunnableC0514b(this, webView, webResourceRequest, webResourceResponse, 5));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f5186a.f5234a.m706f(new RunnableC1849X(this, webView, str, str2, str3));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f5186a.f5234a.m706f(new RunnableC0514b(this, webView, sslErrorHandler, sslError, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(final WebView webView, final float f2, final float f3) {
        this.f5186a.f5234a.m706f(new Runnable() { // from class: m2.Z
            @Override // java.lang.Runnable
            public final void run() {
                double d3 = f2;
                double d4 = f3;
                C1873q c1873q = new C1873q(2);
                C1853a0 c1853a0 = this.f5178f;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView2 = webView;
                AbstractC0011i.m26e(webView2, "viewArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView2, Double.valueOf(d3), Double.valueOf(d4)), new C1840N(1, c1873q));
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f5186a.f5234a.m706f(new RunnableC0295h(this, webView, webResourceRequest, 4));
        return webResourceRequest.isForMainFrame() && this.f5187b;
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }
}
