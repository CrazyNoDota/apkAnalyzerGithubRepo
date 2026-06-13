package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0938k;
import java.util.logging.Logger;
import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1281l extends AbstractC0511a {

    /* JADX INFO: renamed from: j */
    public static final Logger f3368j = Logger.getLogger(C1281l.class.getName());

    /* JADX INFO: renamed from: k */
    public static final boolean f3369k = AbstractC1288o0.f3383e;

    /* JADX INFO: renamed from: f */
    public C1245L f3370f;

    /* JADX INFO: renamed from: g */
    public final byte[] f3371g;

    /* JADX INFO: renamed from: h */
    public final int f3372h;

    /* JADX INFO: renamed from: i */
    public int f3373i;

    public C1281l(byte[] bArr, int i3) {
        if (((bArr.length - i3) | i3) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i3)));
        }
        this.f3371g = bArr;
        this.f3373i = 0;
        this.f3372h = i3;
    }

    /* JADX INFO: renamed from: N */
    public static int m2830N(int i3) {
        return m2848f0(i3) + 1;
    }

    /* JADX INFO: renamed from: O */
    public static int m2831O(int i3, AbstractC1275i abstractC1275i) {
        return m2832P(abstractC1275i) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: P */
    public static int m2832P(AbstractC1275i abstractC1275i) {
        int size = abstractC1275i.size();
        return m2850h0(size) + size;
    }

    /* JADX INFO: renamed from: Q */
    public static int m2833Q(int i3) {
        return m2848f0(i3) + 8;
    }

    /* JADX INFO: renamed from: R */
    public static int m2834R(int i3, int i4) {
        return m2840X(i4) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: S */
    public static int m2835S(int i3) {
        return m2848f0(i3) + 4;
    }

    /* JADX INFO: renamed from: T */
    public static int m2836T(int i3) {
        return m2848f0(i3) + 8;
    }

    /* JADX INFO: renamed from: U */
    public static int m2837U(int i3) {
        return m2848f0(i3) + 4;
    }

    /* JADX INFO: renamed from: V */
    public static int m2838V(int i3, AbstractC1259a abstractC1259a, InterfaceC1264c0 interfaceC1264c0) {
        return abstractC1259a.mo2735b(interfaceC1264c0) + (m2848f0(i3) * 2);
    }

    /* JADX INFO: renamed from: W */
    public static int m2839W(int i3, int i4) {
        return m2840X(i4) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: X */
    public static int m2840X(int i3) {
        if (i3 >= 0) {
            return m2850h0(i3);
        }
        return 10;
    }

    /* JADX INFO: renamed from: Y */
    public static int m2841Y(long j3, int i3) {
        return m2852j0(j3) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: Z */
    public static int m2842Z(int i3) {
        return m2848f0(i3) + 4;
    }

    /* JADX INFO: renamed from: a0 */
    public static int m2843a0(int i3) {
        return m2848f0(i3) + 8;
    }

    /* JADX INFO: renamed from: b0 */
    public static int m2844b0(int i3, int i4) {
        return m2850h0((i4 >> 31) ^ (i4 << 1)) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: c0 */
    public static int m2845c0(long j3, int i3) {
        return m2852j0((j3 >> 63) ^ (j3 << 1)) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: d0 */
    public static int m2846d0(String str, int i3) {
        return m2847e0(str) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: e0 */
    public static int m2847e0(String str) {
        int length;
        try {
            length = AbstractC1294r0.m2910b(str);
        } catch (C1292q0 unused) {
            length = str.getBytes(AbstractC1234A.f3270a).length;
        }
        return m2850h0(length) + length;
    }

    /* JADX INFO: renamed from: f0 */
    public static int m2848f0(int i3) {
        return m2850h0(i3 << 3);
    }

    /* JADX INFO: renamed from: g0 */
    public static int m2849g0(int i3, int i4) {
        return m2850h0(i4) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: h0 */
    public static int m2850h0(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: i0 */
    public static int m2851i0(long j3, int i3) {
        return m2852j0(j3) + m2848f0(i3);
    }

    /* JADX INFO: renamed from: j0 */
    public static int m2852j0(long j3) {
        int i3;
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (j3 < 0) {
            return 10;
        }
        if (((-34359738368L) & j3) != 0) {
            j3 >>>= 28;
            i3 = 6;
        } else {
            i3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            i3 += 2;
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? i3 + 1 : i3;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m2853k0(byte b3) throws C0938k {
        try {
            byte[] bArr = this.f3371g;
            int i3 = this.f3373i;
            this.f3373i = i3 + 1;
            bArr[i3] = b3;
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), 1), e);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m2854l0(byte[] bArr, int i3, int i4) throws C0938k {
        try {
            System.arraycopy(bArr, i3, this.f3371g, this.f3373i, i4);
            this.f3373i += i4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), Integer.valueOf(i4)), e);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m2855m0(int i3, int i4) throws C0938k {
        m2860r0(i3, 5);
        m2856n0(i4);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m2856n0(int i3) throws C0938k {
        try {
            byte[] bArr = this.f3371g;
            int i4 = this.f3373i;
            int i5 = i4 + 1;
            this.f3373i = i5;
            bArr[i4] = (byte) (i3 & 255);
            int i6 = i4 + 2;
            this.f3373i = i6;
            bArr[i5] = (byte) ((i3 >> 8) & 255);
            int i7 = i4 + 3;
            this.f3373i = i7;
            bArr[i6] = (byte) ((i3 >> 16) & 255);
            this.f3373i = i4 + 4;
            bArr[i7] = (byte) ((i3 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), 1), e);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m2857o0(long j3, int i3) throws C0938k {
        m2860r0(i3, 1);
        m2858p0(j3);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m2858p0(long j3) throws C0938k {
        try {
            byte[] bArr = this.f3371g;
            int i3 = this.f3373i;
            int i4 = i3 + 1;
            this.f3373i = i4;
            bArr[i3] = (byte) (((int) j3) & 255);
            int i5 = i3 + 2;
            this.f3373i = i5;
            bArr[i4] = (byte) (((int) (j3 >> 8)) & 255);
            int i6 = i3 + 3;
            this.f3373i = i6;
            bArr[i5] = (byte) (((int) (j3 >> 16)) & 255);
            int i7 = i3 + 4;
            this.f3373i = i7;
            bArr[i6] = (byte) (((int) (j3 >> 24)) & 255);
            int i8 = i3 + 5;
            this.f3373i = i8;
            bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
            int i9 = i3 + 6;
            this.f3373i = i9;
            bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
            int i10 = i3 + 7;
            this.f3373i = i10;
            bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
            this.f3373i = i3 + 8;
            bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), 1), e);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m2859q0(int i3) throws C0938k {
        if (i3 >= 0) {
            m2861s0(i3);
        } else {
            m2863u0(i3);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m2860r0(int i3, int i4) throws C0938k {
        m2861s0((i3 << 3) | i4);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m2861s0(int i3) throws C0938k {
        while (true) {
            int i4 = i3 & (-128);
            byte[] bArr = this.f3371g;
            if (i4 == 0) {
                int i5 = this.f3373i;
                this.f3373i = i5 + 1;
                bArr[i5] = (byte) i3;
                return;
            } else {
                try {
                    int i6 = this.f3373i;
                    this.f3373i = i6 + 1;
                    bArr[i6] = (byte) ((i3 & 127) | 128);
                    i3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), 1), e);
                }
            }
            throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(this.f3372h), 1), e);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m2862t0(long j3, int i3) throws C0938k {
        m2860r0(i3, 0);
        m2863u0(j3);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m2863u0(long j3) throws C0938k {
        byte[] bArr = this.f3371g;
        boolean z3 = f3369k;
        int i3 = this.f3372h;
        if (z3 && i3 - this.f3373i >= 10) {
            while ((j3 & (-128)) != 0) {
                int i4 = this.f3373i;
                this.f3373i = i4 + 1;
                AbstractC1288o0.m2899o(bArr, i4, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            int i5 = this.f3373i;
            this.f3373i = i5 + 1;
            AbstractC1288o0.m2899o(bArr, i5, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            try {
                int i6 = this.f3373i;
                this.f3373i = i6 + 1;
                bArr[i6] = (byte) ((((int) j3) & 127) | 128);
                j3 >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C0938k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3373i), Integer.valueOf(i3), 1), e);
            }
        }
        int i7 = this.f3373i;
        this.f3373i = i7 + 1;
        bArr[i7] = (byte) j3;
    }
}
