package p138m2;

import android.net.Uri;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.List;
import java.util.Objects;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p030H2.C0260k;
import p033I1.C0271C;
import p033I1.C0273E;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p150p2.AbstractC1946e;
import p154q2.AbstractC1989e;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: m2.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1847V extends C1844S {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f5157h = 0;

    /* JADX INFO: renamed from: b */
    public final C1867k f5158b;

    /* JADX INFO: renamed from: c */
    public boolean f5159c = false;

    /* JADX INFO: renamed from: d */
    public boolean f5160d = false;

    /* JADX INFO: renamed from: e */
    public boolean f5161e = false;

    /* JADX INFO: renamed from: f */
    public boolean f5162f = false;

    /* JADX INFO: renamed from: g */
    public boolean f5163g = false;

    public C1847V(C1867k c1867k) {
        this.f5158b = c1867k;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(consoleMessage, "messageArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (((C1858d) c0273e.f554h).m3754d(this)) {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, consoleMessage), new C1829C(13, c1873q));
        } else {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onConsoleMessage` failed because native instance was not in the instance manager.", "");
        }
        return this.f5160d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsHidePrompt` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(this), new C1829C(15, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(str, "originArg");
        AbstractC0011i.m26e(callback, "callbackArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsShowPrompt` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, str, callback), new C1829C(14, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onHideCustomView` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", c0273e.m705d(), (C0214f) null).m699o(AbstractC0511a.m1037v(this), new C1829C(9, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f5161e) {
            return false;
        }
        C1845T c1845t = new C1845T(this, jsResult, 1);
        C0260k c0260k = new C0260k(4, c1845t);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(webView, "webViewArg");
        AbstractC0011i.m26e(str, "urlArg");
        AbstractC0011i.m26e(str2, "messageArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (((C1858d) c0273e.f554h).m3754d(this)) {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, webView, str, str2), new C1836J(c0260k, 1));
            return true;
        }
        Throwable thM3807a = AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("missing-instance-error", "Callback to `WebChromeClient.onJsAlert` failed because native instance was not in the instance manager.", "")));
        C1847V c1847v = c1845t.f5152g;
        c1847v.getClass();
        C0273E c0273e2 = c1847v.f5158b.f5222a;
        Objects.requireNonNull(thM3807a);
        c0273e2.getClass();
        C0273E.m702e(thM3807a);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f5162f) {
            return false;
        }
        C1845T c1845t = new C1845T(this, jsResult, 0);
        C0260k c0260k = new C0260k(4, c1845t);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(webView, "webViewArg");
        AbstractC0011i.m26e(str, "urlArg");
        AbstractC0011i.m26e(str2, "messageArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (((C1858d) c0273e.f554h).m3754d(this)) {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, webView, str, str2), new C1836J(c0260k, 3));
            return true;
        }
        Throwable thM3807a = AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("missing-instance-error", "Callback to `WebChromeClient.onJsConfirm` failed because native instance was not in the instance manager.", "")));
        C1847V c1847v = c1845t.f5152g;
        c1847v.getClass();
        C0273E c0273e2 = c1847v.f5158b.f5222a;
        Objects.requireNonNull(thM3807a);
        c0273e2.getClass();
        C0273E.m702e(thM3807a);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!this.f5163g) {
            return false;
        }
        C1845T c1845t = new C1845T(this, jsPromptResult, 2);
        C0260k c0260k = new C0260k(4, c1845t);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(webView, "webViewArg");
        AbstractC0011i.m26e(str, "urlArg");
        AbstractC0011i.m26e(str2, "messageArg");
        AbstractC0011i.m26e(str3, "defaultValueArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (((C1858d) c0273e.f554h).m3754d(this)) {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, webView, str, str2, str3), new C1836J(c0260k, 0));
            return true;
        }
        Throwable thM3807a = AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a("missing-instance-error", "Callback to `WebChromeClient.onJsPrompt` failed because native instance was not in the instance manager.", "")));
        C1847V c1847v = c1845t.f5152g;
        c1847v.getClass();
        C0273E c0273e2 = c1847v.f5158b.f5222a;
        Objects.requireNonNull(thM3807a);
        c0273e2.getClass();
        C0273E.m702e(thM3807a);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(permissionRequest, "requestArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onPermissionRequest` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, permissionRequest), new C1829C(11, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i3) {
        long j3 = i3;
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(webView, "webViewArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onProgressChanged` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, webView, Long.valueOf(j3)), new C1829C(10, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C1873q c1873q = new C1873q(1);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(view, "viewArg");
        AbstractC0011i.m26e(customViewCallback, "callbackArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (!((C1858d) c0273e.f554h).m3754d(this)) {
            AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebChromeClient.onShowCustomView` failed because native instance was not in the instance manager.", "");
        } else {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, view, customViewCallback), new C1829C(12, c1873q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        final boolean z3 = this.f5159c;
        InterfaceC2199l interfaceC2199l = new InterfaceC2199l() { // from class: m2.U
            @Override // p184z2.InterfaceC2199l
            /* JADX INFO: renamed from: j */
            public final Object mo32j(Object obj) {
                C1841O c1841o = (C1841O) obj;
                C1847V c1847v = this.f5154f;
                c1847v.getClass();
                if (c1841o.f5138d) {
                    C0273E c0273e = c1847v.f5158b.f5222a;
                    Throwable th = c1841o.f5137c;
                    Objects.requireNonNull(th);
                    c0273e.getClass();
                    C0273E.m702e(th);
                    return null;
                }
                List list = (List) c1841o.f5136b;
                Objects.requireNonNull(list);
                if (!z3) {
                    return null;
                }
                Uri[] uriArr = new Uri[list.size()];
                for (int i3 = 0; i3 < list.size(); i3++) {
                    uriArr[i3] = Uri.parse((String) list.get(i3));
                }
                valueCallback.onReceiveValue(uriArr);
                return null;
            }
        };
        C0260k c0260k = new C0260k(4, interfaceC2199l);
        C1867k c1867k = this.f5158b;
        c1867k.getClass();
        AbstractC0011i.m26e(webView, "webViewArg");
        AbstractC0011i.m26e(fileChooserParams, "paramsArg");
        C0273E c0273e = c1867k.f5222a;
        c0273e.getClass();
        if (((C1858d) c0273e.f554h).m3754d(this)) {
            new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(this, webView, fileChooserParams), new C1836J(c0260k, 2));
        } else {
            interfaceC2199l.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("missing-instance-error", "Callback to `WebChromeClient.onShowFileChooser` failed because native instance was not in the instance manager.", ""))));
        }
        return z3;
    }
}
