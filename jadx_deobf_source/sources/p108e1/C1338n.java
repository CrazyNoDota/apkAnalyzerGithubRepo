package p108e1;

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
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kz.oigroup.sapar.R;
import p006B1.InterfaceC0075a;
import p009C0.C0095a;
import p010C1.C0113a;
import p010C1.C0116d;
import p010C1.InterfaceC0117e;
import p028H0.C0248b;
import p033I1.C0294g;
import p033I1.C0304q;
import p033I1.C0311x;
import p040K1.C0447b;
import p045M.AbstractC0509j;
import p046M0.AbstractC0511a;
import p064R.ExecutorC0636d;
import p081W0.C0805i;
import p081W0.C0813q;
import p098b2.InterfaceC1037n;
import p109e2.C1344a;
import p112g.AbstractC1362a;
import p119h2.C1399g;
import p126j1.EnumC1577X;
import p126j1.EnumC1615r0;
import p128k.AbstractC1664d0;
import p128k.AbstractC1672h0;
import p128k.AbstractC1702x;
import p128k.C1645N;
import p128k.C1685o;
import p137m1.C1825g;
import p149p1.C1940p;
import p149p1.C1941q;
import p149p1.InterfaceC1926b;
import p156r0.C2031h;
import p156r0.C2034k;
import p165u.AbstractC2086a;
import p177x1.InterfaceC2145b;
import p180y1.C2168c;
import p180y1.InterfaceC2171f;

