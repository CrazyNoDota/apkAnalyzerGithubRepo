package a1;

import A2.h;
import C2.b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k1.o;
import k1.p;

/* JADX INFO: renamed from: a1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0121a implements X0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f2049b = new b(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f2050c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f2051a;

    static {
        boolean z3;
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f2050c = z3;
    }

    public C0121a(byte[] bArr) throws InvalidAlgorithmParameterException {
        p.a(bArr.length);
        this.f2051a = new SecretKeySpec(bArr, "AES");
    }

    public static AlgorithmParameterSpec c(byte[] bArr, int i3) throws GeneralSecurityException {
        if (f2050c) {
            return new GCMParameterSpec(128, bArr, 0, i3);
        }
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            return new IvParameterSpec(bArr, 0, i3);
        }
        throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
    }

    @Override // X0.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrA = o.a(12);
        System.arraycopy(bArrA, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArrA, bArrA.length);
        b bVar = f2049b;
        ((Cipher) bVar.get()).init(1, this.f2051a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) bVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(h.i(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // X0.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArr, 12);
        b bVar = f2049b;
        ((Cipher) bVar.get()).init(2, this.f2051a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        return ((Cipher) bVar.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
