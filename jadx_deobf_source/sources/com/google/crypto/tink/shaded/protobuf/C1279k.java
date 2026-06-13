package com.google.crypto.tink.shaded.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import p003A2.AbstractC0010h;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1279k extends AbstractC0870d {

    /* JADX INFO: renamed from: c */
    public final ByteArrayInputStream f3360c;

    /* JADX INFO: renamed from: d */
    public final byte[] f3361d;

    /* JADX INFO: renamed from: e */
    public int f3362e;

    /* JADX INFO: renamed from: f */
    public int f3363f;

    /* JADX INFO: renamed from: g */
    public int f3364g;

    /* JADX INFO: renamed from: h */
    public int f3365h;

    /* JADX INFO: renamed from: i */
    public int f3366i;

    /* JADX INFO: renamed from: j */
    public int f3367j = Integer.MAX_VALUE;

    public C1279k(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = AbstractC1234A.f3270a;
        this.f3360c = byteArrayInputStream;
        this.f3361d = new byte[4096];
        this.f3362e = 0;
        this.f3364g = 0;
        this.f3366i = 0;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: A */
    public final String mo1576A() throws C1236C {
        int iM2822M = m2822M();
        byte[] bArr = this.f3361d;
        if (iM2822M > 0) {
            int i3 = this.f3362e;
            int i4 = this.f3364g;
            if (iM2822M <= i3 - i4) {
                String str = new String(bArr, i4, iM2822M, AbstractC1234A.f3270a);
                this.f3364g += iM2822M;
                return str;
            }
        }
        if (iM2822M == 0) {
            return "";
        }
        if (iM2822M > this.f3362e) {
            return new String(m2817H(iM2822M), AbstractC1234A.f3270a);
        }
        m2826Q(iM2822M);
        String str2 = new String(bArr, this.f3364g, iM2822M, AbstractC1234A.f3270a);
        this.f3364g += iM2822M;
        return str2;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: B */
    public final String mo1577B() throws IOException {
        int iM2822M = m2822M();
        int i3 = this.f3364g;
        int i4 = this.f3362e;
        int i5 = i4 - i3;
        byte[] bArrM2817H = this.f3361d;
        if (iM2822M <= i5 && iM2822M > 0) {
            this.f3364g = i3 + iM2822M;
        } else {
            if (iM2822M == 0) {
                return "";
            }
            i3 = 0;
            if (iM2822M <= i4) {
                m2826Q(iM2822M);
                this.f3364g = iM2822M;
            } else {
                bArrM2817H = m2817H(iM2822M);
            }
        }
        return AbstractC1294r0.f3394a.mo1045j(bArrM2817H, i3, iM2822M);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: C */
    public final int mo1578C() throws C1236C {
        if (mo1586g()) {
            this.f3365h = 0;
            return 0;
        }
        int iM2822M = m2822M();
        this.f3365h = iM2822M;
        if ((iM2822M >>> 3) != 0) {
            return iM2822M;
        }
        throw C1236C.m2632a();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: D */
    public final int mo1579D() {
        return m2822M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: E */
    public final long mo1580E() {
        return m2823N();
    }

    /* JADX INFO: renamed from: H */
    public final byte[] m2817H(int i3) throws IOException {
        byte[] bArrM2818I = m2818I(i3);
        if (bArrM2818I != null) {
            return bArrM2818I;
        }
        int i4 = this.f3364g;
        int i5 = this.f3362e;
        int length = i5 - i4;
        this.f3366i += i5;
        this.f3364g = 0;
        this.f3362e = 0;
        ArrayList<byte[]> arrayListM2819J = m2819J(i3 - length);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f3361d, i4, bArr, 0, length);
        for (byte[] bArr2 : arrayListM2819J) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: I */
    public final byte[] m2818I(int i3) throws IOException {
        if (i3 == 0) {
            return AbstractC1234A.f3271b;
        }
        if (i3 < 0) {
            throw C1236C.m2636e();
        }
        int i4 = this.f3366i;
        int i5 = this.f3364g;
        int i6 = i4 + i5 + i3;
        if (i6 - Integer.MAX_VALUE > 0) {
            throw new C1236C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.f3367j;
        if (i6 > i7) {
            m2827R((i7 - i4) - i5);
            throw C1236C.m2638g();
        }
        int i8 = this.f3362e - i5;
        int i9 = i3 - i8;
        ByteArrayInputStream byteArrayInputStream = this.f3360c;
        if (i9 >= 4096) {
            try {
                if (i9 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (C1236C e) {
                e.f3272f = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f3361d, this.f3364g, bArr, 0, i8);
        this.f3366i += this.f3362e;
        this.f3364g = 0;
        this.f3362e = 0;
        while (i8 < i3) {
            try {
                int i10 = byteArrayInputStream.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw C1236C.m2638g();
                }
                this.f3366i += i10;
                i8 += i10;
            } catch (C1236C e3) {
                e3.f3272f = true;
                throw e3;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: J */
    public final ArrayList m2819J(int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int iMin = Math.min(i3, 4096);
            byte[] bArr = new byte[iMin];
            int i4 = 0;
            while (i4 < iMin) {
                int i5 = this.f3360c.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw C1236C.m2638g();
                }
                this.f3366i += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final int m2820K() throws C1236C {
        int i3 = this.f3364g;
        if (this.f3362e - i3 < 4) {
            m2826Q(4);
            i3 = this.f3364g;
        }
        this.f3364g = i3 + 4;
        byte[] bArr = this.f3361d;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: L */
    public final long m2821L() throws C1236C {
        int i3 = this.f3364g;
        if (this.f3362e - i3 < 8) {
            m2826Q(8);
            i3 = this.f3364g;
        }
        this.f3364g = i3 + 8;
        byte[] bArr = this.f3361d;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: M */
    public final int m2822M() {
        int i3;
        int i4 = this.f3364g;
        int i5 = this.f3362e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f3361d;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f3364g = i6;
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
                this.f3364g = i7;
                return i3;
            }
        }
        return (int) m2824O();
    }

    /* JADX INFO: renamed from: N */
    public final long m2823N() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f3364g;
        int i4 = this.f3362e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f3361d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f3364g = i5;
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
                this.f3364g = i6;
                return j3;
            }
        }
        return m2824O();
    }

    /* JADX INFO: renamed from: O */
    public final long m2824O() throws C1236C {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f3364g == this.f3362e) {
                m2826Q(1);
            }
            int i4 = this.f3364g;
            this.f3364g = i4 + 1;
            byte b3 = this.f3361d[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C1236C.m2635d();
    }

    /* JADX INFO: renamed from: P */
    public final void m2825P() {
        int i3 = this.f3362e + this.f3363f;
        this.f3362e = i3;
        int i4 = this.f3366i + i3;
        int i5 = this.f3367j;
        if (i4 <= i5) {
            this.f3363f = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f3363f = i6;
        this.f3362e = i3 - i6;
    }

    /* JADX INFO: renamed from: Q */
    public final void m2826Q(int i3) throws C1236C {
        if (m2828S(i3)) {
            return;
        }
        if (i3 <= (Integer.MAX_VALUE - this.f3366i) - this.f3364g) {
            throw C1236C.m2638g();
        }
        throw new C1236C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: R */
    public final void m2827R(int i3) throws C1236C {
        int i4 = this.f3362e;
        int i5 = this.f3364g;
        int i6 = i4 - i5;
        if (i3 <= i6 && i3 >= 0) {
            this.f3364g = i5 + i3;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = this.f3360c;
        if (i3 < 0) {
            throw C1236C.m2636e();
        }
        int i7 = this.f3366i;
        int i8 = i7 + i5;
        int i9 = i8 + i3;
        int i10 = this.f3367j;
        if (i9 > i10) {
            m2827R((i10 - i7) - i5);
            throw C1236C.m2638g();
        }
        this.f3366i = i8;
        this.f3362e = 0;
        this.f3364g = 0;
        while (i6 < i3) {
            long j3 = i3 - i6;
            try {
                try {
                    long jSkip = byteArrayInputStream.skip(j3);
                    if (jSkip < 0 || jSkip > j3) {
                        throw new IllegalStateException(byteArrayInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i6 += (int) jSkip;
                    }
                } catch (C1236C e) {
                    e.f3272f = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f3366i += i6;
                m2825P();
                throw th;
            }
        }
        this.f3366i += i6;
        m2825P();
        if (i6 >= i3) {
            return;
        }
        int i11 = this.f3362e;
        int i12 = i11 - this.f3364g;
        this.f3364g = i11;
        m2826Q(1);
        while (true) {
            int i13 = i3 - i12;
            int i14 = this.f3362e;
            if (i13 <= i14) {
                this.f3364g = i13;
                return;
            } else {
                i12 += i14;
                this.f3364g = i14;
                m2826Q(1);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m2828S(int i3) throws IOException {
        int i4 = this.f3364g;
        int i5 = i4 + i3;
        int i6 = this.f3362e;
        if (i5 <= i6) {
            throw new IllegalStateException(AbstractC0010h.m14i(i3, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i7 = this.f3366i;
        if (i3 > (Integer.MAX_VALUE - i7) - i4 || i7 + i4 + i3 > this.f3367j) {
            return false;
        }
        byte[] bArr = this.f3361d;
        if (i4 > 0) {
            if (i6 > i4) {
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            this.f3366i += i4;
            this.f3362e -= i4;
            this.f3364g = 0;
        }
        int i8 = this.f3362e;
        int iMin = Math.min(bArr.length - i8, (Integer.MAX_VALUE - this.f3366i) - i8);
        ByteArrayInputStream byteArrayInputStream = this.f3360c;
        try {
            int i9 = byteArrayInputStream.read(bArr, i8, iMin);
            if (i9 == 0 || i9 < -1 || i9 > bArr.length) {
                throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + i9 + "\nThe InputStream implementation is buggy.");
            }
            if (i9 <= 0) {
                return false;
            }
            this.f3362e += i9;
            m2825P();
            if (this.f3362e >= i3) {
                return true;
            }
            return m2828S(i3);
        } catch (C1236C e) {
            e.f3272f = true;
            throw e;
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: b */
    public final void mo1584b(int i3) throws C1236C {
        if (this.f3365h != i3) {
            throw new C1236C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: f */
    public final int mo1585f() {
        return this.f3366i + this.f3364g;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: g */
    public final boolean mo1586g() {
        return this.f3364g == this.f3362e && !m2828S(1);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: j */
    public final void mo1587j(int i3) {
        this.f3367j = i3;
        m2825P();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: l */
    public final int mo1589l(int i3) throws C1236C {
        if (i3 < 0) {
            throw C1236C.m2636e();
        }
        int i4 = this.f3366i + this.f3364g + i3;
        int i5 = this.f3367j;
        if (i4 > i5) {
            throw C1236C.m2638g();
        }
        this.f3367j = i4;
        m2825P();
        return i5;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: m */
    public final boolean mo1590m() {
        return m2823N() != 0;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: o */
    public final C1273h mo1592o() throws IOException {
        int iM2822M = m2822M();
        int i3 = this.f3362e;
        int i4 = this.f3364g;
        int i5 = i3 - i4;
        byte[] bArr = this.f3361d;
        if (iM2822M <= i5 && iM2822M > 0) {
            C1273h c1273hM2809i = AbstractC1275i.m2809i(bArr, i4, iM2822M);
            this.f3364g += iM2822M;
            return c1273hM2809i;
        }
        if (iM2822M == 0) {
            return AbstractC1275i.f3348g;
        }
        byte[] bArrM2818I = m2818I(iM2822M);
        if (bArrM2818I != null) {
            return AbstractC1275i.m2809i(bArrM2818I, 0, bArrM2818I.length);
        }
        int i6 = this.f3364g;
        int i7 = this.f3362e;
        int length = i7 - i6;
        this.f3366i += i7;
        this.f3364g = 0;
        this.f3362e = 0;
        ArrayList<byte[]> arrayListM2819J = m2819J(iM2822M - length);
        byte[] bArr2 = new byte[iM2822M];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM2819J) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1273h c1273h = AbstractC1275i.f3348g;
        return new C1273h(bArr2);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: p */
    public final double mo1593p() {
        return Double.longBitsToDouble(m2821L());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: q */
    public final int mo1594q() {
        return m2822M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: r */
    public final int mo1595r() {
        return m2820K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: s */
    public final long mo1596s() {
        return m2821L();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: t */
    public final float mo1597t() {
        return Float.intBitsToFloat(m2820K());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: u */
    public final int mo1598u() {
        return m2822M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: v */
    public final long mo1599v() {
        return m2823N();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: w */
    public final int mo1600w() {
        return m2820K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: x */
    public final long mo1601x() {
        return m2821L();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: y */
    public final int mo1602y() {
        return AbstractC0870d.m1573d(m2822M());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: z */
    public final long mo1603z() {
        return AbstractC0870d.m1574e(m2823N());
    }
}
