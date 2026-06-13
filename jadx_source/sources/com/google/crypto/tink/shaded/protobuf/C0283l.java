package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0147k;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0283l extends M0.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Logger f3222j = Logger.getLogger(C0283l.class.getName());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f3223k = o0.e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L f3224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f3225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3227i;

    public C0283l(byte[] bArr, int i3) {
        if (((bArr.length - i3) | i3) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i3)));
        }
        this.f3225g = bArr;
        this.f3227i = 0;
        this.f3226h = i3;
    }

    public static int N(int i3) {
        return f0(i3) + 1;
    }

    public static int O(int i3, AbstractC0280i abstractC0280i) {
        return P(abstractC0280i) + f0(i3);
    }

    public static int P(AbstractC0280i abstractC0280i) {
        int size = abstractC0280i.size();
        return h0(size) + size;
    }

    public static int Q(int i3) {
        return f0(i3) + 8;
    }

    public static int R(int i3, int i4) {
        return X(i4) + f0(i3);
    }

    public static int S(int i3) {
        return f0(i3) + 4;
    }

    public static int T(int i3) {
        return f0(i3) + 8;
    }

    public static int U(int i3) {
        return f0(i3) + 4;
    }

    public static int V(int i3, AbstractC0272a abstractC0272a, c0 c0Var) {
        return abstractC0272a.b(c0Var) + (f0(i3) * 2);
    }

    public static int W(int i3, int i4) {
        return X(i4) + f0(i3);
    }

    public static int X(int i3) {
        if (i3 >= 0) {
            return h0(i3);
        }
        return 10;
    }

    public static int Y(long j3, int i3) {
        return j0(j3) + f0(i3);
    }

    public static int Z(int i3) {
        return f0(i3) + 4;
    }

    public static int a0(int i3) {
        return f0(i3) + 8;
    }

    public static int b0(int i3, int i4) {
        return h0((i4 >> 31) ^ (i4 << 1)) + f0(i3);
    }

    public static int c0(long j3, int i3) {
        return j0((j3 >> 63) ^ (j3 << 1)) + f0(i3);
    }

    public static int d0(String str, int i3) {
        return e0(str) + f0(i3);
    }

    public static int e0(String str) {
        int length;
        try {
            length = r0.b(str);
        } catch (q0 unused) {
            length = str.getBytes(A.f3128a).length;
        }
        return h0(length) + length;
    }

    public static int f0(int i3) {
        return h0(i3 << 3);
    }

    public static int g0(int i3, int i4) {
        return h0(i4) + f0(i3);
    }

    public static int h0(int i3) {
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

    public static int i0(long j3, int i3) {
        return j0(j3) + f0(i3);
    }

    public static int j0(long j3) {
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

    public final void k0(byte b3) throws C0147k {
        try {
            byte[] bArr = this.f3225g;
            int i3 = this.f3227i;
            this.f3227i = i3 + 1;
            bArr[i3] = b3;
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), 1), e);
        }
    }

    public final void l0(byte[] bArr, int i3, int i4) throws C0147k {
        try {
            System.arraycopy(bArr, i3, this.f3225g, this.f3227i, i4);
            this.f3227i += i4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), Integer.valueOf(i4)), e);
        }
    }

    public final void m0(int i3, int i4) throws C0147k {
        r0(i3, 5);
        n0(i4);
    }

    public final void n0(int i3) throws C0147k {
        try {
            byte[] bArr = this.f3225g;
            int i4 = this.f3227i;
            int i5 = i4 + 1;
            this.f3227i = i5;
            bArr[i4] = (byte) (i3 & 255);
            int i6 = i4 + 2;
            this.f3227i = i6;
            bArr[i5] = (byte) ((i3 >> 8) & 255);
            int i7 = i4 + 3;
            this.f3227i = i7;
            bArr[i6] = (byte) ((i3 >> 16) & 255);
            this.f3227i = i4 + 4;
            bArr[i7] = (byte) ((i3 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), 1), e);
        }
    }

    public final void o0(long j3, int i3) throws C0147k {
        r0(i3, 1);
        p0(j3);
    }

    public final void p0(long j3) throws C0147k {
        try {
            byte[] bArr = this.f3225g;
            int i3 = this.f3227i;
            int i4 = i3 + 1;
            this.f3227i = i4;
            bArr[i3] = (byte) (((int) j3) & 255);
            int i5 = i3 + 2;
            this.f3227i = i5;
            bArr[i4] = (byte) (((int) (j3 >> 8)) & 255);
            int i6 = i3 + 3;
            this.f3227i = i6;
            bArr[i5] = (byte) (((int) (j3 >> 16)) & 255);
            int i7 = i3 + 4;
            this.f3227i = i7;
            bArr[i6] = (byte) (((int) (j3 >> 24)) & 255);
            int i8 = i3 + 5;
            this.f3227i = i8;
            bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
            int i9 = i3 + 6;
            this.f3227i = i9;
            bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
            int i10 = i3 + 7;
            this.f3227i = i10;
            bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
            this.f3227i = i3 + 8;
            bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), 1), e);
        }
    }

    public final void q0(int i3) throws C0147k {
        if (i3 >= 0) {
            s0(i3);
        } else {
            u0(i3);
        }
    }

    public final void r0(int i3, int i4) throws C0147k {
        s0((i3 << 3) | i4);
    }

    public final void s0(int i3) throws C0147k {
        while (true) {
            int i4 = i3 & (-128);
            byte[] bArr = this.f3225g;
            if (i4 == 0) {
                int i5 = this.f3227i;
                this.f3227i = i5 + 1;
                bArr[i5] = (byte) i3;
                return;
            } else {
                try {
                    int i6 = this.f3227i;
                    this.f3227i = i6 + 1;
                    bArr[i6] = (byte) ((i3 & 127) | 128);
                    i3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), 1), e);
                }
            }
            throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(this.f3226h), 1), e);
        }
    }

    public final void t0(long j3, int i3) throws C0147k {
        r0(i3, 0);
        u0(j3);
    }

    public final void u0(long j3) throws C0147k {
        byte[] bArr = this.f3225g;
        boolean z3 = f3223k;
        int i3 = this.f3226h;
        if (z3 && i3 - this.f3227i >= 10) {
            while ((j3 & (-128)) != 0) {
                int i4 = this.f3227i;
                this.f3227i = i4 + 1;
                o0.o(bArr, i4, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            int i5 = this.f3227i;
            this.f3227i = i5 + 1;
            o0.o(bArr, i5, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            try {
                int i6 = this.f3227i;
                this.f3227i = i6 + 1;
                bArr[i6] = (byte) ((((int) j3) & 127) | 128);
                j3 >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C0147k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3227i), Integer.valueOf(i3), 1), e);
            }
        }
        int i7 = this.f3227i;
        this.f3227i = i7 + 1;
        bArr[i7] = (byte) j3;
    }
}
