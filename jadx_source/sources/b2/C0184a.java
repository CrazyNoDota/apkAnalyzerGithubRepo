package b2;

import G0.z;
import I1.C;
import I1.C0040o;
import I1.C0042q;
import R1.y;
import a2.C0127f;
import a2.C0128g;
import a2.C0129h;
import a2.InterfaceC0130i;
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
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.S1;
import com.google.android.gms.internal.play_billing.U1;
import com.google.android.gms.internal.play_billing.Y1;
import com.google.android.gms.internal.play_billing.b2;
import com.google.android.gms.internal.play_billing.c2;
import com.google.android.gms.internal.play_billing.j2;
import com.google.android.gms.internal.play_billing.k2;
import com.google.android.gms.internal.play_billing.n2;
import com.google.android.gms.internal.play_billing.o2;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import d2.InterfaceC0310a;
import f.AbstractC0318a;
import g.AbstractC0319a;
import g0.C0321b;
import g0.InterfaceC0327h;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;
import k.AbstractC0478x;
import k.C0470o;
import k.d0;
import m0.G;
import o.C0609b;
import o0.C0622c;
import org.json.JSONArray;
import org.json.JSONObject;
import p0.C0629a;
import s.AbstractC0677a;
import t0.InterfaceC0686b;
import y0.C0729a;
import y0.C0736h;
import y0.C0738j;

