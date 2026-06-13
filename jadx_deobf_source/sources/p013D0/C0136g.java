package p013D0;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.SystemClock;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.play_billing.C1175k2;
import java.io.Serializable;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import p001A0.InterfaceC0001a;
import p030H2.AbstractC0261l;
import p047M1.C0515c;
import p064R.InterfaceC0637e;
import p067R2.C0691l;
import p070S2.C0715c;
import p081W0.ExecutorC0812p;
import p098b2.C1024a;
import p098b2.InterfaceC1036m;
import p123i2.C1427b;
import p130k1.InterfaceC1716k;
import p143o.C1892b;
import p143o.C1895e;
import p144o0.InterfaceC1907e;
import p162t0.InterfaceC2072b;

/* JADX INFO: renamed from: D0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0136g implements InterfaceC0001a, InterfaceC0637e, InterfaceC1036m, InterfaceC1716k, InterfaceC1907e, InterfaceC2072b {

    /* JADX INFO: renamed from: g */
    public static C0136g f211g;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f212f;

    public /* synthetic */ C0136g(int i3) {
        this.f212f = i3;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m488d(C0691l c0691l) {
        C0691l c0691l2 = C0715c.f1741c;
        String strM1303b = c0691l.m1303b();
        return !AbstractC0261l.m670i0(strM1303b.length() - ".class".length(), 0, ".class".length(), strM1303b, ".class", true);
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractBinderC0141l m489g(PackageInfo packageInfo, AbstractBinderC0141l... abstractBinderC0141lArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC0142m binderC0142m = new BinderC0142m(packageInfo.signatures[0].toByteArray());
            for (int i3 = 0; i3 < abstractBinderC0141lArr.length; i3++) {
                if (abstractBinderC0141lArr[i3].equals(binderC0142m)) {
                    return abstractBinderC0141lArr[i3];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[RETURN] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m490i(android.content.pm.PackageInfo r4) {
        /*
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L2c
            java.lang.String r2 = "com.android.vending"
            java.lang.String r3 = r4.packageName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1c
            java.lang.String r2 = r4.packageName
            java.lang.String r3 = "com.google.android.gms"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L19
            goto L1c
        L19:
            r2 = r4
        L1a:
            r3 = r0
            goto L2e
        L1c:
            android.content.pm.ApplicationInfo r2 = r4.applicationInfo
            if (r2 != 0) goto L22
        L20:
            r2 = r1
            goto L29
        L22:
            int r2 = r2.flags
            r2 = r2 & 129(0x81, float:1.81E-43)
            if (r2 == 0) goto L20
            r2 = r0
        L29:
            r3 = r2
            r2 = r4
            goto L2e
        L2c:
            r2 = 0
            goto L1a
        L2e:
            if (r4 == 0) goto L4c
            android.content.pm.Signature[] r4 = r2.signatures
            if (r4 == 0) goto L4c
            if (r3 == 0) goto L3d
            D0.l[] r4 = p013D0.AbstractC0143n.f221a
            D0.l r4 = m489g(r2, r4)
            goto L49
        L3d:
            D0.l[] r4 = p013D0.AbstractC0143n.f221a
            r4 = r4[r1]
            D0.l[] r4 = new p013D0.AbstractBinderC0141l[]{r4}
            D0.l r4 = m489g(r2, r4)
        L49:
            if (r4 == 0) goto L4c
            return r0
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p013D0.C0136g.m490i(android.content.pm.PackageInfo):boolean");
    }

    @Override // p001A0.InterfaceC0001a
    /* JADX INFO: renamed from: a */
    public long mo0a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p144o0.InterfaceC1907e
    public Object apply(Object obj) {
        return ((C1175k2) obj).m2393b();
    }

    @Override // p130k1.InterfaceC1716k
    /* JADX INFO: renamed from: b */
    public Object mo491b(String str, Provider provider) {
        switch (this.f212f) {
            case 14:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 15:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            default:
                return provider == null ? java.security.Signature.getInstance(str) : java.security.Signature.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m493e(C1427b c1427b) {
        Log.e("IN_APP_PURCHASE", "onBillingServiceDisconnected handler error: " + c1427b);
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        return new ExecutorC0812p(1, Executors.newSingleThreadExecutor());
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public void mo385h(C1024a c1024a, C0515c c0515c) {
        c0515c.mo1061b(null);
    }

    public C0136g() {
        this.f212f = 9;
        new C1892b();
        new C1895e();
    }

    public C0136g(RecyclerView recyclerView) {
        this.f212f = 8;
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: f */
    public void mo494f() {
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: c */
    public void mo492c(int i3, Serializable serializable) {
    }
}
