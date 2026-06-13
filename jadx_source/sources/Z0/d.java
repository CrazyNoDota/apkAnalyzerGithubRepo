package Z0;

import androidx.datastore.preferences.protobuf.C0143g;
import androidx.datastore.preferences.protobuf.C0161z;
import com.google.crypto.tink.shaded.protobuf.C;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0281j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2044b;

    public static int d(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public static long e(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    public static C0281j h(byte[] bArr, int i3, int i4, boolean z3) {
        C0281j c0281j = new C0281j(bArr, i3, i4, z3);
        try {
            c0281j.l(i4);
            return c0281j;
        } catch (C e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i3);

    public void G() {
        int iC;
        do {
            iC = C();
            if (iC == 0) {
                return;
            }
            int i3 = this.f2043a;
            if (i3 >= 100) {
                throw new C0161z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f2043a = i3 + 1;
            this.f2043a--;
        } while (F(iC));
    }

    public ByteBuffer a(byte[] bArr, int i3) {
        int[] iArrC = c(a.c(bArr), i3);
        int[] iArr = (int[]) iArrC.clone();
        a.b(iArr);
        for (int i4 = 0; i4 < iArrC.length; i4++) {
            iArrC[i4] = iArrC[i4] + iArr[i4];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrC, 0, 16);
        return byteBufferOrder;
    }

    public abstract void b(int i3);

    public abstract int[] c(int[] iArr, int i3);

    public abstract int f();

    public abstract boolean g();

    public abstract int i();

    public abstract void j(int i3);

    public void k(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != i()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + i());
        }
        int iRemaining = byteBuffer2.remaining();
        int i3 = iRemaining / 64;
        int i4 = i3 + 1;
        for (int i5 = 0; i5 < i4; i5++) {
            ByteBuffer byteBufferA = a(bArr, this.f2043a + i5);
            if (i5 == i3) {
                T2.a.Z(byteBuffer, byteBuffer2, byteBufferA, iRemaining % 64);
            } else {
                T2.a.Z(byteBuffer, byteBuffer2, byteBufferA, 64);
            }
        }
    }

    public abstract int l(int i3);

    public abstract boolean m();

    public abstract C0143g n();

    public abstract C0279h o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();
}
