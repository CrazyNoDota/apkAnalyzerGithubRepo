package m2;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends WebView implements io.flutter.plugin.platform.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f4978i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0584k f4979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WebViewClient f4980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0572S f4981h;

    public e0(C0584k c0584k) {
        super((Context) c0584k.f4989a.f522j);
        this.f4979f = c0584k;
        this.f4980g = new WebViewClient();
        this.f4981h = new C0572S();
        setWebViewClient(this.f4980g);
        setWebChromeClient(this.f4981h);
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f4981h;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        R1.o oVar;
        super.onAttachedToWindow();
        this.f4979f.f4989a.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ViewParent parent = this;
            while (true) {
                if (parent.getParent() == null) {
                    oVar = null;
                    break;
                }
                parent = parent.getParent();
                if (parent instanceof R1.o) {
                    oVar = (R1.o) parent;
                    break;
                }
            }
            if (oVar != null) {
                oVar.setImportantForAutofill(1);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i3, final int i4, final int i5, final int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        this.f4979f.f4989a.f(new Runnable() { // from class: m2.d0
            @Override // java.lang.Runnable
            public final void run() {
                long j3 = i3;
                long j4 = i4;
                long j5 = i5;
                long j6 = i6;
                C0590q c0590q = new C0590q(3);
                e0 e0Var = this.f4971f;
                C0584k c0584k = e0Var.f4979f;
                c0584k.getClass();
                I1.E e = c0584k.f4989a;
                e.getClass();
                if (!((C0577d) e.f520h).d(e0Var)) {
                    k.d0.g("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", e.d(), (G0.f) null).o(AbstractC0646e.N(e0Var, Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)), new C0557C(18, c0590q));
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof C0572S)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        C0572S c0572s = (C0572S) webChromeClient;
        this.f4981h = c0572s;
        c0572s.f4919a = this.f4980g;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.f4980g = webViewClient;
        this.f4981h.f4919a = webViewClient;
    }

    @Override // io.flutter.plugin.platform.g
    public View getView() {
        return this;
    }
}
