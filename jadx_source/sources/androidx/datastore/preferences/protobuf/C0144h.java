package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0144h extends Z0.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f2473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2474d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2478i = Integer.MAX_VALUE;

    public C0144h(byte[] bArr, int i3, int i4, boolean z3) {
        this.f2473c = bArr;
        this.f2474d = i4 + i3;
        this.f2475f = i3;
        this.f2476g = i3;
    }

    @Override // Z0.d
    public final String A() throws C0161z {
        int iJ = J();
        if (iJ > 0) {
            int i3 = this.f2474d;
            int i4 = this.f2475f;
            if (iJ <= i3 - i4) {
                String str = new String(this.f2473c, i4, iJ, AbstractC0159x.f2538a);
                this.f2475f += iJ;
                return str;
            }
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ < 0) {
            throw C0161z.d();
        }
        throw C0161z.e();
    }

    @Override // Z0.d
    public final String B() throws C0161z {
        int iJ = J();
        if (iJ > 0) {
            int i3 = this.f2474d;
            int i4 = this.f2475f;
            if (iJ <= i3 - i4) {
                String strS = l0.f2504a.S(this.f2473c, i4, iJ);
                this.f2475f += iJ;
                return strS;
            }
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ <= 0) {
            throw C0161z.d();
        }
        throw C0161z.e();
    }

    @Override // Z0.d
    public final int C() throws C0161z {
        if (g()) {
            this.f2477h = 0;
            return 0;
        }
        int iJ = J();
        this.f2477h = iJ;
        if ((iJ >>> 3) != 0) {
            return iJ;
        }
        throw new C0161z("Protocol message contained an invalid tag (zero).");
    }

    @Override // Z0.d
    public final int D() {
        return J();
    }

    @Override // Z0.d
    public final long E() {
        return K();
    }

    @Override // Z0.d
    public final boolean F(int i3) throws C0161z {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                N(8);
                return true;
            }
            if (i4 == 2) {
                N(J());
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
            N(4);
            return true;
        }
        int i6 = this.f2474d - this.f2475f;
        byte[] bArr = this.f2473c;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f2475f;
                this.f2475f = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw C0161z.c();
        }
        while (i5 < 10) {
            int i8 = this.f2475f;
            if (i8 == this.f2474d) {
                throw C0161z.e();
            }
            this.f2475f = i8 + 1;
            if (bArr[i8] < 0) {
                i5++;
            }
        }
        throw C0161z.c();
        return true;
    }

    public final int H() throws C0161z {
        int i3 = this.f2475f;
        if (this.f2474d - i3 < 4) {
            throw C0161z.e();
        }
        this.f2475f = i3 + 4;
        byte[] bArr = this.f2473c;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long I() throws C0161z {
        int i3 = this.f2475f;
        if (this.f2474d - i3 < 8) {
            throw C0161z.e();
        }
        this.f2475f = i3 + 8;
        byte[] bArr = this.f2473c;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int J() {
        int i3;
        int i4 = this.f2475f;
        int i5 = this.f2474d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f2473c;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f2475f = i6;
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
                this.f2475f = i7;
                return i3;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f2475f;
        int i4 = this.f2474d;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f2473c;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f2475f = i5;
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
                this.f2475f = i6;
                return j3;
            }
        }
        return L();
    }

    public final long L() throws C0161z {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            int i4 = this.f2475f;
            if (i4 == this.f2474d) {
                throw C0161z.e();
            }
            this.f2475f = i4 + 1;
            byte b3 = this.f2473c[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C0161z.c();
    }

    public final void M() {
        int i3 = this.f2474d + this.e;
        this.f2474d = i3;
        int i4 = i3 - this.f2476g;
        int i5 = this.f2478i;
        if (i4 <= i5) {
            this.e = 0;
            return;
        }
        int i6 = i4 - i5;
        this.e = i6;
        this.f2474d = i3 - i6;
    }

    public final void N(int i3) throws C0161z {
        if (i3 >= 0) {
            int i4 = this.f2474d;
            int i5 = this.f2475f;
            if (i3 <= i4 - i5) {
                this.f2475f = i5 + i3;
                return;
            }
        }
        if (i3 >= 0) {
            throw C0161z.e();
        }
        throw C0161z.d();
    }

    @Override // Z0.d
    public final void b(int i3) throws C0161z {
        if (this.f2477h != i3) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // Z0.d
    public final int f() {
        return this.f2475f - this.f2476g;
    }

    @Override // Z0.d
    public final boolean g() {
        return this.f2475f == this.f2474d;
    }

    @Override // Z0.d
    public final void j(int i3) {
        this.f2478i = i3;
        M();
    }

    @Override // Z0.d
    public final int l(int i3) throws C0161z {
        if (i3 < 0) {
            throw C0161z.d();
        }
        int iF = f() + i3;
        if (iF < 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int i4 = this.f2478i;
        if (iF > i4) {
            throw C0161z.e();
        }
        this.f2478i = iF;
        M();
        return i4;
    }

    @Override // Z0.d
    public final boolean m() {
        return K() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // Z0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.preferences.protobuf.C0143g n() throws androidx.datastore.preferences.protobuf.C0161z {
        /*
            r4 = this;
            int r0 = r4.J()
            byte[] r1 = r4.f2473c
            if (r0 <= 0) goto L19
            int r2 = r4.f2474d
            int r3 = r4.f2475f
            int r2 = r2 - r3
            if (r0 > r2) goto L19
            androidx.datastore.preferences.protobuf.g r1 = androidx.datastore.preferences.protobuf.C0143g.i(r1, r3, r0)
            int r2 = r4.f2475f
            int r2 = r2 + r0
            r4.f2475f = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            androidx.datastore.preferences.protobuf.g r0 = androidx.datastore.preferences.protobuf.C0143g.f2469h
            return r0
        L1e:
            if (r0 <= 0) goto L2f
            int r2 = r4.f2474d
            int r3 = r4.f2475f
            int r2 = r2 - r3
            if (r0 > r2) goto L2f
            int r0 = r0 + r3
            r4.f2475f = r0
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r3, r0)
            goto L35
        L2f:
            if (r0 > 0) goto L42
            if (r0 != 0) goto L3d
            byte[] r0 = androidx.datastore.preferences.protobuf.AbstractC0159x.f2539b
        L35:
            androidx.datastore.preferences.protobuf.g r1 = androidx.datastore.preferences.protobuf.C0143g.f2469h
            androidx.datastore.preferences.protobuf.g r1 = new androidx.datastore.preferences.protobuf.g
            r1.<init>(r0)
            return r1
        L3d:
            androidx.datastore.preferences.protobuf.z r0 = androidx.datastore.preferences.protobuf.C0161z.d()
            throw r0
        L42:
            androidx.datastore.preferences.protobuf.z r0 = androidx.datastore.preferences.protobuf.C0161z.e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0144h.n():androidx.datastore.preferences.protobuf.g");
    }

    @Override // Z0.d
    public final double p() {
        return Double.longBitsToDouble(I());
    }

    @Override // Z0.d
    public final int q() {
        return J();
    }

    @Override // Z0.d
    public final int r() {
        return H();
    }

    @Override // Z0.d
    public final long s() {
        return I();
    }

    @Override // Z0.d
    public final float t() {
        return Float.intBitsToFloat(H());
    }

    @Override // Z0.d
    public final int u() {
        return J();
    }

    @Override // Z0.d
    public final long v() {
        return K();
    }

    @Override // Z0.d
    public final int w() {
        return H();
    }

    @Override // Z0.d
    public final long x() {
        return I();
    }

    @Override // Z0.d
    public final int y() {
        int iJ = J();
        return (-(iJ & 1)) ^ (iJ >>> 1);
    }

    @Override // Z0.d
    public final long z() {
        long jK = K();
        return (-(jK & 1)) ^ (jK >>> 1);
    }
}
