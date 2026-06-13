package com.google.crypto.tink.shaded.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0282k extends Z0.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteArrayInputStream f3215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3216d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3221j = Integer.MAX_VALUE;

    public C0282k(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = A.f3128a;
        this.f3215c = byteArrayInputStream;
        this.f3216d = new byte[4096];
        this.e = 0;
        this.f3218g = 0;
        this.f3220i = 0;
    }

    @Override // Z0.d
    public final String A() throws C {
        int iM = M();
        byte[] bArr = this.f3216d;
        if (iM > 0) {
            int i3 = this.e;
            int i4 = this.f3218g;
            if (iM <= i3 - i4) {
                String str = new String(bArr, i4, iM, A.f3128a);
                this.f3218g += iM;
                return str;
            }
        }
        if (iM == 0) {
            return "";
        }
        if (iM > this.e) {
            return new String(H(iM), A.f3128a);
        }
        Q(iM);
        String str2 = new String(bArr, this.f3218g, iM, A.f3128a);
        this.f3218g += iM;
        return str2;
    }

    @Override // Z0.d
    public final String B() throws IOException {
        int iM = M();
        int i3 = this.f3218g;
        int i4 = this.e;
        int i5 = i4 - i3;
        byte[] bArrH = this.f3216d;
        if (iM <= i5 && iM > 0) {
            this.f3218g = i3 + iM;
        } else {
            if (iM == 0) {
                return "";
            }
            i3 = 0;
            if (iM <= i4) {
                Q(iM);
                this.f3218g = iM;
            } else {
                bArrH = H(iM);
            }
        }
        return r0.f3247a.j(bArrH, i3, iM);
    }

    @Override // Z0.d
    public final int C() throws C {
        if (g()) {
            this.f3219h = 0;
            return 0;
        }
        int iM = M();
        this.f3219h = iM;
        if ((iM >>> 3) != 0) {
            return iM;
        }
        throw C.a();
    }

    @Override // Z0.d
    public final int D() {
        return M();
    }

    @Override // Z0.d
    public final long E() {
        return N();
    }

    public final byte[] H(int i3) throws IOException {
        byte[] bArrI = I(i3);
        if (bArrI != null) {
            return bArrI;
        }
        int i4 = this.f3218g;
        int i5 = this.e;
        int length = i5 - i4;
        this.f3220i += i5;
        this.f3218g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListJ = J(i3 - length);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f3216d, i4, bArr, 0, length);
        for (byte[] bArr2 : arrayListJ) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] I(int i3) throws IOException {
        if (i3 == 0) {
            return A.f3129b;
        }
        if (i3 < 0) {
            throw C.e();
        }
        int i4 = this.f3220i;
        int i5 = this.f3218g;
        int i6 = i4 + i5 + i3;
        if (i6 - Integer.MAX_VALUE > 0) {
            throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.f3221j;
        if (i6 > i7) {
            R((i7 - i4) - i5);
            throw C.g();
        }
        int i8 = this.e - i5;
        int i9 = i3 - i8;
        ByteArrayInputStream byteArrayInputStream = this.f3215c;
        if (i9 >= 4096) {
            try {
                if (i9 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (C e) {
                e.f3130f = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f3216d, this.f3218g, bArr, 0, i8);
        this.f3220i += this.e;
        this.f3218g = 0;
        this.e = 0;
        while (i8 < i3) {
            try {
                int i10 = byteArrayInputStream.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw C.g();
                }
                this.f3220i += i10;
                i8 += i10;
            } catch (C e3) {
                e3.f3130f = true;
                throw e3;
            }
        }
        return bArr;
    }

    public final ArrayList J(int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int iMin = Math.min(i3, 4096);
            byte[] bArr = new byte[iMin];
            int i4 = 0;
            while (i4 < iMin) {
                int i5 = this.f3215c.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw C.g();
                }
                this.f3220i += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() throws C {
        int i3 = this.f3218g;
        if (this.e - i3 < 4) {
            Q(4);
            i3 = this.f3218g;
        }
        this.f3218g = i3 + 4;
        byte[] bArr = this.f3216d;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long L() throws C {
        int i3 = this.f3218g;
        if (this.e - i3 < 8) {
            Q(8);
            i3 = this.f3218g;
        }
        this.f3218g = i3 + 8;
        byte[] bArr = this.f3216d;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int M() {
        int i3;
        int i4 = this.f3218g;
        int i5 = this.e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f3216d;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f3218g = i6;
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
                this.f3218g = i7;
                return i3;
            }
        }
        return (int) O();
    }

    public final long N() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f3218g;
        int i4 = this.e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f3216d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f3218g = i5;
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
                this.f3218g = i6;
                return j3;
            }
        }
        return O();
    }

    public final long O() throws C {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f3218g == this.e) {
                Q(1);
            }
            int i4 = this.f3218g;
            this.f3218g = i4 + 1;
            byte b3 = this.f3216d[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C.d();
    }

    public final void P() {
        int i3 = this.e + this.f3217f;
        this.e = i3;
        int i4 = this.f3220i + i3;
        int i5 = this.f3221j;
        if (i4 <= i5) {
            this.f3217f = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f3217f = i6;
        this.e = i3 - i6;
    }

    public final void Q(int i3) throws C {
        if (S(i3)) {
            return;
        }
        if (i3 <= (Integer.MAX_VALUE - this.f3220i) - this.f3218g) {
            throw C.g();
        }
        throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void R(int i3) throws C {
        int i4 = this.e;
        int i5 = this.f3218g;
        int i6 = i4 - i5;
        if (i3 <= i6 && i3 >= 0) {
            this.f3218g = i5 + i3;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = this.f3215c;
        if (i3 < 0) {
            throw C.e();
        }
        int i7 = this.f3220i;
        int i8 = i7 + i5;
        int i9 = i8 + i3;
        int i10 = this.f3221j;
        if (i9 > i10) {
            R((i10 - i7) - i5);
            throw C.g();
        }
        this.f3220i = i8;
        this.e = 0;
        this.f3218g = 0;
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
                } catch (C e) {
                    e.f3130f = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f3220i += i6;
                P();
                throw th;
            }
        }
        this.f3220i += i6;
        P();
        if (i6 >= i3) {
            return;
        }
        int i11 = this.e;
        int i12 = i11 - this.f3218g;
        this.f3218g = i11;
        Q(1);
        while (true) {
            int i13 = i3 - i12;
            int i14 = this.e;
            if (i13 <= i14) {
                this.f3218g = i13;
                return;
            } else {
                i12 += i14;
                this.f3218g = i14;
                Q(1);
            }
        }
    }

    public final boolean S(int i3) throws IOException {
        int i4 = this.f3218g;
        int i5 = i4 + i3;
        int i6 = this.e;
        if (i5 <= i6) {
            throw new IllegalStateException(A2.h.i(i3, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i7 = this.f3220i;
        if (i3 > (Integer.MAX_VALUE - i7) - i4 || i7 + i4 + i3 > this.f3221j) {
            return false;
        }
        byte[] bArr = this.f3216d;
        if (i4 > 0) {
            if (i6 > i4) {
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            this.f3220i += i4;
            this.e -= i4;
            this.f3218g = 0;
        }
        int i8 = this.e;
        int iMin = Math.min(bArr.length - i8, (Integer.MAX_VALUE - this.f3220i) - i8);
        ByteArrayInputStream byteArrayInputStream = this.f3215c;
        try {
            int i9 = byteArrayInputStream.read(bArr, i8, iMin);
            if (i9 == 0 || i9 < -1 || i9 > bArr.length) {
                throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + i9 + "\nThe InputStream implementation is buggy.");
            }
            if (i9 <= 0) {
                return false;
            }
            this.e += i9;
            P();
            if (this.e >= i3) {
                return true;
            }
            return S(i3);
        } catch (C e) {
            e.f3130f = true;
            throw e;
        }
    }

    @Override // Z0.d
    public final void b(int i3) throws C {
        if (this.f3219h != i3) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // Z0.d
    public final int f() {
        return this.f3220i + this.f3218g;
    }

    @Override // Z0.d
    public final boolean g() {
        return this.f3218g == this.e && !S(1);
    }

    @Override // Z0.d
    public final void j(int i3) {
        this.f3221j = i3;
        P();
    }

    @Override // Z0.d
    public final int l(int i3) throws C {
        if (i3 < 0) {
            throw C.e();
        }
        int i4 = this.f3220i + this.f3218g + i3;
        int i5 = this.f3221j;
        if (i4 > i5) {
            throw C.g();
        }
        this.f3221j = i4;
        P();
        return i5;
    }

    @Override // Z0.d
    public final boolean m() {
        return N() != 0;
    }

    @Override // Z0.d
    public final C0279h o() throws IOException {
        int iM = M();
        int i3 = this.e;
        int i4 = this.f3218g;
        int i5 = i3 - i4;
        byte[] bArr = this.f3216d;
        if (iM <= i5 && iM > 0) {
            C0279h c0279hI = AbstractC0280i.i(bArr, i4, iM);
            this.f3218g += iM;
            return c0279hI;
        }
        if (iM == 0) {
            return AbstractC0280i.f3204g;
        }
        byte[] bArrI = I(iM);
        if (bArrI != null) {
            return AbstractC0280i.i(bArrI, 0, bArrI.length);
        }
        int i6 = this.f3218g;
        int i7 = this.e;
        int length = i7 - i6;
        this.f3220i += i7;
        this.f3218g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListJ = J(iM - length);
        byte[] bArr2 = new byte[iM];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        for (byte[] bArr3 : arrayListJ) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0279h c0279h = AbstractC0280i.f3204g;
        return new C0279h(bArr2);
    }

    @Override // Z0.d
    public final double p() {
        return Double.longBitsToDouble(L());
    }

    @Override // Z0.d
    public final int q() {
        return M();
    }

    @Override // Z0.d
    public final int r() {
        return K();
    }

    @Override // Z0.d
    public final long s() {
        return L();
    }

    @Override // Z0.d
    public final float t() {
        return Float.intBitsToFloat(K());
    }

    @Override // Z0.d
    public final int u() {
        return M();
    }

    @Override // Z0.d
    public final long v() {
        return N();
    }

    @Override // Z0.d
    public final int w() {
        return K();
    }

    @Override // Z0.d
    public final long x() {
        return L();
    }

    @Override // Z0.d
    public final int y() {
        return Z0.d.d(M());
    }

    @Override // Z0.d
    public final long z() {
        return Z0.d.e(N());
    }
}
