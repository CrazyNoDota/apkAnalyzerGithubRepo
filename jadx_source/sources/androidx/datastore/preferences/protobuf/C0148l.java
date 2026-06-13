package androidx.datastore.preferences.protobuf;

import a.AbstractC0119a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148l extends AbstractC0119a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f2498f = Logger.getLogger(C0148l.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f2499g = i0.e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f2500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2503d;
    public final OutputStream e;

    public C0148l(OutputStream outputStream, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i3, 20);
        this.f2501b = new byte[iMax];
        this.f2502c = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.e = outputStream;
    }

    public static int P0(int i3) {
        return f1(i3) + 1;
    }

    public static int Q0(int i3, C0143g c0143g) {
        int iF1 = f1(i3);
        int size = c0143g.size();
        return h1(size) + size + iF1;
    }

    public static int R0(int i3) {
        return f1(i3) + 8;
    }

    public static int S0(int i3, int i4) {
        return j1(i4) + f1(i3);
    }

    public static int T0(int i3) {
        return f1(i3) + 4;
    }

    public static int U0(int i3) {
        return f1(i3) + 8;
    }

    public static int V0(int i3) {
        return f1(i3) + 4;
    }

    public static int W0(int i3, AbstractC0137a abstractC0137a, V v3) {
        return abstractC0137a.a(v3) + (f1(i3) * 2);
    }

    public static int X0(int i3, int i4) {
        return j1(i4) + f1(i3);
    }

    public static int Y0(long j3, int i3) {
        return j1(j3) + f1(i3);
    }

    public static int Z0(int i3) {
        return f1(i3) + 4;
    }

    public static int a1(int i3) {
        return f1(i3) + 8;
    }

    public static int b1(int i3, int i4) {
        return h1((i4 >> 31) ^ (i4 << 1)) + f1(i3);
    }

    public static int c1(long j3, int i3) {
        return j1((j3 >> 63) ^ (j3 << 1)) + f1(i3);
    }

    public static int d1(String str, int i3) {
        return e1(str) + f1(i3);
    }

    public static int e1(String str) {
        int length;
        try {
            length = l0.a(str);
        } catch (k0 unused) {
            length = str.getBytes(AbstractC0159x.f2538a).length;
        }
        return h1(length) + length;
    }

    public static int f1(int i3) {
        return h1(i3 << 3);
    }

    public static int g1(int i3, int i4) {
        return h1(i4) + f1(i3);
    }

    public static int h1(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    public static int i1(long j3, int i3) {
        return j1(j3) + f1(i3);
    }

    public static int j1(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    public final void A1(int i3, int i4) {
        l1(20);
        M0(i3, 0);
        N0(i4);
    }

    @Override // a.AbstractC0119a
    public final void B0(byte[] bArr, int i3, int i4) throws IOException {
        n1(bArr, i3, i4);
    }

    public final void B1(int i3) {
        l1(5);
        N0(i3);
    }

    public final void C1(long j3, int i3) {
        l1(20);
        M0(i3, 0);
        O0(j3);
    }

    public final void D1(long j3) throws IOException {
        l1(10);
        O0(j3);
    }

    public final void K0(int i3) {
        int i4 = this.f2503d;
        int i5 = i4 + 1;
        this.f2503d = i5;
        byte[] bArr = this.f2501b;
        bArr[i4] = (byte) (i3 & 255);
        int i6 = i4 + 2;
        this.f2503d = i6;
        bArr[i5] = (byte) ((i3 >> 8) & 255);
        int i7 = i4 + 3;
        this.f2503d = i7;
        bArr[i6] = (byte) ((i3 >> 16) & 255);
        this.f2503d = i4 + 4;
        bArr[i7] = (byte) ((i3 >> 24) & 255);
    }

    public final void L0(long j3) {
        int i3 = this.f2503d;
        int i4 = i3 + 1;
        this.f2503d = i4;
        byte[] bArr = this.f2501b;
        bArr[i3] = (byte) (j3 & 255);
        int i5 = i3 + 2;
        this.f2503d = i5;
        bArr[i4] = (byte) ((j3 >> 8) & 255);
        int i6 = i3 + 3;
        this.f2503d = i6;
        bArr[i5] = (byte) ((j3 >> 16) & 255);
        int i7 = i3 + 4;
        this.f2503d = i7;
        bArr[i6] = (byte) (255 & (j3 >> 24));
        int i8 = i3 + 5;
        this.f2503d = i8;
        bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
        int i9 = i3 + 6;
        this.f2503d = i9;
        bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
        int i10 = i3 + 7;
        this.f2503d = i10;
        bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
        this.f2503d = i3 + 8;
        bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
    }

    public final void M0(int i3, int i4) {
        N0((i3 << 3) | i4);
    }

    public final void N0(int i3) {
        boolean z3 = f2499g;
        byte[] bArr = this.f2501b;
        if (z3) {
            while ((i3 & (-128)) != 0) {
                int i4 = this.f2503d;
                this.f2503d = i4 + 1;
                i0.j(bArr, i4, (byte) ((i3 | 128) & 255));
                i3 >>>= 7;
            }
            int i5 = this.f2503d;
            this.f2503d = i5 + 1;
            i0.j(bArr, i5, (byte) i3);
            return;
        }
        while ((i3 & (-128)) != 0) {
            int i6 = this.f2503d;
            this.f2503d = i6 + 1;
            bArr[i6] = (byte) ((i3 | 128) & 255);
            i3 >>>= 7;
        }
        int i7 = this.f2503d;
        this.f2503d = i7 + 1;
        bArr[i7] = (byte) i3;
    }

    public final void O0(long j3) {
        boolean z3 = f2499g;
        byte[] bArr = this.f2501b;
        if (z3) {
            while ((j3 & (-128)) != 0) {
                int i3 = this.f2503d;
                this.f2503d = i3 + 1;
                i0.j(bArr, i3, (byte) ((((int) j3) | 128) & 255));
                j3 >>>= 7;
            }
            int i4 = this.f2503d;
            this.f2503d = i4 + 1;
            i0.j(bArr, i4, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            int i5 = this.f2503d;
            this.f2503d = i5 + 1;
            bArr[i5] = (byte) ((((int) j3) | 128) & 255);
            j3 >>>= 7;
        }
        int i6 = this.f2503d;
        this.f2503d = i6 + 1;
        bArr[i6] = (byte) j3;
    }

    public final void k1() throws IOException {
        this.e.write(this.f2501b, 0, this.f2503d);
        this.f2503d = 0;
    }

    public final void l1(int i3) throws IOException {
        if (this.f2502c - this.f2503d < i3) {
            k1();
        }
    }

    public final void m1(byte b3) throws IOException {
        if (this.f2503d == this.f2502c) {
            k1();
        }
        int i3 = this.f2503d;
        this.f2503d = i3 + 1;
        this.f2501b[i3] = b3;
    }

    public final void n1(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f2503d;
        int i6 = this.f2502c;
        int i7 = i6 - i5;
        byte[] bArr2 = this.f2501b;
        if (i7 >= i4) {
            System.arraycopy(bArr, i3, bArr2, i5, i4);
            this.f2503d += i4;
            return;
        }
        System.arraycopy(bArr, i3, bArr2, i5, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f2503d = i6;
        k1();
        if (i9 > i6) {
            this.e.write(bArr, i8, i9);
        } else {
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            this.f2503d = i9;
        }
    }

    public final void o1(int i3, boolean z3) {
        l1(11);
        M0(i3, 0);
        byte b3 = z3 ? (byte) 1 : (byte) 0;
        int i4 = this.f2503d;
        this.f2503d = i4 + 1;
        this.f2501b[i4] = b3;
    }

    public final void p1(int i3, C0143g c0143g) {
        z1(i3, 2);
        q1(c0143g);
    }

    public final void q1(C0143g c0143g) {
        B1(c0143g.size());
        B0(c0143g.f2472g, c0143g.k(), c0143g.size());
    }

    public final void r1(int i3, int i4) {
        l1(14);
        M0(i3, 5);
        K0(i4);
    }

    public final void s1(int i3) throws IOException {
        l1(4);
        K0(i3);
    }

    public final void t1(long j3, int i3) {
        l1(18);
        M0(i3, 1);
        L0(j3);
    }

    public final void u1(long j3) throws IOException {
        l1(8);
        L0(j3);
    }

    public final void v1(int i3, int i4) {
        l1(20);
        M0(i3, 0);
        if (i4 >= 0) {
            N0(i4);
        } else {
            O0(i4);
        }
    }

    public final void w1(int i3) throws IOException {
        if (i3 >= 0) {
            B1(i3);
        } else {
            D1(i3);
        }
    }

    public final void x1(String str, int i3) throws IOException {
        z1(i3, 2);
        y1(str);
    }

    public final void y1(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iH1 = h1(length);
            int i3 = iH1 + length;
            int i4 = this.f2502c;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iA0 = l0.f2504a.a0(str, bArr, 0, length);
                B1(iA0);
                n1(bArr, 0, iA0);
                return;
            }
            if (i3 > i4 - this.f2503d) {
                k1();
            }
            int iH12 = h1(str.length());
            int i5 = this.f2503d;
            byte[] bArr2 = this.f2501b;
            try {
                if (iH12 == iH1) {
                    int i6 = i5 + iH12;
                    this.f2503d = i6;
                    int iA02 = l0.f2504a.a0(str, bArr2, i6, i4 - i6);
                    this.f2503d = i5;
                    N0((iA02 - i5) - iH12);
                    this.f2503d = iA02;
                } else {
                    int iA = l0.a(str);
                    N0(iA);
                    this.f2503d = l0.f2504a.a0(str, bArr2, this.f2503d, iA);
                }
            } catch (k0 e) {
                this.f2503d = i5;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new C0147k(e3);
            }
        } catch (k0 e4) {
            f2498f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e4);
            byte[] bytes = str.getBytes(AbstractC0159x.f2538a);
            try {
                B1(bytes.length);
                B0(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e5) {
                throw new C0147k(e5);
            }
        }
    }

    public final void z1(int i3, int i4) {
        B1((i3 << 3) | i4);
    }
}
