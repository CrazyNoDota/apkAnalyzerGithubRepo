package p093a1;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p003A2.AbstractC0010h;
import p011C2.C0125b;
import p084X0.InterfaceC0817a;
import p130k1.AbstractC1720o;
import p130k1.AbstractC1721p;

/* JADX INFO: renamed from: a1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0874a implements InterfaceC0817a {

    /* JADX INFO: renamed from: b */
    public static final C0125b f2148b = new C0125b(2);

    /* JADX INFO: renamed from: c */
    public static final boolean f2149c;

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f2150a;

    static {
        boolean z3;
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f2149c = z3;
    }

    public C0874a(byte[] bArr) throws InvalidAlgorithmParameterException {
        AbstractC1721p.m3627a(bArr.length);
        this.f2150a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m1697c(byte[] bArr, int i3) throws GeneralSecurityException {
        if (f2149c) {
            return new GCMParameterSpec(128, bArr, 0, i3);
        }
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            return new IvParameterSpec(bArr, 0, i3);
        }
        throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM3626a = AbstractC1720o.m3626a(12);
        System.arraycopy(bArrM3626a, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM1697c = m1697c(bArrM3626a, bArrM3626a.length);
        C0125b c0125b = f2148b;
        ((Cipher) c0125b.get()).init(1, this.f2150a, algorithmParameterSpecM1697c);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) c0125b.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) c0125b.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(AbstractC0010h.m14i(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM1697c = m1697c(bArr, 12);
        C0125b c0125b = f2148b;
        ((Cipher) c0125b.get()).init(2, this.f2150a, algorithmParameterSpecM1697c);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) c0125b.get()).updateAAD(bArr2);
        }
        return ((Cipher) c0125b.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
