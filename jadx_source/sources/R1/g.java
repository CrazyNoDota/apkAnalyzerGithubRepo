package R1;

import a2.C0123b;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractActivityC0099d f1490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S1.c f1491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f1492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.platform.f f1493d;
    public E1.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0101f f1494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1496h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f1499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0100e f1500l = new C0100e(0, this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1497i = false;

    public g(AbstractActivityC0099d abstractActivityC0099d) {
        this.f1490a = abstractActivityC0099d;
    }

    public final void a(S1.f fVar) {
        String strA = this.f1490a.a();
        if (strA == null || strA.isEmpty()) {
            strA = (String) ((V1.e) C0.d.F().f116h).f1893d.f640c;
        }
        T1.a aVar = new T1.a(strA, this.f1490a.g());
        String strH = this.f1490a.h();
        if (strH == null) {
            AbstractActivityC0099d abstractActivityC0099d = this.f1490a;
            abstractActivityC0099d.getClass();
            strH = d(abstractActivityC0099d.getIntent());
            if (strH == null) {
                strH = "/";
            }
        }
        fVar.f1652b = aVar;
        fVar.f1653c = strH;
        fVar.f1654d = (List) this.f1490a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (this.f1490a.k()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f1490a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        AbstractActivityC0099d abstractActivityC0099d = this.f1490a;
        abstractActivityC0099d.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0099d + " connection to the engine " + abstractActivityC0099d.f1483g.f1491b + " evicted by another attaching activity");
        g gVar = abstractActivityC0099d.f1483g;
        if (gVar != null) {
            gVar.e();
            abstractActivityC0099d.f1483g.f();
        }
    }

    public final void c() {
        if (this.f1490a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        boolean z3;
        Uri data;
        AbstractActivityC0099d abstractActivityC0099d = this.f1490a;
        abstractActivityC0099d.getClass();
        try {
            Bundle bundleI = abstractActivityC0099d.i();
            z3 = (bundleI == null || !bundleI.containsKey("flutter_deeplinking_enabled")) ? true : bundleI.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z3 = false;
        }
        if (!z3 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public final void e() {
        c();
        if (this.f1494f != null) {
            this.f1492c.getViewTreeObserver().removeOnPreDrawListener(this.f1494f);
            this.f1494f = null;
        }
        o oVar = this.f1492c;
        if (oVar != null) {
            oVar.a();
            o oVar2 = this.f1492c;
            oVar2.f1530k.remove(this.f1500l);
        }
    }

    public final void f() {
        if (this.f1498j) {
            c();
            this.f1490a.getClass();
            this.f1490a.getClass();
            AbstractActivityC0099d abstractActivityC0099d = this.f1490a;
            abstractActivityC0099d.getClass();
            if (abstractActivityC0099d.isChangingConfigurations()) {
                S1.d dVar = this.f1491b.f1624d;
                if (dVar.f()) {
                    AbstractC0605a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        dVar.f1643a = true;
                        Iterator it = ((HashMap) dVar.f1645c).values().iterator();
                        while (it.hasNext()) {
                            ((Y1.a) it.next()).c();
                        }
                        dVar.d();
                        Trace.endSection();
                    } finally {
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.f1491b.f1624d.c();
            }
            io.flutter.plugin.platform.f fVar = this.f1493d;
            if (fVar != null) {
                fVar.f3852b.f5613h = null;
                this.f1493d = null;
            }
            E1.b bVar = this.e;
            if (bVar != null) {
                ((K1.c) bVar.f235c).f970g = null;
                bVar.f234b = null;
                this.e = null;
            }
            this.f1490a.getClass();
            S1.c cVar = this.f1491b;
            if (cVar != null) {
                C0123b c0123b = cVar.f1626g;
                c0123b.a(1, c0123b.f2054c);
            }
            if (this.f1490a.k()) {
                S1.c cVar2 = this.f1491b;
                Iterator it2 = cVar2.f1641v.iterator();
                while (it2.hasNext()) {
                    ((S1.b) it2.next()).b();
                }
                S1.d dVar2 = cVar2.f1624d;
                dVar2.e();
                HashMap map = (HashMap) dVar2.f1644b;
                for (Class cls : new HashSet(map.keySet())) {
                    X1.a aVar = (X1.a) map.get(cls);
                    if (aVar != null) {
                        AbstractC0605a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (aVar instanceof Y1.a) {
                                if (dVar2.f()) {
                                    ((Y1.a) aVar).b();
                                }
                                ((HashMap) dVar2.f1645c).remove(cls);
                            }
                            aVar.d((I1.C) dVar2.e);
                            map.remove(cls);
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
                map.clear();
                while (true) {
                    io.flutter.plugin.platform.q qVar = cVar2.f1638s;
                    SparseArray sparseArray = qVar.f3904q;
                    if (sparseArray.size() <= 0) {
                        break;
                    }
                    qVar.f3892B.l(sparseArray.keyAt(0));
                }
                while (true) {
                    io.flutter.plugin.platform.p pVar = cVar2.f1639t;
                    SparseArray sparseArray2 = pVar.f3882n;
                    if (sparseArray2.size() <= 0) {
                        break;
                    }
                    pVar.f3889u.l(sparseArray2.keyAt(0));
                }
                cVar2.f1623c.f1804f.setPlatformMessageHandler(null);
                FlutterJNI flutterJNI = cVar2.f1621a;
                flutterJNI.removeEngineLifecycleListener(cVar2.f1642x);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                C0.d.F().getClass();
                S1.c.f1620z.remove(Long.valueOf(cVar2.w));
                if (this.f1490a.f() != null) {
                    if (S1.h.f1658c == null) {
                        S1.h.f1658c = new S1.h(1);
                    }
                    S1.h hVar = S1.h.f1658c;
                    hVar.f1659a.remove(this.f1490a.f());
                }
                this.f1491b = null;
            }
            this.f1498j = false;
        }
    }
}
