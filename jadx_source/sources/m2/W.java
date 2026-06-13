package m2;

import android.webkit.WebView;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f4933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WebView f4934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f4935i;

    public /* synthetic */ W(a0 a0Var, WebView webView, String str, int i3) {
        this.f4932f = i3;
        this.f4933g = a0Var;
        this.f4934h = webView;
        this.f4935i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4932f) {
            case 0:
                C0590q c0590q = new C0590q(2);
                a0 a0Var = this.f4933g;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView = this.f4934h;
                A2.i.e(webView, "webViewArg");
                String str = this.f4935i;
                A2.i.e(str, "urlArg");
                I1.E e = c0588o.f5001a;
                e.getClass();
                if (!((C0577d) e.f520h).d(a0Var)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", e.d(), (G0.f) null).o(AbstractC0646e.N(a0Var, webView, str), new C0557C(22, c0590q));
                }
                break;
            case 1:
                C0590q c0590q2 = new C0590q(2);
                a0 a0Var2 = this.f4933g;
                C0588o c0588o2 = a0Var2.f4954a;
                c0588o2.getClass();
                WebView webView2 = this.f4934h;
                A2.i.e(webView2, "viewArg");
                String str2 = this.f4935i;
                A2.i.e(str2, "urlArg");
                I1.E e3 = c0588o2.f5001a;
                e3.getClass();
                if (!((C0577d) e3.f520h).d(a0Var2)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e3.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", e3.d(), (G0.f) null).o(AbstractC0646e.N(a0Var2, webView2, str2), new C0557C(20, c0590q2));
                }
                break;
            case 2:
                C0590q c0590q3 = new C0590q(2);
                a0 a0Var3 = this.f4933g;
                C0588o c0588o3 = a0Var3.f4954a;
                c0588o3.getClass();
                WebView webView3 = this.f4934h;
                A2.i.e(webView3, "webViewArg");
                String str3 = this.f4935i;
                A2.i.e(str3, "urlArg");
                I1.E e4 = c0588o3.f5001a;
                e4.getClass();
                if (!((C0577d) e4.f520h).d(a0Var3)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e4.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", e4.d(), (G0.f) null).o(AbstractC0646e.N(a0Var3, webView3, str3), new C0557C(27, c0590q3));
                }
                break;
            default:
                C0590q c0590q4 = new C0590q(2);
                a0 a0Var4 = this.f4933g;
                C0588o c0588o4 = a0Var4.f4954a;
                c0588o4.getClass();
                WebView webView4 = this.f4934h;
                A2.i.e(webView4, "viewArg");
                String str4 = this.f4935i;
                A2.i.e(str4, "urlArg");
                I1.E e5 = c0588o4.f5001a;
                e5.getClass();
                if (!((C0577d) e5.f520h).d(a0Var4)) {
                    k.d0.g("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e5.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", e5.d(), (G0.f) null).o(AbstractC0646e.N(a0Var4, webView4, str4), new C0557C(25, c0590q4));
                }
                break;
        }
    }
}
