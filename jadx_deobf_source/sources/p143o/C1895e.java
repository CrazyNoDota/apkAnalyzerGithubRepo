package p143o;

/* JADX INFO: renamed from: o.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1895e implements Cloneable {

    /* JADX INFO: renamed from: j */
    public static final Object f5279j = new Object();

    /* JADX INFO: renamed from: f */
    public boolean f5280f = false;

    /* JADX INFO: renamed from: g */
    public long[] f5281g;

    /* JADX INFO: renamed from: h */
    public Object[] f5282h;

    /* JADX INFO: renamed from: i */
    public int f5283i;

    public C1895e() {
        int i3;
        int i4 = 4;
        while (true) {
            i3 = 80;
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (80 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 8;
        this.f5281g = new long[i6];
        this.f5282h = new Object[i6];
    }

    /* JADX INFO: renamed from: a */
    public final void m3772a() {
        int i3 = this.f5283i;
        long[] jArr = this.f5281g;
        Object[] objArr = this.f5282h;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (obj != f5279j) {
                if (i5 != i4) {
                    jArr[i4] = jArr[i5];
                    objArr[i4] = obj;
                    objArr[i5] = null;
                }
                i4++;
            }
        }
        this.f5280f = false;
        this.f5283i = i4;
    }

    /* JADX INFO: renamed from: b */
    public final void m3773b(long j3, Object obj) {
        int iM3771b = AbstractC1894d.m3771b(this.f5281g, this.f5283i, j3);
        if (iM3771b >= 0) {
            this.f5282h[iM3771b] = obj;
            return;
        }
        int i3 = ~iM3771b;
        int i4 = this.f5283i;
        if (i3 < i4) {
            Object[] objArr = this.f5282h;
            if (objArr[i3] == f5279j) {
                this.f5281g[i3] = j3;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f5280f && i4 >= this.f5281g.length) {
            m3772a();
            i3 = ~AbstractC1894d.m3771b(this.f5281g, this.f5283i, j3);
        }
        int i5 = this.f5283i;
        if (i5 >= this.f5281g.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            long[] jArr = new long[i9];
            Object[] objArr2 = new Object[i9];
            long[] jArr2 = this.f5281g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f5282h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f5281g = jArr;
            this.f5282h = objArr2;
        }
        int i10 = this.f5283i - i3;
        if (i10 != 0) {
            long[] jArr3 = this.f5281g;
            int i11 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i11, i10);
            Object[] objArr4 = this.f5282h;
            System.arraycopy(objArr4, i3, objArr4, i11, this.f5283i - i3);
        }
        this.f5281g[i3] = j3;
        this.f5282h[i3] = obj;
        this.f5283i++;
    }

    public final Object clone() {
        try {
            C1895e c1895e = (C1895e) super.clone();
            c1895e.f5281g = (long[]) this.f5281g.clone();
            c1895e.f5282h = (Object[]) this.f5282h.clone();
            return c1895e;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        if (this.f5280f) {
            m3772a();
        }
        if (this.f5283i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5283i * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f5283i; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            if (this.f5280f) {
                m3772a();
            }
            sb.append(this.f5281g[i3]);
            sb.append('=');
            if (this.f5280f) {
                m3772a();
            }
            Object obj = this.f5282h[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
