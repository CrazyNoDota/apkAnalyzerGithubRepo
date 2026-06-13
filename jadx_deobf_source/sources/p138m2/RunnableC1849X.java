package p138m2;

import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.X */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1849X implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5168f = 1;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1853a0 f5169g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ WebView f5170h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f5171i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f5172j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5173k;

    public /* synthetic */ RunnableC1849X(C1853a0 c1853a0, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f5169g = c1853a0;
        this.f5170h = webView;
        this.f5173k = httpAuthHandler;
        this.f5171i = str;
        this.f5172j = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5168f) {
            case 0:
                C1873q c1873q = new C1873q(2);
                C1853a0 c1853a0 = this.f5169g;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView = this.f5170h;
                AbstractC0011i.m26e(webView, "viewArg");
                String str = this.f5171i;
                AbstractC0011i.m26e(str, "realmArg");
                String str2 = (String) this.f5173k;
                AbstractC0011i.m26e(str2, "argsArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView, str, this.f5172j, str2), new C1829C(21, c1873q));
                }
                break;
            default:
                C1873q c1873q2 = new C1873q(2);
                C1853a0 c1853a02 = this.f5169g;
                C1871o c1871o2 = c1853a02.f5186a;
                c1871o2.getClass();
                WebView webView2 = this.f5170h;
                AbstractC0011i.m26e(webView2, "webViewArg");
                HttpAuthHandler httpAuthHandler = (HttpAuthHandler) this.f5173k;
                AbstractC0011i.m26e(httpAuthHandler, "handlerArg");
                String str3 = this.f5171i;
                AbstractC0011i.m26e(str3, "hostArg");
                String str4 = this.f5172j;
                AbstractC0011i.m26e(str4, "realmArg");
                C0273E c0273e2 = c1871o2.f5234a;
                c0273e2.getClass();
                if (!((C1858d) c0273e2.f554h).m3754d(c1853a02)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e2.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", c0273e2.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a02, webView2, httpAuthHandler, str3, str4), new C1829C(28, c1873q2));
                }
                break;
        }
    }

    public /* synthetic */ RunnableC1849X(C1853a0 c1853a0, WebView webView, String str, String str2, String str3) {
        this.f5169g = c1853a0;
        this.f5170h = webView;
        this.f5171i = str;
        this.f5172j = str2;
        this.f5173k = str3;
    }
}
