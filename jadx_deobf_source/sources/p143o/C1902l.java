package p143o;

/* JADX INFO: renamed from: o.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1902l implements Cloneable {

    /* JADX INFO: renamed from: i */
    public static final Object f5308i = new Object();

    /* JADX INFO: renamed from: f */
    public int[] f5309f;

    /* JADX INFO: renamed from: g */
    public Object[] f5310g;

    /* JADX INFO: renamed from: h */
    public int f5311h;

    /* JADX INFO: renamed from: a */
    public final void m3785a(int i3, Object obj) {
        int i4 = this.f5311h;
        if (i4 == 0 || i3 > this.f5309f[i4 - 1]) {
            if (i4 >= this.f5309f.length) {
                int i5 = (i4 + 1) * 4;
                int i6 = 4;
                while (true) {
                    if (i6 >= 32) {
                        break;
                    }
                    int i7 = (1 << i6) - 12;
                    if (i5 <= i7) {
                        i5 = i7;
                        break;
                    }
                    i6++;
                }
                int i8 = i5 / 4;
                int[] iArr = new int[i8];
                Object[] objArr = new Object[i8];
                int[] iArr2 = this.f5309f;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f5310g;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f5309f = iArr;
                this.f5310g = objArr;
            }
            this.f5309f[i4] = i3;
            this.f5310g[i4] = obj;
            this.f5311h = i4 + 1;
            return;
        }
        int iM3770a = AbstractC1894d.m3770a(this.f5311h, i3, this.f5309f);
        if (iM3770a >= 0) {
            this.f5310g[iM3770a] = obj;
            return;
        }
        int i9 = ~iM3770a;
        int i10 = this.f5311h;
        if (i9 < i10) {
            Object[] objArr3 = this.f5310g;
            if (objArr3[i9] == f5308i) {
                this.f5309f[i9] = i3;
                objArr3[i9] = obj;
                return;
            }
        }
        if (i10 >= this.f5309f.length) {
            int i11 = (i10 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] iArr3 = new int[i14];
            Object[] objArr4 = new Object[i14];
            int[] iArr4 = this.f5309f;
            System.arraycopy(iArr4, 0, iArr3, 0, iArr4.length);
            Object[] objArr5 = this.f5310g;
            System.arraycopy(objArr5, 0, objArr4, 0, objArr5.length);
            this.f5309f = iArr3;
            this.f5310g = objArr4;
        }
        int i15 = this.f5311h - i9;
        if (i15 != 0) {
            int[] iArr5 = this.f5309f;
            int i16 = i9 + 1;
            System.arraycopy(iArr5, i9, iArr5, i16, i15);
            Object[] objArr6 = this.f5310g;
            System.arraycopy(objArr6, i9, objArr6, i16, this.f5311h - i9);
        }
        this.f5309f[i9] = i3;
        this.f5310g[i9] = obj;
        this.f5311h++;
    }

    public final Object clone() {
        try {
            C1902l c1902l = (C1902l) super.clone();
            c1902l.f5309f = (int[]) this.f5309f.clone();
            c1902l.f5310g = (Object[]) this.f5310g.clone();
            return c1902l;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        int i3 = this.f5311h;
        if (i3 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i3 * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f5311h; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f5309f[i4]);
            sb.append('=');
            Object obj = this.f5310g[i4];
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
