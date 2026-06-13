package com.google.crypto.tink.shaded.protobuf;

import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1277j extends AbstractC0870d {

    /* JADX INFO: renamed from: c */
    public final byte[] f3352c;

    /* JADX INFO: renamed from: d */
    public int f3353d;

    /* JADX INFO: renamed from: e */
    public int f3354e;

    /* JADX INFO: renamed from: f */
    public int f3355f;

    /* JADX INFO: renamed from: g */
    public final int f3356g;

    /* JADX INFO: renamed from: h */
    public int f3357h;

    /* JADX INFO: renamed from: i */
    public int f3358i = Integer.MAX_VALUE;

    public C1277j(byte[] bArr, int i3, int i4, boolean z3) {
        this.f3352c = bArr;
        this.f3353d = i4 + i3;
        this.f3355f = i3;
        this.f3356g = i3;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: A */
    public final String mo1576A() throws C1236C {
        int iM2813J = m2813J();
        if (iM2813J > 0) {
            int i3 = this.f3353d;
            int i4 = this.f3355f;
            if (iM2813J <= i3 - i4) {
                String str = new String(this.f3352c, i4, iM2813J, AbstractC1234A.f3270a);
                this.f3355f += iM2813J;
                return str;
            }
        }
        if (iM2813J == 0) {
            return "";
        }
        if (iM2813J < 0) {
            throw C1236C.m2636e();
        }
        throw C1236C.m2638g();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: B */
    public final String mo1577B() throws C1236C {
        int iM2813J = m2813J();
        if (iM2813J > 0) {
            int i3 = this.f3353d;
            int i4 = this.f3355f;
            if (iM2813J <= i3 - i4) {
                String strMo1045j = AbstractC1294r0.f3394a.mo1045j(this.f3352c, i4, iM2813J);
                this.f3355f += iM2813J;
                return strMo1045j;
            }
        }
        if (iM2813J == 0) {
            return "";
        }
        if (iM2813J <= 0) {
            throw C1236C.m2636e();
        }
        throw C1236C.m2638g();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: C */
    public final int mo1578C() throws C1236C {
        if (mo1586g()) {
            this.f3357h = 0;
            return 0;
        }
        int iM2813J = m2813J();
        this.f3357h = iM2813J;
        if ((iM2813J >>> 3) != 0) {
            return iM2813J;
        }
        throw C1236C.m2632a();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: D */
    public final int mo1579D() {
        return m2813J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: E */
    public final long mo1580E() {
        return m2814K();
    }

    /* JADX INFO: renamed from: H */
    public final int m2811H() throws C1236C {
        int i3 = this.f3355f;
        if (this.f3353d - i3 < 4) {
            throw C1236C.m2638g();
        }
        this.f3355f = i3 + 4;
        byte[] bArr = this.f3352c;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: I */
    public final long m2812I() throws C1236C {
        int i3 = this.f3355f;
        if (this.f3353d - i3 < 8) {
            throw C1236C.m2638g();
        }
        this.f3355f = i3 + 8;
        byte[] bArr = this.f3352c;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: J */
    public final int m2813J() {
        int i3;
        int i4 = this.f3355f;
        int i5 = this.f3353d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f3352c;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f3355f = i6;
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
                this.f3355f = i7;
                return i3;
            }
        }
        return (int) m2815L();
    }

    /* JADX INFO: renamed from: K */
    public final long m2814K() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f3355f;
        int i4 = this.f3353d;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f3352c;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f3355f = i5;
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
                this.f3355f = i6;
                return j3;
            }
        }
        return m2815L();
    }

    /* JADX INFO: renamed from: L */
    public final long m2815L() throws C1236C {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            int i4 = this.f3355f;
            if (i4 == this.f3353d) {
                throw C1236C.m2638g();
            }
            this.f3355f = i4 + 1;
            byte b3 = this.f3352c[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C1236C.m2635d();
    }

    /* JADX INFO: renamed from: M */
    public final void m2816M() {
        int i3 = this.f3353d + this.f3354e;
        this.f3353d = i3;
        int i4 = i3 - this.f3356g;
        int i5 = this.f3358i;
        if (i4 <= i5) {
            this.f3354e = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f3354e = i6;
        this.f3353d = i3 - i6;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: b */
    public final void mo1584b(int i3) throws C1236C {
        if (this.f3357h != i3) {
            throw new C1236C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: f */
    public final int mo1585f() {
        return this.f3355f - this.f3356g;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: g */
    public final boolean mo1586g() {
        return this.f3355f == this.f3353d;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: j */
    public final void mo1587j(int i3) {
        this.f3358i = i3;
        m2816M();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: l */
    public final int mo1589l(int i3) {
        if (i3 < 0) {
            throw C1236C.m2636e();
        }
        int iMo1585f = mo1585f() + i3;
        if (iMo1585f < 0) {
            throw C1236C.m2637f();
        }
        int i4 = this.f3358i;
        if (iMo1585f > i4) {
            throw C1236C.m2638g();
        }
        this.f3358i = iMo1585f;
        m2816M();
        return i4;
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: m */
    public final boolean mo1590m() {
        return m2814K() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.crypto.tink.shaded.protobuf.C1273h mo1592o() throws com.google.crypto.tink.shaded.protobuf.C1236C {
        /*
            r4 = this;
            int r0 = r4.m2813J()
            byte[] r1 = r4.f3352c
            if (r0 <= 0) goto L19
            int r2 = r4.f3353d
            int r3 = r4.f3355f
            int r2 = r2 - r3
            if (r0 > r2) goto L19
            com.google.crypto.tink.shaded.protobuf.h r1 = com.google.crypto.tink.shaded.protobuf.AbstractC1275i.m2809i(r1, r3, r0)
            int r2 = r4.f3355f
            int r2 = r2 + r0
            r4.f3355f = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            com.google.crypto.tink.shaded.protobuf.h r0 = com.google.crypto.tink.shaded.protobuf.AbstractC1275i.f3348g
            return r0
        L1e:
            if (r0 <= 0) goto L2f
            int r2 = r4.f3353d
            int r3 = r4.f3355f
            int r2 = r2 - r3
            if (r0 > r2) goto L2f
            int r0 = r0 + r3
            r4.f3355f = r0
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r3, r0)
            goto L35
        L2f:
            if (r0 > 0) goto L42
            if (r0 != 0) goto L3d
            byte[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC1234A.f3271b
        L35:
            com.google.crypto.tink.shaded.protobuf.h r1 = com.google.crypto.tink.shaded.protobuf.AbstractC1275i.f3348g
            com.google.crypto.tink.shaded.protobuf.h r1 = new com.google.crypto.tink.shaded.protobuf.h
            r1.<init>(r0)
            return r1
        L3d:
            com.google.crypto.tink.shaded.protobuf.C r0 = com.google.crypto.tink.shaded.protobuf.C1236C.m2636e()
            throw r0
        L42:
            com.google.crypto.tink.shaded.protobuf.C r0 = com.google.crypto.tink.shaded.protobuf.C1236C.m2638g()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1277j.mo1592o():com.google.crypto.tink.shaded.protobuf.h");
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: p */
    public final double mo1593p() {
        return Double.longBitsToDouble(m2812I());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: q */
    public final int mo1594q() {
        return m2813J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: r */
    public final int mo1595r() {
        return m2811H();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: s */
    public final long mo1596s() {
        return m2812I();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: t */
    public final float mo1597t() {
        return Float.intBitsToFloat(m2811H());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: u */
    public final int mo1598u() {
        return m2813J();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: v */
    public final long mo1599v() {
        return m2814K();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: w */
    public final int mo1600w() {
        return m2811H();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: x */
    public final long mo1601x() {
        return m2812I();
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: y */
    public final int mo1602y() {
        return AbstractC0870d.m1573d(m2813J());
    }

    @Override // p090Z0.AbstractC0870d
    /* JADX INFO: renamed from: z */
    public final long mo1603z() {
        return AbstractC0870d.m1574e(m2814K());
    }
}
