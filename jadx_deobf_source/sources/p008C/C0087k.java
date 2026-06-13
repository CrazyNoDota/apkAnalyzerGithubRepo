package p008C;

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
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.view.C1506a;
import io.flutter.view.C1512g;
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
import p009C0.C0098d;
import p013D0.C0136g;
import p024G0.C0214f;
import p033I1.C0271C;
import p035J.AbstractC0402Z;
import p035J.C0404a0;
import p044L2.C0496q;
import p044L2.InterfaceC0483d;
import p045M.C0510k;
import p048M2.AbstractC0529l;
import p052N2.C0575w;
import p066R1.InterfaceC0652E;
import p066R1.SurfaceHolderCallback2C0653F;
import p071T.AbstractC0754t;
import p071T.C0755u;
import p071T.InterfaceC0733N;
import p073T1.C0765b;
import p073T1.C0770g;
import p098b2.C1033j;
import p098b2.C1034k;
import p098b2.C1042s;
import p098b2.C1043t;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1028e;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p098b2.InterfaceC1036m;
import p164t2.AbstractC2085f;
import p183z1.C2186g;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: C.k */
/* JADX INFO: loaded from: classes.dex */
public class C0087k implements InterfaceC0483d, InterfaceC0652E, InterfaceC0733N, InterfaceC1028e, InterfaceC1026c, InterfaceC1036m {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f106f;

    /* JADX INFO: renamed from: g */
    public Object f107g;

    public /* synthetic */ C0087k(int i3, Object obj) {
        this.f106f = i3;
        this.f107g = obj;
    }

