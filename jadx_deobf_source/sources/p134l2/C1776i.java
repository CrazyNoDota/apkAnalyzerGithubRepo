package p134l2;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.flutter.plugins.urllauncher.WebViewActivity;

/* JADX INFO: renamed from: l2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1776i extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebViewActivity f4900a;

    public C1776i(WebViewActivity webViewActivity) {
        this.f4900a = webViewActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z3, boolean z4, Message message) {
        C1775h c1775h = new C1775h(this);
        WebView webView2 = new WebView(this.f4900a.f4126h.getContext());
        webView2.setWebViewClient(c1775h);
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
