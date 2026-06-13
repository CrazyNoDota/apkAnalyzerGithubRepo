package I1;

import android.content.Intent;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.google.firebase.messaging.FirebaseMessaging;
import g2.C0336c;
import h2.C0349f;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import k.d0;
import m2.C0557C;
import m2.C0568N;
import m2.C0577d;
import m2.C0588o;
import m2.C0590q;
import m2.a0;
import q2.AbstractC0646e;
import w0.C0711a;
import y0.C0736h;

/* JADX INFO: renamed from: I1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0033h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f604i;

    public /* synthetic */ RunnableC0033h(Object obj, Object obj2, Object obj3, int i3) {
        this.f601f = i3;
        this.f603h = obj;
        this.f604i = obj2;
        this.f602g = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        int i3 = 2;
        switch (this.f601f) {
            case 0:
                Intent intent = (Intent) this.f604i;
                W0.i iVar = (W0.i) this.f602g;
                AbstractServiceC0034i abstractServiceC0034i = (AbstractServiceC0034i) this.f603h;
                abstractServiceC0034i.getClass();
                try {
                    abstractServiceC0034i.b(intent);
                    return;
                } finally {
                    iVar.b(null);
                }
            case 1:
                m1.g gVar = (m1.g) this.f604i;
                W0.i iVar2 = (W0.i) this.f602g;
                HashMap map = C0336c.f3474h;
                ((C0336c) this.f603h).getClass();
                try {
                    gVar.a();
                    String str = gVar.f4864b;
                    gVar.a();
                    g2.k kVarC = C0336c.c(gVar.f4865c);
                    gVar.a();
                    G1.a aVar = (G1.a) gVar.f4868g.get();
                    synchronized (aVar) {
                        z3 = aVar.f437d;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    Map map2 = (Map) M0.a.b(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(gVar));
                    g2.l lVar = new g2.l();
                    if (str == null) {
                        throw new IllegalStateException("Nonnull field \"name\" is null.");
                    }
                    lVar.f3501a = str;
                    lVar.f3502b = kVarC;
                    lVar.f3503c = boolValueOf;
                    if (map2 == null) {
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    lVar.f3504d = map2;
                    iVar2.b(lVar);
                    return;
                } catch (Exception e) {
                    iVar2.a(e);
                    return;
                }
            case 2:
                Map map3 = (Map) this.f604i;
                W0.i iVar3 = (W0.i) this.f602g;
                ((C0349f) this.f603h).getClass();
                try {
                    FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
                    Object obj = map3.get("enabled");
                    Objects.requireNonNull(obj);
                    firebaseMessagingD.j(((Boolean) obj).booleanValue());
                    R1.y yVar = new R1.y();
                    yVar.put("isAutoInitEnabled", Boolean.valueOf(firebaseMessagingD.f3276f.b()));
                    iVar3.b(yVar);
                    return;
                } catch (Exception e3) {
                    iVar3.a(e3);
                    return;
                }
            case 3:
                C0590q c0590q = new C0590q(i3);
                a0 a0Var = (a0) this.f603h;
                C0588o c0588o = a0Var.f4954a;
                c0588o.getClass();
                WebView webView = (WebView) this.f604i;
                A2.i.e(webView, "viewArg");
                ClientCertRequest clientCertRequest = (ClientCertRequest) this.f602g;
                A2.i.e(clientCertRequest, "requestArg");
                E e4 = c0588o.f5001a;
                e4.getClass();
                if (!((C0577d) e4.f520h).d(a0Var)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", "");
                    return;
                } else {
                    new C((b2.g) e4.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", e4.d(), (G0.f) null).o(AbstractC0646e.N(a0Var, webView, clientCertRequest), new C0557C(23, c0590q));
                    return;
                }
            case 4:
                C0590q c0590q2 = new C0590q(i3);
                a0 a0Var2 = (a0) this.f603h;
                C0588o c0588o2 = a0Var2.f4954a;
                c0588o2.getClass();
                WebView webView2 = (WebView) this.f604i;
                A2.i.e(webView2, "webViewArg");
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.f602g;
                A2.i.e(webResourceRequest, "requestArg");
                E e5 = c0588o2.f5001a;
                e5.getClass();
                if (!((C0577d) e5.f520h).d(a0Var2)) {
                    d0.g("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", "");
                    return;
                } else {
                    new C((b2.g) e5.f519g, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", e5.d(), (G0.f) null).o(AbstractC0646e.N(a0Var2, webView2, webResourceRequest), new C0557C(24, c0590q2));
                    return;
                }
            default:
                r0.i iVar4 = (r0.i) this.f604i;
                String str2 = iVar4.f5346a;
                r0.h hVar = (r0.h) this.f602g;
                C0711a c0711a = (C0711a) this.f603h;
                c0711a.getClass();
                Logger logger = C0711a.f5477f;
                try {
                    s0.g gVarA = c0711a.f5480c.a(str2);
                    if (gVarA == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                    } else {
                        ((C0736h) c0711a.e).g(new r(c0711a, iVar4, ((p0.c) gVarA).a(hVar), 1));
                    }
                    return;
                } catch (Exception e6) {
                    logger.warning("Error scheduling event " + e6.getMessage());
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0033h(C0711a c0711a, r0.i iVar, C0568N c0568n, r0.h hVar) {
        this.f601f = 5;
        this.f603h = c0711a;
        this.f604i = iVar;
        this.f602g = hVar;
    }
}
