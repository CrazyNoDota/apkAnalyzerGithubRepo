package l2;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: l2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0530h extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0531i f4682a;

    public C0530h(C0531i c0531i) {
        this.f4682a = c0531i;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f4682a.f4683a.f3946h.loadUrl(webResourceRequest.getUrl().toString());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.f4682a.f4683a.f3946h.loadUrl(str);
        return true;
    }
}
