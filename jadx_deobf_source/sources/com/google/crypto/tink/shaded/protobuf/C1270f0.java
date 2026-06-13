package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0938k;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1270f0 {

    /* JADX INFO: renamed from: f */
    public static final C1270f0 f3338f = new C1270f0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f3339a;

    /* JADX INFO: renamed from: b */
    public int[] f3340b;

    /* JADX INFO: renamed from: c */
    public Object[] f3341c;

    /* JADX INFO: renamed from: d */
    public int f3342d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f3343e;

    public C1270f0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f3339a = i3;
        this.f3340b = iArr;
        this.f3341c = objArr;
        this.f3343e = z3;
    }

    /* JADX INFO: renamed from: c */
    public static C1270f0 m2796c() {
        return new C1270f0(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m2797a(int i3) {
        int[] iArr = this.f3340b;
        if (i3 > iArr.length) {
            int i4 = this.f3339a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f3340b = Arrays.copyOf(iArr, i3);
            this.f3341c = Arrays.copyOf(this.f3341c, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m2798b() {
        int iM2851i0;
        int i3 = this.f3342d;
        if (i3 != -1) {
            return i3;
        }
        int iM2798b = 0;
        for (int i4 = 0; i4 < this.f3339a; i4++) {
            int i5 = this.f3340b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                iM2851i0 = C1281l.m2851i0(((Long) this.f3341c[i4]).longValue(), i6);
            } else if (i7 == 1) {
                ((Long) this.f3341c[i4]).getClass();
                iM2851i0 = C1281l.m2836T(i6);
            } else if (i7 == 2) {
                iM2851i0 = C1281l.m2831O(i6, (AbstractC1275i) this.f3341c[i4]);
            } else if (i7 == 3) {
                iM2798b = ((C1270f0) this.f3341c[i4]).m2798b() + (C1281l.m2848f0(i6) * 2) + iM2798b;
            } else {
                if (i7 != 5) {
                    throw new IllegalStateException(C1236C.m2634c());
                }
                ((Integer) this.f3341c[i4]).getClass();
                iM2851i0 = C1281l.m2835S(i6);
            }
            iM2798b = iM2851i0 + iM2798b;
        }
        this.f3342d = iM2798b;
        return iM2798b;
    }

    /* JADX INFO: renamed from: d */
    public final void m2799d(int i3, Object obj) {
        if (!this.f3343e) {
            throw new UnsupportedOperationException();
        }
        m2797a(this.f3339a + 1);
        int[] iArr = this.f3340b;
        int i4 = this.f3339a;
        iArr[i4] = i3;
        this.f3341c[i4] = obj;
        this.f3339a = i4 + 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m2800e(C1245L c1245l) throws C0938k {
        if (this.f3339a == 0) {
            return;
        }
        c1245l.getClass();
        for (int i3 = 0; i3 < this.f3339a; i3++) {
            int i4 = this.f3340b[i3];
            Object obj = this.f3341c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                c1245l.m2661j(((Long) obj).longValue(), i5);
            } else if (i6 == 1) {
                c1245l.m2657f(((Long) obj).longValue(), i5);
            } else if (i6 == 2) {
                c1245l.m2653b(i5, (AbstractC1275i) obj);
            } else if (i6 == 3) {
                C1281l c1281l = (C1281l) c1245l.f3290a;
                c1281l.m2860r0(i5, 3);
                ((C1270f0) obj).m2800e(c1245l);
                c1281l.m2860r0(i5, 4);
            } else {
                if (i6 != 5) {
                    throw new RuntimeException(C1236C.m2634c());
                }
                c1245l.m2656e(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1270f0)) {
            return false;
        }
        C1270f0 c1270f0 = (C1270f0) obj;
        int i3 = this.f3339a;
        if (i3 == c1270f0.f3339a) {
            int[] iArr = this.f3340b;
            int[] iArr2 = c1270f0.f3340b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f3341c;
                    Object[] objArr2 = c1270f0.f3341c;
                    int i5 = this.f3339a;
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
        int i3 = this.f3339a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f3340b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.f3341c;
        int i8 = this.f3339a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
