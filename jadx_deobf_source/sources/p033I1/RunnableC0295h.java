package p033I1;

import android.content.Intent;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p025G1.C0235a;
import p046M0.AbstractC0511a;
import p066R1.C0678y;
import p081W0.C0805i;
import p098b2.InterfaceC1030g;
import p115g2.C1379c;
import p115g2.C1387k;
import p115g2.C1388l;
import p119h2.C1398f;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p138m2.C1829C;
import p138m2.C1840N;
import p138m2.C1853a0;
import p138m2.C1858d;
import p138m2.C1871o;
import p138m2.C1873q;
import p148p0.C1924c;
import p154q2.AbstractC1989e;
import p156r0.C2031h;
import p156r0.C2032i;
import p159s0.InterfaceC2063g;
import p172w0.C2117a;
import p179y0.C2163h;

/* JADX INFO: renamed from: I1.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0295h implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f639f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f640g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f641h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f642i;

    public /* synthetic */ RunnableC0295h(Object obj, Object obj2, Object obj3, int i3) {
        this.f639f = i3;
        this.f641h = obj;
        this.f642i = obj2;
        this.f640g = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        int i3 = 2;
        switch (this.f639f) {
            case 0:
                Intent intent = (Intent) this.f642i;
                C0805i c0805i = (C0805i) this.f640g;
                AbstractServiceC0296i abstractServiceC0296i = (AbstractServiceC0296i) this.f641h;
                abstractServiceC0296i.getClass();
                try {
                    abstractServiceC0296i.mo749b(intent);
                    return;
                } finally {
                    c0805i.m1495b(null);
                }
            case 1:
                C1825g c1825g = (C1825g) this.f642i;
                C0805i c0805i2 = (C0805i) this.f640g;
                HashMap map = C1379c.f3628h;
                ((C1379c) this.f641h).getClass();
                try {
                    c1825g.m3742a();
                    String str = c1825g.f5093b;
                    c1825g.m3742a();
                    C1387k c1387kM3047c = C1379c.m3047c(c1825g.f5094c);
                    c1825g.m3742a();
                    C0235a c0235a = (C0235a) c1825g.f5098g.get();
                    synchronized (c0235a) {
                        z3 = c0235a.f469d;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    Map map2 = (Map) AbstractC0511a.m1024b(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(c1825g));
                    C1388l c1388l = new C1388l();
                    if (str == null) {
                        throw new IllegalStateException("Nonnull field \"name\" is null.");
                    }
                    c1388l.f3656a = str;
                    c1388l.f3657b = c1387kM3047c;
                    c1388l.f3658c = boolValueOf;
                    if (map2 == null) {
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    c1388l.f3659d = map2;
                    c0805i2.m1495b(c1388l);
                    return;
                } catch (Exception e) {
                    c0805i2.m1494a(e);
                    return;
                }
            case 2:
                Map map3 = (Map) this.f642i;
                C0805i c0805i3 = (C0805i) this.f640g;
                ((C1398f) this.f641h).getClass();
                try {
                    FirebaseMessaging firebaseMessagingM2958d = FirebaseMessaging.m2958d();
                    Object obj = map3.get("enabled");
                    Objects.requireNonNull(obj);
                    firebaseMessagingM2958d.m2966j(((Boolean) obj).booleanValue());
                    C0678y c0678y = new C0678y();
                    c0678y.put("isAutoInitEnabled", Boolean.valueOf(firebaseMessagingM2958d.f3425f.m760b()));
                    c0805i3.m1495b(c0678y);
                    return;
                } catch (Exception e3) {
                    c0805i3.m1494a(e3);
                    return;
                }
            case 3:
                C1873q c1873q = new C1873q(i3);
                C1853a0 c1853a0 = (C1853a0) this.f641h;
                C1871o c1871o = c1853a0.f5186a;
                c1871o.getClass();
                WebView webView = (WebView) this.f642i;
                AbstractC0011i.m26e(webView, "viewArg");
                ClientCertRequest clientCertRequest = (ClientCertRequest) this.f640g;
                AbstractC0011i.m26e(clientCertRequest, "requestArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1853a0)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", "");
                    return;
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a0, webView, clientCertRequest), new C1829C(23, c1873q));
                    return;
                }
            case 4:
                C1873q c1873q2 = new C1873q(i3);
                C1853a0 c1853a02 = (C1853a0) this.f641h;
                C1871o c1871o2 = c1853a02.f5186a;
                c1871o2.getClass();
                WebView webView2 = (WebView) this.f642i;
                AbstractC0011i.m26e(webView2, "webViewArg");
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.f640g;
                AbstractC0011i.m26e(webResourceRequest, "requestArg");
                C0273E c0273e2 = c1871o2.f5234a;
                c0273e2.getClass();
                if (!((C1858d) c0273e2.f554h).m3754d(c1853a02)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", "");
                    return;
                } else {
                    new C0271C((InterfaceC1030g) c0273e2.f553g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", c0273e2.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1853a02, webView2, webResourceRequest), new C1829C(24, c1873q2));
                    return;
                }
            default:
                C2032i c2032i = (C2032i) this.f642i;
                String str2 = c2032i.f5597a;
                C2031h c2031h = (C2031h) this.f640g;
                C2117a c2117a = (C2117a) this.f641h;
                c2117a.getClass();
                Logger logger = C2117a.f5734f;
                try {
                    InterfaceC2063g interfaceC2063gM3912a = c2117a.f5737c.m3912a(str2);
                    if (interfaceC2063gM3912a == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                    } else {
                        ((C2163h) c2117a.f5739e).m3996g(new C0305r(c2117a, c2032i, ((C1924c) interfaceC2063gM3912a).m3794a(c2031h), 1));
                    }
                    return;
                } catch (Exception e4) {
                    logger.warning("Error scheduling event " + e4.getMessage());
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0295h(C2117a c2117a, C2032i c2032i, C1840N c1840n, C2031h c2031h) {
        this.f639f = 5;
        this.f641h = c2117a;
        this.f642i = c2032i;
        this.f640g = c2031h;
    }
}
