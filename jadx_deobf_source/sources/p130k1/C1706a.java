package p130k1;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p003A2.AbstractC0010h;
import p011C2.C0125b;

/* JADX INFO: renamed from: k1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1706a implements InterfaceC1717l {

    /* JADX INFO: renamed from: d */
    public static final C0125b f4721d = new C0125b(3);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f4722a;

    /* JADX INFO: renamed from: b */
    public final int f4723b;

    /* JADX INFO: renamed from: c */
    public final int f4724c;

    public C1706a(byte[] bArr, int i3) throws GeneralSecurityException {
        if (!AbstractC0010h.m10e(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC1721p.m3627a(bArr.length);
        this.f4722a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f4721d.get()).getBlockSize();
        this.f4724c = blockSize;
        if (i3 < 12 || i3 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f4723b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m3619a(byte[] bArr, int i3, int i4, byte[] bArr2, int i5, byte[] bArr3, boolean z3) throws GeneralSecurityException {
        Cipher cipher = (Cipher) f4721d.get();
        byte[] bArr4 = new byte[this.f4724c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f4723b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f4722a;
        if (z3) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i3, i4, bArr2, i5) != i4) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
