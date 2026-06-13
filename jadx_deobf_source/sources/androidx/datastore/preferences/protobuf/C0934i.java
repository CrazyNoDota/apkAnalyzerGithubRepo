package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import p003A2.AbstractC0010h;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0934i extends AbstractC0870d {

    /* JADX INFO: renamed from: c */
    public final InputStream f2601c;

    /* JADX INFO: renamed from: d */
    public final byte[] f2602d;

    /* JADX INFO: renamed from: e */
    public int f2603e;

    /* JADX INFO: renamed from: f */
    public int f2604f;

    /* JADX INFO: renamed from: g */
    public int f2605g;

    /* JADX INFO: renamed from: h */
    public int f2606h;

    /* JADX INFO: renamed from: i */
    public int f2607i;

    /* JADX INFO: renamed from: j */
    public int f2608j = Integer.MAX_VALUE;

    public C0934i(InputStream inputStream) {
        Charset charset = AbstractC0959x.f2663a;
        this.f2601c = inputStream;
        this.f2602d = new byte[4096];
        this.f2603e = 0;
        this.f2605g = 0;
        this.f2607i = 0;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: A */
    public final String mo1576A() throws C0961z {
        int iM1977M = m1977M();
        byte[] bArr = this.f2602d;
        if (iM1977M > 0) {
            int i3 = this.f2603e;
            int i4 = this.f2605g;
            if (iM1977M <= i3 - i4) {
                String str = new String(bArr, i4, iM1977M, AbstractC0959x.f2663a);
                this.f2605g += iM1977M;
                return str;
            }
        }
        if (iM1977M == 0) {
            return "";
        }
        if (iM1977M < 0) {
            throw C0961z.m2113d();
        }
        if (iM1977M > this.f2603e) {
            return new String(m1972H(iM1977M), AbstractC0959x.f2663a);
        }
        m1981Q(iM1977M);
        String str2 = new String(bArr, this.f2605g, iM1977M, AbstractC0959x.f2663a);
        this.f2605g += iM1977M;
        return str2;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: B */
    public final String mo1577B() throws IOException {
        int iM1977M = m1977M();
        int i3 = this.f2605g;
        int i4 = this.f2603e;
        int i5 = i4 - i3;
        byte[] bArrM1972H = this.f2602d;
        if (iM1977M <= i5 && iM1977M > 0) {
            this.f2605g = i3 + iM1977M;
        } else {
            if (iM1977M == 0) {
                return "";
            }
            if (iM1977M < 0) {
                throw C0961z.m2113d();
            }
            i3 = 0;
            if (iM1977M <= i4) {
                m1981Q(iM1977M);
                this.f2605g = iM1977M;
            } else {
                bArrM1972H = m1972H(iM1977M);
            }
        }
        return AbstractC0941l0.f2629a.mo1689S(bArrM1972H, i3, iM1977M);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: C */
    public final int mo1578C() throws C0961z {
        if (mo1586g()) {
            this.f2606h = 0;
            return 0;
        }
        int iM1977M = m1977M();
        this.f2606h = iM1977M;
        if ((iM1977M >>> 3) != 0) {
            return iM1977M;
        }
        throw new C0961z("Protocol message contained an invalid tag (zero).");
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: D */
    public final int mo1579D() {
        return m1977M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: E */
    public final long mo1580E() {
        return m1978N();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: F */
    public final boolean mo1581F(int i3) throws C0961z {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                m1982R(8);
                return true;
            }
            if (i4 == 2) {
                m1982R(m1977M());
                return true;
            }
            if (i4 == 3) {
                m1582G();
                mo1584b(((i3 >>> 3) << 3) | 4);
                return true;
            }
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw C0961z.m2111b();
            }
            m1982R(4);
            return true;
        }
        int i6 = this.f2603e - this.f2605g;
        byte[] bArr = this.f2602d;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f2605g;
                this.f2605g = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw C0961z.m2112c();
        }
        while (i5 < 10) {
            if (this.f2605g == this.f2603e) {
                m1981Q(1);
            }
            int i8 = this.f2605g;
            this.f2605g = i8 + 1;
            if (bArr[i8] < 0) {
                i5++;
            }
        }
        throw C0961z.m2112c();
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final byte[] m1972H(int i3) throws IOException {
        byte[] bArrM1973I = m1973I(i3);
        if (bArrM1973I != null) {
            return bArrM1973I;
        }
        int i4 = this.f2605g;
        int i5 = this.f2603e;
        int length = i5 - i4;
        this.f2607i += i5;
        this.f2605g = 0;
        this.f2603e = 0;
        ArrayList<byte[]> arrayListM1974J = m1974J(i3 - length);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f2602d, i4, bArr, 0, length);
        for (byte[] bArr2 : arrayListM1974J) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: I */
    public final byte[] m1973I(int i3) throws IOException {
        if (i3 == 0) {
            return AbstractC0959x.f2664b;
        }
        if (i3 < 0) {
            throw C0961z.m2113d();
        }
        int i4 = this.f2607i;
        int i5 = this.f2605g;
        int i6 = i4 + i5 + i3;
        if (i6 - Integer.MAX_VALUE > 0) {
            throw new C0961z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.f2608j;
        if (i6 > i7) {
            m1982R((i7 - i4) - i5);
            throw C0961z.m2114e();
        }
        int i8 = this.f2603e - i5;
        int i9 = i3 - i8;
        InputStream inputStream = this.f2601c;
        if (i9 >= 4096) {
            try {
                if (i9 > inputStream.available()) {
                    return null;
                }
            } catch (C0961z e) {
                e.f2665f = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f2602d, this.f2605g, bArr, 0, i8);
        this.f2607i += this.f2603e;
        this.f2605g = 0;
        this.f2603e = 0;
        while (i8 < i3) {
            try {
                int i10 = inputStream.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw C0961z.m2114e();
                }
                this.f2607i += i10;
                i8 += i10;
            } catch (C0961z e3) {
                e3.f2665f = true;
                throw e3;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: J */
    public final ArrayList m1974J(int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int iMin = Math.min(i3, 4096);
            byte[] bArr = new byte[iMin];
            int i4 = 0;
            while (i4 < iMin) {
                int i5 = this.f2601c.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw C0961z.m2114e();
                }
                this.f2607i += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final int m1975K() throws C0961z {
        int i3 = this.f2605g;
        if (this.f2603e - i3 < 4) {
            m1981Q(4);
            i3 = this.f2605g;
        }
        this.f2605g = i3 + 4;
        byte[] bArr = this.f2602d;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: L */
    public final long m1976L() throws C0961z {
        int i3 = this.f2605g;
        if (this.f2603e - i3 < 8) {
            m1981Q(8);
            i3 = this.f2605g;
        }
        this.f2605g = i3 + 8;
        byte[] bArr = this.f2602d;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: M */
    public final int m1977M() {
        int i3;
        int i4 = this.f2605g;
        int i5 = this.f2603e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f2602d;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f2605g = i6;
                return b3;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.f2605g = i7;
                return i3;
            }
        }
        return (int) m1979O();
    }

    /* JADX INFO: renamed from: N */
    public final long m1978N() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f2605g;
        int i4 = this.f2603e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f2602d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f2605g = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                        i6 = i8;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            j6 = (-2080896) ^ i11;
                        } else {
                            long j7 = i11;
                            i6 = i3 + 5;
                            long j8 = j7 ^ (((long) bArr[i10]) << 28);
                            if (j8 >= 0) {
                                j5 = 266354560;
                            } else {
                                i10 = i3 + 6;
                                long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                if (j9 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j8 = j9 ^ (((long) bArr[i10]) << 42);
                                    if (j8 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i10 = i3 + 8;
                                        j9 = j8 ^ (((long) bArr[i6]) << 49);
                                        if (j9 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i6 = i3 + 9;
                                            long j10 = (j9 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                int i12 = i3 + 10;
                                                if (bArr[i6] >= 0) {
                                                    i6 = i12;
                                                }
                                            }
                                            j3 = j10;
                                        }
                                    }
                                }
                                j6 = j4 ^ j9;
                            }
                            j3 = j5 ^ j8;
                        }
                        i6 = i10;
                        j3 = j6;
                    }
                }
                this.f2605g = i6;
                return j3;
            }
        }
        return m1979O();
    }

    /* JADX INFO: renamed from: O */
    public final long m1979O() throws C0961z {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f2605g == this.f2603e) {
                m1981Q(1);
            }
            int i4 = this.f2605g;
            this.f2605g = i4 + 1;
            byte b3 = this.f2602d[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C0961z.m2112c();
    }

    /* JADX INFO: renamed from: P */
    public final void m1980P() {
        int i3 = this.f2603e + this.f2604f;
        this.f2603e = i3;
        int i4 = this.f2607i + i3;
        int i5 = this.f2608j;
        if (i4 <= i5) {
            this.f2604f = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f2604f = i6;
        this.f2603e = i3 - i6;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1981Q(int i3) throws C0961z {
        if (m1983S(i3)) {
            return;
        }
        if (i3 <= (Integer.MAX_VALUE - this.f2607i) - this.f2605g) {
            throw C0961z.m2114e();
        }
        throw new C0961z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: R */
    public final void m1982R(int i3) throws C0961z {
        int i4 = this.f2603e;
        int i5 = this.f2605g;
        if (i3 <= i4 - i5 && i3 >= 0) {
            this.f2605g = i5 + i3;
            return;
        }
        InputStream inputStream = this.f2601c;
        if (i3 < 0) {
            throw C0961z.m2113d();
        }
        int i6 = this.f2607i;
        int i7 = i6 + i5;
        int i8 = i7 + i3;
        int i9 = this.f2608j;
        if (i8 > i9) {
            m1982R((i9 - i6) - i5);
            throw C0961z.m2114e();
        }
        this.f2607i = i7;
        int i10 = i4 - i5;
        this.f2603e = 0;
        this.f2605g = 0;
        while (i10 < i3) {
            long j3 = i3 - i10;
            try {
                try {
                    long jSkip = inputStream.skip(j3);
                    if (jSkip < 0 || jSkip > j3) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i10 += (int) jSkip;
                    }
                } catch (C0961z e) {
                    e.f2665f = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f2607i += i10;
                m1980P();
                throw th;
            }
        }
        this.f2607i += i10;
        m1980P();
        if (i10 >= i3) {
            return;
        }
        int i11 = this.f2603e;
        int i12 = i11 - this.f2605g;
        this.f2605g = i11;
        m1981Q(1);
        while (true) {
            int i13 = i3 - i12;
            int i14 = this.f2603e;
            if (i13 <= i14) {
                this.f2605g = i13;
                return;
            } else {
                i12 += i14;
                this.f2605g = i14;
                m1981Q(1);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m1983S(int i3) throws IOException {
        int i4 = this.f2605g;
        int i5 = i4 + i3;
        int i6 = this.f2603e;
        if (i5 <= i6) {
            throw new IllegalStateException(AbstractC0010h.m14i(i3, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i7 = this.f2607i;
        if (i3 > (Integer.MAX_VALUE - i7) - i4 || i7 + i4 + i3 > this.f2608j) {
            return false;
        }
        byte[] bArr = this.f2602d;
        if (i4 > 0) {
            if (i6 > i4) {
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            this.f2607i += i4;
            this.f2603e -= i4;
            this.f2605g = 0;
        }
        int i8 = this.f2603e;
        int iMin = Math.min(bArr.length - i8, (Integer.MAX_VALUE - this.f2607i) - i8);
        InputStream inputStream = this.f2601c;
        try {
            int i9 = inputStream.read(bArr, i8, iMin);
            if (i9 == 0 || i9 < -1 || i9 > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i9 + "\nThe InputStream implementation is buggy.");
            }
            if (i9 <= 0) {
                return false;
            }
            this.f2603e += i9;
            m1980P();
            if (this.f2603e >= i3) {
                return true;
            }
            return m1983S(i3);
        } catch (C0961z e) {
            e.f2665f = true;
            throw e;
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: b */
    public final void mo1584b(int i3) throws C0961z {
        if (this.f2606h != i3) {
            throw new C0961z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: f */
    public final int mo1585f() {
        return this.f2607i + this.f2605g;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: g */
    public final boolean mo1586g() {
        return this.f2605g == this.f2603e && !m1983S(1);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: j */
    public final void mo1587j(int i3) {
        this.f2608j = i3;
        m1980P();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: l */
    public final int mo1589l(int i3) throws C0961z {
        if (i3 < 0) {
            throw C0961z.m2113d();
        }
        int i4 = this.f2607i + this.f2605g + i3;
        if (i4 < 0) {
            throw new C0961z("Failed to parse the message.");
        }
        int i5 = this.f2608j;
        if (i4 > i5) {
            throw C0961z.m2114e();
        }
        this.f2608j = i4;
        m1980P();
        return i5;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: m */
    public final boolean mo1590m() {
        return m1978N() != 0;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: n */
    public final C0930g mo1591n() throws IOException {
        int iM1977M = m1977M();
        int i3 = this.f2603e;
        int i4 = this.f2605g;
        int i5 = i3 - i4;
        byte[] bArr = this.f2602d;
        if (iM1977M <= i5 && iM1977M > 0) {
            C0930g c0930gM1954i = C0930g.m1954i(bArr, i4, iM1977M);
            this.f2605g += iM1977M;
            return c0930gM1954i;
        }
        if (iM1977M == 0) {
            return C0930g.f2589h;
        }
        if (iM1977M < 0) {
            throw C0961z.m2113d();
        }
        byte[] bArrM1973I = m1973I(iM1977M);
        if (bArrM1973I != null) {
            return C0930g.m1954i(bArrM1973I, 0, bArrM1973I.length);
        }
        int i6 = this.f2605g;
        int i7 = this.f2603e;
        int length = i7 - i6;
        this.f2607i += i7;
        this.f2605g = 0;
        this.f2603e = 0;
        ArrayList<byte[]> arrayListM1974J = m1974J(iM1977M - length);
        byte[] bArr2 = new byte[iM1977M];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM1974J) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0930g c0930g = C0930g.f2589h;
        return new C0930g(bArr2);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: p */
    public final double mo1593p() {
        return Double.longBitsToDouble(m1976L());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: q */
    public final int mo1594q() {
        return m1977M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: r */
    public final int mo1595r() {
        return m1975K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: s */
    public final long mo1596s() {
        return m1976L();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: t */
    public final float mo1597t() {
        return Float.intBitsToFloat(m1975K());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: u */
    public final int mo1598u() {
        return m1977M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: v */
    public final long mo1599v() {
        return m1978N();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: w */
    public final int mo1600w() {
        return m1975K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: x */
    public final long mo1601x() {
        return m1976L();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: y */
    public final int mo1602y() {
        int iM1977M = m1977M();
        return (-(iM1977M & 1)) ^ (iM1977M >>> 1);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: z */
    public final long mo1603z() {
        long jM1978N = m1978N();
        return (-(jM1978N & 1)) ^ (jM1978N >>> 1);
    }
}