/* JADX INFO: renamed from: b2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0184a implements e, InterfaceC0327h, io.flutter.plugin.platform.j, InterfaceC0130i, G, InterfaceC0686b, W0.e, W0.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static y f2765i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2768h;

    public /* synthetic */ C0184a(int i3, boolean z3) {
        this.f2766f = i3;
    }

    public static String r(String str) {
        return d0.c(new StringBuilder(String.valueOf(str).length() + 6), str, "|S|cre");
    }

    public static String s(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(str2).length() + str3.length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    public void A(S1 s1) {
        if (s1 == null) {
            return;
        }
        try {
            j2 j2VarT = k2.t();
            j2VarT.e((c2) this.f2767g);
            j2VarT.d();
            k2.n((k2) j2VarT.f3021g, s1);
            ((z) this.f2768h).b((k2) j2VarT.b());
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    public void B(S1 s1, int i3) {
        try {
            b2 b2Var = (b2) ((c2) this.f2767g).g();
            b2Var.d();
            c2.n((c2) b2Var.f3021g, i3);
            this.f2767g = (c2) b2Var.b();
            A(s1);
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    public void C(U1 u12) {
        if (u12 == null) {
            return;
        }
        try {
            j2 j2VarT = k2.t();
            j2VarT.e((c2) this.f2767g);
            j2VarT.d();
            k2.o((k2) j2VarT.f3021g, u12);
            ((z) this.f2768h).b((k2) j2VarT.b());
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    public void D(Y1 y12) {
        try {
            j2 j2VarT = k2.t();
            j2VarT.e((c2) this.f2767g);
            j2VarT.d();
            k2.p((k2) j2VarT.f3021g, y12);
            ((z) this.f2768h).b((k2) j2VarT.b());
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    public void E(n2 n2Var) {
        try {
            z zVar = (z) this.f2768h;
            j2 j2VarT = k2.t();
            j2VarT.e((c2) this.f2767g);
            j2VarT.d();
            k2.r((k2) j2VarT.f3021g, n2Var);
            zVar.b((k2) j2VarT.b());
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    public void F(o2 o2Var) {
        if (o2Var == null) {
            return;
        }
        try {
            j2 j2VarT = k2.t();
            j2VarT.e((c2) this.f2767g);
            j2VarT.d();
            k2.s((k2) j2VarT.f3021g, o2Var);
            ((z) this.f2768h).b((k2) j2VarT.b());
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // a2.InterfaceC0130i
    public void a(int i3) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        if (pVar.n(i3) != null) {
            pVar.f3889u.a(i3);
        } else {
            ((io.flutter.plugin.platform.q) this.f2767g).f3892B.a(i3);
        }
    }

    @Override // io.flutter.plugin.platform.j
    public void b() {
        ((io.flutter.plugin.platform.q) this.f2767g).b();
        ((io.flutter.plugin.platform.p) this.f2768h).b();
    }

    @Override // a2.InterfaceC0130i
    public long c(C0127f c0127f) {
        return ((io.flutter.plugin.platform.q) this.f2767g).f3892B.c(c0127f);
    }

    @Override // a2.InterfaceC0130i
    public void d(boolean z3) {
        ((io.flutter.plugin.platform.q) ((io.flutter.plugin.platform.q) this.f2767g).f3892B.f3873g).w = z3;
    }

    @Override // io.flutter.plugin.platform.j
    public void e(io.flutter.view.g gVar) {
        ((io.flutter.plugin.platform.q) this.f2767g).f3901n.f3844a = gVar;
        ((io.flutter.plugin.platform.p) this.f2768h).f3881m.f3844a = gVar;
    }

    @Override // b2.e
    public void f(ByteBuffer byteBuffer, T1.g gVar) {
        switch (this.f2766f) {
            case 0:
                C c3 = (C) this.f2768h;
                try {
                    ((c) this.f2767g).b(((l) c3.f514h).a(byteBuffer), new z1.g(this, gVar, 29, false));
                } catch (RuntimeException e) {
                    Log.e("BasicMessageChannel#" + ((String) c3.f512f), "Failed to handle message", e);
                    gVar.a(null);
                    return;
                }
                break;
            default:
                C0.d dVar = (C0.d) this.f2768h;
                try {
                    ((m) this.f2767g).h(((o) dVar.f117i).b(byteBuffer), new M1.c(this, 2, gVar));
                } catch (RuntimeException e3) {
                    Log.e("MethodChannel#" + ((String) dVar.f115g), "Failed to handle method call", e3);
                    gVar.a(((o) dVar.f117i).e(e3.getMessage(), Log.getStackTraceString(e3)));
                }
                break;
        }
    }

    @Override // a2.InterfaceC0130i
    public void g(C0129h c0129h, C0042q c0042q) {
        if (((io.flutter.plugin.platform.p) this.f2768h).n(c0129h.f2091a) != null) {
            return;
        }
        ((io.flutter.plugin.platform.q) this.f2767g).f3892B.g(c0129h, c0042q);
    }

    @Override // o2.a
    public Object get() {
        switch (this.f2766f) {
            case 16:
                return new s0.f((Context) ((b0.o) this.f2767g).f2762g, (s0.d) ((s0.e) this.f2768h).get());
            default:
                return new C0736h(new G0.f(1), new D0.g(1), C0729a.f5557f, (C0738j) ((b0.o) this.f2767g).get(), (o2.a) this.f2768h);
        }
    }

    @Override // a2.InterfaceC0130i
    public void h(C0127f c0127f) {
        ((io.flutter.plugin.platform.q) this.f2767g).f3892B.h(c0127f);
    }

    @Override // a2.InterfaceC0130i
    public void i(int i3, double d3, double d4) {
        if (((io.flutter.plugin.platform.p) this.f2768h).n(i3) != null) {
            return;
        }
        ((io.flutter.plugin.platform.q) this.f2767g).f3892B.i(i3, d3, d4);
    }

    @Override // a2.InterfaceC0130i
    public void j(int i3, int i4) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        if (pVar.n(i3) != null) {
            pVar.f3889u.j(i3, i4);
        } else {
            ((io.flutter.plugin.platform.q) this.f2767g).f3892B.j(i3, i4);
        }
    }

    @Override // io.flutter.plugin.platform.j
    public boolean k(int i3) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        if (pVar.n(i3) == null) {
            return ((io.flutter.plugin.platform.q) this.f2767g).k(i3);
        }
        pVar.getClass();
        return false;
    }

    @Override // a2.InterfaceC0130i
    public void l(int i3) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        if (pVar.n(i3) != null) {
            pVar.f3889u.l(i3);
        } else {
            ((io.flutter.plugin.platform.q) this.f2767g).f3892B.l(i3);
        }
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        C0184a c0184a = (C0184a) this.f2767g;
        Pair pair = (Pair) this.f2768h;
        synchronized (c0184a) {
            ((C0609b) c0184a.f2768h).remove(pair);
        }
        return hVar;
    }

    @Override // io.flutter.plugin.platform.j
    public View n(int i3) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        return pVar.n(i3) != null ? pVar.n(i3) : ((io.flutter.plugin.platform.q) this.f2767g).n(i3);
    }

    @Override // a2.InterfaceC0130i
    public void o(C0128g c0128g) {
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) this.f2768h;
        if (pVar.n(c0128g.f2076a) != null) {
            pVar.f3889u.o(c0128g);
        } else {
            ((io.flutter.plugin.platform.q) this.f2767g).f3892B.o(c0128g);
        }
    }

    @Override // W0.e
    public void p(Object obj) {
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f2767g;
        firebaseInstanceId.getClass();
        String str = ((z1.d) obj).f5603a;
        z1.h hVar = (z1.h) this.f2768h;
        if (hVar == null || !str.equals(hVar.f5615a)) {
            for (C0040o c0040o : firebaseInstanceId.f3266h) {
                c0040o.getClass();
                I1.G g3 = FirebaseMessaging.f3269m;
                c0040o.f623a.h(str);
            }
        }
    }

    public void q() {
        U.e eVar;
        ImageView imageView = (ImageView) this.f2767g;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = AbstractC0478x.f4491a;
        }
        if (drawable == null || (eVar = (U.e) this.f2768h) == null) {
            return;
        }
        C0470o.c(drawable, eVar, imageView.getDrawableState());
    }

    public synchronized void t() {
        ((C0609b) this.f2768h).clear();
        ((SharedPreferences) this.f2767g).edit().clear().commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory u(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C0184a.u(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public void v(int i3) {
        int resourceId;
        ImageView imageView = (ImageView) this.f2767g;
        C0.d dVarI = C0.d.I(imageView.getContext(), null, AbstractC0318a.e, i3);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) dVarI.f115g;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0319a.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = AbstractC0478x.f4491a;
            }
            if (typedArray.hasValue(2)) {
                G.e.c(imageView, dVarI.u(2));
            }
            if (typedArray.hasValue(3)) {
                G.e.d(imageView, AbstractC0478x.c(typedArray.getInt(3, -1), null));
            }
            dVarI.M();
        } catch (Throwable th) {
            dVarI.M();
            throw th;
        }
    }

    public void w(y.e eVar) {
        int i3 = eVar.f5547b;
        Handler handler = (Handler) this.f2768h;
        b0.n nVar = (b0.n) this.f2767g;
        if (i3 != 0) {
            handler.post(new C0.c(nVar, i3));
        } else {
            handler.post(new C0.j(nVar, 24, eVar.f5546a));
        }
    }

    public void x(e1.k kVar) throws GeneralSecurityException {
        e1.l lVar = new e1.l(kVar.f3347a, f1.g.class);
        HashMap map = (HashMap) this.f2767g;
        if (!map.containsKey(lVar)) {
            map.put(lVar, kVar);
            return;
        }
        e1.k kVar2 = (e1.k) map.get(lVar);
        if (kVar2.equals(kVar) && kVar.equals(kVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + lVar);
    }

    public void y(X0.m mVar) throws GeneralSecurityException {
        if (mVar == null) {
            throw new NullPointerException("wrapper must be non-null");
        }
        Class clsC = mVar.c();
        HashMap map = (HashMap) this.f2768h;
        if (!map.containsKey(clsC)) {
            map.put(clsC, mVar);
            return;
        }
        X0.m mVar2 = (X0.m) map.get(clsC);
        if (mVar2.equals(mVar) && mVar.equals(mVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsC);
    }

    public synchronized void z(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strR = r(str);
        SharedPreferences sharedPreferences = (SharedPreferences) this.f2767g;
        if (sharedPreferences.contains(strR)) {
            String string = sharedPreferences.getString(r(str), null);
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
        editorEdit.putString(r(str), String.valueOf(jCurrentTimeMillis));
        editorEdit.commit();
        ((C0609b) this.f2768h).put(str, Long.valueOf(jCurrentTimeMillis));
    }

    public /* synthetic */ C0184a(Object obj, int i3, Object obj2) {
        this.f2766f = i3;
        this.f2768h = obj;
        this.f2767g = obj2;
    }

    public /* synthetic */ C0184a(Object obj, Object obj2, int i3, boolean z3) {
        this.f2766f = i3;
        this.f2767g = obj;
        this.f2768h = obj2;
    }

    public C0184a(Context context, c2 c2Var) {
        this.f2766f = 13;
        z zVar = new z();
        try {
            r0.o.b(context);
            zVar.f433b = r0.o.a().c(C0629a.e).a("PLAY_BILLING_LIBRARY", new C0622c("proto"), new D0.g(17));
        } catch (Throwable unused) {
            zVar.f432a = true;
        }
        this.f2768h = zVar;
        this.f2767g = c2Var;
    }

    public C0184a(String str) {
        this.f2766f = 12;
        JSONObject jSONObject = new JSONObject(str);
        this.f2767g = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new m0.o(jSONObjectOptJSONObject));
                }
            }
        }
        this.f2768h = arrayList;
    }

    public C0184a(ThreadPoolExecutor threadPoolExecutor) {
        this.f2766f = 21;
        this.f2768h = new C0609b();
        this.f2767g = threadPoolExecutor;
    }

    public C0184a(InterfaceC0310a interfaceC0310a, K1.c cVar) {
        this.f2766f = 3;
        this.f2767g = interfaceC0310a;
        this.f2768h = cVar;
        cVar.f970g = new b0.o(2, this);
    }

    public C0184a(int i3) {
        this.f2766f = i3;
        switch (i3) {
            case 5:
                this.f2767g = new HashMap();
                this.f2768h = new HashMap();
                break;
            default:
                this.f2767g = new ReentrantLock();
                this.f2768h = new LinkedHashMap();
                break;
        }
    }

    public C0184a(View view, InputMethodManager inputMethodManager, K1.c cVar) {
        this.f2766f = 7;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f2768h = view;
        this.f2767g = inputMethodManager;
        cVar.f970g = this;
    }

    public C0184a(C0321b c0321b) {
        this.f2766f = 6;
        C0184a c0184a = new C0184a(4);
        this.f2767g = c0321b;
        this.f2768h = c0184a;
    }

    public C0184a(ImageView imageView) {
        this.f2766f = 9;
        this.f2767g = imageView;
    }

    public C0184a(e1.m mVar) {
        this.f2766f = 5;
        this.f2767g = new HashMap(mVar.f3351a);
        this.f2768h = new HashMap(mVar.f3352b);
    }

    public C0184a(Context context, int i3) {
        boolean zIsEmpty;
        this.f2766f = i3;
        switch (i3) {
            case 22:
                this.f2768h = new C0609b();
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.f2767g = sharedPreferences;
                File file = new File(AbstractC0677a.c(context), "com.google.android.gms.appid-no-backup");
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
                        t();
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
                this.f2768h = null;
                this.f2767g = context;
                return;
        }
    }
}
