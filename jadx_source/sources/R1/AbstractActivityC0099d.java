package R1;

import a2.C0123b;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.window.OnBackInvokedCallback;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n2.AbstractC0605a;

/* JADX INFO: renamed from: R1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0099d extends Activity implements androidx.lifecycle.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1481j = View.generateViewId();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1482f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f1483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.m f1484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OnBackInvokedCallback f1485i;

    public AbstractActivityC0099d() {
        int i3 = Build.VERSION.SDK_INT;
        this.f1485i = i3 < 33 ? null : i3 >= 34 ? new C0098c(this) : new C0097b(0, this);
        this.f1484h = new androidx.lifecycle.m(this);
    }

    public final String a() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final int d() {
        if (!getIntent().hasExtra("background_mode")) {
            return 1;
        }
        String stringExtra = getIntent().getStringExtra("background_mode");
        if (stringExtra == null) {
            throw new NullPointerException("Name is null");
        }
        if (stringExtra.equals("opaque")) {
            return 1;
        }
        if (stringExtra.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
    }

    @Override // androidx.lifecycle.k
    public final androidx.lifecycle.m e() {
        return this.f1484h;
    }

    public final String f() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String g() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleI = i();
            String string = bundleI != null ? bundleI.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String h() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleI = i();
            if (bundleI != null) {
                return bundleI.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle i() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final void j(boolean z3) {
        if (z3 && !this.f1482f) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f1485i);
                this.f1482f = true;
                return;
            }
            return;
        }
        if (z3 || !this.f1482f || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f1485i);
        this.f1482f = false;
    }

    public final boolean k() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (f() != null || this.f1483g.f1495g) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    public final boolean l() {
        return getIntent().hasExtra("enable_state_restoration") ? getIntent().getBooleanExtra("enable_state_restoration", false) : f() == null;
    }

    public final boolean m(String str) {
        g gVar = this.f1483g;
        if (gVar == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (gVar.f1498j) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (m("onActivityResult")) {
            g gVar = this.f1483g;
            gVar.c();
            if (gVar.f1491b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            S1.d dVar = gVar.f1491b.f1624d;
            if (!dVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            AbstractC0605a.b("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                ((e1.n) dVar.f1648g).n(i3, i4, intent);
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
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (m("onBackPressed")) {
            g gVar = this.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                ((C0.d) cVar.f1628i.f99g).G("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d6 A[LOOP:0: B:128:0x03ce->B:130:0x03d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03ed A[LOOP:1: B:132:0x03e5->B:134:0x03ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0404 A[LOOP:2: B:136:0x03fc->B:138:0x0404, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041d A[LOOP:3: B:140:0x0415->B:142:0x041d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0433 A[LOOP:4: B:143:0x042b->B:145:0x0433, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03e4 A[EDGE_INSN: B:186:0x03e4->B:131:0x03e4 BREAK  A[LOOP:0: B:128:0x03ce->B:130:0x03d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03fb A[EDGE_INSN: B:187:0x03fb->B:135:0x03fb BREAK  A[LOOP:1: B:132:0x03e5->B:134:0x03ed], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0410 A[EDGE_INSN: B:188:0x0410->B:139:0x0410 BREAK  A[LOOP:2: B:136:0x03fc->B:138:0x0404], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x042b A[EDGE_INSN: B:189:0x042b->B:143:0x042b BREAK  A[LOOP:3: B:140:0x0415->B:142:0x041d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x043f A[EDGE_INSN: B:190:0x043f->B:146:0x043f BREAK  A[LOOP:4: B:143:0x042b->B:145:0x0433], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instruction units count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.AbstractActivityC0099d.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (m("onDestroy")) {
            this.f1483g.e();
            this.f1483g.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f1485i);
            this.f1482f = false;
        }
        g gVar = this.f1483g;
        if (gVar != null) {
            gVar.f1490a = null;
            gVar.f1491b = null;
            gVar.f1492c = null;
            gVar.f1493d = null;
            gVar.e = null;
            this.f1483g = null;
        }
        this.f1484h.e(androidx.lifecycle.e.ON_DESTROY);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (m("onNewIntent")) {
            g gVar = this.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            S1.d dVar = cVar.f1624d;
            if (dVar.f()) {
                AbstractC0605a.b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) ((e1.n) dVar.f1648g).f3356d).iterator();
                    while (it.hasNext()) {
                        ((b2.p) it.next()).a(intent);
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            }
            String strD = gVar.d(intent);
            if (strD == null || strD.isEmpty()) {
                return;
            }
            C.k kVar = gVar.f1491b.f1628i;
            kVar.getClass();
            HashMap map = new HashMap();
            map.put("location", strD);
            ((C0.d) kVar.f99g).G("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (m("onPause")) {
            g gVar = this.f1483g;
            gVar.c();
            gVar.f1490a.getClass();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                C0123b c0123b = cVar.f1626g;
                c0123b.a(3, c0123b.f2054c);
            }
        }
        this.f1484h.e(androidx.lifecycle.e.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (m("onPostResume")) {
            g gVar = this.f1483g;
            gVar.c();
            if (gVar.f1491b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            io.flutter.plugin.platform.f fVar = gVar.f1493d;
            if (fVar != null) {
                fVar.b();
            }
            gVar.f1491b.f1638s.l();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (m("onRequestPermissionsResult")) {
            g gVar = this.f1483g;
            gVar.c();
            if (gVar.f1491b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            S1.d dVar = gVar.f1491b.f1624d;
            if (!dVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            AbstractC0605a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                ((e1.n) dVar.f1648g).o(iArr, i3);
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
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f1484h.e(androidx.lifecycle.e.ON_RESUME);
        if (m("onResume")) {
            g gVar = this.f1483g;
            gVar.c();
            gVar.f1491b.f1622b.i();
            gVar.f1490a.getClass();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                C0123b c0123b = cVar.f1626g;
                c0123b.a(2, c0123b.f2054c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m("onSaveInstanceState")) {
            g gVar = this.f1483g;
            gVar.c();
            if (gVar.f1490a.l()) {
                bundle.putByteArray("framework", gVar.f1491b.f1630k.f2095b);
            }
            gVar.f1490a.getClass();
            Bundle bundle2 = new Bundle();
            S1.d dVar = gVar.f1491b.f1624d;
            if (dVar.f()) {
                AbstractC0605a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) ((e1.n) dVar.f1648g).f3357f).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (gVar.f1490a.f() == null || gVar.f1490a.k()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", gVar.f1490a.f1482f);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        Bundle bundleI;
        super.onStart();
        this.f1484h.e(androidx.lifecycle.e.ON_START);
        if (m("onStart")) {
            g gVar = this.f1483g;
            gVar.c();
            if (gVar.f1490a.f() == null && !gVar.f1491b.f1623c.f1809k) {
                String strH = gVar.f1490a.h();
                if (strH == null) {
                    AbstractActivityC0099d abstractActivityC0099d = gVar.f1490a;
                    abstractActivityC0099d.getClass();
                    strH = gVar.d(abstractActivityC0099d.getIntent());
                    if (strH == null) {
                        strH = "/";
                    }
                }
                AbstractActivityC0099d abstractActivityC0099d2 = gVar.f1490a;
                abstractActivityC0099d2.getClass();
                try {
                    bundleI = abstractActivityC0099d2.i();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                String string = bundleI != null ? bundleI.getString("io.flutter.EntrypointUri") : null;
                gVar.f1490a.g();
                ((C0.d) gVar.f1491b.f1628i.f99g).G("setInitialRoute", strH, null);
                String strA = gVar.f1490a.a();
                if (strA == null || strA.isEmpty()) {
                    strA = (String) ((V1.e) C0.d.F().f116h).f1893d.f640c;
                }
                gVar.f1491b.f1623c.a(string == null ? new T1.a(strA, gVar.f1490a.g()) : new T1.a(strA, string, gVar.f1490a.g()), (List) gVar.f1490a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = gVar.f1499k;
            if (num != null) {
                gVar.f1492c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (m("onStop")) {
            g gVar = this.f1483g;
            gVar.c();
            gVar.f1490a.getClass();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                C0123b c0123b = cVar.f1626g;
                c0123b.a(5, c0123b.f2054c);
            }
            gVar.f1499k = Integer.valueOf(gVar.f1492c.getVisibility());
            gVar.f1492c.setVisibility(8);
            S1.c cVar2 = gVar.f1491b;
            if (cVar2 != null) {
                cVar2.f1622b.f(40);
            }
        }
        this.f1484h.e(androidx.lifecycle.e.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        if (m("onTrimMemory")) {
            g gVar = this.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                if (gVar.f1497i && i3 >= 10) {
                    FlutterJNI flutterJNI = cVar.f1623c.f1804f;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    C.k kVar = gVar.f1491b.f1636q;
                    kVar.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    ((I1.C) kVar.f99g).o(map, null);
                }
                gVar.f1491b.f1622b.f(i3);
                io.flutter.plugin.platform.q qVar = gVar.f1491b.f1638s;
                if (i3 < 40) {
                    qVar.getClass();
                    return;
                }
                Iterator it = qVar.f3902o.values().iterator();
                while (it.hasNext()) {
                    ((io.flutter.plugin.platform.C) it.next()).f3841h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (m("onUserLeaveHint")) {
            g gVar = this.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            S1.d dVar = cVar.f1624d;
            if (!dVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            AbstractC0605a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((e1.n) dVar.f1648g).e).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (m("onWindowFocusChanged")) {
            g gVar = this.f1483g;
            gVar.c();
            gVar.f1490a.getClass();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                C0123b c0123b = cVar.f1626g;
                if (z3) {
                    c0123b.a(c0123b.f2052a, true);
                } else {
                    c0123b.a(c0123b.f2052a, false);
                }
            }
        }
    }
}
