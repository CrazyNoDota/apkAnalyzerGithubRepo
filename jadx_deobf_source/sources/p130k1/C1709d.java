package p130k1;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p003A2.AbstractC0010h;
import p009C0.C0098d;
import p074T2.AbstractC0776a;
import p084X0.InterfaceC0819c;

/* JADX INFO: renamed from: k1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1709d implements InterfaceC0819c {

    /* JADX INFO: renamed from: c */
    public static final List f4733c = Arrays.asList(64);

    /* JADX INFO: renamed from: d */
    public static final byte[] f4734d = new byte[16];

    /* JADX INFO: renamed from: e */
    public static final byte[] f4735e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a */
    public final C0098d f4736a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4737b;

    public C1709d(byte[] bArr) throws GeneralSecurityException {
        if (!AbstractC0010h.m9d(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f4733c.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f4737b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f4736a = new C0098d(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // p084X0.InterfaceC0819c
    /* JADX INFO: renamed from: a */
    public final byte[] mo1517a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/CTR/NoPadding");
        byte[] bArrM3623c = m3623c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM3623c.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(1, new SecretKeySpec(this.f4737b, "AES"), new IvParameterSpec(bArr3));
        return AbstractC0776a.m1441h(bArrM3623c, cipher.doFinal(bArr));
    }

    @Override // p084X0.InterfaceC0819c
    /* JADX INFO: renamed from: b */
    public final byte[] mo1518b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(2, new SecretKeySpec(this.f4737b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
            bArrDoFinal = new byte[0];
        }
        if (MessageDigest.isEqual(bArrCopyOfRange, m3623c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m3623c(byte[]... bArr) throws GeneralSecurityException {
        byte[] bArrM1434b0;
        int length = bArr.length;
        C0098d c0098d = this.f4736a;
        if (length == 0) {
            return c0098d.mo426a(f4735e, 16);
        }
        byte[] bArrMo426a = c0098d.mo426a(f4734d, 16);
        for (int i3 = 0; i3 < bArr.length - 1; i3++) {
            byte[] bArr2 = bArr[i3];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo426a = AbstractC0776a.m1434b0(AbstractC0776a.m1449p(bArrMo426a), c0098d.mo426a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < bArrMo426a.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - bArrMo426a.length;
            bArrM1434b0 = Arrays.copyOf(bArr3, bArr3.length);
            for (int i4 = 0; i4 < bArrMo426a.length; i4++) {
                int i5 = length2 + i4;
                bArrM1434b0[i5] = (byte) (bArrM1434b0[i5] ^ bArrMo426a[i4]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr3, 16);
            bArrCopyOf[bArr3.length] = -128;
            bArrM1434b0 = AbstractC0776a.m1434b0(bArrCopyOf, AbstractC0776a.m1449p(bArrMo426a));
        }
        return c0098d.mo426a(bArrM1434b0, 16);
    }
}