    /* JADX INFO: renamed from: E */
    public static String m374E(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* JADX INFO: renamed from: c */
    public static C0087k m375c(Intent intent) {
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
        C0087k c0087k = new C0087k(12, false);
        c0087k.f107g = new HashSet(arrayList);
        return c0087k;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m376z(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX INFO: renamed from: A */
    public Bundle m377A() {
        Bundle bundle = (Bundle) this.f107g;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: B */
    public void mo378B(boolean z3) {
        ((WebSettingsBoundaryInterface) this.f107g).setPaymentRequestEnabled(z3);
    }

    /* JADX INFO: renamed from: C */
    public String[] m379C() {
        HashSet hashSet = (HashSet) this.f107g;
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m380D(p035J.AbstractC0402Z r7) {
        /*
            r6 = this;
            java.lang.String r0 = "newState"
            p003A2.AbstractC0011i.m26e(r7, r0)
        L5:
            java.lang.Object r0 = r6.f107g
            L2.q r0 = (p044L2.C0496q) r0
            r0.getClass()
            N2.w r1 = p048M2.AbstractC0529l.f1242a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = p044L2.C0496q.f1173j
            java.lang.Object r2 = r2.get(r0)
            if (r2 != r1) goto L17
            r2 = 0
        L17:
            r3 = r2
            J.Z r3 = (p035J.AbstractC0402Z) r3
            boolean r4 = r3 instanceof p035J.C0395S
            if (r4 == 0) goto L20
            r4 = 1
            goto L26
        L20:
            J.a0 r4 = p035J.C0404a0.f883b
            boolean r4 = p003A2.AbstractC0011i.m22a(r3, r4)
        L26:
            if (r4 == 0) goto L29
            goto L33
        L29:
            boolean r4 = r3 instanceof p035J.C0407c
            if (r4 == 0) goto L35
            int r4 = r3.f882a
            int r5 = r7.f882a
            if (r5 <= r4) goto L39
        L33:
            r3 = r7
            goto L39
        L35:
            boolean r4 = r3 instanceof p035J.C0393P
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
            boolean r0 = r0.m974a(r2, r1)
            if (r0 == 0) goto L5
            return
        L47:
            H0.b r7 = new H0.b
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p008C.C0087k.m380D(J.Z):void");
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: a */
    public void mo381a() {
        SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F = (SurfaceHolderCallback2C0653F) this.f107g;
        C1461j c1461j = surfaceHolderCallback2C0653F.f1532b;
        if (c1461j != null) {
            c1461j.m3084a(surfaceHolderCallback2C0653F.f1534d);
        }
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        HashMap map;
        HashMap map2;
        C0098d c0098d = (C0098d) this.f107g;
        if (((C1506a) c0098d.f126i) == null) {
            c2186g.mo747f(null);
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
                    C1506a c1506a = (C1506a) c0098d.f126i;
                    if (Build.VERSION.SDK_INT < 28) {
                        C1512g c1512g = (C1512g) c1506a.f4128a;
                        AccessibilityEvent accessibilityEventM3227e = c1512g.m3227e(0, 32);
                        accessibilityEventM3227e.getText().add(str2);
                        c1512g.m3231i(accessibilityEventM3227e);
                    } else {
                        c1506a.getClass();
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    C1506a c1506a2 = (C1506a) c0098d.f126i;
                    if (Build.VERSION.SDK_INT >= 36) {
                        c1506a2.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((C1512g) c1506a2.f4128a).f4218a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    C1506a c1506a3 = (C1506a) c0098d.f126i;
                    ((C1512g) c1506a3.f4128a).m3230h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    C1506a c1506a4 = (C1506a) c0098d.f126i;
                    ((C1512g) c1506a4.f4128a).m3230h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    C1506a c1506a5 = (C1506a) c0098d.f126i;
                    ((C1512g) c1506a5.f4128a).m3230h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        c2186g.mo747f(null);
    }

    /* JADX INFO: renamed from: e */
    public boolean m382e(String str) {
        String strM401x = m401x(str);
        return "1".equals(strM401x) || Boolean.parseBoolean(strM401x);
    }

    @Override // p098b2.InterfaceC1028e
    /* JADX INFO: renamed from: f */
    public void mo383f(ByteBuffer byteBuffer, C0770g c0770g) {
        C1043t.f2918b.getClass();
        C1043t.m2257c(byteBuffer);
        ((C0765b) this.f107g).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [t2.f, z2.p] */
    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo384g(p044L2.InterfaceC0484e r7, p157r2.InterfaceC2042d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p044L2.C0480a
            if (r0 == 0) goto L13
            r0 = r8
            L2.a r0 = (p044L2.C0480a) r0
            int r1 = r0.f1114l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1114l = r1
            goto L18
        L13:
            L2.a r0 = new L2.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f1112j
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f1114l
            p2.h r3 = p150p2.C1949h.f5410a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            M2.n r7 = r0.f1111i
            p074T2.AbstractC0776a.m1422R(r8)     // Catch: java.lang.Throwable -> L2b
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
            p074T2.AbstractC0776a.m1422R(r8)
            M2.n r8 = new M2.n
            r2.i r2 = r0.f5662g
            p003A2.AbstractC0011i.m23b(r2)
            r8.<init>(r7, r2)
            r0.f1111i = r8     // Catch: java.lang.Throwable -> L5e
            r0.f1114l = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r6.f107g     // Catch: java.lang.Throwable -> L5e
            t2.f r7 = (p164t2.AbstractC2085f) r7     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r7.mo664i(r8, r0)     // Catch: java.lang.Throwable -> L5e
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
            r7.m3921n()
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
            r7.m3921n()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p008C.C0087k.mo384g(L2.e, r2.d):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0126  */
    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo385h(p098b2.C1024a r42, p047M1.C0515c r43) {
        /*
            Method dump skipped, instruction units count: 1680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p008C.C0087k.mo385h(b2.a, M1.c):void");
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: i */
    public View mo386i(int i3) {
        return ((AbstractC0754t) this.f107g).m1387o(i3);
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: j */
    public int mo387j() {
        AbstractC0754t abstractC0754t = (AbstractC0754t) this.f107g;
        return abstractC0754t.f1875g - abstractC0754t.m1390r();
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: k */
    public int mo388k() {
        return ((AbstractC0754t) this.f107g).m1393u();
    }

    /* JADX INFO: renamed from: l */
    public AbstractC0402Z m389l() {
        C0496q c0496q = (C0496q) this.f107g;
        c0496q.getClass();
        C0575w c0575w = AbstractC0529l.f1242a;
        Object obj = C0496q.f1173j.get(c0496q);
        if (obj == c0575w) {
            obj = null;
        }
        return (AbstractC0402Z) obj;
    }

    /* JADX INFO: renamed from: m */
    public Integer m390m(String str) {
        String strM401x = m401x(str);
        if (TextUtils.isEmpty(strM401x)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM401x));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m374E(str) + "(" + strM401x + ") into an int");
            return null;
        }
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: n */
    public int mo391n(View view) {
        C0755u c0755u = (C0755u) view.getLayoutParams();
        ((AbstractC0754t) this.f107g).getClass();
        return view.getBottom() + ((C0755u) view.getLayoutParams()).f1876a.bottom + ((ViewGroup.MarginLayoutParams) c0755u).bottomMargin;
    }

    /* JADX INFO: renamed from: o */
    public JSONArray m392o(String str) {
        String strM401x = m401x(str);
        if (TextUtils.isEmpty(strM401x)) {
            return null;
        }
        try {
            return new JSONArray(strM401x);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m374E(str) + ": " + strM401x + ", falling back to default");
            return null;
        }
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: p */
    public void mo393p() {
        SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F = (SurfaceHolderCallback2C0653F) this.f107g;
        surfaceHolderCallback2C0653F.f1531a.setAlpha(0.0f);
        C1461j c1461j = surfaceHolderCallback2C0653F.f1532b;
        if (c1461j != null) {
            c1461j.m3090g(surfaceHolderCallback2C0653F.f1534d);
        }
        surfaceHolderCallback2C0653F.f1532b = null;
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: q */
    public int mo394q(View view) {
        C0755u c0755u = (C0755u) view.getLayoutParams();
        ((AbstractC0754t) this.f107g).getClass();
        return (view.getTop() - ((C0755u) view.getLayoutParams()).f1876a.top) - ((ViewGroup.MarginLayoutParams) c0755u).topMargin;
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: r */
    public void mo395r(C1461j c1461j) {
        SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F = (SurfaceHolderCallback2C0653F) this.f107g;
        C1461j c1461j2 = surfaceHolderCallback2C0653F.f1532b;
        if (c1461j2 != null) {
            c1461j2.m3090g(surfaceHolderCallback2C0653F.f1534d);
        }
        surfaceHolderCallback2C0653F.f1532b = c1461j;
    }

    /* JADX INFO: renamed from: s */
    public int[] m396s() {
        JSONArray jSONArrayM392o = m392o("gcm.n.light_settings");
        if (jSONArrayM392o == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM392o.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayM392o.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayM392o.optInt(1);
            iArr[2] = jSONArrayM392o.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM392o + ". " + e.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM392o + ". Skipping setting LightSettings");
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public Object[] m397t(String str) {
        JSONArray jSONArrayM392o = m392o(str.concat("_loc_args"));
        if (jSONArrayM392o == null) {
            return null;
        }
        int length = jSONArrayM392o.length();
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = jSONArrayM392o.optString(i3);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: u */
    public String m398u(String str) {
        return m401x(str.concat("_loc_key"));
    }

    /* JADX INFO: renamed from: v */
    public Long m399v() {
        String strM401x = m401x("gcm.n.event_time");
        if (TextUtils.isEmpty(strM401x)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM401x));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m374E("gcm.n.event_time") + "(" + strM401x + ") into a long");
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public String m400w(Resources resources, String str, String str2) {
        String strM401x = m401x(str2);
        if (!TextUtils.isEmpty(strM401x)) {
            return strM401x;
        }
        String strM398u = m398u(str2);
        if (TextUtils.isEmpty(strM398u)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM398u, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m374E(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM397t = m397t(str2);
        if (objArrM397t == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM397t);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + m374E(str2) + ": " + Arrays.toString(objArrM397t) + " Default value will be used.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public String m401x(String str) {
        Bundle bundle = (Bundle) this.f107g;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    /* JADX INFO: renamed from: y */
    public long[] m402y() {
        JSONArray jSONArrayM392o = m392o("gcm.n.vibrate_timings");
        if (jSONArrayM392o == null) {
            return null;
        }
        try {
            if (jSONArrayM392o.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM392o.length();
            long[] jArr = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                jArr[i3] = jSONArrayM392o.optLong(i3);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM392o + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    public /* synthetic */ C0087k(int i3, boolean z3) {
        this.f106f = i3;
    }

    public C0087k(C0765b c0765b, int i3) {
        this.f106f = i3;
        switch (i3) {
            case 27:
                this.f107g = new C0271C((InterfaceC1030g) c0765b, "flutter/system", (InterfaceC1035l) C1033j.f2911a, (C0214f) null);
                break;
            default:
                C0136g c0136g = new C0136g(11);
                C0098d c0098d = new C0098d(c0765b, "flutter/navigation", C1034k.f2912a, 19);
                this.f107g = c0098d;
                c0098d.m423P(c0136g);
                break;
        }
    }

    public C0087k(int i3) {
        this.f106f = i3;
        switch (i3) {
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f107g = new C0496q(C0404a0.f883b);
                break;
            default:
                this.f107g = new AtomicInteger(0);
                break;
        }
    }

    public C0087k(boolean z3) {
        this.f106f = 8;
        this.f107g = new AtomicBoolean(z3);
    }

    public C0087k(Bundle bundle) {
        this.f106f = 4;
        if (bundle != null) {
            this.f107g = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    public C0087k(InterfaceC1030g interfaceC1030g) {
        this.f106f = 19;
        new C0098d(interfaceC1030g, "flutter/keyboard", C1042s.f2916a, 19).m423P(new C2186g(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0087k(InterfaceC2203p interfaceC2203p) {
        this.f106f = 7;
        this.f107g = (AbstractC2085f) interfaceC2203p;
    }
}
