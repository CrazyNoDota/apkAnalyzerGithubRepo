package p069S1;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.C0976m;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p033I1.C0271C;
import p033I1.C0294g;
import p040K1.C0448c;
import p066R1.AbstractActivityC0657d;
import p066R1.C0660g;
import p073T1.C0765b;
import p079V1.C0794e;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p096b0.C1021n;
import p098b2.C1024a;
import p108e1.C1338n;
import p136m0.C1791I;
import p142n2.AbstractC1888a;
import p183z1.C2186g;

/* JADX INFO: renamed from: S1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0705d {

    /* JADX INFO: renamed from: a */
    public boolean f1715a;

    /* JADX INFO: renamed from: b */
    public final Object f1716b;

    /* JADX INFO: renamed from: c */
    public final Object f1717c;

    /* JADX INFO: renamed from: d */
    public final Object f1718d;

    /* JADX INFO: renamed from: e */
    public final Object f1719e;

    /* JADX INFO: renamed from: f */
    public Object f1720f;

    /* JADX INFO: renamed from: g */
    public Object f1721g;

    public C0705d(Context context, C1021n c1021n, C0294g c0294g, C1024a c1024a) {
        this.f1716b = context;
        this.f1717c = c1021n;
        this.f1718d = c0294g;
        this.f1719e = c1024a;
        this.f1720f = new C1791I(this, true);
        this.f1721g = new C1791I(this, false);
    }

    /* JADX INFO: renamed from: a */
    public void m1325a(InterfaceC0833a interfaceC0833a) {
        AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#add ".concat(interfaceC0833a.getClass().getSimpleName()));
        try {
            Class<?> cls = interfaceC0833a.getClass();
            HashMap map = (HashMap) this.f1716b;
            if (map.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + interfaceC0833a + ") but it was already registered with this FlutterEngine (" + ((C0704c) this.f1718d) + ").");
                Trace.endSection();
                return;
            }
            interfaceC0833a.toString();
            map.put(interfaceC0833a.getClass(), interfaceC0833a);
            interfaceC0833a.mo1065g((C0271C) this.f1719e);
            if (interfaceC0833a instanceof InterfaceC0863a) {
                InterfaceC0863a interfaceC0863a = (InterfaceC0863a) interfaceC0833a;
                ((HashMap) this.f1717c).put(interfaceC0833a.getClass(), interfaceC0863a);
                if (m1330f()) {
                    interfaceC0863a.mo1142e((C1338n) this.f1721g);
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

    /* JADX INFO: renamed from: b */
    public void m1326b(AbstractActivityC0657d abstractActivityC0657d, C0976m c0976m) {
        C1338n c1338n = new C1338n();
        c1338n.f3503b = new HashSet();
        c1338n.f3504c = new HashSet();
        c1338n.f3505d = new HashSet();
        c1338n.f3506e = new HashSet();
        new HashSet();
        c1338n.f3507f = new HashSet();
        c1338n.f3502a = abstractActivityC0657d;
        new HiddenLifecycleReference(c0976m);
        this.f1721g = c1338n;
        boolean booleanExtra = abstractActivityC0657d.getIntent() != null ? abstractActivityC0657d.getIntent().getBooleanExtra("enable-software-rendering", false) : false;
        C0704c c0704c = (C0704c) this.f1718d;
        c0704c.f1709s.f4070A = booleanExtra;
        C1024a c1024a = c0704c.f1711u;
        C1495q c1495q = (C1495q) c1024a.f2902g;
        if (c1495q.f4074h != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        c1495q.f4074h = abstractActivityC0657d;
        c1495q.f4077k = c0704c.f1692b;
        C0765b c0765b = c0704c.f1693c;
        c1495q.f4079m = new C2186g(c0765b, 25);
        C1494p c1494p = (C1494p) c1024a.f2903h;
        if (c1494p.f4055h != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        c1494p.f4055h = abstractActivityC0657d;
        C2186g c2186g = new C2186g(c0765b, 24);
        c1494p.f4059l = c2186g;
        c2186g.f5877h = c1494p.f4068u;
        c1495q.f4079m.f5877h = c1024a;
        for (InterfaceC0863a interfaceC0863a : ((HashMap) this.f1717c).values()) {
            if (this.f1715a) {
                interfaceC0863a.mo1143f((C1338n) this.f1721g);
            } else {
                interfaceC0863a.mo1142e((C1338n) this.f1721g);
            }
        }
        this.f1715a = false;
    }

    /* JADX INFO: renamed from: c */
    public void m1327c() {
        if (!m1330f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f1717c).values().iterator();
            while (it.hasNext()) {
                ((InterfaceC0863a) it.next()).mo1140b();
            }
            m1328d();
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

    /* JADX INFO: renamed from: d */
    public void m1328d() {
        C0704c c0704c = (C0704c) this.f1718d;
        C1495q c1495q = c0704c.f1709s;
        C2186g c2186g = c1495q.f4079m;
        if (c2186g != null) {
            c2186g.f5877h = null;
        }
        c1495q.m3173d();
        c1495q.f4079m = null;
        c1495q.f4074h = null;
        c1495q.f4077k = null;
        C1494p c1494p = c0704c.f1710t;
        C2186g c2186g2 = c1494p.f4059l;
        if (c2186g2 != null) {
            c2186g2.f5877h = null;
        }
        Surface surface = c1494p.f4066s;
        if (surface != null) {
            surface.release();
            c1494p.f4066s = null;
            c1494p.f4067t = null;
        }
        c1494p.f4059l = null;
        c1494p.f4055h = null;
        this.f1720f = null;
        this.f1721g = null;
    }

    /* JADX INFO: renamed from: e */
    public void m1329e() {
        if (m1330f()) {
            m1327c();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m1330f() {
        return ((C0660g) this.f1720f) != null;
    }

    /* JADX INFO: renamed from: g */
    public void m1331g(boolean z3) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f1715a = z3;
        ((C1791I) this.f1721g).m3691a((Context) this.f1716b, intentFilter2);
        if (!this.f1715a) {
            ((C1791I) this.f1720f).m3691a((Context) this.f1716b, intentFilter);
            return;
        }
        C1791I c1791i = (C1791I) this.f1720f;
        Context context = (Context) this.f1716b;
        synchronized (c1791i) {
            try {
                if (!c1791i.f4958a) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver(c1791i, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != c1791i.f4959b ? 4 : 2);
                    } else {
                        context.registerReceiver(c1791i, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                    }
                    c1791i.f4958a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0705d(Context context, C0704c c0704c, C0794e c0794e) {
        this.f1716b = new HashMap();
        this.f1717c = new HashMap();
        this.f1715a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f1718d = c0704c;
        this.f1719e = new C0271C(context, c0704c.f1693c, c0704c.f1709s.f4072f, new C0448c(14, c0794e));
    }
}
