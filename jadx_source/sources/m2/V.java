package m2;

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
import p2.AbstractC0635e;
import q2.AbstractC0646e;

/* JADX INFO: loaded from: classes.dex */
public final class V extends C0572S {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f4926h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0584k f4927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4928c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4929d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4930f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4931g = false;

    public V(C0584k c0584k) {
        this.f4927b = c0584k;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(consoleMessage, "messageArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (((C0577d) e.f520h).d(this)) {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", e.d(), (G0.f) null).o(AbstractC0646e.N(this, consoleMessage), new C0557C(13, c0590q));
        } else {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onConsoleMessage` failed because native instance was not in the instance manager.", "");
        }
        return this.f4929d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsHidePrompt` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", e.d(), (G0.f) null).o(M0.a.v(this), new C0557C(15, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(str, "originArg");
        A2.i.e(callback, "callbackArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsShowPrompt` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", e.d(), (G0.f) null).o(AbstractC0646e.N(this, str, callback), new C0557C(14, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onHideCustomView` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", e.d(), (G0.f) null).o(M0.a.v(this), new C0557C(9, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.e) {
            return false;
        }
        C0573T c0573t = new C0573T(this, jsResult, 1);
        H2.k kVar = new H2.k(4, c0573t);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(webView, "webViewArg");
        A2.i.e(str, "urlArg");
        A2.i.e(str2, "messageArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (((C0577d) e.f520h).d(this)) {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", e.d(), (G0.f) null).o(AbstractC0646e.N(this, webView, str, str2), new C0564J(kVar, 1));
            return true;
        }
        Throwable thA = AbstractC0635e.a(T2.a.l(new C0574a("missing-instance-error", "Callback to `WebChromeClient.onJsAlert` failed because native instance was not in the instance manager.", "")));
        V v3 = c0573t.f4921g;
        v3.getClass();
        I1.E e3 = v3.f4927b.f4989a;
        Objects.requireNonNull(thA);
        e3.getClass();
        I1.E.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f4930f) {
            return false;
        }
        C0573T c0573t = new C0573T(this, jsResult, 0);
        H2.k kVar = new H2.k(4, c0573t);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(webView, "webViewArg");
        A2.i.e(str, "urlArg");
        A2.i.e(str2, "messageArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (((C0577d) e.f520h).d(this)) {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", e.d(), (G0.f) null).o(AbstractC0646e.N(this, webView, str, str2), new C0564J(kVar, 3));
            return true;
        }
        Throwable thA = AbstractC0635e.a(T2.a.l(new C0574a("missing-instance-error", "Callback to `WebChromeClient.onJsConfirm` failed because native instance was not in the instance manager.", "")));
        V v3 = c0573t.f4921g;
        v3.getClass();
        I1.E e3 = v3.f4927b.f4989a;
        Objects.requireNonNull(thA);
        e3.getClass();
        I1.E.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!this.f4931g) {
            return false;
        }
        C0573T c0573t = new C0573T(this, jsPromptResult, 2);
        H2.k kVar = new H2.k(4, c0573t);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(webView, "webViewArg");
        A2.i.e(str, "urlArg");
        A2.i.e(str2, "messageArg");
        A2.i.e(str3, "defaultValueArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (((C0577d) e.f520h).d(this)) {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", e.d(), (G0.f) null).o(AbstractC0646e.N(this, webView, str, str2, str3), new C0564J(kVar, 0));
            return true;
        }
        Throwable thA = AbstractC0635e.a(T2.a.l(new C0574a("missing-instance-error", "Callback to `WebChromeClient.onJsPrompt` failed because native instance was not in the instance manager.", "")));
        V v3 = c0573t.f4921g;
        v3.getClass();
        I1.E e3 = v3.f4927b.f4989a;
        Objects.requireNonNull(thA);
        e3.getClass();
        I1.E.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(permissionRequest, "requestArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onPermissionRequest` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", e.d(), (G0.f) null).o(AbstractC0646e.N(this, permissionRequest), new C0557C(11, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i3) {
        long j3 = i3;
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(webView, "webViewArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onProgressChanged` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", e.d(), (G0.f) null).o(AbstractC0646e.N(this, webView, Long.valueOf(j3)), new C0557C(10, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C0590q c0590q = new C0590q(1);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(view, "viewArg");
        A2.i.e(customViewCallback, "callbackArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (!((C0577d) e.f520h).d(this)) {
            k.d0.g("missing-instance-error", "Callback to `WebChromeClient.onShowCustomView` failed because native instance was not in the instance manager.", "");
        } else {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", e.d(), (G0.f) null).o(AbstractC0646e.N(this, view, customViewCallback), new C0557C(12, c0590q));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        final boolean z3 = this.f4928c;
        z2.l lVar = new z2.l() { // from class: m2.U
            @Override // z2.l
            public final Object j(Object obj) {
                C0569O c0569o = (C0569O) obj;
                V v3 = this.f4923f;
                v3.getClass();
                if (c0569o.f4907d) {
                    I1.E e = v3.f4927b.f4989a;
                    Throwable th = c0569o.f4906c;
                    Objects.requireNonNull(th);
                    e.getClass();
                    I1.E.e(th);
                    return null;
                }
                List list = (List) c0569o.f4905b;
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
        H2.k kVar = new H2.k(4, lVar);
        C0584k c0584k = this.f4927b;
        c0584k.getClass();
        A2.i.e(webView, "webViewArg");
        A2.i.e(fileChooserParams, "paramsArg");
        I1.E e = c0584k.f4989a;
        e.getClass();
        if (((C0577d) e.f520h).d(this)) {
            new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", e.d(), (G0.f) null).o(AbstractC0646e.N(this, webView, fileChooserParams), new C0564J(kVar, 2));
        } else {
            lVar.j(new C0569O(T2.a.l(new C0574a("missing-instance-error", "Callback to `WebChromeClient.onShowFileChooser` failed because native instance was not in the instance manager.", ""))));
        }
        return z3;
    }
}
