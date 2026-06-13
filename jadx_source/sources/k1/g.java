package k1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements X0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X0.j f4528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4529c;

    public g(l lVar, X0.j jVar, int i3) {
        this.f4527a = lVar;
        this.f4528b = jVar;
        this.f4529c = i3;
    }

    @Override // X0.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        C0482a c0482a = (C0482a) this.f4527a;
        c0482a.getClass();
        int length = bArr.length;
        int i3 = c0482a.f4511b;
        int i4 = Integer.MAX_VALUE - i3;
        if (length > i4) {
            throw new GeneralSecurityException(A2.h.j("plaintext length can not exceed ", i4));
        }
        byte[] bArr3 = new byte[bArr.length + i3];
        byte[] bArrA = o.a(i3);
        System.arraycopy(bArrA, 0, bArr3, 0, i3);
        c0482a.a(bArr, 0, bArr.length, bArr3, c0482a.f4511b, bArrA, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return T2.a.h(bArr3, this.f4528b.b(T2.a.h(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // X0.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i3 = this.f4529c;
        if (length < i3) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i3);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i3, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f4528b.a(bArrCopyOfRange2, T2.a.h(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        C0482a c0482a = (C0482a) this.f4527a;
        c0482a.getClass();
        int length2 = bArrCopyOfRange.length;
        int i4 = c0482a.f4511b;
        if (length2 < i4) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr3 = new byte[i4];
        System.arraycopy(bArrCopyOfRange, 0, bArr3, 0, i4);
        int length3 = bArrCopyOfRange.length;
        int i5 = c0482a.f4511b;
        byte[] bArr4 = new byte[length3 - i5];
        c0482a.a(bArrCopyOfRange, i5, bArrCopyOfRange.length - i5, bArr4, 0, bArr3, false);
        return bArr4;
    }
}
