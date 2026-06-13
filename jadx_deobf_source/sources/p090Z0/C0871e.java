package p090Z0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;
import p003A2.AbstractC0010h;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: Z0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0871e {

    /* JADX INFO: renamed from: a */
    public final AbstractC0870d f2144a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0870d f2145b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f2146c;

    public C0871e(byte[] bArr, int i3) throws GeneralSecurityException {
        this.f2146c = i3;
        if (!AbstractC0010h.m9d(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f2144a = m1607d(bArr, 1);
        this.f2145b = m1607d(bArr, 0);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m1604c(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining % 16;
        int i4 = (i3 == 0 ? iRemaining : (iRemaining + 16) - i3) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i4);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m1605a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            this.f2145b.m1583a(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(AbstractC0872a.m1652h(bArr4, m1604c(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            AbstractC0870d abstractC0870d = this.f2144a;
            abstractC0870d.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            abstractC0870d.m1588k(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1606b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        AbstractC0870d abstractC0870d = this.f2144a;
        abstractC0870d.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        abstractC0870d.m1588k(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        this.f2145b.m1583a(bArr, 0).get(bArr4);
        byte[] bArrM1652h = AbstractC0872a.m1652h(bArr4, m1604c(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM1652h);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0870d m1607d(byte[] bArr, int i3) {
        switch (this.f2146c) {
            case 0:
                return new C0869c(bArr, i3, 0);
            default:
                return new C0869c(bArr, i3, 1);
        }
    }
}
