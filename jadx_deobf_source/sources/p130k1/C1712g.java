package p130k1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p003A2.AbstractC0010h;
import p074T2.AbstractC0776a;
import p084X0.InterfaceC0817a;
import p084X0.InterfaceC0826j;

/* JADX INFO: renamed from: k1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1712g implements InterfaceC0817a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1717l f4741a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0826j f4742b;

    /* JADX INFO: renamed from: c */
    public final int f4743c;

    public C1712g(InterfaceC1717l interfaceC1717l, InterfaceC0826j interfaceC0826j, int i3) {
        this.f4741a = interfaceC1717l;
        this.f4742b = interfaceC0826j;
        this.f4743c = i3;
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        C1706a c1706a = (C1706a) this.f4741a;
        c1706a.getClass();
        int length = bArr.length;
        int i3 = c1706a.f4723b;
        int i4 = Integer.MAX_VALUE - i3;
        if (length > i4) {
            throw new GeneralSecurityException(AbstractC0010h.m15j("plaintext length can not exceed ", i4));
        }
        byte[] bArr3 = new byte[bArr.length + i3];
        byte[] bArrM3626a = AbstractC1720o.m3626a(i3);
        System.arraycopy(bArrM3626a, 0, bArr3, 0, i3);
        c1706a.m3619a(bArr, 0, bArr.length, bArr3, c1706a.f4723b, bArrM3626a, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return AbstractC0776a.m1441h(bArr3, this.f4742b.mo1529b(AbstractC0776a.m1441h(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i3 = this.f4743c;
        if (length < i3) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i3);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i3, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f4742b.mo1528a(bArrCopyOfRange2, AbstractC0776a.m1441h(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        C1706a c1706a = (C1706a) this.f4741a;
        c1706a.getClass();
        int length2 = bArrCopyOfRange.length;
        int i4 = c1706a.f4723b;
        if (length2 < i4) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr3 = new byte[i4];
        System.arraycopy(bArrCopyOfRange, 0, bArr3, 0, i4);
        int length3 = bArrCopyOfRange.length;
        int i5 = c1706a.f4723b;
        byte[] bArr4 = new byte[length3 - i5];
        c1706a.m3619a(bArrCopyOfRange, i5, bArrCopyOfRange.length - i5, bArr4, 0, bArr3, false);
        return bArr4;
    }
}
