package p098b2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1110S1;
import com.google.android.gms.internal.play_billing.C1116U1;
import com.google.android.gms.internal.play_billing.C1128Y1;
import com.google.android.gms.internal.play_billing.C1139b2;
import com.google.android.gms.internal.play_billing.C1143c2;
import com.google.android.gms.internal.play_billing.C1171j2;
import com.google.android.gms.internal.play_billing.C1175k2;
import com.google.android.gms.internal.play_billing.C1187n2;
import com.google.android.gms.internal.play_billing.C1191o2;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import io.flutter.plugin.platform.InterfaceC1488j;
import io.flutter.view.C1512g;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p009C0.RunnableC0104j;
import p013D0.C0136g;
import p023G.AbstractC0197e;
import p024G0.C0214f;
import p024G0.C0234z;
import p033I1.C0271C;
import p033I1.C0275G;
import p033I1.C0302o;
import p033I1.C0304q;
import p040K1.C0448c;
import p047M1.C0515c;
import p066R1.C0678y;
import p073T1.C0770g;
import p075U.C0781e;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0801e;
import p084X0.InterfaceC0829m;
import p094a2.C0880f;
import p094a2.C0881g;
import p094a2.C0882h;
import p094a2.InterfaceC0883i;
import p096b0.C1021n;
import p096b0.C1022o;
import p106d2.InterfaceC1323a;
import p108e1.C1335k;
import p108e1.C1336l;
import p108e1.C1337m;
import p110f.AbstractC1345a;
import p111f1.InterfaceC1352g;
import p112g.AbstractC1362a;
import p113g0.C1364b;
import p113g0.InterfaceC1370h;
import p128k.AbstractC1664d0;
import p128k.AbstractC1702x;
import p128k.C1685o;
import p136m0.C1807o;
import p136m0.InterfaceC1789G;
import p143o.C1892b;
import p144o0.C1905c;
import p146o2.InterfaceC1913a;
import p148p0.C1922a;
import p156r0.C2038o;
import p158s.AbstractC2049a;
import p159s0.C2060d;
import p159s0.C2061e;
import p159s0.C2062f;
import p162t0.InterfaceC2072b;
import p178y.C2151e;
import p179y0.C2156a;
import p179y0.C2163h;
import p179y0.C2165j;
import p183z1.C2183d;
import p183z1.C2186g;
import p183z1.C2187h;

