package m2;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: m2.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0571Q extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f4917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0572S f4918b;

    public C0571Q(C0572S c0572s, WebView webView) {
        this.f4918b = c0572s;
        this.f4917a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient = this.f4918b.f4919a;
        WebView webView2 = this.f4917a;
        if (webViewClient.shouldOverrideUrlLoading(webView2, webResourceRequest)) {
            return true;
        }
        webView2.loadUrl(webResourceRequest.getUrl().toString());
        return true;
    }
}
