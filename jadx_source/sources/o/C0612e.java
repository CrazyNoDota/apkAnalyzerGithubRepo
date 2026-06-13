package o;

/* JADX INFO: renamed from: o.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0612e implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f5045j = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5046f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f5047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f5048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5049i;

    public C0612e() {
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
        this.f5047g = new long[i6];
        this.f5048h = new Object[i6];
    }

    public final void a() {
        int i3 = this.f5049i;
        long[] jArr = this.f5047g;
        Object[] objArr = this.f5048h;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (obj != f5045j) {
                if (i5 != i4) {
                    jArr[i4] = jArr[i5];
                    objArr[i4] = obj;
                    objArr[i5] = null;
                }
                i4++;
            }
        }
        this.f5046f = false;
        this.f5049i = i4;
    }

    public final void b(long j3, Object obj) {
        int iB = AbstractC0611d.b(this.f5047g, this.f5049i, j3);
        if (iB >= 0) {
            this.f5048h[iB] = obj;
            return;
        }
        int i3 = ~iB;
        int i4 = this.f5049i;
        if (i3 < i4) {
            Object[] objArr = this.f5048h;
            if (objArr[i3] == f5045j) {
                this.f5047g[i3] = j3;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f5046f && i4 >= this.f5047g.length) {
            a();
            i3 = ~AbstractC0611d.b(this.f5047g, this.f5049i, j3);
        }
        int i5 = this.f5049i;
        if (i5 >= this.f5047g.length) {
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
            long[] jArr2 = this.f5047g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f5048h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f5047g = jArr;
            this.f5048h = objArr2;
        }
        int i10 = this.f5049i - i3;
        if (i10 != 0) {
            long[] jArr3 = this.f5047g;
            int i11 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i11, i10);
            Object[] objArr4 = this.f5048h;
            System.arraycopy(objArr4, i3, objArr4, i11, this.f5049i - i3);
        }
        this.f5047g[i3] = j3;
        this.f5048h[i3] = obj;
        this.f5049i++;
    }

    public final Object clone() {
        try {
            C0612e c0612e = (C0612e) super.clone();
            c0612e.f5047g = (long[]) this.f5047g.clone();
            c0612e.f5048h = (Object[]) this.f5048h.clone();
            return c0612e;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        if (this.f5046f) {
            a();
        }
        if (this.f5049i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5049i * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f5049i; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            if (this.f5046f) {
                a();
            }
            sb.append(this.f5047g[i3]);
            sb.append('=');
            if (this.f5046f) {
                a();
            }
            Object obj = this.f5048h[i3];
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
