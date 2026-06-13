package p130k1;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import p084X0.InterfaceC0826j;
import p122i1.InterfaceC1418a;

/* JADX INFO: renamed from: k1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1719n implements InterfaceC0826j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1418a f4750a;

    /* JADX INFO: renamed from: b */
    public final int f4751b;

    public C1719n(InterfaceC1418a interfaceC1418a, int i3) throws InvalidAlgorithmParameterException {
        this.f4750a = interfaceC1418a;
        this.f4751b = i3;
        if (i3 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC1418a.mo426a(new byte[0], i3);
    }

    @Override // p084X0.InterfaceC0826j
    /* JADX INFO: renamed from: a */
    public final void mo1528a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(mo1529b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p084X0.InterfaceC0826j
    /* JADX INFO: renamed from: b */
    public final byte[] mo1529b(byte[] bArr) {
        return this.f4750a.mo426a(bArr, this.f4751b);
    }
}
