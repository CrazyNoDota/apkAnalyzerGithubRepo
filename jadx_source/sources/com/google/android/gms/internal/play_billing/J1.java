package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class J1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final J1 f2894f = new J1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f2897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2898d = -1;
    public boolean e;

    public J1(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f2895a = i3;
        this.f2896b = iArr;
        this.f2897c = objArr;
        this.e = z3;
    }

    public static J1 b() {
        return new J1(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iM0;
        int iU;
        int iM02;
        int i3 = this.f2898d;
        if (i3 != -1) {
            return i3;
        }
        int iM03 = 0;
        for (int i4 = 0; i4 < this.f2895a; i4++) {
            int i5 = this.f2896b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.f2897c[i4]).getClass();
                    iM02 = C0200b1.m0(i6 << 3) + 8;
                } else if (i7 == 2) {
                    int i8 = i6 << 3;
                    C0197a1 c0197a1 = (C0197a1) this.f2897c[i4];
                    int iM04 = C0200b1.m0(i8);
                    int i9 = c0197a1.i();
                    iM03 = C0200b1.m0(i9) + i9 + iM04 + iM03;
                } else if (i7 == 3) {
                    int iM05 = C0200b1.m0(i6 << 3);
                    iM0 = iM05 + iM05;
                    iU = ((J1) this.f2897c[i4]).a();
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(new C0239o1());
                    }
                    ((Integer) this.f2897c[i4]).getClass();
                    iM02 = C0200b1.m0(i6 << 3) + 4;
                }
                iM03 = iM02 + iM03;
            } else {
                int i10 = i6 << 3;
                long jLongValue = ((Long) this.f2897c[i4]).longValue();
                iM0 = C0200b1.m0(i10);
                iU = C0200b1.U(jLongValue);
            }
            iM03 = iU + iM0 + iM03;
        }
        this.f2898d = iM03;
        return iM03;
    }

    public final void c(int i3, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        e(this.f2895a + 1);
        int[] iArr = this.f2896b;
        int i4 = this.f2895a;
        iArr[i4] = i3;
        this.f2897c[i4] = obj;
        this.f2895a = i4 + 1;
    }

    public final void d(C0253t1 c0253t1) {
        if (this.f2895a != 0) {
            for (int i3 = 0; i3 < this.f2895a; i3++) {
                int i4 = this.f2896b[i3];
                Object obj = this.f2897c[i3];
                int i5 = i4 & 7;
                int i6 = i4 >>> 3;
                if (i5 == 0) {
                    c0253t1.r(((Long) obj).longValue(), i6);
                } else if (i5 == 1) {
                    c0253t1.n(((Long) obj).longValue(), i6);
                } else if (i5 == 2) {
                    c0253t1.i(i6, (C0197a1) obj);
                } else if (i5 == 3) {
                    ((C0200b1) c0253t1.f3080a).e0(i6, 3);
                    ((J1) obj).d(c0253t1);
                    ((C0200b1) c0253t1.f3080a).e0(i6, 4);
                } else {
                    if (i5 != 5) {
                        throw new RuntimeException(new C0239o1());
                    }
                    c0253t1.m(i6, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i3) {
        int[] iArr = this.f2896b;
        if (i3 > iArr.length) {
            int i4 = this.f2895a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f2896b = Arrays.copyOf(iArr, i3);
            this.f2897c = Arrays.copyOf(this.f2897c, i3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof J1)) {
            return false;
        }
        J1 j12 = (J1) obj;
        int i3 = this.f2895a;
        if (i3 == j12.f2895a) {
            int[] iArr = this.f2896b;
            int[] iArr2 = j12.f2896b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f2897c;
                    Object[] objArr2 = j12.f2897c;
                    int i5 = this.f2895a;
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
        int i3 = this.f2895a;
        int i4 = i3 + 527;
        int[] iArr = this.f2896b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = ((i4 * 31) + i5) * 31;
        Object[] objArr = this.f2897c;
        int i8 = this.f2895a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
