package androidx.datastore.preferences.protobuf;

import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0932h extends AbstractC0870d {

    /* JADX INFO: renamed from: c */
    public final byte[] f2593c;

    /* JADX INFO: renamed from: d */
    public int f2594d;

    /* JADX INFO: renamed from: e */
    public int f2595e;

    /* JADX INFO: renamed from: f */
    public int f2596f;

    /* JADX INFO: renamed from: g */
    public final int f2597g;

    /* JADX INFO: renamed from: h */
    public int f2598h;

    /* JADX INFO: renamed from: i */
    public int f2599i = Integer.MAX_VALUE;

    public C0932h(byte[] bArr, int i3, int i4, boolean z3) {
        this.f2593c = bArr;
        this.f2594d = i4 + i3;
        this.f2596f = i3;
        this.f2597g = i3;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: A */
    public final String mo1576A() throws C0961z {
        int iM1958J = m1958J();
        if (iM1958J > 0) {
            int i3 = this.f2594d;
            int i4 = this.f2596f;
            if (iM1958J <= i3 - i4) {
                String str = new String(this.f2593c, i4, iM1958J, AbstractC0959x.f2663a);
                this.f2596f += iM1958J;
                return str;
            }
        }
        if (iM1958J == 0) {
            return "";
        }
        if (iM1958J < 0) {
            throw C0961z.m2113d();
        }
        throw C0961z.m2114e();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: B */
    public final String mo1577B() throws C0961z {
        int iM1958J = m1958J();
        if (iM1958J > 0) {
            int i3 = this.f2594d;
            int i4 = this.f2596f;
            if (iM1958J <= i3 - i4) {
                String strMo1689S = AbstractC0941l0.f2629a.mo1689S(this.f2593c, i4, iM1958J);
                this.f2596f += iM1958J;
                return strMo1689S;
            }
        }
        if (iM1958J == 0) {
            return "";
        }
        if (iM1958J <= 0) {
            throw C0961z.m2113d();
        }
        throw C0961z.m2114e();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: C */
    public final int mo1578C() throws C0961z {
        if (mo1586g()) {
            this.f2598h = 0;
            return 0;
        }
        int iM1958J = m1958J();
        this.f2598h = iM1958J;
        if ((iM1958J >>> 3) != 0) {
            return iM1958J;
        }
        throw new C0961z("Protocol message contained an invalid tag (zero).");
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: D */
    public final int mo1579D() {
        return m1958J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: E */
    public final long mo1580E() {
        return m1959K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: F */
    public final boolean mo1581F(int i3) throws C0961z {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                m1962N(8);
                return true;
            }
            if (i4 == 2) {
                m1962N(m1958J());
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
            m1962N(4);
            return true;
        }
        int i6 = this.f2594d - this.f2596f;
        byte[] bArr = this.f2593c;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f2596f;
                this.f2596f = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw C0961z.m2112c();
        }
        while (i5 < 10) {
            int i8 = this.f2596f;
            if (i8 == this.f2594d) {
                throw C0961z.m2114e();
            }
            this.f2596f = i8 + 1;
            if (bArr[i8] < 0) {
                i5++;
            }
        }
        throw C0961z.m2112c();
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final int m1956H() throws C0961z {
        int i3 = this.f2596f;
        if (this.f2594d - i3 < 4) {
            throw C0961z.m2114e();
        }
        this.f2596f = i3 + 4;
        byte[] bArr = this.f2593c;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: I */
    public final long m1957I() throws C0961z {
        int i3 = this.f2596f;
        if (this.f2594d - i3 < 8) {
            throw C0961z.m2114e();
        }
        this.f2596f = i3 + 8;
        byte[] bArr = this.f2593c;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: J */
    public final int m1958J() {
        int i3;
        int i4 = this.f2596f;
        int i5 = this.f2594d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f2593c;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f2596f = i6;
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
                this.f2596f = i7;
                return i3;
            }
        }
        return (int) m1960L();
    }

    /* JADX INFO: renamed from: K */
    public final long m1959K() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f2596f;
        int i4 = this.f2594d;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f2593c;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f2596f = i5;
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
                this.f2596f = i6;
                return j3;
            }
        }
        return m1960L();
    }

    /* JADX INFO: renamed from: L */
    public final long m1960L() throws C0961z {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            int i4 = this.f2596f;
            if (i4 == this.f2594d) {
                throw C0961z.m2114e();
            }
            this.f2596f = i4 + 1;
            byte b3 = this.f2593c[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C0961z.m2112c();
    }

    /* JADX INFO: renamed from: M */
    public final void m1961M() {
        int i3 = this.f2594d + this.f2595e;
        this.f2594d = i3;
        int i4 = i3 - this.f2597g;
        int i5 = this.f2599i;
        if (i4 <= i5) {
            this.f2595e = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f2595e = i6;
        this.f2594d = i3 - i6;
    }

    /* JADX INFO: renamed from: N */
    public final void m1962N(int i3) throws C0961z {
        if (i3 >= 0) {
            int i4 = this.f2594d;
            int i5 = this.f2596f;
            if (i3 <= i4 - i5) {
                this.f2596f = i5 + i3;
                return;
            }
        }
        if (i3 >= 0) {
            throw C0961z.m2114e();
        }
        throw C0961z.m2113d();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: b */
    public final void mo1584b(int i3) throws C0961z {
        if (this.f2598h != i3) {
            throw new C0961z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: f */
    public final int mo1585f() {
        return this.f2596f - this.f2597g;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: g */
    public final boolean mo1586g() {
        return this.f2596f == this.f2594d;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: j */
    public final void mo1587j(int i3) {
        this.f2599i = i3;
        m1961M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: l */
    public final int mo1589l(int i3) throws C0961z {
        if (i3 < 0) {
            throw C0961z.m2113d();
        }
        int iMo1585f = mo1585f() + i3;
        if (iMo1585f < 0) {
            throw new C0961z("Failed to parse the message.");
        }
        int i4 = this.f2599i;
        if (iMo1585f > i4) {
            throw C0961z.m2114e();
        }
        this.f2599i = iMo1585f;
        m1961M();
        return i4;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: m */
    public final boolean mo1590m() {
        return m1959K() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.preferences.protobuf.C0930g mo1591n() throws androidx.datastore.preferences.protobuf.C0961z {
        /*
            r4 = this;
            int r0 = r4.m1958J()
            byte[] r1 = r4.f2593c
            if (r0 <= 0) goto L19
            int r2 = r4.f2594d
            int r3 = r4.f2596f
            int r2 = r2 - r3
            if (r0 > r2) goto L19
            androidx.datastore.preferences.protobuf.g r1 = androidx.datastore.preferences.protobuf.C0930g.m1954i(r1, r3, r0)
            int r2 = r4.f2596f
            int r2 = r2 + r0
            r4.f2596f = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            androidx.datastore.preferences.protobuf.g r0 = androidx.datastore.preferences.protobuf.C0930g.f2589h
            return r0
        L1e:
            if (r0 <= 0) goto L2f
            int r2 = r4.f2594d
            int r3 = r4.f2596f
            int r2 = r2 - r3
            if (r0 > r2) goto L2f
            int r0 = r0 + r3
            r4.f2596f = r0
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r3, r0)
            goto L35
        L2f:
            if (r0 > 0) goto L42
            if (r0 != 0) goto L3d
            byte[] r0 = androidx.datastore.preferences.protobuf.AbstractC0959x.f2664b
        L35:
            androidx.datastore.preferences.protobuf.g r1 = androidx.datastore.preferences.protobuf.C0930g.f2589h
            androidx.datastore.preferences.protobuf.g r1 = new androidx.datastore.preferences.protobuf.g
            r1.<init>(r0)
            return r1
        L3d:
            androidx.datastore.preferences.protobuf.z r0 = androidx.datastore.preferences.protobuf.C0961z.m2113d()
            throw r0
        L42:
            androidx.datastore.preferences.protobuf.z r0 = androidx.datastore.preferences.protobuf.C0961z.m2114e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0932h.mo1591n():androidx.datastore.preferences.protobuf.g");
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: p */
    public final double mo1593p() {
        return Double.longBitsToDouble(m1957I());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: q */
    public final int mo1594q() {
        return m1958J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: r */
    public final int mo1595r() {
        return m1956H();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: s */
    public final long mo1596s() {
        return m1957I();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: t */
    public final float mo1597t() {
        return Float.intBitsToFloat(m1956H());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: u */
    public final int mo1598u() {
        return m1958J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: v */
    public final long mo1599v() {
        return m1959K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: w */
    public final int mo1600w() {
        return m1956H();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: x */
    public final long mo1601x() {
        return m1957I();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: y */
    public final int mo1602y() {
        int iM1958J = m1958J();
        return (-(iM1958J & 1)) ^ (iM1958J >>> 1);
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: z */
    public final long mo1603z() {
        long jM1959K = m1959K();
        return (-(jM1959K & 1)) ^ (jM1959K >>> 1);
    }
}
