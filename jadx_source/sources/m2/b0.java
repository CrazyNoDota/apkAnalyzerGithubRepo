package m2;

import B.C0002c;
import I1.C0042q;
import R1.AbstractActivityC0099d;
import a.AbstractC0119a;
import android.content.Context;
import java.util.HashMap;
import p2.C0636f;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements X1.a, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I1.C f4956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I1.E f4957g;

    @Override // Y1.a
    public final void b() {
        this.f4957g.f522j = (Context) this.f4956f.f512f;
    }

    @Override // Y1.a
    public final void c() {
        this.f4957g.f522j = (Context) this.f4956f.f512f;
    }

    @Override // X1.a
    public final void d(I1.C c3) {
        I1.E e = this.f4957g;
        if (e != null) {
            C0636f c0636f = C0580g.f4983b;
            b2.g gVar = (b2.g) e.f519g;
            M0.a.A(gVar, null);
            T2.a.M(gVar, null);
            M0.a.E(gVar, null);
            AbstractC0119a.u0(gVar, null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", (b2.l) new C0575b(), (G0.f) null).p(null);
            C0575b c0575b = new C0575b();
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", (b2.l) c0575b, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", (b2.l) c0575b, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", (b2.l) new C0575b(), (G0.f) null).p(null);
            T2.a.L(gVar, null);
            AbstractC0119a.t0(gVar, null);
            C0575b c0575b2 = new C0575b();
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", (b2.l) c0575b2, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", (b2.l) c0575b2, (G0.f) null).p(null);
            C0575b c0575b3 = new C0575b();
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", (b2.l) c0575b3, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", (b2.l) c0575b3, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", (b2.l) new C0575b(), (G0.f) null).p(null);
            M0.a.C(gVar, null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", (b2.l) new C0575b(), (G0.f) null).p(null);
            M0.a.D(gVar, null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", (b2.l) new C0575b(), (G0.f) null).p(null);
            M0.a.B(gVar, null);
            C0575b c0575b4 = new C0575b();
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", (b2.l) c0575b4, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", (b2.l) c0575b4, (G0.f) null).p(null);
            C0575b c0575b5 = new C0575b();
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", (b2.l) c0575b5, (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", (b2.l) c0575b5, (G0.f) null).p(null);
            AbstractC0119a.s0(gVar, null);
            T2.a.N(gVar, null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", (b2.l) new C0575b(), (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", (b2.l) new C0575b(), (G0.f) null).p(null);
            new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", (b2.l) new C0575b(), (G0.f) null).p(null);
            C0577d c0577d = (C0577d) this.f4957g.f520h;
            c0577d.f4966g.removeCallbacks(c0577d.f4967h);
            c0577d.f4969j = true;
            this.f4957g = null;
        }
    }

    @Override // Y1.a
    public final void e(e1.n nVar) {
        I1.E e = this.f4957g;
        if (e != null) {
            e.f522j = (AbstractActivityC0099d) nVar.f3353a;
        }
    }

    @Override // Y1.a
    public final void f(e1.n nVar) {
        this.f4957g.f522j = (AbstractActivityC0099d) nVar.f3353a;
    }

    @Override // X1.a
    public final void g(I1.C c3) {
        this.f4956f = c3;
        b2.g gVar = (b2.g) c3.f513g;
        Context context = (Context) c3.f512f;
        I1.E e = new I1.E(gVar, context, new C0593t(context.getAssets(), (K1.c) c3.f515i));
        this.f4957g = e;
        C0595v c0595v = new C0595v((C0577d) e.f520h);
        HashMap map = (HashMap) ((io.flutter.plugin.platform.n) c3.f514h).f3873g;
        if (!map.containsKey("plugins.flutter.io/webview")) {
            map.put("plugins.flutter.io/webview", c0595v);
        }
        I1.E e3 = this.f4957g;
        e3.getClass();
        C0636f c0636f = C0580g.f4983b;
        C0577d c0577d = (C0577d) e3.f520h;
        b2.g gVar2 = (b2.g) e3.f519g;
        M0.a.A(gVar2, c0577d);
        T2.a.M(gVar2, new C0588o(e3, 0));
        M0.a.E(gVar2, new C0584k(e3, 7));
        AbstractC0119a.u0(gVar2, new C0588o(e3, 5));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", e3.d(), (G0.f) null).p(new C0560F(0, new C0588o(e3, 2)));
        C0588o c0588o = new C0588o(e3, 6);
        b2.l lVarD = e3.d();
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", lVarD, (G0.f) null).p(new C0560F(17, c0588o));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", lVarD, (G0.f) null).p(new C0568N(3, c0588o));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", e3.d(), (G0.f) null).p(new C0042q(25, new C0584k(e3, 1)));
        T2.a.L(gVar2, new C0584k(e3, 5));
        AbstractC0119a.t0(gVar2, new C0588o(e3, 1));
        C0584k c0584k = new C0584k(e3, 6);
        b2.l lVarD2 = e3.d();
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", lVarD2, (G0.f) null).p(new C0560F(14, c0584k));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", lVarD2, (G0.f) null).p(new C0557C(17, c0584k));
        D0.g gVar3 = new D0.g(19);
        b2.l lVarD3 = e3.d();
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", lVarD3, (G0.f) null).p(new C0557C(4, gVar3));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", lVarD3, (G0.f) null).p(new C0557C(5, gVar3));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", e3.d(), (G0.f) null).p(new C0557C(0, new D0.g(18)));
        M0.a.C(gVar2, new C0588o(e3, 4));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", e3.d(), (G0.f) null).p(new C0557C(2, new G0.f(18)));
        M0.a.D(gVar2, new C0584k(e3, 2));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", e3.d(), (G0.f) null).p(new C0002c(28, new y1.d(18)));
        M0.a.B(gVar2, new C0584k(e3, 0));
        G0.f fVar = new G0.f(19);
        b2.l lVarD4 = e3.d();
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", lVarD4, (G0.f) null).p(new C0557C(7, fVar));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", lVarD4, (G0.f) null).p(new C0557C(8, fVar));
        C0584k c0584k2 = new C0584k(e3, 4);
        b2.l lVarD5 = e3.d();
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", lVarD5, (G0.f) null).p(new C0557C(6, c0584k2));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", lVarD5, (G0.f) null).p(new C0560F(6, c0584k2));
        AbstractC0119a.s0(gVar2, new C0584k(e3, 3));
        T2.a.N(gVar2, new C0588o(e3, 3));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", e3.d(), (G0.f) null).p(new C0002c(29, new y1.d(17)));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", e3.d(), (G0.f) null).p(new C0557C(16, new y1.d(19)));
        new I1.C(gVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", e3.d(), (G0.f) null).p(new C0568N(4, new D0.g(20)));
    }
}
