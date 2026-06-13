package S1;

import a2.C0123b;
import a2.C0131j;
import a2.C0133l;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import b2.C0184a;
import c2.C0194a;
import e2.C0317a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.p;
import io.flutter.plugin.platform.q;
import java.util.HashMap;
import java.util.HashSet;
import n2.InterfaceC0606b;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0606b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f1619y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final HashMap f1620z = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f1621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f1622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T1.b f1623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f1624d;
    public final C0194a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0.d f1625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0123b f1626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K1.c f1627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C.k f1628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K1.c f1629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0131j f1630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z1.g f1631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K1.c f1632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final K1.c f1633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0133l f1634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K1.c f1635p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C.k f1636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z1.g f1637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final q f1638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p f1639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0184a f1640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashSet f1641v;
    public final long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f1642x;

    public c(Context context, String[] strArr) {
        this(context, null, new q(), strArr, true, false);
    }

    public c(Context context, FlutterJNI flutterJNI, q qVar, String[] strArr, boolean z3, boolean z4) throws Exception {
        AssetManager assets;
        this.f1641v = new HashSet();
        this.f1642x = new a(this);
        long j3 = f1619y;
        f1619y = 1 + j3;
        this.w = j3;
        f1620z.put(Long.valueOf(j3), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        C0.d dVarF = C0.d.F();
        if (flutterJNI == null) {
            Object obj = dVarF.f115g;
            flutterJNI = new FlutterJNI();
        }
        this.f1621a = flutterJNI;
        T1.b bVar = new T1.b(flutterJNI, assets, this.w);
        this.f1623c = bVar;
        flutterJNI.setPlatformMessageHandler(bVar.f1807i);
        C0.d.F().getClass();
        this.f1625f = new C0.d(bVar, flutterJNI);
        new y1.d(bVar);
        this.f1626g = new C0123b(bVar);
        z1.g gVar = new z1.g(bVar, 22);
        this.f1627h = new K1.c(bVar, 21);
        this.f1628i = new C.k(bVar, 21);
        this.f1629j = new K1.c(bVar, 18);
        this.f1631l = new z1.g(bVar, 23);
        z1.g gVar2 = new z1.g(bVar, context.getPackageManager());
        this.f1630k = new C0131j(bVar, z4);
        this.f1632m = new K1.c(bVar, 25);
        this.f1633n = new K1.c(bVar, 26);
        this.f1634o = new C0133l(bVar);
        this.f1635p = new K1.c(bVar, 27);
        this.f1636q = new C.k(bVar, 27);
        this.f1637r = new z1.g(bVar, 28);
        C0194a c0194a = new C0194a(context, gVar);
        this.e = c0194a;
        V1.e eVar = (V1.e) dVarF.f116h;
        if (!flutterJNI.isAttached()) {
            eVar.c(context.getApplicationContext());
            eVar.a(context, strArr);
        }
        p pVar = new p();
        pVar.f3874f = qVar.f3893f;
        pVar.f3878j = flutterJNI;
        qVar.f3897j = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f1642x);
        flutterJNI.setPlatformViewsController(qVar);
        flutterJNI.setPlatformViewsController2(pVar);
        flutterJNI.setLocalizationPlugin(c0194a);
        dVarF.getClass();
        flutterJNI.setDeferredComponentManager(null);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f1622b = new io.flutter.embedding.engine.renderer.j(flutterJNI);
        this.f1638s = qVar;
        this.f1639t = pVar;
        C0184a c0184a = new C0184a(8, false);
        c0184a.f2767g = qVar;
        c0184a.f2768h = pVar;
        this.f1640u = c0184a;
        d dVar = new d(context.getApplicationContext(), this, eVar);
        this.f1624d = dVar;
        c0194a.b(context.getResources().getConfiguration());
        if (z3 && eVar.f1893d.f638a) {
            M0.a.z(this);
        }
        T2.a.d(context, this);
        dVar.a(new C0317a(gVar2));
    }
}
