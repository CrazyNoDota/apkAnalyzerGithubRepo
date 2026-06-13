package l2;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.flutter.plugins.urllauncher.WebViewActivity;

/* JADX INFO: renamed from: l2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0531i extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewActivity f4683a;

    public C0531i(WebViewActivity webViewActivity) {
        this.f4683a = webViewActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z3, boolean z4, Message message) {
        C0530h c0530h = new C0530h(this);
        WebView webView2 = new WebView(this.f4683a.f3946h.getContext());
        webView2.setWebViewClient(c0530h);
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
