package D0;

import W0.p;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.SystemClock;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import b2.C0184a;
import com.google.android.gms.internal.play_billing.k2;
import i2.C0372b;
import java.io.Serializable;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import o.C0609b;
import o.C0612e;
import o0.InterfaceC0624e;
import t0.InterfaceC0686b;

/* JADX INFO: loaded from: classes.dex */
public final class g implements A0.a, R.e, b2.m, k1.k, InterfaceC0624e, InterfaceC0686b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static g f198g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f199f;

    public /* synthetic */ g(int i3) {
        this.f199f = i3;
    }

    public static final boolean d(R2.l lVar) {
        R2.l lVar2 = S2.c.f1666c;
        String strB = lVar.b();
        return !H2.l.i0(strB.length() - ".class".length(), 0, ".class".length(), strB, ".class", true);
    }

    public static final l g(PackageInfo packageInfo, l... lVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            m mVar = new m(packageInfo.signatures[0].toByteArray());
            for (int i3 = 0; i3 < lVarArr.length; i3++) {
                if (lVarArr[i3].equals(mVar)) {
                    return lVarArr[i3];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(android.content.pm.PackageInfo r4) {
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
            D0.l[] r4 = D0.n.f207a
            D0.l r4 = g(r2, r4)
            goto L49
        L3d:
            D0.l[] r4 = D0.n.f207a
            r4 = r4[r1]
            D0.l[] r4 = new D0.l[]{r4}
            D0.l r4 = g(r2, r4)
        L49:
            if (r4 == 0) goto L4c
            return r0
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.g.i(android.content.pm.PackageInfo):boolean");
    }

    @Override // A0.a
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // o0.InterfaceC0624e
    public Object apply(Object obj) {
        return ((k2) obj).b();
    }

    @Override // k1.k
    public Object b(String str, Provider provider) {
        switch (this.f199f) {
            case 14:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 15:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            default:
                return provider == null ? java.security.Signature.getInstance(str) : java.security.Signature.getInstance(str, provider);
        }
    }

    public void e(C0372b c0372b) {
        Log.e("IN_APP_PURCHASE", "onBillingServiceDisconnected handler error: " + c0372b);
    }

    @Override // o2.a
    public Object get() {
        return new p(1, Executors.newSingleThreadExecutor());
    }

    @Override // b2.m
    public void h(C0184a c0184a, M1.c cVar) {
        cVar.b(null);
    }

    public g() {
        this.f199f = 9;
        new C0609b();
        new C0612e();
    }

    public g(RecyclerView recyclerView) {
        this.f199f = 8;
    }

    @Override // R.e
    public void f() {
    }

    @Override // R.e
    public void c(int i3, Serializable serializable) {
    }
}
