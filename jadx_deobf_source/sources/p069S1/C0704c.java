package p069S1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import java.util.HashMap;
import java.util.HashSet;
import p008C.C0087k;
import p009C0.C0098d;
import p040K1.C0448c;
import p046M0.AbstractC0511a;
import p073T1.C0765b;
import p074T2.AbstractC0776a;
import p079V1.C0794e;
import p094a2.C0876b;
import p094a2.C0884j;
import p094a2.C0886l;
import p098b2.C1024a;
import p102c2.C1053a;
import p109e2.C1344a;
import p142n2.InterfaceC1889b;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: S1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0704c implements InterfaceC1889b {

    /* JADX INFO: renamed from: y */
    public static long f1689y = 1;

    /* JADX INFO: renamed from: z */
    public static final HashMap f1690z = new HashMap();

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f1691a;

    /* JADX INFO: renamed from: b */
    public final C1461j f1692b;

    /* JADX INFO: renamed from: c */
    public final C0765b f1693c;

    /* JADX INFO: renamed from: d */
    public final C0705d f1694d;

    /* JADX INFO: renamed from: e */
    public final C1053a f1695e;

    /* JADX INFO: renamed from: f */
    public final C0098d f1696f;

    /* JADX INFO: renamed from: g */
    public final C0876b f1697g;

    /* JADX INFO: renamed from: h */
    public final C0448c f1698h;

    /* JADX INFO: renamed from: i */
    public final C0087k f1699i;

    /* JADX INFO: renamed from: j */
    public final C0448c f1700j;

    /* JADX INFO: renamed from: k */
    public final C0884j f1701k;

    /* JADX INFO: renamed from: l */
    public final C2186g f1702l;

    /* JADX INFO: renamed from: m */
    public final C0448c f1703m;

    /* JADX INFO: renamed from: n */
    public final C0448c f1704n;

    /* JADX INFO: renamed from: o */
    public final C0886l f1705o;

    /* JADX INFO: renamed from: p */
    public final C0448c f1706p;

    /* JADX INFO: renamed from: q */
    public final C0087k f1707q;

    /* JADX INFO: renamed from: r */
    public final C2186g f1708r;

    /* JADX INFO: renamed from: s */
    public final C1495q f1709s;

    /* JADX INFO: renamed from: t */
    public final C1494p f1710t;

    /* JADX INFO: renamed from: u */
    public final C1024a f1711u;

    /* JADX INFO: renamed from: v */
    public final HashSet f1712v;

    /* JADX INFO: renamed from: w */
    public final long f1713w;

    /* JADX INFO: renamed from: x */
    public final C0702a f1714x;

    public C0704c(Context context, String[] strArr) {
        this(context, null, new C1495q(), strArr, true, false);
    }

    public C0704c(Context context, FlutterJNI flutterJNI, C1495q c1495q, String[] strArr, boolean z3, boolean z4) throws Exception {
        AssetManager assets;
        this.f1712v = new HashSet();
        this.f1714x = new C0702a(this);
        long j3 = f1689y;
        f1689y = 1 + j3;
        this.f1713w = j3;
        f1690z.put(Long.valueOf(j3), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        C0098d c0098dM407F = C0098d.m407F();
        if (flutterJNI == null) {
            Object obj = c0098dM407F.f124g;
            flutterJNI = new FlutterJNI();
        }
        this.f1691a = flutterJNI;
        C0765b c0765b = new C0765b(flutterJNI, assets, this.f1713w);
        this.f1693c = c0765b;
        flutterJNI.setPlatformMessageHandler(c0765b.f1893i);
        C0098d.m407F().getClass();
        this.f1696f = new C0098d(c0765b, flutterJNI);
        new C2169d(c0765b);
        this.f1697g = new C0876b(c0765b);
        C2186g c2186g = new C2186g(c0765b, 22);
        this.f1698h = new C0448c(c0765b, 21);
        this.f1699i = new C0087k(c0765b, 21);
        this.f1700j = new C0448c(c0765b, 18);
        this.f1702l = new C2186g(c0765b, 23);
        C2186g c2186g2 = new C2186g(c0765b, context.getPackageManager());
        this.f1701k = new C0884j(c0765b, z4);
        this.f1703m = new C0448c(c0765b, 25);
        this.f1704n = new C0448c(c0765b, 26);
        this.f1705o = new C0886l(c0765b);
        this.f1706p = new C0448c(c0765b, 27);
        this.f1707q = new C0087k(c0765b, 27);
        this.f1708r = new C2186g(c0765b, 28);
        C1053a c1053a = new C1053a(context, c2186g);
        this.f1695e = c1053a;
        C0794e c0794e = (C0794e) c0098dM407F.f125h;
        if (!flutterJNI.isAttached()) {
            c0794e.m1480c(context.getApplicationContext());
            c0794e.m1479a(context, strArr);
        }
        C1494p c1494p = new C1494p();
        c1494p.f4053f = c1495q.f4072f;
        c1494p.f4057j = flutterJNI;
        c1495q.f4076j = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f1714x);
        flutterJNI.setPlatformViewsController(c1495q);
        flutterJNI.setPlatformViewsController2(c1494p);
        flutterJNI.setLocalizationPlugin(c1053a);
        c0098dM407F.getClass();
        flutterJNI.setDeferredComponentManager(null);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f1692b = new C1461j(flutterJNI);
        this.f1709s = c1495q;
        this.f1710t = c1494p;
        C1024a c1024a = new C1024a(8, false);
        c1024a.f2902g = c1495q;
        c1024a.f2903h = c1494p;
        this.f1711u = c1024a;
        C0705d c0705d = new C0705d(context.getApplicationContext(), this, c0794e);
        this.f1694d = c0705d;
        c1053a.m2263b(context.getResources().getConfiguration());
        if (z3 && c0794e.f1981d.f676a) {
            AbstractC0511a.m1040z(this);
        }
        AbstractC0776a.m1437d(context, this);
        c0705d.m1325a(new C1344a(c2186g2));
    }
}
