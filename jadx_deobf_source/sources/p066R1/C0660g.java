package p066R1;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.C1484f;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p009C0.C0098d;
import p018E1.C0158b;
import p033I1.C0271C;
import p040K1.C0448c;
import p069S1.C0704c;
import p069S1.C0705d;
import p069S1.C0707f;
import p069S1.C0709h;
import p069S1.InterfaceC0703b;
import p073T1.C0764a;
import p079V1.C0794e;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p094a2.C0876b;
import p142n2.AbstractC1888a;

/* JADX INFO: renamed from: R1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0660g {

    /* JADX INFO: renamed from: a */
    public AbstractActivityC0657d f1554a;

    /* JADX INFO: renamed from: b */
    public C0704c f1555b;

    /* JADX INFO: renamed from: c */
    public C0668o f1556c;

    /* JADX INFO: renamed from: d */
    public C1484f f1557d;

    /* JADX INFO: renamed from: e */
    public C0158b f1558e;

    /* JADX INFO: renamed from: f */
    public ViewTreeObserverOnPreDrawListenerC0659f f1559f;

    /* JADX INFO: renamed from: g */
    public boolean f1560g;

    /* JADX INFO: renamed from: h */
    public boolean f1561h;

    /* JADX INFO: renamed from: j */
    public boolean f1563j;

    /* JADX INFO: renamed from: k */
    public Integer f1564k;

    /* JADX INFO: renamed from: l */
    public final C0658e f1565l = new C0658e(0, this);

    /* JADX INFO: renamed from: i */
    public boolean f1562i = false;

    public C0660g(AbstractActivityC0657d abstractActivityC0657d) {
        this.f1554a = abstractActivityC0657d;
    }

    /* JADX INFO: renamed from: a */
    public final void m1231a(C0707f c0707f) {
        String strM1220a = this.f1554a.m1220a();
        if (strM1220a == null || strM1220a.isEmpty()) {
            strM1220a = (String) ((C0794e) C0098d.m407F().f125h).f1981d.f678c;
        }
        C0764a c0764a = new C0764a(strM1220a, this.f1554a.m1223g());
        String strM1224h = this.f1554a.m1224h();
        if (strM1224h == null) {
            AbstractActivityC0657d abstractActivityC0657d = this.f1554a;
            abstractActivityC0657d.getClass();
            strM1224h = m1234d(abstractActivityC0657d.getIntent());
            if (strM1224h == null) {
                strM1224h = "/";
            }
        }
        c0707f.f1725b = c0764a;
        c0707f.f1726c = strM1224h;
        c0707f.f1727d = (List) this.f1554a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    /* JADX INFO: renamed from: b */
    public final void m1232b() {
        if (this.f1554a.m1227k()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f1554a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        AbstractActivityC0657d abstractActivityC0657d = this.f1554a;
        abstractActivityC0657d.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0657d + " connection to the engine " + abstractActivityC0657d.f1547g.f1555b + " evicted by another attaching activity");
        C0660g c0660g = abstractActivityC0657d.f1547g;
        if (c0660g != null) {
            c0660g.m1235e();
            abstractActivityC0657d.f1547g.m1236f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1233c() {
        if (this.f1554a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m1234d(Intent intent) {
        boolean z3;
        Uri data;
        AbstractActivityC0657d abstractActivityC0657d = this.f1554a;
        abstractActivityC0657d.getClass();
        try {
            Bundle bundleM1225i = abstractActivityC0657d.m1225i();
            z3 = (bundleM1225i == null || !bundleM1225i.containsKey("flutter_deeplinking_enabled")) ? true : bundleM1225i.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z3 = false;
        }
        if (!z3 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    /* JADX INFO: renamed from: e */
    public final void m1235e() {
        m1233c();
        if (this.f1559f != null) {
            this.f1556c.getViewTreeObserver().removeOnPreDrawListener(this.f1559f);
            this.f1559f = null;
        }
        C0668o c0668o = this.f1556c;
        if (c0668o != null) {
            c0668o.m1246a();
            C0668o c0668o2 = this.f1556c;
            c0668o2.f1595k.remove(this.f1565l);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1236f() {
        if (this.f1563j) {
            m1233c();
            this.f1554a.getClass();
            this.f1554a.getClass();
            AbstractActivityC0657d abstractActivityC0657d = this.f1554a;
            abstractActivityC0657d.getClass();
            if (abstractActivityC0657d.isChangingConfigurations()) {
                C0705d c0705d = this.f1555b.f1694d;
                if (c0705d.m1330f()) {
                    AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        c0705d.f1715a = true;
                        Iterator it = ((HashMap) c0705d.f1717c).values().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0863a) it.next()).mo1141c();
                        }
                        c0705d.m1328d();
                        Trace.endSection();
                    } finally {
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.f1555b.f1694d.m1327c();
            }
            C1484f c1484f = this.f1557d;
            if (c1484f != null) {
                c1484f.f4030b.f5877h = null;
                this.f1557d = null;
            }
            C0158b c0158b = this.f1558e;
            if (c0158b != null) {
                ((C0448c) c0158b.f252c).f1015g = null;
                c0158b.f251b = null;
                this.f1558e = null;
            }
            this.f1554a.getClass();
            C0704c c0704c = this.f1555b;
            if (c0704c != null) {
                C0876b c0876b = c0704c.f1697g;
                c0876b.m1703a(1, c0876b.f2153c);
            }
            if (this.f1554a.m1227k()) {
                C0704c c0704c2 = this.f1555b;
                Iterator it2 = c0704c2.f1712v.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC0703b) it2.next()).mo1324b();
                }
                C0705d c0705d2 = c0704c2.f1694d;
                c0705d2.m1329e();
                HashMap map = (HashMap) c0705d2.f1716b;
                for (Class cls : new HashSet(map.keySet())) {
                    InterfaceC0833a interfaceC0833a = (InterfaceC0833a) map.get(cls);
                    if (interfaceC0833a != null) {
                        AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (interfaceC0833a instanceof InterfaceC0863a) {
                                if (c0705d2.m1330f()) {
                                    ((InterfaceC0863a) interfaceC0833a).mo1140b();
                                }
                                ((HashMap) c0705d2.f1717c).remove(cls);
                            }
                            interfaceC0833a.mo1064d((C0271C) c0705d2.f1719e);
                            map.remove(cls);
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
                map.clear();
                while (true) {
                    C1495q c1495q = c0704c2.f1709s;
                    SparseArray sparseArray = c1495q.f4083q;
                    if (sparseArray.size() <= 0) {
                        break;
                    }
                    c1495q.f4071B.mo1714l(sparseArray.keyAt(0));
                }
                while (true) {
                    C1494p c1494p = c0704c2.f1710t;
                    SparseArray sparseArray2 = c1494p.f4061n;
                    if (sparseArray2.size() <= 0) {
                        break;
                    }
                    c1494p.f4068u.mo1714l(sparseArray2.keyAt(0));
                }
                c0704c2.f1693c.f1890f.setPlatformMessageHandler(null);
                FlutterJNI flutterJNI = c0704c2.f1691a;
                flutterJNI.removeEngineLifecycleListener(c0704c2.f1714x);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                C0098d.m407F().getClass();
                C0704c.f1690z.remove(Long.valueOf(c0704c2.f1713w));
                if (this.f1554a.m1222f() != null) {
                    if (C0709h.f1732c == null) {
                        C0709h.f1732c = new C0709h(1);
                    }
                    C0709h c0709h = C0709h.f1732c;
                    c0709h.f1733a.remove(this.f1554a.m1222f());
                }
                this.f1555b = null;
            }
            this.f1563j = false;
        }
    }
}