/* JADX INFO: renamed from: b2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1024a implements InterfaceC1028e, InterfaceC1370h, InterfaceC1488j, InterfaceC0883i, InterfaceC1789G, InterfaceC2072b, InterfaceC0801e, InterfaceC0797a {

    /* JADX INFO: renamed from: i */
    public static C0678y f2900i;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2901f;

    /* JADX INFO: renamed from: g */
    public Object f2902g;

    /* JADX INFO: renamed from: h */
    public Object f2903h;

    public /* synthetic */ C1024a(int i3, boolean z3) {
        this.f2901f = i3;
    }

    /* JADX INFO: renamed from: r */
    public static String m2217r(String str) {
        return AbstractC1664d0.m3553c(new StringBuilder(String.valueOf(str).length() + 6), str, "|S|cre");
    }

    /* JADX INFO: renamed from: s */
    public static String m2218s(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(str2).length() + str3.length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: A */
    public void m2219A(C1110S1 c1110s1) {
        if (c1110s1 == null) {
            return;
        }
        try {
            C1171j2 c1171j2M2537t = C1175k2.m2537t();
            c1171j2M2537t.m2530e((C1143c2) this.f2902g);
            c1171j2M2537t.m2515d();
            C1175k2.m2531n((C1175k2) c1171j2M2537t.f3162g, c1110s1);
            ((C0234z) this.f2903h).m655b((C1175k2) c1171j2M2537t.m2513b());
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m2220B(C1110S1 c1110s1, int i3) {
        try {
            C1139b2 c1139b2 = (C1139b2) ((C1143c2) this.f2902g).m2523g();
            c1139b2.m2515d();
            C1143c2.m2450n((C1143c2) c1139b2.f3162g, i3);
            this.f2902g = (C1143c2) c1139b2.m2513b();
            m2219A(c1110s1);
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m2221C(C1116U1 c1116u1) {
        if (c1116u1 == null) {
            return;
        }
        try {
            C1171j2 c1171j2M2537t = C1175k2.m2537t();
            c1171j2M2537t.m2530e((C1143c2) this.f2902g);
            c1171j2M2537t.m2515d();
            C1175k2.m2532o((C1175k2) c1171j2M2537t.f3162g, c1116u1);
            ((C0234z) this.f2903h).m655b((C1175k2) c1171j2M2537t.m2513b());
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m2222D(C1128Y1 c1128y1) {
        try {
            C1171j2 c1171j2M2537t = C1175k2.m2537t();
            c1171j2M2537t.m2530e((C1143c2) this.f2902g);
            c1171j2M2537t.m2515d();
            C1175k2.m2533p((C1175k2) c1171j2M2537t.f3162g, c1128y1);
            ((C0234z) this.f2903h).m655b((C1175k2) c1171j2M2537t.m2513b());
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m2223E(C1187n2 c1187n2) {
        try {
            C0234z c0234z = (C0234z) this.f2903h;
            C1171j2 c1171j2M2537t = C1175k2.m2537t();
            c1171j2M2537t.m2530e((C1143c2) this.f2902g);
            c1171j2M2537t.m2515d();
            C1175k2.m2535r((C1175k2) c1171j2M2537t.f3162g, c1187n2);
            c0234z.m655b((C1175k2) c1171j2M2537t.m2513b());
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m2224F(C1191o2 c1191o2) {
        if (c1191o2 == null) {
            return;
        }
        try {
            C1171j2 c1171j2M2537t = C1175k2.m2537t();
            c1171j2M2537t.m2530e((C1143c2) this.f2902g);
            c1171j2M2537t.m2515d();
            C1175k2.m2536s((C1175k2) c1171j2M2537t.f3162g, c1191o2);
            ((C0234z) this.f2903h).m655b((C1175k2) c1171j2M2537t.m2513b());
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: a */
    public void mo1707a(int i3) {
        C1494p c1494p = (C1494p) this.f2903h;
        if (c1494p.mo2228n(i3) != null) {
            c1494p.f4068u.mo1707a(i3);
        } else {
            ((C1495q) this.f2902g).f4071B.mo1707a(i3);
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: b */
    public void mo2225b() {
        ((C1495q) this.f2902g).mo2225b();
        ((C1494p) this.f2903h).mo2225b();
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: c */
    public long mo1708c(C0880f c0880f) {
        return ((C1495q) this.f2902g).f4071B.mo1708c(c0880f);
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: d */
    public void mo1709d(boolean z3) {
        ((C1495q) ((C1495q) this.f2902g).f4071B.f4052g).f4089w = z3;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: e */
    public void mo2226e(C1512g c1512g) {
        ((C1495q) this.f2902g).f4080n.f4022a = c1512g;
        ((C1494p) this.f2903h).f4060m.f4022a = c1512g;
    }

    @Override // p098b2.InterfaceC1028e
    /* JADX INFO: renamed from: f */
    public void mo383f(ByteBuffer byteBuffer, C0770g c0770g) {
        switch (this.f2901f) {
            case 0:
                C0271C c0271c = (C0271C) this.f2903h;
                try {
                    ((InterfaceC1026c) this.f2902g).mo152b(((InterfaceC1035l) c0271c.f548h).mo2239a(byteBuffer), new C2186g(this, c0770g, 29, false));
                } catch (RuntimeException e) {
                    Log.e("BasicMessageChannel#" + ((String) c0271c.f546f), "Failed to handle message", e);
                    c0770g.mo1254a(null);
                    return;
                }
                break;
            default:
                C0098d c0098d = (C0098d) this.f2903h;
                try {
                    ((InterfaceC1036m) this.f2902g).mo385h(((InterfaceC1038o) c0098d.f126i).mo2242b(byteBuffer), new C0515c(this, 2, c0770g));
                } catch (RuntimeException e3) {
                    Log.e("MethodChannel#" + ((String) c0098d.f124g), "Failed to handle method call", e3);
                    c0770g.mo1254a(((InterfaceC1038o) c0098d.f126i).mo2245e(e3.getMessage(), Log.getStackTraceString(e3)));
                }
                break;
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: g */
    public void mo1710g(C0882h c0882h, C0304q c0304q) {
        if (((C1494p) this.f2903h).mo2228n(c0882h.f2193a) != null) {
            return;
        }
        ((C1495q) this.f2902g).f4071B.mo1710g(c0882h, c0304q);
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        switch (this.f2901f) {
            case 16:
                return new C2062f((Context) ((C1022o) this.f2902g).f2897g, (C2060d) ((C2061e) this.f2903h).get());
            default:
                return new C2163h(new C0214f(1), new C0136g(1), C2156a.f5819f, (C2165j) ((C1022o) this.f2902g).get(), (InterfaceC1913a) this.f2903h);
        }
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: h */
    public void mo1711h(C0880f c0880f) {
        ((C1495q) this.f2902g).f4071B.mo1711h(c0880f);
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: i */
    public void mo1712i(int i3, double d3, double d4) {
        if (((C1494p) this.f2903h).mo2228n(i3) != null) {
            return;
        }
        ((C1495q) this.f2902g).f4071B.mo1712i(i3, d3, d4);
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: j */
    public void mo1713j(int i3, int i4) {
        C1494p c1494p = (C1494p) this.f2903h;
        if (c1494p.mo2228n(i3) != null) {
            c1494p.f4068u.mo1713j(i3, i4);
        } else {
            ((C1495q) this.f2902g).f4071B.mo1713j(i3, i4);
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: k */
    public boolean mo2227k(int i3) {
        C1494p c1494p = (C1494p) this.f2903h;
        if (c1494p.mo2228n(i3) == null) {
            return ((C1495q) this.f2902g).mo2227k(i3);
        }
        c1494p.getClass();
        return false;
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: l */
    public void mo1714l(int i3) {
        C1494p c1494p = (C1494p) this.f2903h;
        if (c1494p.mo2228n(i3) != null) {
            c1494p.f4068u.mo1714l(i3);
        } else {
            ((C1495q) this.f2902g).f4071B.mo1714l(i3);
        }
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        C1024a c1024a = (C1024a) this.f2902g;
        Pair pair = (Pair) this.f2903h;
        synchronized (c1024a) {
            ((C1892b) c1024a.f2903h).remove(pair);
        }
        return abstractC0804h;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: n */
    public View mo2228n(int i3) {
        C1494p c1494p = (C1494p) this.f2903h;
        return c1494p.mo2228n(i3) != null ? c1494p.mo2228n(i3) : ((C1495q) this.f2902g).mo2228n(i3);
    }

    @Override // p094a2.InterfaceC0883i
    /* JADX INFO: renamed from: o */
    public void mo1715o(C0881g c0881g) {
        C1494p c1494p = (C1494p) this.f2903h;
        if (c1494p.mo2228n(c0881g.f2177a) != null) {
            c1494p.f4068u.mo1715o(c0881g);
        } else {
            ((C1495q) this.f2902g).f4071B.mo1715o(c0881g);
        }
    }

    @Override // p081W0.InterfaceC0801e
    /* JADX INFO: renamed from: p */
    public void mo758p(Object obj) {
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f2902g;
        firebaseInstanceId.getClass();
        String str = ((C2183d) obj).f5867a;
        C2187h c2187h = (C2187h) this.f2903h;
        if (c2187h == null || !str.equals(c2187h.f5880a)) {
            for (C0302o c0302o : firebaseInstanceId.f3414h) {
                c0302o.getClass();
                C0275G c0275g = FirebaseMessaging.f3417m;
                c0302o.f661a.m2964h(str);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m2229q() {
        C0781e c0781e;
        ImageView imageView = (ImageView) this.f2902g;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = AbstractC1702x.f4703a;
        }
        if (drawable == null || (c0781e = (C0781e) this.f2903h) == null) {
            return;
        }
        C1685o.m3578c(drawable, c0781e, imageView.getDrawableState());
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m2230t() {
        ((C1892b) this.f2903h).clear();
        ((SharedPreferences) this.f2902g).edit().clear().commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory m2231u(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p098b2.C1024a.m2231u(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    /* JADX INFO: renamed from: v */
    public void m2232v(int i3) {
        int resourceId;
        ImageView imageView = (ImageView) this.f2902g;
        C0098d c0098dM408I = C0098d.m408I(imageView.getContext(), null, AbstractC1345a.f3526e, i3);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC1362a.m3041a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = AbstractC1702x.f4703a;
            }
            if (typedArray.hasValue(2)) {
                AbstractC0197e.m585c(imageView, c0098dM408I.m443u(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC0197e.m586d(imageView, AbstractC1702x.m3611c(typedArray.getInt(3, -1), null));
            }
            c0098dM408I.m420M();
        } catch (Throwable th) {
            c0098dM408I.m420M();
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m2233w(C2151e c2151e) {
        int i3 = c2151e.f5808b;
        Handler handler = (Handler) this.f2903h;
        C1021n c1021n = (C1021n) this.f2902g;
        if (i3 != 0) {
            handler.post(new RunnableC0097c(c1021n, i3));
        } else {
            handler.post(new RunnableC0104j(c1021n, 24, c2151e.f5807a));
        }
    }

    /* JADX INFO: renamed from: x */
    public void m2234x(C1335k c1335k) throws GeneralSecurityException {
        C1336l c1336l = new C1336l(c1335k.f3496a, InterfaceC1352g.class);
        HashMap map = (HashMap) this.f2902g;
        if (!map.containsKey(c1336l)) {
            map.put(c1336l, c1335k);
            return;
        }
        C1335k c1335k2 = (C1335k) map.get(c1336l);
        if (c1335k2.equals(c1335k) && c1335k.equals(c1335k2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + c1336l);
    }

    /* JADX INFO: renamed from: y */
    public void m2235y(InterfaceC0829m interfaceC0829m) throws GeneralSecurityException {
        if (interfaceC0829m == null) {
            throw new NullPointerException("wrapper must be non-null");
        }
        Class clsMo1532c = interfaceC0829m.mo1532c();
        HashMap map = (HashMap) this.f2903h;
        if (!map.containsKey(clsMo1532c)) {
            map.put(clsMo1532c, interfaceC0829m);
            return;
        }
        InterfaceC0829m interfaceC0829m2 = (InterfaceC0829m) map.get(clsMo1532c);
        if (interfaceC0829m2.equals(interfaceC0829m) && interfaceC0829m.equals(interfaceC0829m2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsMo1532c);
    }

    /* JADX INFO: renamed from: z */
    public synchronized void m2236z(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM2217r = m2217r(str);
        SharedPreferences sharedPreferences = (SharedPreferences) this.f2902g;
        if (sharedPreferences.contains(strM2217r)) {
            String string = sharedPreferences.getString(m2217r(str), null);
            if (string != null) {
                try {
                    jCurrentTimeMillis = Long.parseLong(string);
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = 0;
                }
            } else {
                jCurrentTimeMillis = 0;
            }
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(m2217r(str), String.valueOf(jCurrentTimeMillis));
        editorEdit.commit();
        ((C1892b) this.f2903h).put(str, Long.valueOf(jCurrentTimeMillis));
    }

    public /* synthetic */ C1024a(Object obj, int i3, Object obj2) {
        this.f2901f = i3;
        this.f2903h = obj;
        this.f2902g = obj2;
    }

    public /* synthetic */ C1024a(Object obj, Object obj2, int i3, boolean z3) {
        this.f2901f = i3;
        this.f2902g = obj;
        this.f2903h = obj2;
    }

    public C1024a(Context context, C1143c2 c1143c2) {
        this.f2901f = 13;
        C0234z c0234z = new C0234z();
        try {
            C2038o.m3897b(context);
            c0234z.f465b = C2038o.m3896a().m3898c(C1922a.f5347e).m3895a("PLAY_BILLING_LIBRARY", new C1905c("proto"), new C0136g(17));
        } catch (Throwable unused) {
            c0234z.f464a = true;
        }
        this.f2903h = c0234z;
        this.f2902g = c1143c2;
    }

    public C1024a(String str) {
        this.f2901f = 12;
        JSONObject jSONObject = new JSONObject(str);
        this.f2902g = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C1807o(jSONObjectOptJSONObject));
                }
            }
        }
        this.f2903h = arrayList;
    }

    public C1024a(ThreadPoolExecutor threadPoolExecutor) {
        this.f2901f = 21;
        this.f2903h = new C1892b();
        this.f2902g = threadPoolExecutor;
    }

    public C1024a(InterfaceC1323a interfaceC1323a, C0448c c0448c) {
        this.f2901f = 3;
        this.f2902g = interfaceC1323a;
        this.f2903h = c0448c;
        c0448c.f1015g = new C1022o(2, this);
    }

    public C1024a(int i3) {
        this.f2901f = i3;
        switch (i3) {
            case 5:
                this.f2902g = new HashMap();
                this.f2903h = new HashMap();
                break;
            default:
                this.f2902g = new ReentrantLock();
                this.f2903h = new LinkedHashMap();
                break;
        }
    }

    public C1024a(View view, InputMethodManager inputMethodManager, C0448c c0448c) {
        this.f2901f = 7;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f2903h = view;
        this.f2902g = inputMethodManager;
        c0448c.f1015g = this;
    }

    public C1024a(C1364b c1364b) {
        this.f2901f = 6;
        C1024a c1024a = new C1024a(4);
        this.f2902g = c1364b;
        this.f2903h = c1024a;
    }

    public C1024a(ImageView imageView) {
        this.f2901f = 9;
        this.f2902g = imageView;
    }

    public C1024a(C1337m c1337m) {
        this.f2901f = 5;
        this.f2902g = new HashMap(c1337m.f3500a);
        this.f2903h = new HashMap(c1337m.f3501b);
    }

    public C1024a(Context context, int i3) {
        boolean zIsEmpty;
        this.f2901f = i3;
        switch (i3) {
            case 22:
                this.f2903h = new C1892b();
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.f2902g = sharedPreferences;
                File file = new File(AbstractC2049a.m3901c(context), "com.google.android.gms.appid-no-backup");
                if (file.exists()) {
                    return;
                }
                try {
                    if (file.createNewFile()) {
                        synchronized (this) {
                            zIsEmpty = sharedPreferences.getAll().isEmpty();
                        }
                        if (zIsEmpty) {
                            return;
                        }
                        Log.i("FirebaseInstanceId", "App restored, clearing state");
                        m2230t();
                        return;
                    }
                    return;
                } catch (IOException e) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        String strValueOf = String.valueOf(e.getMessage());
                        Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
                        return;
                    }
                    return;
                }
            default:
                this.f2903h = null;
                this.f2902g = context;
                return;
        }
    }
}
