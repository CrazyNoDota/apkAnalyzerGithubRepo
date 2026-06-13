package k1;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: k1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0482a implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2.b f4509d = new C2.b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f4510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4512c;

    public C0482a(byte[] bArr, int i3) throws GeneralSecurityException {
        if (!A2.h.e(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        p.a(bArr.length);
        this.f4510a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f4509d.get()).getBlockSize();
        this.f4512c = blockSize;
        if (i3 < 12 || i3 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f4511b = i3;
    }

    public final void a(byte[] bArr, int i3, int i4, byte[] bArr2, int i5, byte[] bArr3, boolean z3) throws GeneralSecurityException {
        Cipher cipher = (Cipher) f4509d.get();
        byte[] bArr4 = new byte[this.f4512c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f4511b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f4510a;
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
