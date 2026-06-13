package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0940l extends AbstractC0872a {

    /* JADX INFO: renamed from: f */
    public static final Logger f2622f = Logger.getLogger(C0940l.class.getName());

    /* JADX INFO: renamed from: g */
    public static final boolean f2623g = AbstractC0935i0.f2613e;

    /* JADX INFO: renamed from: a */
    public C0897E f2624a;

    /* JADX INFO: renamed from: b */
    public final byte[] f2625b;

    /* JADX INFO: renamed from: c */
    public final int f2626c;

    /* JADX INFO: renamed from: d */
    public int f2627d;

    /* JADX INFO: renamed from: e */
    public final OutputStream f2628e;

    public C0940l(OutputStream outputStream, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i3, 20);
        this.f2625b = new byte[iMax];
        this.f2626c = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f2628e = outputStream;
    }

    /* JADX INFO: renamed from: P0 */
    public static int m2044P0(int i3) {
        return m2060f1(i3) + 1;
    }

    /* JADX INFO: renamed from: Q0 */
    public static int m2045Q0(int i3, C0930g c0930g) {
        int iM2060f1 = m2060f1(i3);
        int size = c0930g.size();
        return m2062h1(size) + size + iM2060f1;
    }

    /* JADX INFO: renamed from: R0 */
    public static int m2046R0(int i3) {
        return m2060f1(i3) + 8;
    }

    /* JADX INFO: renamed from: S0 */
    public static int m2047S0(int i3, int i4) {
        return m2064j1(i4) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: T0 */
    public static int m2048T0(int i3) {
        return m2060f1(i3) + 4;
    }

    /* JADX INFO: renamed from: U0 */
    public static int m2049U0(int i3) {
        return m2060f1(i3) + 8;
    }

    /* JADX INFO: renamed from: V0 */
    public static int m2050V0(int i3) {
        return m2060f1(i3) + 4;
    }

    /* JADX INFO: renamed from: W0 */
    public static int m2051W0(int i3, AbstractC0918a abstractC0918a, InterfaceC0913V interfaceC0913V) {
        return abstractC0918a.mo1929a(interfaceC0913V) + (m2060f1(i3) * 2);
    }

    /* JADX INFO: renamed from: X0 */
    public static int m2052X0(int i3, int i4) {
        return m2064j1(i4) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: Y0 */
    public static int m2053Y0(long j3, int i3) {
        return m2064j1(j3) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: Z0 */
    public static int m2054Z0(int i3) {
        return m2060f1(i3) + 4;
    }

    /* JADX INFO: renamed from: a1 */
    public static int m2055a1(int i3) {
        return m2060f1(i3) + 8;
    }

    /* JADX INFO: renamed from: b1 */
    public static int m2056b1(int i3, int i4) {
        return m2062h1((i4 >> 31) ^ (i4 << 1)) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: c1 */
    public static int m2057c1(long j3, int i3) {
        return m2064j1((j3 >> 63) ^ (j3 << 1)) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: d1 */
    public static int m2058d1(String str, int i3) {
        return m2059e1(str) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: e1 */
    public static int m2059e1(String str) {
        int length;
        try {
            length = AbstractC0941l0.m2090a(str);
        } catch (C0939k0 unused) {
            length = str.getBytes(AbstractC0959x.f2663a).length;
        }
        return m2062h1(length) + length;
    }

    /* JADX INFO: renamed from: f1 */
    public static int m2060f1(int i3) {
        return m2062h1(i3 << 3);
    }

    /* JADX INFO: renamed from: g1 */
    public static int m2061g1(int i3, int i4) {
        return m2062h1(i4) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: h1 */
    public static int m2062h1(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: i1 */
    public static int m2063i1(long j3, int i3) {
        return m2064j1(j3) + m2060f1(i3);
    }

    /* JADX INFO: renamed from: j1 */
    public static int m2064j1(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A1 */
    public final void m2065A1(int i3, int i4) {
        m2075l1(20);
        m2071M0(i3, 0);
        m2072N0(i4);
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: B0 */
    public final void mo1688B0(byte[] bArr, int i3, int i4) throws IOException {
        m2077n1(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: B1 */
    public final void m2066B1(int i3) {
        m2075l1(5);
        m2072N0(i3);
    }

    /* JADX INFO: renamed from: C1 */
    public final void m2067C1(long j3, int i3) {
        m2075l1(20);
        m2071M0(i3, 0);
        m2073O0(j3);
    }

    /* JADX INFO: renamed from: D1 */
    public final void m2068D1(long j3) throws IOException {
        m2075l1(10);
        m2073O0(j3);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m2069K0(int i3) {
        int i4 = this.f2627d;
        int i5 = i4 + 1;
        this.f2627d = i5;
        byte[] bArr = this.f2625b;
        bArr[i4] = (byte) (i3 & 255);
        int i6 = i4 + 2;
        this.f2627d = i6;
        bArr[i5] = (byte) ((i3 >> 8) & 255);
        int i7 = i4 + 3;
        this.f2627d = i7;
        bArr[i6] = (byte) ((i3 >> 16) & 255);
        this.f2627d = i4 + 4;
        bArr[i7] = (byte) ((i3 >> 24) & 255);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m2070L0(long j3) {
        int i3 = this.f2627d;
        int i4 = i3 + 1;
        this.f2627d = i4;
        byte[] bArr = this.f2625b;
        bArr[i3] = (byte) (j3 & 255);
        int i5 = i3 + 2;
        this.f2627d = i5;
        bArr[i4] = (byte) ((j3 >> 8) & 255);
        int i6 = i3 + 3;
        this.f2627d = i6;
        bArr[i5] = (byte) ((j3 >> 16) & 255);
        int i7 = i3 + 4;
        this.f2627d = i7;
        bArr[i6] = (byte) (255 & (j3 >> 24));
        int i8 = i3 + 5;
        this.f2627d = i8;
        bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
        int i9 = i3 + 6;
        this.f2627d = i9;
        bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
        int i10 = i3 + 7;
        this.f2627d = i10;
        bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
        this.f2627d = i3 + 8;
        bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m2071M0(int i3, int i4) {
        m2072N0((i3 << 3) | i4);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m2072N0(int i3) {
        boolean z3 = f2623g;
        byte[] bArr = this.f2625b;
        if (z3) {
            while ((i3 & (-128)) != 0) {
                int i4 = this.f2627d;
                this.f2627d = i4 + 1;
                AbstractC0935i0.m1993j(bArr, i4, (byte) ((i3 | 128) & 255));
                i3 >>>= 7;
            }
            int i5 = this.f2627d;
            this.f2627d = i5 + 1;
            AbstractC0935i0.m1993j(bArr, i5, (byte) i3);
            return;
        }
        while ((i3 & (-128)) != 0) {
            int i6 = this.f2627d;
            this.f2627d = i6 + 1;
            bArr[i6] = (byte) ((i3 | 128) & 255);
            i3 >>>= 7;
        }
        int i7 = this.f2627d;
        this.f2627d = i7 + 1;
        bArr[i7] = (byte) i3;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m2073O0(long j3) {
        boolean z3 = f2623g;
        byte[] bArr = this.f2625b;
        if (z3) {
            while ((j3 & (-128)) != 0) {
                int i3 = this.f2627d;
                this.f2627d = i3 + 1;
                AbstractC0935i0.m1993j(bArr, i3, (byte) ((((int) j3) | 128) & 255));
                j3 >>>= 7;
            }
            int i4 = this.f2627d;
            this.f2627d = i4 + 1;
            AbstractC0935i0.m1993j(bArr, i4, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            int i5 = this.f2627d;
            this.f2627d = i5 + 1;
            bArr[i5] = (byte) ((((int) j3) | 128) & 255);
            j3 >>>= 7;
        }
        int i6 = this.f2627d;
        this.f2627d = i6 + 1;
        bArr[i6] = (byte) j3;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m2074k1() throws IOException {
        this.f2628e.write(this.f2625b, 0, this.f2627d);
        this.f2627d = 0;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m2075l1(int i3) throws IOException {
        if (this.f2626c - this.f2627d < i3) {
            m2074k1();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m2076m1(byte b3) throws IOException {
        if (this.f2627d == this.f2626c) {
            m2074k1();
        }
        int i3 = this.f2627d;
        this.f2627d = i3 + 1;
        this.f2625b[i3] = b3;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m2077n1(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f2627d;
        int i6 = this.f2626c;
        int i7 = i6 - i5;
        byte[] bArr2 = this.f2625b;
        if (i7 >= i4) {
            System.arraycopy(bArr, i3, bArr2, i5, i4);
            this.f2627d += i4;
            return;
        }
        System.arraycopy(bArr, i3, bArr2, i5, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f2627d = i6;
        m2074k1();
        if (i9 > i6) {
            this.f2628e.write(bArr, i8, i9);
        } else {
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            this.f2627d = i9;
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m2078o1(int i3, boolean z3) {
        m2075l1(11);
        m2071M0(i3, 0);
        byte b3 = z3 ? (byte) 1 : (byte) 0;
        int i4 = this.f2627d;
        this.f2627d = i4 + 1;
        this.f2625b[i4] = b3;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m2079p1(int i3, C0930g c0930g) {
        m2089z1(i3, 2);
        m2080q1(c0930g);
    }

    /* JADX INFO: renamed from: q1 */
    public final void m2080q1(C0930g c0930g) {
        m2066B1(c0930g.size());
        mo1688B0(c0930g.f2592g, c0930g.mo1943k(), c0930g.size());
    }

    /* JADX INFO: renamed from: r1 */
    public final void m2081r1(int i3, int i4) {
        m2075l1(14);
        m2071M0(i3, 5);
        m2069K0(i4);
    }

    /* JADX INFO: renamed from: s1 */
    public final void m2082s1(int i3) throws IOException {
        m2075l1(4);
        m2069K0(i3);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m2083t1(long j3, int i3) {
        m2075l1(18);
        m2071M0(i3, 1);
        m2070L0(j3);
    }

    /* JADX INFO: renamed from: u1 */
    public final void m2084u1(long j3) throws IOException {
        m2075l1(8);
        m2070L0(j3);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m2085v1(int i3, int i4) {
        m2075l1(20);
        m2071M0(i3, 0);
        if (i4 >= 0) {
            m2072N0(i4);
        } else {
            m2073O0(i4);
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final void m2086w1(int i3) throws IOException {
        if (i3 >= 0) {
            m2066B1(i3);
        } else {
            m2068D1(i3);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m2087x1(String str, int i3) throws IOException {
        m2089z1(i3, 2);
        m2088y1(str);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m2088y1(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM2062h1 = m2062h1(length);
            int i3 = iM2062h1 + length;
            int i4 = this.f2626c;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iMo1690a0 = AbstractC0941l0.f2629a.mo1690a0(str, bArr, 0, length);
                m2066B1(iMo1690a0);
                m2077n1(bArr, 0, iMo1690a0);
                return;
            }
            if (i3 > i4 - this.f2627d) {
                m2074k1();
            }
            int iM2062h12 = m2062h1(str.length());
            int i5 = this.f2627d;
            byte[] bArr2 = this.f2625b;
            try {
                if (iM2062h12 == iM2062h1) {
                    int i6 = i5 + iM2062h12;
                    this.f2627d = i6;
                    int iMo1690a02 = AbstractC0941l0.f2629a.mo1690a0(str, bArr2, i6, i4 - i6);
                    this.f2627d = i5;
                    m2072N0((iMo1690a02 - i5) - iM2062h12);
                    this.f2627d = iMo1690a02;
                } else {
                    int iM2090a = AbstractC0941l0.m2090a(str);
                    m2072N0(iM2090a);
                    this.f2627d = AbstractC0941l0.f2629a.mo1690a0(str, bArr2, this.f2627d, iM2090a);
                }
            } catch (C0939k0 e) {
                this.f2627d = i5;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new C0938k(e3);
            }
        } catch (C0939k0 e4) {
            f2622f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e4);
            byte[] bytes = str.getBytes(AbstractC0959x.f2663a);
            try {
                m2066B1(bytes.length);
                mo1688B0(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e5) {
                throw new C0938k(e5);
            }
        }
    }

    /* JADX INFO: renamed from: z1 */
    public final void m2089z1(int i3, int i4) {
        m2066B1((i3 << 3) | i4);
    }
}
