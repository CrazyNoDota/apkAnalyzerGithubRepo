package p138m2;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.plugin.platform.InterfaceC1485g;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p066R1.C0668o;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1861e0 extends WebView implements InterfaceC1485g {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f5211i = 0;

    /* JADX INFO: renamed from: f */
    public final C1867k f5212f;

    /* JADX INFO: renamed from: g */
    public WebViewClient f5213g;

    /* JADX INFO: renamed from: h */
    public C1844S f5214h;

    public C1861e0(C1867k c1867k) {
        super((Context) c1867k.f5222a.f556j);
        this.f5212f = c1867k;
        this.f5213g = new WebViewClient();
        this.f5214h = new C1844S();
        setWebViewClient(this.f5213g);
        setWebChromeClient(this.f5214h);
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f5214h;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0668o c0668o;
        super.onAttachedToWindow();
        this.f5212f.f5222a.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ViewParent parent = this;
            while (true) {
                if (parent.getParent() == null) {
                    c0668o = null;
                    break;
                }
                parent = parent.getParent();
                if (parent instanceof C0668o) {
                    c0668o = (C0668o) parent;
                    break;
                }
            }
            if (c0668o != null) {
                c0668o.setImportantForAutofill(1);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i3, final int i4, final int i5, final int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        this.f5212f.f5222a.m706f(new Runnable() { // from class: m2.d0
            @Override // java.lang.Runnable
            public final void run() {
                long j3 = i3;
                long j4 = i4;
                long j5 = i5;
                long j6 = i6;
                C1873q c1873q = new C1873q(3);
                C1861e0 c1861e0 = this.f5204f;
                C1867k c1867k = c1861e0.f5212f;
                c1867k.getClass();
                C0273E c0273e = c1867k.f5222a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1861e0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1861e0, Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)), new C1829C(18, c1873q));
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof C1844S)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        C1844S c1844s = (C1844S) webChromeClient;
        this.f5214h = c1844s;
        c1844s.f5150a = this.f5213g;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.f5213g = webViewClient;
        this.f5214h.f5150a = webViewClient;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1485g
    public View getView() {
        return this;
    }
}
