package k1;

import i1.InterfaceC0363a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class n implements X0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0363a f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4537b;

    public n(InterfaceC0363a interfaceC0363a, int i3) throws InvalidAlgorithmParameterException {
        this.f4536a = interfaceC0363a;
        this.f4537b = i3;
        if (i3 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC0363a.a(new byte[0], i3);
    }

    @Override // X0.j
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // X0.j
    public final byte[] b(byte[] bArr) {
        return this.f4536a.a(bArr, this.f4537b);
    }
}
