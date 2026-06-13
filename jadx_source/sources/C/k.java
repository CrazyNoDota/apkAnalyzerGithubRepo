package C;

import I1.C;
import J.Z;
import J.a0;
import N2.w;
import R1.E;
import R1.F;
import T.N;
import T.u;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import b2.s;
import b2.t;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class k implements L2.d, E, N, b2.e, b2.c, b2.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f99g;

    public /* synthetic */ k(int i3, Object obj) {
        this.f98f = i3;
        this.f99g = obj;
    }

    public static String E(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public static k c(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getBooleanExtra("trace-startup", false)) {
            arrayList.add("--trace-startup");
        }
        if (intent.getBooleanExtra("start-paused", false)) {
            arrayList.add("--start-paused");
        }
        int intExtra = intent.getIntExtra("vm-service-port", 0);
        if (intExtra > 0) {
            arrayList.add("--vm-service-port=" + Integer.toString(intExtra));
        }
        if (intent.getBooleanExtra("disable-service-auth-codes", false)) {
            arrayList.add("--disable-service-auth-codes");
        }
        if (intent.getBooleanExtra("endless-trace-buffer", false)) {
            arrayList.add("--endless-trace-buffer");
        }
        if (intent.getBooleanExtra("use-test-fonts", false)) {
            arrayList.add("--use-test-fonts");
        }
        if (intent.getBooleanExtra("enable-dart-profiling", false)) {
            arrayList.add("--enable-dart-profiling");
        }
        if (intent.getBooleanExtra("profile-startup", false)) {
            arrayList.add("--profile-startup");
        }
        if (intent.getBooleanExtra("enable-software-rendering", false)) {
            arrayList.add("--enable-software-rendering");
        }
        if (intent.getBooleanExtra("skia-deterministic-rendering", false)) {
            arrayList.add("--skia-deterministic-rendering");
        }
        if (intent.getBooleanExtra("trace-skia", false)) {
            arrayList.add("--trace-skia");
        }
        String stringExtra = intent.getStringExtra("trace-skia-allowlist");
        if (stringExtra != null) {
            arrayList.add("--trace-skia-allowlist=".concat(stringExtra));
        }
        if (intent.getBooleanExtra("trace-systrace", false)) {
            arrayList.add("--trace-systrace");
        }
        if (intent.hasExtra("trace-to-file")) {
            arrayList.add("--trace-to-file=" + intent.getStringExtra("trace-to-file"));
        }
        if (intent.hasExtra("profile-microtasks")) {
            arrayList.add("--profile-microtasks");
        }
        if (intent.hasExtra("enable-impeller")) {
            if (intent.getBooleanExtra("enable-impeller", false)) {
                arrayList.add("--enable-impeller=true");
            } else {
                arrayList.add("--enable-impeller=false");
            }
        }
        if (intent.getBooleanExtra("enable-vulkan-validation", false)) {
            arrayList.add("--enable-vulkan-validation");
        }
        if (intent.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
            arrayList.add("--dump-skp-on-shader-compilation");
        }
        if (intent.getBooleanExtra("cache-sksl", false)) {
            arrayList.add("--cache-sksl");
        }
        if (intent.getBooleanExtra("purge-persistent-cache", false)) {
            arrayList.add("--purge-persistent-cache");
        }
        if (intent.getBooleanExtra("verbose-logging", false)) {
            arrayList.add("--verbose-logging");
        }
        if (intent.hasExtra("dart-flags")) {
            arrayList.add("--dart-flags=" + intent.getStringExtra("dart-flags"));
        }
        k kVar = new k(12, false);
        kVar.f99g = new HashSet(arrayList);
        return kVar;
    }

    public static boolean z(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public Bundle A() {
        Bundle bundle = (Bundle) this.f99g;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public void B(boolean z3) {
        ((WebSettingsBoundaryInterface) this.f99g).setPaymentRequestEnabled(z3);
    }

    public String[] C() {
        HashSet hashSet = (HashSet) this.f99g;
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void D(J.Z r7) {
        /*
            r6 = this;
            java.lang.String r0 = "newState"
            A2.i.e(r7, r0)
        L5:
            java.lang.Object r0 = r6.f99g
            L2.q r0 = (L2.q) r0
            r0.getClass()
            N2.w r1 = M2.l.f1192a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = L2.q.f1125j
            java.lang.Object r2 = r2.get(r0)
            if (r2 != r1) goto L17
            r2 = 0
        L17:
            r3 = r2
            J.Z r3 = (J.Z) r3
            boolean r4 = r3 instanceof J.S
            if (r4 == 0) goto L20
            r4 = 1
            goto L26
        L20:
            J.a0 r4 = J.a0.f840b
            boolean r4 = A2.i.a(r3, r4)
        L26:
            if (r4 == 0) goto L29
            goto L33
        L29:
            boolean r4 = r3 instanceof J.C0072c
            if (r4 == 0) goto L35
            int r4 = r3.f839a
            int r5 = r7.f839a
            if (r5 <= r4) goto L39
        L33:
            r3 = r7
            goto L39
        L35:
            boolean r4 = r3 instanceof J.P
            if (r4 == 0) goto L47
        L39:
            if (r2 != 0) goto L3c
            r2 = r1
        L3c:
            if (r3 != 0) goto L3f
            goto L40
        L3f:
            r1 = r3
        L40:
            boolean r0 = r0.a(r2, r1)
            if (r0 == 0) goto L5
            return
        L47:
            H0.b r7 = new H0.b
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: C.k.D(J.Z):void");
    }

    @Override // R1.E
    public void a() {
        F f2 = (F) this.f99g;
        io.flutter.embedding.engine.renderer.j jVar = f2.f1470b;
        if (jVar != null) {
            jVar.a(f2.f1472d);
        }
    }

    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        HashMap map;
        HashMap map2;
        C0.d dVar = (C0.d) this.f99g;
        if (((io.flutter.view.a) dVar.f117i) == null) {
            gVar.f(null);
            return;
        }
        map = (HashMap) obj;
        String str = (String) map.get("type");
        map2 = (HashMap) map.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) map2.get("message");
                if (str2 != null) {
                    io.flutter.view.a aVar = (io.flutter.view.a) dVar.f117i;
                    if (Build.VERSION.SDK_INT < 28) {
                        io.flutter.view.g gVar2 = (io.flutter.view.g) aVar.f3948a;
                        AccessibilityEvent accessibilityEventE = gVar2.e(0, 32);
                        accessibilityEventE.getText().add(str2);
                        gVar2.i(accessibilityEventE);
                    } else {
                        aVar.getClass();
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    io.flutter.view.a aVar2 = (io.flutter.view.a) dVar.f117i;
                    if (Build.VERSION.SDK_INT >= 36) {
                        aVar2.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((io.flutter.view.g) aVar2.f3948a).f4033a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    io.flutter.view.a aVar3 = (io.flutter.view.a) dVar.f117i;
                    ((io.flutter.view.g) aVar3.f3948a).h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    io.flutter.view.a aVar4 = (io.flutter.view.a) dVar.f117i;
                    ((io.flutter.view.g) aVar4.f3948a).h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    io.flutter.view.a aVar5 = (io.flutter.view.a) dVar.f117i;
                    ((io.flutter.view.g) aVar5.f3948a).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        gVar.f(null);
    }

    public boolean e(String str) {
        String strX = x(str);
        return "1".equals(strX) || Boolean.parseBoolean(strX);
    }

    @Override // b2.e
    public void f(ByteBuffer byteBuffer, T1.g gVar) {
        t.f2783b.getClass();
        t.c(byteBuffer);
        ((T1.b) this.f99g).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [t2.f, z2.p] */
    @Override // L2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(L2.e r7, r2.InterfaceC0670d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof L2.a
            if (r0 == 0) goto L13
            r0 = r8
            L2.a r0 = (L2.a) r0
            int r1 = r0.f1066l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1066l = r1
            goto L18
        L13:
            L2.a r0 = new L2.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f1064j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1066l
            p2.h r3 = p2.C0638h.f5170a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            M2.n r7 = r0.f1063i
            T2.a.R(r8)     // Catch: java.lang.Throwable -> L2b
            goto L56
        L2b:
            r8 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            T2.a.R(r8)
            M2.n r8 = new M2.n
            r2.i r2 = r0.f5409g
            A2.i.b(r2)
            r8.<init>(r7, r2)
            r0.f1063i = r8     // Catch: java.lang.Throwable -> L5e
            r0.f1066l = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r6.f99g     // Catch: java.lang.Throwable -> L5e
            t2.f r7 = (t2.f) r7     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r7.i(r8, r0)     // Catch: java.lang.Throwable -> L5e
            if (r7 != r1) goto L51
            goto L52
        L51:
            r7 = r3
        L52:
            if (r7 != r1) goto L55
            return r1
        L55:
            r7 = r8
        L56:
            r7.n()
            return r3
        L5a:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L60
        L5e:
            r7 = move-exception
            goto L5a
        L60:
            r7.n()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: C.k.g(L2.e, r2.d):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0126  */
    @Override // b2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(b2.C0184a r42, M1.c r43) {
        /*
            Method dump skipped, instruction units count: 1680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C.k.h(b2.a, M1.c):void");
    }

    @Override // T.N
    public View i(int i3) {
        return ((T.t) this.f99g).o(i3);
    }

    @Override // T.N
    public int j() {
        T.t tVar = (T.t) this.f99g;
        return tVar.f1789g - tVar.r();
    }

    @Override // T.N
    public int k() {
        return ((T.t) this.f99g).u();
    }

    public Z l() {
        L2.q qVar = (L2.q) this.f99g;
        qVar.getClass();
        w wVar = M2.l.f1192a;
        Object obj = L2.q.f1125j.get(qVar);
        if (obj == wVar) {
            obj = null;
        }
        return (Z) obj;
    }

    public Integer m(String str) {
        String strX = x(str);
        if (TextUtils.isEmpty(strX)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strX));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + E(str) + "(" + strX + ") into an int");
            return null;
        }
    }

    @Override // T.N
    public int n(View view) {
        u uVar = (u) view.getLayoutParams();
        ((T.t) this.f99g).getClass();
        return view.getBottom() + ((u) view.getLayoutParams()).f1790a.bottom + ((ViewGroup.MarginLayoutParams) uVar).bottomMargin;
    }

    public JSONArray o(String str) {
        String strX = x(str);
        if (TextUtils.isEmpty(strX)) {
            return null;
        }
        try {
            return new JSONArray(strX);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + E(str) + ": " + strX + ", falling back to default");
            return null;
        }
    }

    @Override // R1.E
    public void p() {
        F f2 = (F) this.f99g;
        f2.f1469a.setAlpha(0.0f);
        io.flutter.embedding.engine.renderer.j jVar = f2.f1470b;
        if (jVar != null) {
            jVar.g(f2.f1472d);
        }
        f2.f1470b = null;
    }

    @Override // T.N
    public int q(View view) {
        u uVar = (u) view.getLayoutParams();
        ((T.t) this.f99g).getClass();
        return (view.getTop() - ((u) view.getLayoutParams()).f1790a.top) - ((ViewGroup.MarginLayoutParams) uVar).topMargin;
    }

    @Override // R1.E
    public void r(io.flutter.embedding.engine.renderer.j jVar) {
        F f2 = (F) this.f99g;
        io.flutter.embedding.engine.renderer.j jVar2 = f2.f1470b;
        if (jVar2 != null) {
            jVar2.g(f2.f1472d);
        }
        f2.f1470b = jVar;
    }

    public int[] s() {
        JSONArray jSONArrayO = o("gcm.n.light_settings");
        if (jSONArrayO == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayO.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayO.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayO.optInt(1);
            iArr[2] = jSONArrayO.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayO + ". " + e.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayO + ". Skipping setting LightSettings");
            return null;
        }
    }

    public Object[] t(String str) {
        JSONArray jSONArrayO = o(str.concat("_loc_args"));
        if (jSONArrayO == null) {
            return null;
        }
        int length = jSONArrayO.length();
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = jSONArrayO.optString(i3);
        }
        return strArr;
    }

    public String u(String str) {
        return x(str.concat("_loc_key"));
    }

    public Long v() {
        String strX = x("gcm.n.event_time");
        if (TextUtils.isEmpty(strX)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strX));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + E("gcm.n.event_time") + "(" + strX + ") into a long");
            return null;
        }
    }

    public String w(Resources resources, String str, String str2) {
        String strX = x(str2);
        if (!TextUtils.isEmpty(strX)) {
            return strX;
        }
        String strU = u(str2);
        if (TextUtils.isEmpty(strU)) {
            return null;
        }
        int identifier = resources.getIdentifier(strU, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", E(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrT = t(str2);
        if (objArrT == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrT);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + E(str2) + ": " + Arrays.toString(objArrT) + " Default value will be used.", e);
            return null;
        }
    }

    public String x(String str) {
        Bundle bundle = (Bundle) this.f99g;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    public long[] y() {
        JSONArray jSONArrayO = o("gcm.n.vibrate_timings");
        if (jSONArrayO == null) {
            return null;
        }
        try {
            if (jSONArrayO.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayO.length();
            long[] jArr = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                jArr[i3] = jSONArrayO.optLong(i3);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayO + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    public /* synthetic */ k(int i3, boolean z3) {
        this.f98f = i3;
    }

    public k(T1.b bVar, int i3) {
        this.f98f = i3;
        switch (i3) {
            case 27:
                this.f99g = new C((b2.g) bVar, "flutter/system", (b2.l) b2.j.f2776a, (G0.f) null);
                break;
            default:
                D0.g gVar = new D0.g(11);
                C0.d dVar = new C0.d(bVar, "flutter/navigation", b2.k.f2777a, 19);
                this.f99g = dVar;
                dVar.P(gVar);
                break;
        }
    }

    public k(int i3) {
        this.f98f = i3;
        switch (i3) {
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f99g = new L2.q(a0.f840b);
                break;
            default:
                this.f99g = new AtomicInteger(0);
                break;
        }
    }

    public k(boolean z3) {
        this.f98f = 8;
        this.f99g = new AtomicBoolean(z3);
    }

    public k(Bundle bundle) {
        this.f98f = 4;
        if (bundle != null) {
            this.f99g = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    public k(b2.g gVar) {
        this.f98f = 19;
        new C0.d(gVar, "flutter/keyboard", s.f2781a, 19).P(new z1.g(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(z2.p pVar) {
        this.f98f = 7;
        this.f99g = (t2.f) pVar;
    }
}
