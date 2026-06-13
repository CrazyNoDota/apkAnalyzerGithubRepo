package p138m2;

import android.webkit.WebView;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.W */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1848W implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5164f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1853a0 f5165g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ WebView f5166h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f5167i;

    public /* synthetic */ RunnableC1848W(C1853a0 c1853a0, WebView webView, String str, int i3) {
        this.f5164f = i3;
        this.f5165g = c1853a0;
        this.f5166h = webView;
        this.f5167i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5164f) {
            case 0:
                C1873q c1873q = new C1873q(2);
                C1853a0 c1853a0 = this.f5165g;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView = this.f5166h;
                AbstractC0011i.m26e(webView, "webViewArg");
                String str = this.f5167i;
                AbstractC0011i.m26e(str, "urlArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView, str), new C1829C(22, c1873q));
                }
                break;
            case 1:
                C1873q c1873q2 = new C1873q(2);
                C1853a0 c1853a02 = this.f5165g;
                C1871o c1871o2 = c1853a02.f5186a;
                c1871o2.getClass();
                WebView webView2 = this.f5166h;
                AbstractC0011i.m26e(webView2, "viewArg");
                String str2 = this.f5167i;
                AbstractC0011i.m26e(str2, "urlArg");
                C0273E c0273e2 = c1871o2.f5234a;
                c0273e2.getClass();
                if (!((C1858d) c0273e2.f554h).m3754d(c1853a02)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e2.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", c0273e2.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a02, webView2, str2), new C1829C(20, c1873q2));
                }
                break;
            case 2:
                C1873q c1873q3 = new C1873q(2);
                C1853a0 c1853a03 = this.f5165g;
                C1871o c1871o3 = c1853a03.f5186a;
                c1871o3.getClass();
                WebView webView3 = this.f5166h;
                AbstractC0011i.m26e(webView3, "webViewArg");
                String str3 = this.f5167i;
                AbstractC0011i.m26e(str3, "urlArg");
                C0273E c0273e3 = c1871o3.f5234a;
                c0273e3.getClass();
                if (!((C1858d) c0273e3.f554h).m3754d(c1853a03)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e3.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", c0273e3.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a03, webView3, str3), new C1829C(27, c1873q3));
                }
                break;
            default:
                C1873q c1873q4 = new C1873q(2);
                C1853a0 c1853a04 = this.f5165g;
                C1871o c1871o4 = c1853a04.f5186a;
                c1871o4.getClass();
                WebView webView4 = this.f5166h;
                AbstractC0011i.m26e(webView4, "viewArg");
                String str4 = this.f5167i;
                AbstractC0011i.m26e(str4, "urlArg");
                C0273E c0273e4 = c1871o4.f5234a;
                c0273e4.getClass();
                if (!((C1858d) c0273e4.f554h).m3754d(c1853a04)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e4.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", c0273e4.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a04, webView4, str4), new C1829C(25, c1873q4));
                }
                break;
        }
    }
}
