package p090Z0;

import android.os.Build;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Objects;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p003A2.AbstractC0010h;
import p011C2.C0125b;
import p108e1.AbstractC1343s;
import p130k1.AbstractC1721p;

/* JADX INFO: renamed from: Z0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0868b {

    /* JADX INFO: renamed from: c */
    public static final C0125b f2138c = new C0125b(1);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f2139a;

    /* JADX INFO: renamed from: b */
    public final boolean f2140b;

    public C0868b(byte[] bArr) throws GeneralSecurityException {
        if (!AbstractC0010h.m10e(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC1721p.m3627a(bArr.length);
        this.f2139a = new SecretKeySpec(bArr, "AES");
        this.f2140b = true;
    }

    /* JADX INFO: renamed from: a */
    public static AlgorithmParameterSpec m1570a(byte[] bArr) {
        int length = bArr.length;
        int i3 = AbstractC1343s.f3517a;
        Integer numValueOf = !Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT);
        return (numValueOf == null || numValueOf.intValue() > 19) ? new GCMParameterSpec(128, bArr, 0, length) : new IvParameterSpec(bArr, 0, length);
    }
}
