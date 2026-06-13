package p130k1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p003A2.AbstractC0010h;
import p011C2.C0125b;
import p084X0.InterfaceC0817a;

/* JADX INFO: renamed from: k1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1707b implements InterfaceC0817a {

    /* JADX INFO: renamed from: e */
    public static final C0125b f4725e = new C0125b(4);

    /* JADX INFO: renamed from: f */
    public static final C0125b f4726f = new C0125b(5);

    /* JADX INFO: renamed from: a */
    public final byte[] f4727a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4728b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f4729c;

    /* JADX INFO: renamed from: d */
    public final int f4730d;

    public C1707b(byte[] bArr, int i3) throws GeneralSecurityException {
        if (!AbstractC0010h.m9d(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i3 != 12 && i3 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f4730d = i3;
        AbstractC1721p.m3627a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f4729c = secretKeySpec;
        Cipher cipher = (Cipher) f4725e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM3620c = m3620c(cipher.doFinal(new byte[16]));
        this.f4727a = bArrM3620c;
        this.f4728b = m3620c(bArrM3620c);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m3620c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i3 = 0;
        while (i3 < 15) {
            int i4 = i3 + 1;
            bArr2[i3] = (byte) (((bArr[i3] << 1) ^ ((bArr[i4] & 255) >>> 7)) & 255);
            i3 = i4;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m3621e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            bArr3[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
        }
        return bArr3;
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i3 = this.f4730d;
        if (length > 2147483631 - i3) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i3 + 16];
        byte[] bArrM3626a = AbstractC1720o.m3626a(i3);
        System.arraycopy(bArrM3626a, 0, bArr3, 0, i3);
        Cipher cipher = (Cipher) f4725e.get();
        SecretKeySpec secretKeySpec = this.f4729c;
        cipher.init(1, secretKeySpec);
        byte[] bArrM3622d = m3622d(cipher, 0, bArrM3626a, 0, bArrM3626a.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM3622d2 = m3622d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = (Cipher) f4726f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrM3622d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f4730d);
        byte[] bArrM3622d3 = m3622d(cipher, 2, bArr3, this.f4730d, bArr.length);
        int length2 = bArr.length + i3;
        for (int i4 = 0; i4 < 16; i4++) {
            bArr3[length2 + i4] = (byte) ((bArrM3622d2[i4] ^ bArrM3622d[i4]) ^ bArrM3622d3[i4]);
        }
        return bArr3;
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i3 = this.f4730d;
        int i4 = (length - i3) - 16;
        if (i4 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = (Cipher) f4725e.get();
        SecretKeySpec secretKeySpec = this.f4729c;
        cipher.init(1, secretKeySpec);
        byte[] bArrM3622d = m3622d(cipher, 0, bArr, 0, this.f4730d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM3622d2 = m3622d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM3622d3 = m3622d(cipher, 2, bArr, this.f4730d, i4);
        int length2 = bArr.length - 16;
        byte b3 = 0;
        for (int i5 = 0; i5 < 16; i5++) {
            b3 = (byte) (b3 | (((bArr[length2 + i5] ^ bArrM3622d2[i5]) ^ bArrM3622d[i5]) ^ bArrM3622d3[i5]));
        }
        if (b3 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) f4726f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrM3622d));
        return cipher2.doFinal(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m3622d(Cipher cipher, int i3, byte[] bArr, int i4, int i5) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrCopyOf;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i3;
        byte[] bArr3 = this.f4727a;
        if (i5 == 0) {
            return cipher.doFinal(m3621e(bArr2, bArr3));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i6 = 0;
        while (i5 - i6 > 16) {
            for (int i7 = 0; i7 < 16; i7++) {
                bArrDoFinal[i7] = (byte) (bArrDoFinal[i7] ^ bArr[(i4 + i6) + i7]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i6 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i6 + i4, i4 + i5);
        if (bArrCopyOfRange.length == 16) {
            bArrCopyOf = m3621e(bArrCopyOfRange, bArr3);
        } else {
            bArrCopyOf = Arrays.copyOf(this.f4728b, 16);
            for (int i8 = 0; i8 < bArrCopyOfRange.length; i8++) {
                bArrCopyOf[i8] = (byte) (bArrCopyOf[i8] ^ bArrCopyOfRange[i8]);
            }
            bArrCopyOf[bArrCopyOfRange.length] = (byte) (bArrCopyOf[bArrCopyOfRange.length] ^ 128);
        }
        return cipher.doFinal(m3621e(bArrDoFinal, bArrCopyOf));
    }
}
