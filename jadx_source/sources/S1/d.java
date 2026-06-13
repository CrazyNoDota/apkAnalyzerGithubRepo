package S1;

import I1.C;
import I1.C0032g;
import R1.AbstractActivityC0099d;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.m;
import b0.n;
import b2.C0184a;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.platform.p;
import io.flutter.plugin.platform.q;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import m0.I;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1646d;
    public final Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1648g;

    public d(Context context, n nVar, C0032g c0032g, C0184a c0184a) {
        this.f1644b = context;
        this.f1645c = nVar;
        this.f1646d = c0032g;
        this.e = c0184a;
        this.f1647f = new I(this, true);
        this.f1648g = new I(this, false);
    }

    public void a(X1.a aVar) {
        AbstractC0605a.b("FlutterEngineConnectionRegistry#add ".concat(aVar.getClass().getSimpleName()));
        try {
            Class<?> cls = aVar.getClass();
            HashMap map = (HashMap) this.f1644b;
            if (map.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + aVar + ") but it was already registered with this FlutterEngine (" + ((c) this.f1646d) + ").");
                Trace.endSection();
                return;
            }
            aVar.toString();
            map.put(aVar.getClass(), aVar);
            aVar.g((C) this.e);
            if (aVar instanceof Y1.a) {
                Y1.a aVar2 = (Y1.a) aVar;
                ((HashMap) this.f1645c).put(aVar.getClass(), aVar2);
                if (f()) {
                    aVar2.e((e1.n) this.f1648g);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(AbstractActivityC0099d abstractActivityC0099d, m mVar) {
        e1.n nVar = new e1.n();
        nVar.f3354b = new HashSet();
        nVar.f3355c = new HashSet();
        nVar.f3356d = new HashSet();
        nVar.e = new HashSet();
        new HashSet();
        nVar.f3357f = new HashSet();
        nVar.f3353a = abstractActivityC0099d;
        new HiddenLifecycleReference(mVar);
        this.f1648g = nVar;
        boolean booleanExtra = abstractActivityC0099d.getIntent() != null ? abstractActivityC0099d.getIntent().getBooleanExtra("enable-software-rendering", false) : false;
        c cVar = (c) this.f1646d;
        cVar.f1638s.f3891A = booleanExtra;
        C0184a c0184a = cVar.f1640u;
        q qVar = (q) c0184a.f2767g;
        if (qVar.f3895h != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        qVar.f3895h = abstractActivityC0099d;
        qVar.f3898k = cVar.f1622b;
        T1.b bVar = cVar.f1623c;
        qVar.f3900m = new z1.g(bVar, 25);
        p pVar = (p) c0184a.f2768h;
        if (pVar.f3876h != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        pVar.f3876h = abstractActivityC0099d;
        z1.g gVar = new z1.g(bVar, 24);
        pVar.f3880l = gVar;
        gVar.f5613h = pVar.f3889u;
        qVar.f3900m.f5613h = c0184a;
        for (Y1.a aVar : ((HashMap) this.f1645c).values()) {
            if (this.f1643a) {
                aVar.f((e1.n) this.f1648g);
            } else {
                aVar.e((e1.n) this.f1648g);
            }
        }
        this.f1643a = false;
    }

    public void c() {
        if (!f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        AbstractC0605a.b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f1645c).values().iterator();
            while (it.hasNext()) {
                ((Y1.a) it.next()).b();
            }
            d();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void d() {
        c cVar = (c) this.f1646d;
        q qVar = cVar.f1638s;
        z1.g gVar = qVar.f3900m;
        if (gVar != null) {
            gVar.f5613h = null;
        }
        qVar.d();
        qVar.f3900m = null;
        qVar.f3895h = null;
        qVar.f3898k = null;
        p pVar = cVar.f1639t;
        z1.g gVar2 = pVar.f3880l;
        if (gVar2 != null) {
            gVar2.f5613h = null;
        }
        Surface surface = pVar.f3887s;
        if (surface != null) {
            surface.release();
            pVar.f3887s = null;
            pVar.f3888t = null;
        }
        pVar.f3880l = null;
        pVar.f3876h = null;
        this.f1647f = null;
        this.f1648g = null;
    }

    public void e() {
        if (f()) {
            c();
        }
    }

    public boolean f() {
        return ((R1.g) this.f1647f) != null;
    }

    public void g(boolean z3) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f1643a = z3;
        ((I) this.f1648g).a((Context) this.f1644b, intentFilter2);
        if (!this.f1643a) {
            ((I) this.f1647f).a((Context) this.f1644b, intentFilter);
            return;
        }
        I i3 = (I) this.f1647f;
        Context context = (Context) this.f1644b;
        synchronized (i3) {
            try {
                if (!i3.f4738a) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver(i3, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != i3.f4739b ? 4 : 2);
                    } else {
                        context.registerReceiver(i3, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                    }
                    i3.f4738a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d(Context context, c cVar, V1.e eVar) {
        this.f1644b = new HashMap();
        this.f1645c = new HashMap();
        this.f1643a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f1646d = cVar;
        this.e = new C(context, cVar.f1623c, cVar.f1638s.f3893f, new K1.c(14, eVar));
    }
}
