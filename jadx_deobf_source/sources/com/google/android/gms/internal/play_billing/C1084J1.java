package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1084J1 {

    /* JADX INFO: renamed from: f */
    public static final C1084J1 f3032f = new C1084J1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f3033a;

    /* JADX INFO: renamed from: b */
    public int[] f3034b;

    /* JADX INFO: renamed from: c */
    public Object[] f3035c;

    /* JADX INFO: renamed from: d */
    public int f3036d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f3037e;

    public C1084J1(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f3033a = i3;
        this.f3034b = iArr;
        this.f3035c = objArr;
        this.f3037e = z3;
    }

    /* JADX INFO: renamed from: b */
    public static C1084J1 m2339b() {
        return new C1084J1(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m2340a() {
        int iM2435m0;
        int iM2431U;
        int iM2435m02;
        int i3 = this.f3036d;
        if (i3 != -1) {
            return i3;
        }
        int iM2435m03 = 0;
        for (int i4 = 0; i4 < this.f3033a; i4++) {
            int i5 = this.f3034b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.f3035c[i4]).getClass();
                    iM2435m02 = C1138b1.m2435m0(i6 << 3) + 8;
                } else if (i7 == 2) {
                    int i8 = i6 << 3;
                    C1134a1 c1134a1 = (C1134a1) this.f3035c[i4];
                    int iM2435m04 = C1138b1.m2435m0(i8);
                    int iMo2412i = c1134a1.mo2412i();
                    iM2435m03 = C1138b1.m2435m0(iMo2412i) + iMo2412i + iM2435m04 + iM2435m03;
                } else if (i7 == 3) {
                    int iM2435m05 = C1138b1.m2435m0(i6 << 3);
                    iM2435m0 = iM2435m05 + iM2435m05;
                    iM2431U = ((C1084J1) this.f3035c[i4]).m2340a();
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(new C1190o1());
                    }
                    ((Integer) this.f3035c[i4]).getClass();
                    iM2435m02 = C1138b1.m2435m0(i6 << 3) + 4;
                }
                iM2435m03 = iM2435m02 + iM2435m03;
            } else {
                int i9 = i6 << 3;
                long jLongValue = ((Long) this.f3035c[i4]).longValue();
                iM2435m0 = C1138b1.m2435m0(i9);
                iM2431U = C1138b1.m2431U(jLongValue);
            }
            iM2435m03 = iM2431U + iM2435m0 + iM2435m03;
        }
        this.f3036d = iM2435m03;
        return iM2435m03;
    }

    /* JADX INFO: renamed from: c */
    public final void m2341c(int i3, Object obj) {
        if (!this.f3037e) {
            throw new UnsupportedOperationException();
        }
        m2343e(this.f3033a + 1);
        int[] iArr = this.f3034b;
        int i4 = this.f3033a;
        iArr[i4] = i3;
        this.f3035c[i4] = obj;
        this.f3033a = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m2342d(C1210t1 c1210t1) {
        if (this.f3033a != 0) {
            for (int i3 = 0; i3 < this.f3033a; i3++) {
                int i4 = this.f3034b[i3];
                Object obj = this.f3035c[i3];
                int i5 = i4 & 7;
                int i6 = i4 >>> 3;
                if (i5 == 0) {
                    c1210t1.m2580r(((Long) obj).longValue(), i6);
                } else if (i5 == 1) {
                    c1210t1.m2576n(((Long) obj).longValue(), i6);
                } else if (i5 == 2) {
                    c1210t1.m2571i(i6, (C1134a1) obj);
                } else if (i5 == 3) {
                    ((C1138b1) c1210t1.f3221a).m2445e0(i6, 3);
                    ((C1084J1) obj).m2342d(c1210t1);
                    ((C1138b1) c1210t1.f3221a).m2445e0(i6, 4);
                } else {
                    if (i5 != 5) {
                        throw new RuntimeException(new C1190o1());
                    }
                    c1210t1.m2575m(i6, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2343e(int i3) {
        int[] iArr = this.f3034b;
        if (i3 > iArr.length) {
            int i4 = this.f3033a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f3034b = Arrays.copyOf(iArr, i3);
            this.f3035c = Arrays.copyOf(this.f3035c, i3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1084J1)) {
            return false;
        }
        C1084J1 c1084j1 = (C1084J1) obj;
        int i3 = this.f3033a;
        if (i3 == c1084j1.f3033a) {
            int[] iArr = this.f3034b;
            int[] iArr2 = c1084j1.f3034b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f3035c;
                    Object[] objArr2 = c1084j1.f3035c;
                    int i5 = this.f3033a;
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (objArr[i6].equals(objArr2[i6])) {
                        }
                    }
                    return true;
                }
                if (iArr[i4] != iArr2[i4]) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f3033a;
        int i4 = i3 + 527;
        int[] iArr = this.f3034b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = ((i4 * 31) + i5) * 31;
        Object[] objArr = this.f3035c;
        int i8 = this.f3033a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
