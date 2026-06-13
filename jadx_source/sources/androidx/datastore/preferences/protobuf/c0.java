package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f2456f = new c0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f2459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2460d = -1;
    public boolean e;

    public c0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f2457a = i3;
        this.f2458b = iArr;
        this.f2459c = objArr;
        this.e = z3;
    }

    public final void a(int i3) {
        int[] iArr = this.f2458b;
        if (i3 > iArr.length) {
            int i4 = this.f2457a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f2458b = Arrays.copyOf(iArr, i3);
            this.f2459c = Arrays.copyOf(this.f2459c, i3);
        }
    }

    public final int b() {
        int iI1;
        int i3 = this.f2460d;
        if (i3 != -1) {
            return i3;
        }
        int iB = 0;
        for (int i4 = 0; i4 < this.f2457a; i4++) {
            int i5 = this.f2458b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                iI1 = C0148l.i1(((Long) this.f2459c[i4]).longValue(), i6);
            } else if (i7 == 1) {
                ((Long) this.f2459c[i4]).getClass();
                iI1 = C0148l.U0(i6);
            } else if (i7 == 2) {
                iI1 = C0148l.Q0(i6, (C0143g) this.f2459c[i4]);
            } else if (i7 == 3) {
                iB = ((c0) this.f2459c[i4]).b() + (C0148l.f1(i6) * 2) + iB;
            } else {
                if (i7 != 5) {
                    throw new IllegalStateException(C0161z.b());
                }
                ((Integer) this.f2459c[i4]).getClass();
                iI1 = C0148l.T0(i6);
            }
            iB = iI1 + iB;
        }
        this.f2460d = iB;
        return iB;
    }

    public final void c(int i3, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        a(this.f2457a + 1);
        int[] iArr = this.f2458b;
        int i4 = this.f2457a;
        iArr[i4] = i3;
        this.f2459c[i4] = obj;
        this.f2457a = i4 + 1;
    }

    public final void d(E e) {
        if (this.f2457a == 0) {
            return;
        }
        e.getClass();
        for (int i3 = 0; i3 < this.f2457a; i3++) {
            int i4 = this.f2458b[i3];
            Object obj = this.f2459c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                e.j(((Long) obj).longValue(), i5);
            } else if (i6 == 1) {
                e.f(((Long) obj).longValue(), i5);
            } else if (i6 == 2) {
                e.b(i5, (C0143g) obj);
            } else if (i6 == 3) {
                C0148l c0148l = (C0148l) e.f2397a;
                c0148l.z1(i5, 3);
                ((c0) obj).d(e);
                c0148l.z1(i5, 4);
            } else {
                if (i6 != 5) {
                    throw new RuntimeException(C0161z.b());
                }
                e.e(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        int i3 = this.f2457a;
        if (i3 == c0Var.f2457a) {
            int[] iArr = this.f2458b;
            int[] iArr2 = c0Var.f2458b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    Object[] objArr = this.f2459c;
                    Object[] objArr2 = c0Var.f2459c;
                    int i5 = this.f2457a;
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
        int i3 = this.f2457a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f2458b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.f2459c;
        int i8 = this.f2457a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
