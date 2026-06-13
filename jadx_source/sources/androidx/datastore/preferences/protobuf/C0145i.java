package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0145i extends Z0.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputStream f2480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f2481d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2486j = Integer.MAX_VALUE;

    public C0145i(InputStream inputStream) {
        Charset charset = AbstractC0159x.f2538a;
        this.f2480c = inputStream;
        this.f2481d = new byte[4096];
        this.e = 0;
        this.f2483g = 0;
        this.f2485i = 0;
    }

    @Override // Z0.d
    public final String A() throws C0161z {
        int iM = M();
        byte[] bArr = this.f2481d;
        if (iM > 0) {
            int i3 = this.e;
            int i4 = this.f2483g;
            if (iM <= i3 - i4) {
                String str = new String(bArr, i4, iM, AbstractC0159x.f2538a);
                this.f2483g += iM;
                return str;
            }
        }
        if (iM == 0) {
            return "";
        }
        if (iM < 0) {
            throw C0161z.d();
        }
        if (iM > this.e) {
            return new String(H(iM), AbstractC0159x.f2538a);
        }
        Q(iM);
        String str2 = new String(bArr, this.f2483g, iM, AbstractC0159x.f2538a);
        this.f2483g += iM;
        return str2;
    }

    @Override // Z0.d
    public final String B() throws IOException {
        int iM = M();
        int i3 = this.f2483g;
        int i4 = this.e;
        int i5 = i4 - i3;
        byte[] bArrH = this.f2481d;
        if (iM <= i5 && iM > 0) {
            this.f2483g = i3 + iM;
        } else {
            if (iM == 0) {
                return "";
            }
            if (iM < 0) {
                throw C0161z.d();
            }
            i3 = 0;
            if (iM <= i4) {
                Q(iM);
                this.f2483g = iM;
            } else {
                bArrH = H(iM);
            }
        }
        return l0.f2504a.S(bArrH, i3, iM);
    }

    @Override // Z0.d
    public final int C() throws C0161z {
        if (g()) {
            this.f2484h = 0;
            return 0;
        }
        int iM = M();
        this.f2484h = iM;
        if ((iM >>> 3) != 0) {
            return iM;
        }
        throw new C0161z("Protocol message contained an invalid tag (zero).");
    }

    @Override // Z0.d
    public final int D() {
        return M();
    }

    @Override // Z0.d
    public final long E() {
        return N();
    }

    @Override // Z0.d
    public final boolean F(int i3) throws C0161z {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                R(8);
                return true;
            }
            if (i4 == 2) {
                R(M());
                return true;
            }
            if (i4 == 3) {
                G();
                b(((i3 >>> 3) << 3) | 4);
                return true;
            }
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw C0161z.b();
            }
            R(4);
            return true;
        }
        int i6 = this.e - this.f2483g;
        byte[] bArr = this.f2481d;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f2483g;
                this.f2483g = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw C0161z.c();
        }
        while (i5 < 10) {
            if (this.f2483g == this.e) {
                Q(1);
            }
            int i8 = this.f2483g;
            this.f2483g = i8 + 1;
            if (bArr[i8] < 0) {
                i5++;
            }
        }
        throw C0161z.c();
        return true;
    }

    public final byte[] H(int i3) throws IOException {
        byte[] bArrI = I(i3);
        if (bArrI != null) {
            return bArrI;
        }
        int i4 = this.f2483g;
        int i5 = this.e;
        int length = i5 - i4;
        this.f2485i += i5;
        this.f2483g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListJ = J(i3 - length);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f2481d, i4, bArr, 0, length);
        for (byte[] bArr2 : arrayListJ) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] I(int i3) throws IOException {
        if (i3 == 0) {
            return AbstractC0159x.f2539b;
        }
        if (i3 < 0) {
            throw C0161z.d();
        }
        int i4 = this.f2485i;
        int i5 = this.f2483g;
        int i6 = i4 + i5 + i3;
        if (i6 - Integer.MAX_VALUE > 0) {
            throw new C0161z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.f2486j;
        if (i6 > i7) {
            R((i7 - i4) - i5);
            throw C0161z.e();
        }
        int i8 = this.e - i5;
        int i9 = i3 - i8;
        InputStream inputStream = this.f2480c;
        if (i9 >= 4096) {
            try {
                if (i9 > inputStream.available()) {
                    return null;
                }
            } catch (C0161z e) {
                e.f2540f = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f2481d, this.f2483g, bArr, 0, i8);
        this.f2485i += this.e;
        this.f2483g = 0;
        this.e = 0;
        while (i8 < i3) {
            try {
                int i10 = inputStream.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw C0161z.e();
                }
                this.f2485i += i10;
                i8 += i10;
            } catch (C0161z e3) {
                e3.f2540f = true;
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
                int i5 = this.f2480c.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw C0161z.e();
                }
                this.f2485i += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() throws C0161z {
        int i3 = this.f2483g;
        if (this.e - i3 < 4) {
            Q(4);
            i3 = this.f2483g;
        }
        this.f2483g = i3 + 4;
        byte[] bArr = this.f2481d;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long L() throws C0161z {
        int i3 = this.f2483g;
        if (this.e - i3 < 8) {
            Q(8);
            i3 = this.f2483g;
        }
        this.f2483g = i3 + 8;
        byte[] bArr = this.f2481d;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int M() {
        int i3;
        int i4 = this.f2483g;
        int i5 = this.e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f2481d;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f2483g = i6;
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
                this.f2483g = i7;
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
        int i3 = this.f2483g;
        int i4 = this.e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f2481d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f2483g = i5;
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
                this.f2483g = i6;
                return j3;
            }
        }
        return O();
    }

    public final long O() throws C0161z {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f2483g == this.e) {
                Q(1);
            }
            int i4 = this.f2483g;
            this.f2483g = i4 + 1;
            byte b3 = this.f2481d[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C0161z.c();
    }

    public final void P() {
        int i3 = this.e + this.f2482f;
        this.e = i3;
        int i4 = this.f2485i + i3;
        int i5 = this.f2486j;
        if (i4 <= i5) {
            this.f2482f = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f2482f = i6;
        this.e = i3 - i6;
    }

    public final void Q(int i3) throws C0161z {
        if (S(i3)) {
            return;
        }
        if (i3 <= (Integer.MAX_VALUE - this.f2485i) - this.f2483g) {
            throw C0161z.e();
        }
        throw new C0161z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void R(int i3) throws C0161z {
        int i4 = this.e;
        int i5 = this.f2483g;
        if (i3 <= i4 - i5 && i3 >= 0) {
            this.f2483g = i5 + i3;
            return;
        }
        InputStream inputStream = this.f2480c;
        if (i3 < 0) {
            throw C0161z.d();
        }
        int i6 = this.f2485i;
        int i7 = i6 + i5;
        int i8 = i7 + i3;
        int i9 = this.f2486j;
        if (i8 > i9) {
            R((i9 - i6) - i5);
            throw C0161z.e();
        }
        this.f2485i = i7;
        int i10 = i4 - i5;
        this.e = 0;
        this.f2483g = 0;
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
                } catch (C0161z e) {
                    e.f2540f = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f2485i += i10;
                P();
                throw th;
            }
        }
        this.f2485i += i10;
        P();
        if (i10 >= i3) {
            return;
        }
        int i11 = this.e;
        int i12 = i11 - this.f2483g;
        this.f2483g = i11;
        Q(1);
        while (true) {
            int i13 = i3 - i12;
            int i14 = this.e;
            if (i13 <= i14) {
                this.f2483g = i13;
                return;
            } else {
                i12 += i14;
                this.f2483g = i14;
                Q(1);
            }
        }
    }

    public final boolean S(int i3) throws IOException {
        int i4 = this.f2483g;
        int i5 = i4 + i3;
        int i6 = this.e;
        if (i5 <= i6) {
            throw new IllegalStateException(A2.h.i(i3, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i7 = this.f2485i;
        if (i3 > (Integer.MAX_VALUE - i7) - i4 || i7 + i4 + i3 > this.f2486j) {
            return false;
        }
        byte[] bArr = this.f2481d;
        if (i4 > 0) {
            if (i6 > i4) {
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            this.f2485i += i4;
            this.e -= i4;
            this.f2483g = 0;
        }
        int i8 = this.e;
        int iMin = Math.min(bArr.length - i8, (Integer.MAX_VALUE - this.f2485i) - i8);
        InputStream inputStream = this.f2480c;
        try {
            int i9 = inputStream.read(bArr, i8, iMin);
            if (i9 == 0 || i9 < -1 || i9 > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i9 + "\nThe InputStream implementation is buggy.");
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
        } catch (C0161z e) {
            e.f2540f = true;
            throw e;
        }
    }

    @Override // Z0.d
    public final void b(int i3) throws C0161z {
        if (this.f2484h != i3) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // Z0.d
    public final int f() {
        return this.f2485i + this.f2483g;
    }

    @Override // Z0.d
    public final boolean g() {
        return this.f2483g == this.e && !S(1);
    }

    @Override // Z0.d
    public final void j(int i3) {
        this.f2486j = i3;
        P();
    }

    @Override // Z0.d
    public final int l(int i3) throws C0161z {
        if (i3 < 0) {
            throw C0161z.d();
        }
        int i4 = this.f2485i + this.f2483g + i3;
        if (i4 < 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int i5 = this.f2486j;
        if (i4 > i5) {
            throw C0161z.e();
        }
        this.f2486j = i4;
        P();
        return i5;
    }

    @Override // Z0.d
    public final boolean m() {
        return N() != 0;
    }

    @Override // Z0.d
    public final C0143g n() throws IOException {
        int iM = M();
        int i3 = this.e;
        int i4 = this.f2483g;
        int i5 = i3 - i4;
        byte[] bArr = this.f2481d;
        if (iM <= i5 && iM > 0) {
            C0143g c0143gI = C0143g.i(bArr, i4, iM);
            this.f2483g += iM;
            return c0143gI;
        }
        if (iM == 0) {
            return C0143g.f2469h;
        }
        if (iM < 0) {
            throw C0161z.d();
        }
        byte[] bArrI = I(iM);
        if (bArrI != null) {
            return C0143g.i(bArrI, 0, bArrI.length);
        }
        int i6 = this.f2483g;
        int i7 = this.e;
        int length = i7 - i6;
        this.f2485i += i7;
        this.f2483g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListJ = J(iM - length);
        byte[] bArr2 = new byte[iM];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        for (byte[] bArr3 : arrayListJ) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0143g c0143g = C0143g.f2469h;
        return new C0143g(bArr2);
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
        int iM = M();
        return (-(iM & 1)) ^ (iM >>> 1);
    }

    @Override // Z0.d
    public final long z() {
        long jN = N();
        return (-(jN & 1)) ^ (jN >>> 1);
    }
}
