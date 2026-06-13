package p138m2;

import android.content.Context;
import io.flutter.plugin.platform.C1492n;
import java.util.HashMap;
import p004B.C0050c;
import p013D0.C0136g;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.C0304q;
import p040K1.C0448c;
import p046M0.AbstractC0511a;
import p066R1.AbstractActivityC0657d;
import p074T2.AbstractC0776a;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p091a.AbstractC0872a;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p108e1.C1338n;
import p150p2.C1947f;
import p180y1.C2169d;

/* JADX INFO: renamed from: m2.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C1855b0 implements InterfaceC0833a, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public C0271C f5188f;

    /* JADX INFO: renamed from: g */
    public C0273E f5189g;

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        this.f5189g.f556j = (Context) this.f5188f.f546f;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        this.f5189g.f556j = (Context) this.f5188f.f546f;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        C0273E c0273e = this.f5189g;
        if (c0273e != null) {
            C1947f c1947f = C1863g.f5216b;
            InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0273e.f553g;
            AbstractC0511a.m1010A(interfaceC1030g, null);
            AbstractC0776a.m1417M(interfaceC1030g, null);
            AbstractC0511a.m1014E(interfaceC1030g, null);
            AbstractC0872a.m1677u0(interfaceC1030g, null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            C1854b c1854b = new C1854b();
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", (InterfaceC1035l) c1854b, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", (InterfaceC1035l) c1854b, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            AbstractC0776a.m1416L(interfaceC1030g, null);
            AbstractC0872a.m1675t0(interfaceC1030g, null);
            C1854b c1854b2 = new C1854b();
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", (InterfaceC1035l) c1854b2, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", (InterfaceC1035l) c1854b2, (C0214f) null).m700p(null);
            C1854b c1854b3 = new C1854b();
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", (InterfaceC1035l) c1854b3, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", (InterfaceC1035l) c1854b3, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            AbstractC0511a.m1012C(interfaceC1030g, null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            AbstractC0511a.m1013D(interfaceC1030g, null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            AbstractC0511a.m1011B(interfaceC1030g, null);
            C1854b c1854b4 = new C1854b();
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", (InterfaceC1035l) c1854b4, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", (InterfaceC1035l) c1854b4, (C0214f) null).m700p(null);
            C1854b c1854b5 = new C1854b();
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", (InterfaceC1035l) c1854b5, (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", (InterfaceC1035l) c1854b5, (C0214f) null).m700p(null);
            AbstractC0872a.m1673s0(interfaceC1030g, null);
            AbstractC0776a.m1418N(interfaceC1030g, null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", (InterfaceC1035l) new C1854b(), (C0214f) null).m700p(null);
            C1858d c1858d = (C1858d) this.f5189g.f554h;
            c1858d.f5199g.removeCallbacks(c1858d.f5200h);
            c1858d.f5202j = true;
            this.f5189g = null;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        C0273E c0273e = this.f5189g;
        if (c0273e != null) {
            c0273e.f556j = (AbstractActivityC0657d) c1338n.f3502a;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        this.f5189g.f556j = (AbstractActivityC0657d) c1338n.f3502a;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        this.f5188f = c0271c;
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        Context context = (Context) c0271c.f546f;
        C0273E c0273e = new C0273E(interfaceC1030g, context, new C1876t(context.getAssets(), (C0448c) c0271c.f549i));
        this.f5189g = c0273e;
        C1878v c1878v = new C1878v((C1858d) c0273e.f554h);
        HashMap map = (HashMap) ((C1492n) c0271c.f548h).f4052g;
        if (!map.containsKey("plugins.flutter.io/webview")) {
            map.put("plugins.flutter.io/webview", c1878v);
        }
        C0273E c0273e2 = this.f5189g;
        c0273e2.getClass();
        C1947f c1947f = C1863g.f5216b;
        C1858d c1858d = (C1858d) c0273e2.f554h;
        InterfaceC1030g interfaceC1030g2 = (InterfaceC1030g) c0273e2.f553g;
        AbstractC0511a.m1010A(interfaceC1030g2, c1858d);
        AbstractC0776a.m1417M(interfaceC1030g2, new C1871o(c0273e2, 0));
        AbstractC0511a.m1014E(interfaceC1030g2, new C1867k(c0273e2, 7));
        AbstractC0872a.m1677u0(interfaceC1030g2, new C1871o(c0273e2, 5));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", c0273e2.m705d(), (C0214f) null).m700p(new C1832F(0, new C1871o(c0273e2, 2)));
        C1871o c1871o = new C1871o(c0273e2, 6);
        InterfaceC1035l interfaceC1035lM705d = c0273e2.m705d();
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", interfaceC1035lM705d, (C0214f) null).m700p(new C1832F(17, c1871o));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", interfaceC1035lM705d, (C0214f) null).m700p(new C1840N(3, c1871o));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", c0273e2.m705d(), (C0214f) null).m700p(new C0304q(25, new C1867k(c0273e2, 1)));
        AbstractC0776a.m1416L(interfaceC1030g2, new C1867k(c0273e2, 5));
        AbstractC0872a.m1675t0(interfaceC1030g2, new C1871o(c0273e2, 1));
        C1867k c1867k = new C1867k(c0273e2, 6);
        InterfaceC1035l interfaceC1035lM705d2 = c0273e2.m705d();
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", interfaceC1035lM705d2, (C0214f) null).m700p(new C1832F(14, c1867k));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", interfaceC1035lM705d2, (C0214f) null).m700p(new C1829C(17, c1867k));
        C0136g c0136g = new C0136g(19);
        InterfaceC1035l interfaceC1035lM705d3 = c0273e2.m705d();
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", interfaceC1035lM705d3, (C0214f) null).m700p(new C1829C(4, c0136g));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", interfaceC1035lM705d3, (C0214f) null).m700p(new C1829C(5, c0136g));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", c0273e2.m705d(), (C0214f) null).m700p(new C1829C(0, new C0136g(18)));
        AbstractC0511a.m1012C(interfaceC1030g2, new C1871o(c0273e2, 4));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", c0273e2.m705d(), (C0214f) null).m700p(new C1829C(2, new C0214f(18)));
        AbstractC0511a.m1013D(interfaceC1030g2, new C1867k(c0273e2, 2));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", c0273e2.m705d(), (C0214f) null).m700p(new C0050c(28, new C2169d(18)));
        AbstractC0511a.m1011B(interfaceC1030g2, new C1867k(c0273e2, 0));
        C0214f c0214f = new C0214f(19);
        InterfaceC1035l interfaceC1035lM705d4 = c0273e2.m705d();
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", interfaceC1035lM705d4, (C0214f) null).m700p(new C1829C(7, c0214f));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", interfaceC1035lM705d4, (C0214f) null).m700p(new C1829C(8, c0214f));
        C1867k c1867k2 = new C1867k(c0273e2, 4);
        InterfaceC1035l interfaceC1035lM705d5 = c0273e2.m705d();
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", interfaceC1035lM705d5, (C0214f) null).m700p(new C1829C(6, c1867k2));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", interfaceC1035lM705d5, (C0214f) null).m700p(new C1832F(6, c1867k2));
        AbstractC0872a.m1673s0(interfaceC1030g2, new C1867k(c0273e2, 3));
        AbstractC0776a.m1418N(interfaceC1030g2, new C1871o(c0273e2, 3));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", c0273e2.m705d(), (C0214f) null).m700p(new C0050c(29, new C2169d(17)));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", c0273e2.m705d(), (C0214f) null).m700p(new C1829C(16, new C2169d(19)));
        new C0271C(interfaceC1030g2, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", c0273e2.m705d(), (C0214f) null).m700p(new C1840N(4, new C0136g(20)));
    }
}
