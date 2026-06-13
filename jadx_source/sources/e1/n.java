package e1;

import I1.C0032g;
import I1.C0042q;
import I1.x;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import e2.C0317a;
import g.AbstractC0319a;
import h2.C0350g;
import j1.X;
import j1.r0;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import k.AbstractC0478x;
import k.C0470o;
import k.N;
import k.d0;
import k.h0;
import kz.oigroup.sapar.R;
import u.AbstractC0695a;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3356d;
    public Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3357f;

    public static boolean h(int[] iArr, int i3) {
        for (int i4 : iArr) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    public static n j(String str, AbstractC0280i abstractC0280i, X x2, r0 r0Var, Integer num) throws GeneralSecurityException {
        if (r0Var == r0.f4251j) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        n nVar = new n();
        nVar.f3353a = str;
        nVar.f3354b = s.b(str);
        nVar.f3355c = abstractC0280i;
        nVar.f3356d = x2;
        nVar.e = r0Var;
        nVar.f3357f = num;
        return nVar;
    }

    public static ColorStateList k(Context context, int i3) {
        int iB = h0.b(context, R.attr.colorControlHighlight);
        int iA = h0.a(context, R.attr.colorButtonNormal);
        int[] iArr = h0.f4375b;
        int[] iArr2 = h0.f4377d;
        int iA2 = AbstractC0695a.a(iB, i3);
        return new ColorStateList(new int[][]{iArr, iArr2, h0.f4376c, h0.f4378f}, new int[]{iA, iA2, AbstractC0695a.a(iB, i3), i3});
    }

    public static void q(Drawable drawable, int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterE;
        if (AbstractC0478x.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = C0470o.f4422b;
        }
        PorterDuff.Mode mode2 = C0470o.f4422b;
        synchronized (C0470o.class) {
            porterDuffColorFilterE = N.e(i3, mode);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    @Override // p1.b
    public Object a(Class cls) {
        if (((Set) this.f3353a).contains(p1.p.a(cls))) {
            Object objA = ((p1.b) this.f3357f).a(cls);
            return !cls.equals(x1.b.class) ? objA : new p1.q((Set) this.e, (x1.b) objA);
        }
        throw new H0.b("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // p1.b
    public Set b(p1.p pVar) {
        if (((Set) this.f3355c).contains(pVar)) {
            return ((p1.b) this.f3357f).b(pVar);
        }
        throw new H0.b("Attempting to request an undeclared dependency Set<" + pVar + ">.");
    }

    @Override // p1.b
    public B1.a c(Class cls) {
        return d(p1.p.a(cls));
    }

    @Override // p1.b
    public B1.a d(p1.p pVar) {
        if (((Set) this.f3354b).contains(pVar)) {
            return ((p1.b) this.f3357f).d(pVar);
        }
        throw new H0.b("Attempting to request an undeclared dependency Provider<" + pVar + ">.");
    }

    @Override // p1.b
    public Object e(p1.p pVar) {
        if (((Set) this.f3353a).contains(pVar)) {
            return ((p1.b) this.f3357f).e(pVar);
        }
        throw new H0.b("Attempting to request an undeclared dependency " + pVar + ".");
    }

    @Override // p1.b
    public B1.a f(p1.p pVar) {
        if (((Set) this.f3356d).contains(pVar)) {
            return ((p1.b) this.f3357f).f(pVar);
        }
        throw new H0.b("Attempting to request an undeclared dependency Provider<Set<" + pVar + ">>.");
    }

    public void g(String str, String str2) {
        HashMap map = (HashMap) this.e;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public r0.h i() {
        String strA = ((String) this.f3353a) == null ? " transportName" : "";
        if (((r0.k) this.f3354b) == null) {
            strA = strA.concat(" encodedPayload");
        }
        if (((Long) this.f3355c) == null) {
            strA = d0.a(strA, " eventMillis");
        }
        if (((Long) this.f3356d) == null) {
            strA = d0.a(strA, " uptimeMillis");
        }
        if (((HashMap) this.e) == null) {
            strA = d0.a(strA, " autoMetadata");
        }
        if (strA.isEmpty()) {
            return new r0.h((String) this.f3353a, (Integer) this.f3357f, (r0.k) this.f3354b, ((Long) this.f3355c).longValue(), ((Long) this.f3356d).longValue(), (HashMap) this.e);
        }
        throw new IllegalStateException("Missing required properties:".concat(strA));
    }

    public W0.q l(W0.q qVar) {
        return qVar.i(new R.d(), new C0042q(1, this));
    }

    public ColorStateList m(Context context, int i3) {
        if (i3 == R.drawable.abc_edit_text_material) {
            Object obj = AbstractC0319a.f3434a;
            return context.getColorStateList(R.color.abc_tint_edittext);
        }
        if (i3 == 2131165254) {
            Object obj2 = AbstractC0319a.f3434a;
            return context.getColorStateList(R.color.abc_tint_switch_track);
        }
        if (i3 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListC = h0.c(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListC == null || !colorStateListC.isStateful()) {
                iArr[0] = h0.f4375b;
                iArr2[0] = h0.a(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = h0.e;
                iArr2[1] = h0.b(context, R.attr.colorControlActivated);
                iArr[2] = h0.f4378f;
                iArr2[2] = h0.b(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = h0.f4375b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListC.getColorForState(iArr3, 0);
                iArr[1] = h0.e;
                iArr2[1] = h0.b(context, R.attr.colorControlActivated);
                iArr[2] = h0.f4378f;
                iArr2[2] = colorStateListC.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i3 == R.drawable.abc_btn_default_mtrl_shape) {
            return k(context, h0.b(context, R.attr.colorButtonNormal));
        }
        if (i3 == R.drawable.abc_btn_borderless_material) {
            return k(context, 0);
        }
        if (i3 == R.drawable.abc_btn_colored_material) {
            return k(context, h0.b(context, R.attr.colorAccent));
        }
        if (i3 == 2131165251 || i3 == R.drawable.abc_spinner_textfield_background_material) {
            Object obj3 = AbstractC0319a.f3434a;
            return context.getColorStateList(R.color.abc_tint_spinner);
        }
        if (h((int[]) this.f3354b, i3)) {
            return h0.c(context, R.attr.colorControlNormal);
        }
        if (h((int[]) this.e, i3)) {
            Object obj4 = AbstractC0319a.f3434a;
            return context.getColorStateList(R.color.abc_tint_default);
        }
        if (h((int[]) this.f3357f, i3)) {
            Object obj5 = AbstractC0319a.f3434a;
            return context.getColorStateList(R.color.abc_tint_btn_checkable);
        }
        if (i3 != R.drawable.abc_seekbar_thumb_material) {
            return null;
        }
        Object obj6 = AbstractC0319a.f3434a;
        return context.getColorStateList(R.color.abc_tint_seek_thumb);
    }

    public boolean n(int i3, int i4, Intent intent) {
        Iterator it = new HashSet((HashSet) this.f3355c).iterator();
        while (true) {
            boolean z3 = false;
            while (it.hasNext()) {
                HashMap map = ((C0317a) it.next()).f3371i;
                if (map.containsKey(Integer.valueOf(i3))) {
                    ((b2.n) map.remove(Integer.valueOf(i3))).b(i4 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
                } else if (z3) {
                }
                z3 = true;
            }
            return z3;
        }
    }

    public boolean o(int[] iArr, int i3) {
        C0032g c0032g;
        while (true) {
            boolean z3 = false;
            for (C0350g c0350g : (HashSet) this.f3354b) {
                if (c0350g.f3537b && i3 == 240 && (c0032g = c0350g.f3536a) != null) {
                    c0350g.f3537b = false;
                    Integer numValueOf = Integer.valueOf((iArr.length <= 0 || iArr[0] != 0) ? 0 : 1);
                    HashMap map = (HashMap) c0032g.f599g;
                    map.put("authorizationStatus", numValueOf);
                    ((W0.i) c0032g.f600h).b(map);
                    z3 = true;
                } else if (z3) {
                    z3 = true;
                }
            }
            return z3;
        }
    }

    public void p(String str, String str2, Bundle bundle) {
        int i3;
        String str3;
        String strEncodeToString;
        int iA;
        PackageInfo packageInfoD;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        m1.g gVar = (m1.g) this.f3353a;
        gVar.a();
        bundle.putString("gmp_app_id", gVar.f4865c.f4873b);
        x xVar = (x) this.f3354b;
        synchronized (xVar) {
            try {
                if (xVar.e == 0 && (packageInfoD = xVar.d("com.google.android.gms")) != null) {
                    xVar.e = packageInfoD.versionCode;
                }
                i3 = xVar.e;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i3));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((x) this.f3354b).a());
        x xVar2 = (x) this.f3354b;
        synchronized (xVar2) {
            try {
                if (xVar2.f648d == null) {
                    xVar2.f();
                }
                str3 = xVar2.f648d;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str3);
        m1.g gVar2 = (m1.g) this.f3353a;
        gVar2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(gVar2.f4864b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((C1.a) M0.a.b(((C1.d) ((C1.e) this.f3357f)).d())).f150a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException e) {
            e = e;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e3) {
            e = e3;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) M0.a.b(((C1.d) ((C1.e) this.f3357f)).c()));
        bundle.putString("cliv", "fcm-23.4.1");
        y1.f fVar = (y1.f) ((B1.a) this.e).get();
        K1.b bVar = (K1.b) ((B1.a) this.f3356d).get();
        if (fVar == null || bVar == null || (iA = ((y1.c) fVar).a()) == 1) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(M.j.b(iA)));
        bundle.putString("Firebase-Client", bVar.a());
    }

    public W0.q r(String str, String str2, Bundle bundle) {
        try {
            p(str, str2, bundle);
            return ((C0.a) this.f3355c).a(bundle);
        } catch (InterruptedException | ExecutionException e) {
            W0.q qVar = new W0.q();
            qVar.l(e);
            return qVar;
        }
    }

    public W0.q s(String str, String str2, String str3, Bundle bundle) {
        int i3;
        String str4;
        String strEncodeToString;
        int iA;
        PackageInfo packageInfoD;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        m1.g gVar = (m1.g) this.f3353a;
        gVar.a();
        bundle.putString("gmp_app_id", gVar.f4865c.f4873b);
        x xVar = (x) this.f3354b;
        synchronized (xVar) {
            try {
                if (xVar.e == 0 && (packageInfoD = xVar.d("com.google.android.gms")) != null) {
                    xVar.e = packageInfoD.versionCode;
                }
                i3 = xVar.e;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i3));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((x) this.f3354b).a());
        x xVar2 = (x) this.f3354b;
        synchronized (xVar2) {
            try {
                if (xVar2.f648d == null) {
                    xVar2.f();
                }
                str4 = xVar2.f648d;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str4);
        m1.g gVar2 = (m1.g) this.f3353a;
        gVar2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(gVar2.f4864b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str5 = ((C1.a) M0.a.b(((C1.d) ((C1.e) this.f3357f)).d())).f150a;
            if (TextUtils.isEmpty(str5)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str5);
            }
        } catch (InterruptedException e) {
            e = e;
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e);
        } catch (ExecutionException e3) {
            e = e3;
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        y1.f fVar = (y1.f) ((B1.a) this.e).get();
        K1.b bVar = (K1.b) ((B1.a) this.f3356d).get();
        if (fVar != null && bVar != null && (iA = ((y1.c) fVar).a()) != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(M.j.b(iA)));
            bundle.putString("Firebase-Client", bVar.a());
        }
        return ((C0.a) this.f3355c).a(bundle);
    }
}
