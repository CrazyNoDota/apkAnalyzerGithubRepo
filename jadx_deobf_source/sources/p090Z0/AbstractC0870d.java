package p090Z0;

import androidx.datastore.preferences.protobuf.C0930g;
import androidx.datastore.preferences.protobuf.C0961z;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1277j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: Z0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0870d {

    /* JADX INFO: renamed from: a */
    public int f2142a;

    /* JADX INFO: renamed from: b */
    public Object f2143b;

    /* JADX INFO: renamed from: d */
    public static int m1573d(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    /* JADX INFO: renamed from: e */
    public static long m1574e(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    /* JADX INFO: renamed from: h */
    public static C1277j m1575h(byte[] bArr, int i3, int i4, boolean z3) {
        C1277j c1277j = new C1277j(bArr, i3, i4, z3);
        try {
            c1277j.mo1589l(i4);
            return c1277j;
        } catch (C1236C e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo1576A();

    /* JADX INFO: renamed from: B */
    public abstract String mo1577B();

    /* JADX INFO: renamed from: C */
    public abstract int mo1578C();

    /* JADX INFO: renamed from: D */
    public abstract int mo1579D();

    /* JADX INFO: renamed from: E */
    public abstract long mo1580E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo1581F(int i3);

    /* JADX INFO: renamed from: G */
    public void m1582G() {
        int iMo1578C;
        do {
            iMo1578C = mo1578C();
            if (iMo1578C == 0) {
                return;
            }
            int i3 = this.f2142a;
            if (i3 >= 100) {
                throw new C0961z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f2142a = i3 + 1;
            this.f2142a--;
        } while (mo1581F(iMo1578C));
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m1583a(byte[] bArr, int i3) {
        int[] iArrMo1571c = mo1571c(AbstractC0867a.m1569c(bArr), i3);
        int[] iArr = (int[]) iArrMo1571c.clone();
        AbstractC0867a.m1568b(iArr);
        for (int i4 = 0; i4 < iArrMo1571c.length; i4++) {
            iArrMo1571c[i4] = iArrMo1571c[i4] + iArr[i4];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo1571c, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1584b(int i3);

    /* JADX INFO: renamed from: c */
    public abstract int[] mo1571c(int[] iArr, int i3);

    /* JADX INFO: renamed from: f */
    public abstract int mo1585f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo1586g();

    /* JADX INFO: renamed from: i */
    public abstract int mo1572i();

    /* JADX INFO: renamed from: j */
    public abstract void mo1587j(int i3);

    /* JADX INFO: renamed from: k */
    public void m1588k(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo1572i()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo1572i());
        }
        int iRemaining = byteBuffer2.remaining();
        int i3 = iRemaining / 64;
        int i4 = i3 + 1;
        for (int i5 = 0; i5 < i4; i5++) {
            ByteBuffer byteBufferM1583a = m1583a(bArr, this.f2142a + i5);
            if (i5 == i3) {
                AbstractC0776a.m1430Z(byteBuffer, byteBuffer2, byteBufferM1583a, iRemaining % 64);
            } else {
                AbstractC0776a.m1430Z(byteBuffer, byteBuffer2, byteBufferM1583a, 64);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo1589l(int i3);

    /* JADX INFO: renamed from: m */
    public abstract boolean mo1590m();

    /* JADX INFO: renamed from: n */
    public abstract C0930g mo1591n();

    /* JADX INFO: renamed from: o */
    public abstract C1273h mo1592o();

    /* JADX INFO: renamed from: p */
    public abstract double mo1593p();

    /* JADX INFO: renamed from: q */
    public abstract int mo1594q();

    /* JADX INFO: renamed from: r */
    public abstract int mo1595r();

    /* JADX INFO: renamed from: s */
    public abstract long mo1596s();

    /* JADX INFO: renamed from: t */
    public abstract float mo1597t();

    /* JADX INFO: renamed from: u */
    public abstract int mo1598u();

    /* JADX INFO: renamed from: v */
    public abstract long mo1599v();

    /* JADX INFO: renamed from: w */
    public abstract int mo1600w();

    /* JADX INFO: renamed from: x */
    public abstract long mo1601x();

    /* JADX INFO: renamed from: y */
    public abstract int mo1602y();

    /* JADX INFO: renamed from: z */
    public abstract long mo1603z();
}