/* JADX INFO: renamed from: e1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1338n implements InterfaceC1926b {

    /* JADX INFO: renamed from: a */
    public Object f3502a;

    /* JADX INFO: renamed from: b */
    public Object f3503b;

    /* JADX INFO: renamed from: c */
    public Object f3504c;

    /* JADX INFO: renamed from: d */
    public Object f3505d;

    /* JADX INFO: renamed from: e */
    public Object f3506e;

    /* JADX INFO: renamed from: f */
    public Object f3507f;

    /* JADX INFO: renamed from: h */
    public static boolean m3006h(int[] iArr, int i3) {
        for (int i4 : iArr) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static C1338n m3007j(String str, AbstractC1275i abstractC1275i, EnumC1577X enumC1577X, EnumC1615r0 enumC1615r0, Integer num) throws GeneralSecurityException {
        if (enumC1615r0 == EnumC1615r0.f4449j) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        C1338n c1338n = new C1338n();
        c1338n.f3502a = str;
        c1338n.f3503b = AbstractC1343s.m3027b(str);
        c1338n.f3504c = abstractC1275i;
        c1338n.f3505d = enumC1577X;
        c1338n.f3506e = enumC1615r0;
        c1338n.f3507f = num;
        return c1338n;
    }

    /* JADX INFO: renamed from: k */
    public static ColorStateList m3008k(Context context, int i3) {
        int iM3565b = AbstractC1672h0.m3565b(context, R.attr.colorControlHighlight);
        int iM3564a = AbstractC1672h0.m3564a(context, R.attr.colorButtonNormal);
        int[] iArr = AbstractC1672h0.f4579b;
        int[] iArr2 = AbstractC1672h0.f4581d;
        int iM3927a = AbstractC2086a.m3927a(iM3565b, i3);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC1672h0.f4580c, AbstractC1672h0.f4583f}, new int[]{iM3564a, iM3927a, AbstractC2086a.m3927a(iM3565b, i3), i3});
    }

    /* JADX INFO: renamed from: q */
    public static void m3009q(Drawable drawable, int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM3544e;
        if (AbstractC1702x.m3609a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = C1685o.f4630b;
        }
        PorterDuff.Mode mode2 = C1685o.f4630b;
        synchronized (C1685o.class) {
            porterDuffColorFilterM3544e = C1645N.m3544e(i3, mode);
        }
        drawable.setColorFilter(porterDuffColorFilterM3544e);
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: a */
    public Object mo3010a(Class cls) {
        if (((Set) this.f3502a).contains(C1940p.m3806a(cls))) {
            Object objMo3010a = ((InterfaceC1926b) this.f3507f).mo3010a(cls);
            return !cls.equals(InterfaceC2145b.class) ? objMo3010a : new C1941q((Set) this.f3506e, (InterfaceC2145b) objMo3010a);
        }
        throw new C0248b("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: b */
    public Set mo3011b(C1940p c1940p) {
        if (((Set) this.f3504c).contains(c1940p)) {
            return ((InterfaceC1926b) this.f3507f).mo3011b(c1940p);
        }
        throw new C0248b("Attempting to request an undeclared dependency Set<" + c1940p + ">.");
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: c */
    public InterfaceC0075a mo3012c(Class cls) {
        return mo3013d(C1940p.m3806a(cls));
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: d */
    public InterfaceC0075a mo3013d(C1940p c1940p) {
        if (((Set) this.f3503b).contains(c1940p)) {
            return ((InterfaceC1926b) this.f3507f).mo3013d(c1940p);
        }
        throw new C0248b("Attempting to request an undeclared dependency Provider<" + c1940p + ">.");
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: e */
    public Object mo3014e(C1940p c1940p) {
        if (((Set) this.f3502a).contains(c1940p)) {
            return ((InterfaceC1926b) this.f3507f).mo3014e(c1940p);
        }
        throw new C0248b("Attempting to request an undeclared dependency " + c1940p + ".");
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: f */
    public InterfaceC0075a mo3015f(C1940p c1940p) {
        if (((Set) this.f3505d).contains(c1940p)) {
            return ((InterfaceC1926b) this.f3507f).mo3015f(c1940p);
        }
        throw new C0248b("Attempting to request an undeclared dependency Provider<Set<" + c1940p + ">>.");
    }

    /* JADX INFO: renamed from: g */
    public void m3016g(String str, String str2) {
        HashMap map = (HashMap) this.f3506e;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public C2031h m3017i() {
        String strM3551a = ((String) this.f3502a) == null ? " transportName" : "";
        if (((C2034k) this.f3503b) == null) {
            strM3551a = strM3551a.concat(" encodedPayload");
        }
        if (((Long) this.f3504c) == null) {
            strM3551a = AbstractC1664d0.m3551a(strM3551a, " eventMillis");
        }
        if (((Long) this.f3505d) == null) {
            strM3551a = AbstractC1664d0.m3551a(strM3551a, " uptimeMillis");
        }
        if (((HashMap) this.f3506e) == null) {
            strM3551a = AbstractC1664d0.m3551a(strM3551a, " autoMetadata");
        }
        if (strM3551a.isEmpty()) {
            return new C2031h((String) this.f3502a, (Integer) this.f3507f, (C2034k) this.f3503b, ((Long) this.f3504c).longValue(), ((Long) this.f3505d).longValue(), (HashMap) this.f3506e);
        }
        throw new IllegalStateException("Missing required properties:".concat(strM3551a));
    }

    /* JADX INFO: renamed from: l */
    public C0813q m3018l(C0813q c0813q) {
        return c0813q.m1502i(new ExecutorC0636d(), new C0304q(1, this));
    }

    /* JADX INFO: renamed from: m */
    public ColorStateList m3019m(Context context, int i3) {
        if (i3 == R.drawable.abc_edit_text_material) {
            Object obj = AbstractC1362a.f3588a;
            return context.getColorStateList(R.color.abc_tint_edittext);
        }
        if (i3 == 2131165254) {
            Object obj2 = AbstractC1362a.f3588a;
            return context.getColorStateList(R.color.abc_tint_switch_track);
        }
        if (i3 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM3566c = AbstractC1672h0.m3566c(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListM3566c == null || !colorStateListM3566c.isStateful()) {
                iArr[0] = AbstractC1672h0.f4579b;
                iArr2[0] = AbstractC1672h0.m3564a(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = AbstractC1672h0.f4582e;
                iArr2[1] = AbstractC1672h0.m3565b(context, R.attr.colorControlActivated);
                iArr[2] = AbstractC1672h0.f4583f;
                iArr2[2] = AbstractC1672h0.m3565b(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = AbstractC1672h0.f4579b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM3566c.getColorForState(iArr3, 0);
                iArr[1] = AbstractC1672h0.f4582e;
                iArr2[1] = AbstractC1672h0.m3565b(context, R.attr.colorControlActivated);
                iArr[2] = AbstractC1672h0.f4583f;
                iArr2[2] = colorStateListM3566c.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i3 == R.drawable.abc_btn_default_mtrl_shape) {
            return m3008k(context, AbstractC1672h0.m3565b(context, R.attr.colorButtonNormal));
        }
        if (i3 == R.drawable.abc_btn_borderless_material) {
            return m3008k(context, 0);
        }
        if (i3 == R.drawable.abc_btn_colored_material) {
            return m3008k(context, AbstractC1672h0.m3565b(context, R.attr.colorAccent));
        }
        if (i3 == 2131165251 || i3 == R.drawable.abc_spinner_textfield_background_material) {
            Object obj3 = AbstractC1362a.f3588a;
            return context.getColorStateList(R.color.abc_tint_spinner);
        }
        if (m3006h((int[]) this.f3503b, i3)) {
            return AbstractC1672h0.m3566c(context, R.attr.colorControlNormal);
        }
        if (m3006h((int[]) this.f3506e, i3)) {
            Object obj4 = AbstractC1362a.f3588a;
            return context.getColorStateList(R.color.abc_tint_default);
        }
        if (m3006h((int[]) this.f3507f, i3)) {
            Object obj5 = AbstractC1362a.f3588a;
            return context.getColorStateList(R.color.abc_tint_btn_checkable);
        }
        if (i3 != R.drawable.abc_seekbar_thumb_material) {
            return null;
        }
        Object obj6 = AbstractC1362a.f3588a;
        return context.getColorStateList(R.color.abc_tint_seek_thumb);
    }

    /* JADX INFO: renamed from: n */
    public boolean m3020n(int i3, int i4, Intent intent) {
        Iterator it = new HashSet((HashSet) this.f3504c).iterator();
        while (true) {
            boolean z3 = false;
            while (it.hasNext()) {
                HashMap map = ((C1344a) it.next()).f3521i;
                if (map.containsKey(Integer.valueOf(i3))) {
                    ((InterfaceC1037n) map.remove(Integer.valueOf(i3))).mo1061b(i4 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
                } else if (z3) {
                }
                z3 = true;
            }
            return z3;
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m3021o(int[] iArr, int i3) {
        C0294g c0294g;
        while (true) {
            boolean z3 = false;
            for (C1399g c1399g : (HashSet) this.f3503b) {
                if (c1399g.f3692b && i3 == 240 && (c0294g = c1399g.f3691a) != null) {
                    c1399g.f3692b = false;
                    Integer numValueOf = Integer.valueOf((iArr.length <= 0 || iArr[0] != 0) ? 0 : 1);
                    HashMap map = (HashMap) c0294g.f637g;
                    map.put("authorizationStatus", numValueOf);
                    ((C0805i) c0294g.f638h).m1495b(map);
                    z3 = true;
                } else if (z3) {
                    z3 = true;
                }
            }
            return z3;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m3022p(String str, String str2, Bundle bundle) {
        int i3;
        String str3;
        String strEncodeToString;
        int iM3998a;
        PackageInfo packageInfoM766d;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        C1825g c1825g = (C1825g) this.f3502a;
        c1825g.m3742a();
        bundle.putString("gmp_app_id", c1825g.f5094c.f5103b);
        C0311x c0311x = (C0311x) this.f3503b;
        synchronized (c0311x) {
            try {
                if (c0311x.f688e == 0 && (packageInfoM766d = c0311x.m766d("com.google.android.gms")) != null) {
                    c0311x.f688e = packageInfoM766d.versionCode;
                }
                i3 = c0311x.f688e;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i3));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((C0311x) this.f3503b).m765a());
        C0311x c0311x2 = (C0311x) this.f3503b;
        synchronized (c0311x2) {
            try {
                if (c0311x2.f687d == null) {
                    c0311x2.m768f();
                }
                str3 = c0311x2.f687d;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str3);
        C1825g c1825g2 = (C1825g) this.f3502a;
        c1825g2.m3742a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(c1825g2.f5093b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((C0113a) AbstractC0511a.m1024b(((C0116d) ((InterfaceC0117e) this.f3507f)).m468d())).f161a;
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
        bundle.putString("appid", (String) AbstractC0511a.m1024b(((C0116d) ((InterfaceC0117e) this.f3507f)).m467c()));
        bundle.putString("cliv", "fcm-23.4.1");
        InterfaceC2171f interfaceC2171f = (InterfaceC2171f) ((InterfaceC0075a) this.f3506e).get();
        C0447b c0447b = (C0447b) ((InterfaceC0075a) this.f3505d).get();
        if (interfaceC2171f == null || c0447b == null || (iM3998a = ((C2168c) interfaceC2171f).m3998a()) == 1) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(AbstractC0509j.m989b(iM3998a)));
        bundle.putString("Firebase-Client", c0447b.m915a());
    }

    /* JADX INFO: renamed from: r */
    public C0813q m3023r(String str, String str2, Bundle bundle) {
        try {
            m3022p(str, str2, bundle);
            return ((C0095a) this.f3504c).m403a(bundle);
        } catch (InterruptedException | ExecutionException e) {
            C0813q c0813q = new C0813q();
            c0813q.m1505l(e);
            return c0813q;
        }
    }

    /* JADX INFO: renamed from: s */
    public C0813q m3024s(String str, String str2, String str3, Bundle bundle) {
        int i3;
        String str4;
        String strEncodeToString;
        int iM3998a;
        PackageInfo packageInfoM766d;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        C1825g c1825g = (C1825g) this.f3502a;
        c1825g.m3742a();
        bundle.putString("gmp_app_id", c1825g.f5094c.f5103b);
        C0311x c0311x = (C0311x) this.f3503b;
        synchronized (c0311x) {
            try {
                if (c0311x.f688e == 0 && (packageInfoM766d = c0311x.m766d("com.google.android.gms")) != null) {
                    c0311x.f688e = packageInfoM766d.versionCode;
                }
                i3 = c0311x.f688e;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i3));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((C0311x) this.f3503b).m765a());
        C0311x c0311x2 = (C0311x) this.f3503b;
        synchronized (c0311x2) {
            try {
                if (c0311x2.f687d == null) {
                    c0311x2.m768f();
                }
                str4 = c0311x2.f687d;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str4);
        C1825g c1825g2 = (C1825g) this.f3502a;
        c1825g2.m3742a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(c1825g2.f5093b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str5 = ((C0113a) AbstractC0511a.m1024b(((C0116d) ((InterfaceC0117e) this.f3507f)).m468d())).f161a;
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
        InterfaceC2171f interfaceC2171f = (InterfaceC2171f) ((InterfaceC0075a) this.f3506e).get();
        C0447b c0447b = (C0447b) ((InterfaceC0075a) this.f3505d).get();
        if (interfaceC2171f != null && c0447b != null && (iM3998a = ((C2168c) interfaceC2171f).m3998a()) != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(AbstractC0509j.m989b(iM3998a)));
            bundle.putString("Firebase-Client", c0447b.m915a());
        }
        return ((C0095a) this.f3504c).m403a(bundle);
    }
}
