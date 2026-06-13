package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0923c0 {

    /* JADX INFO: renamed from: f */
    public static final C0923c0 f2575f = new C0923c0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f2576a;

    /* JADX INFO: renamed from: b */
    public int[] f2577b;

    /* JADX INFO: renamed from: c */
    public Object[] f2578c;

    /* JADX INFO: renamed from: d */
    public int f2579d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f2580e;

    public C0923c0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f2576a = i3;
        this.f2577b = iArr;
        this.f2578c = objArr;
        this.f2580e = z3;
    }

    /* JADX INFO: renamed from: a */
    public final void m1933a(int i3) {
        int[] iArr = this.f2577b;
        if (i3 > iArr.length) {
            int i4 = this.f2576a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f2577b = Arrays.copyOf(iArr, i3);
            this.f2578c = Arrays.copyOf(this.f2578c, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m1934b() {
        int iM2063i1;
        int i3 = this.f2579d;
        if (i3 != -1) {
            return i3;
        }
        int iM1934b = 0;
        for (int i4 = 0; i4 < this.f2576a; i4++) {
            int i5 = this.f2577b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                iM2063i1 = C0940l.m2063i1(((Long) this.f2578c[i4]).longValue(), i6);
            } else if (i7 == 1) {
                ((Long) this.f2578c[i4]).getClass();
                iM2063i1 = C0940l.m2049U0(i6);
            } else if (i7 == 2) {
                iM2063i1 = C0940l.m2045Q0(i6, (C0930g) this.f2578c[i4]);
            } else if (i7 == 3) {
                iM1934b = ((C0923c0) this.f2578c[i4]).m1934b() + (C0940l.m2060f1(i6) * 2) + iM1934b;
            } else {
                if (i7 != 5) {
                    throw new IllegalStateException(C0961z.m2111b());
                }
                ((Integer) this.f2578c[i4]).getClass();
                iM2063i1 = C0940l.m2048T0(i6);
            }
            iM1934b = iM2063i1 + iM1934b;
        }
        this.f2579d = iM1934b;
        return iM1934b;
    }

    /* JADX INFO: renamed from: c */
    public final void m1935c(int i3, Object obj) {
        if (!this.f2580e) {
            throw new UnsupportedOperationException();
        }
        m1933a(this.f2576a + 1);
        int[] iArr = this.f2577b;
        int i4 = this.f2576a;
        iArr[i4] = i3;
        this.f2578c[i4] = obj;
        this.f2576a = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m1936d(C0897E c0897e) {
        if (this.f2576a == 0) {
            return;
        }
        c0897e.getClass();
        for (int i3 = 0; i3 < this.f2576a; i3++) {
            int i4 = this.f2577b[i3];
            Object obj = this.f2578c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                c0897e.m1810j(((Long) obj).longValue(), i5);
            } else if (i6 == 1) {
                c0897e.m1806f(((Long) obj).longValue(), i5);
            } else if (i6 == 2) {
                c0897e.m1802b(i5, (C0930g) obj);
            } else if (i6 == 3) {
                C0940l c0940l = (C0940l) c0897e.f2515a;
                c0940l.m2089z1(i5, 3);
                ((C0923c0) obj).m1936d(c0897e);
                c0940l.m2089z1(i5, 4);
            } else {
                if (i6 != 5) {
                    throw new RuntimeException(C0961z.m2111b());
                }
                c0897e.m1805e(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0923c0)) {
            return false;
        }
        C0923c0 c0923c0 = (C0923c0) obj;
        int i3 = this.f2576a;
        if (i3 == c0923c0.f2576a) {
            int[] iArr = this.f2577b;
            int[] iArr2 = c0923c0.f2577b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f2578c;
                    Object[] objArr2 = c0923c0.f2578c;
                    int i5 = this.f2576a;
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
        int i3 = this.f2576a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f2577b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.f2578c;
        int i8 = this.f2576a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
