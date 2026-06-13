package p066R1;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.EnumC0968e;
import androidx.lifecycle.InterfaceC0974k;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.C1477C;
import io.flutter.plugin.platform.C1484f;
import io.flutter.plugin.platform.C1495q;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p008C.C0087k;
import p009C0.C0098d;
import p033I1.C0271C;
import p069S1.C0704c;
import p069S1.C0705d;
import p073T1.C0764a;
import p079V1.C0794e;
import p094a2.C0876b;
import p098b2.InterfaceC1039p;
import p108e1.C1338n;
import p142n2.AbstractC1888a;

/* JADX INFO: renamed from: R1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0657d extends Activity implements InterfaceC0974k {

    /* JADX INFO: renamed from: j */
    public static final int f1545j = View.generateViewId();

    /* JADX INFO: renamed from: f */
    public boolean f1546f = false;

    /* JADX INFO: renamed from: g */
    public C0660g f1547g;

    /* JADX INFO: renamed from: h */
    public final C0976m f1548h;

    /* JADX INFO: renamed from: i */
    public final OnBackInvokedCallback f1549i;

    public AbstractActivityC0657d() {
        int i3 = Build.VERSION.SDK_INT;
        this.f1549i = i3 < 33 ? null : i3 >= 34 ? new C0656c(this) : new C0655b(0, this);
        this.f1548h = new C0976m(this);
    }

    /* JADX INFO: renamed from: a */
    public final String m1220a() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    /* JADX INFO: renamed from: d */
    public final int m1221d() {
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

    @Override // androidx.lifecycle.InterfaceC0974k
    /* JADX INFO: renamed from: e */
    public final C0976m mo1122e() {
        return this.f1548h;
    }

    /* JADX INFO: renamed from: f */
    public final String m1222f() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    /* JADX INFO: renamed from: g */
    public final String m1223g() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleM1225i = m1225i();
            String string = bundleM1225i != null ? bundleM1225i.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m1224h() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleM1225i = m1225i();
            if (bundleM1225i != null) {
                return bundleM1225i.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m1225i() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    /* JADX INFO: renamed from: j */
    public final void m1226j(boolean z3) {
        if (z3 && !this.f1546f) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f1549i);
                this.f1546f = true;
                return;
            }
            return;
        }
        if (z3 || !this.f1546f || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f1549i);
        this.f1546f = false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m1227k() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (m1222f() != null || this.f1547g.f1560g) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1228l() {
        return getIntent().hasExtra("enable_state_restoration") ? getIntent().getBooleanExtra("enable_state_restoration", false) : m1222f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1229m(String str) {
        C0660g c0660g = this.f1547g;
        if (c0660g == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (c0660g.f1563j) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (m1229m("onActivityResult")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            if (c0660g.f1555b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            C0705d c0705d = c0660g.f1555b.f1694d;
            if (!c0705d.m1330f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                ((C1338n) c0705d.f1721g).m3020n(i3, i4, intent);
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
        if (m1229m("onBackPressed")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                ((C0098d) c0704c.f1699i.f107g).m416G("popRoute", null, null);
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
        throw new UnsupportedOperationException("Method not decompiled: p066R1.AbstractActivityC0657d.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (m1229m("onDestroy")) {
            this.f1547g.m1235e();
            this.f1547g.m1236f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f1549i);
            this.f1546f = false;
        }
        C0660g c0660g = this.f1547g;
        if (c0660g != null) {
            c0660g.f1554a = null;
            c0660g.f1555b = null;
            c0660g.f1556c = null;
            c0660g.f1557d = null;
            c0660g.f1558e = null;
            this.f1547g = null;
        }
        this.f1548h.m2122e(EnumC0968e.ON_DESTROY);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (m1229m("onNewIntent")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C0705d c0705d = c0704c.f1694d;
            if (c0705d.m1330f()) {
                AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) ((C1338n) c0705d.f1721g).f3505d).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1039p) it.next()).mo1139a(intent);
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
            String strM1234d = c0660g.m1234d(intent);
            if (strM1234d == null || strM1234d.isEmpty()) {
                return;
            }
            C0087k c0087k = c0660g.f1555b.f1699i;
            c0087k.getClass();
            HashMap map = new HashMap();
            map.put("location", strM1234d);
            ((C0098d) c0087k.f107g).m416G("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (m1229m("onPause")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            c0660g.f1554a.getClass();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                C0876b c0876b = c0704c.f1697g;
                c0876b.m1703a(3, c0876b.f2153c);
            }
        }
        this.f1548h.m2122e(EnumC0968e.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (m1229m("onPostResume")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            if (c0660g.f1555b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C1484f c1484f = c0660g.f1557d;
            if (c1484f != null) {
                c1484f.m3143b();
            }
            c0660g.f1555b.f1709s.m3177l();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (m1229m("onRequestPermissionsResult")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            if (c0660g.f1555b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            C0705d c0705d = c0660g.f1555b.f1694d;
            if (!c0705d.m1330f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                ((C1338n) c0705d.f1721g).m3021o(iArr, i3);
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
        this.f1548h.m2122e(EnumC0968e.ON_RESUME);
        if (m1229m("onResume")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            c0660g.f1555b.f1692b.m3092i();
            c0660g.f1554a.getClass();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                C0876b c0876b = c0704c.f1697g;
                c0876b.m1703a(2, c0876b.f2153c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m1229m("onSaveInstanceState")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            if (c0660g.f1554a.m1228l()) {
                bundle.putByteArray("framework", c0660g.f1555b.f1701k.f2197b);
            }
            c0660g.f1554a.getClass();
            Bundle bundle2 = new Bundle();
            C0705d c0705d = c0660g.f1555b.f1694d;
            if (c0705d.m1330f()) {
                AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) ((C1338n) c0705d.f1721g).f3507f).iterator();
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
            if (c0660g.f1554a.m1222f() == null || c0660g.f1554a.m1227k()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", c0660g.f1554a.f1546f);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        Bundle bundleM1225i;
        super.onStart();
        this.f1548h.m2122e(EnumC0968e.ON_START);
        if (m1229m("onStart")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            if (c0660g.f1554a.m1222f() == null && !c0660g.f1555b.f1693c.f1895k) {
                String strM1224h = c0660g.f1554a.m1224h();
                if (strM1224h == null) {
                    AbstractActivityC0657d abstractActivityC0657d = c0660g.f1554a;
                    abstractActivityC0657d.getClass();
                    strM1224h = c0660g.m1234d(abstractActivityC0657d.getIntent());
                    if (strM1224h == null) {
                        strM1224h = "/";
                    }
                }
                AbstractActivityC0657d abstractActivityC0657d2 = c0660g.f1554a;
                abstractActivityC0657d2.getClass();
                try {
                    bundleM1225i = abstractActivityC0657d2.m1225i();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                String string = bundleM1225i != null ? bundleM1225i.getString("io.flutter.EntrypointUri") : null;
                c0660g.f1554a.m1223g();
                ((C0098d) c0660g.f1555b.f1699i.f107g).m416G("setInitialRoute", strM1224h, null);
                String strM1220a = c0660g.f1554a.m1220a();
                if (strM1220a == null || strM1220a.isEmpty()) {
                    strM1220a = (String) ((C0794e) C0098d.m407F().f125h).f1981d.f678c;
                }
                c0660g.f1555b.f1693c.m1403a(string == null ? new C0764a(strM1220a, c0660g.f1554a.m1223g()) : new C0764a(strM1220a, string, c0660g.f1554a.m1223g()), (List) c0660g.f1554a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = c0660g.f1564k;
            if (num != null) {
                c0660g.f1556c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (m1229m("onStop")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            c0660g.f1554a.getClass();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                C0876b c0876b = c0704c.f1697g;
                c0876b.m1703a(5, c0876b.f2153c);
            }
            c0660g.f1564k = Integer.valueOf(c0660g.f1556c.getVisibility());
            c0660g.f1556c.setVisibility(8);
            C0704c c0704c2 = c0660g.f1555b;
            if (c0704c2 != null) {
                c0704c2.f1692b.m3089f(40);
            }
        }
        this.f1548h.m2122e(EnumC0968e.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        if (m1229m("onTrimMemory")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                if (c0660g.f1562i && i3 >= 10) {
                    FlutterJNI flutterJNI = c0704c.f1693c.f1890f;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    C0087k c0087k = c0660g.f1555b.f1707q;
                    c0087k.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    ((C0271C) c0087k.f107g).m699o(map, null);
                }
                c0660g.f1555b.f1692b.m3089f(i3);
                C1495q c1495q = c0660g.f1555b.f1709s;
                if (i3 < 40) {
                    c1495q.getClass();
                    return;
                }
                Iterator it = c1495q.f4081o.values().iterator();
                while (it.hasNext()) {
                    ((C1477C) it.next()).f4019h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (m1229m("onUserLeaveHint")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C0705d c0705d = c0704c.f1694d;
            if (!c0705d.m1330f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            AbstractC1888a.m3764b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((C1338n) c0705d.f1721g).f3506e).iterator();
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
        if (m1229m("onWindowFocusChanged")) {
            C0660g c0660g = this.f1547g;
            c0660g.m1233c();
            c0660g.f1554a.getClass();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                C0876b c0876b = c0704c.f1697g;
                if (z3) {
                    c0876b.m1703a(c0876b.f2151a, true);
                } else {
                    c0876b.m1703a(c0876b.f2151a, false);
                }
            }
        }
    }
}
