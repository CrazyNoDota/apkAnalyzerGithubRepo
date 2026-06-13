package p134l2;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: l2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1775h extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1776i f4899a;

    public C1775h(C1776i c1776i) {
        this.f4899a = c1776i;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f4899a.f4900a.f4126h.loadUrl(webResourceRequest.getUrl().toString());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.f4899a.f4900a.f4126h.loadUrl(str);
        return true;
    }
}
