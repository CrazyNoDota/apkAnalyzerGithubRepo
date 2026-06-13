package p138m2;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: m2.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C1843Q extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebView f5148a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1844S f5149b;

    public C1843Q(C1844S c1844s, WebView webView) {
        this.f5149b = c1844s;
        this.f5148a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient = this.f5149b.f5150a;
        WebView webView2 = this.f5148a;
        if (webViewClient.shouldOverrideUrlLoading(webView2, webResourceRequest)) {
            return true;
        }
        webView2.loadUrl(webResourceRequest.getUrl().toString());
        return true;
    }
}
