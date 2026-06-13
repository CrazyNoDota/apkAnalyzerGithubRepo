package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0147k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f0 f3195f = new f0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f3197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3199d = -1;
    public boolean e;

    public f0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f3196a = i3;
        this.f3197b = iArr;
        this.f3198c = objArr;
        this.e = z3;
    }

    public static f0 c() {
        return new f0(0, new int[8], new Object[8], true);
    }

    public final void a(int i3) {
        int[] iArr = this.f3197b;
        if (i3 > iArr.length) {
            int i4 = this.f3196a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f3197b = Arrays.copyOf(iArr, i3);
            this.f3198c = Arrays.copyOf(this.f3198c, i3);
        }
    }

    public final int b() {
        int iI0;
        int i3 = this.f3199d;
        if (i3 != -1) {
            return i3;
        }
        int iB = 0;
        for (int i4 = 0; i4 < this.f3196a; i4++) {
            int i5 = this.f3197b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                iI0 = C0283l.i0(((Long) this.f3198c[i4]).longValue(), i6);
            } else if (i7 == 1) {
                ((Long) this.f3198c[i4]).getClass();
                iI0 = C0283l.T(i6);
            } else if (i7 == 2) {
                iI0 = C0283l.O(i6, (AbstractC0280i) this.f3198c[i4]);
            } else if (i7 == 3) {
                iB = ((f0) this.f3198c[i4]).b() + (C0283l.f0(i6) * 2) + iB;
            } else {
                if (i7 != 5) {
                    throw new IllegalStateException(C.c());
                }
                ((Integer) this.f3198c[i4]).getClass();
                iI0 = C0283l.S(i6);
            }
            iB = iI0 + iB;
        }
        this.f3199d = iB;
        return iB;
    }

    public final void d(int i3, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        a(this.f3196a + 1);
        int[] iArr = this.f3197b;
        int i4 = this.f3196a;
        iArr[i4] = i3;
        this.f3198c[i4] = obj;
        this.f3196a = i4 + 1;
    }

    public final void e(L l3) throws C0147k {
        if (this.f3196a == 0) {
            return;
        }
        l3.getClass();
        for (int i3 = 0; i3 < this.f3196a; i3++) {
            int i4 = this.f3197b[i3];
            Object obj = this.f3198c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                l3.j(((Long) obj).longValue(), i5);
            } else if (i6 == 1) {
                l3.f(((Long) obj).longValue(), i5);
            } else if (i6 == 2) {
                l3.b(i5, (AbstractC0280i) obj);
            } else if (i6 == 3) {
                C0283l c0283l = (C0283l) l3.f3148a;
                c0283l.r0(i5, 3);
                ((f0) obj).e(l3);
                c0283l.r0(i5, 4);
            } else {
                if (i6 != 5) {
                    throw new RuntimeException(C.c());
                }
                l3.e(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        int i3 = this.f3196a;
        if (i3 == f0Var.f3196a) {
            int[] iArr = this.f3197b;
            int[] iArr2 = f0Var.f3197b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f3198c;
                    Object[] objArr2 = f0Var.f3198c;
                    int i5 = this.f3196a;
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
        int i3 = this.f3196a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f3197b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.f3198c;
        int i8 = this.f3196a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
