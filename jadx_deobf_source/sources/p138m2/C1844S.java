package p138m2;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: m2.S */
/* JADX INFO: loaded from: classes.dex */
public class C1844S extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public WebViewClient f5150a;

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z3, boolean z4, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f5150a == null) {
            return false;
        }
        webView2.setWebViewClient(new C1843Q(this, webView));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
