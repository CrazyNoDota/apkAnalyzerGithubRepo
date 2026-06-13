package p067R2;

import java.util.Arrays;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p070S2.AbstractC0713a;
import p091a.AbstractC0872a;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1987c;

/* JADX INFO: renamed from: R2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0698s extends C0681b {

    /* JADX INFO: renamed from: j */
    public final transient byte[][] f1681j;

    /* JADX INFO: renamed from: k */
    public final transient int[] f1682k;

    public C0698s(byte[][] bArr, int[] iArr) {
        super(C0681b.f1636i.f1637f);
        this.f1681j = bArr;
        this.f1682k = iArr;
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: b */
    public final int mo1279b() {
        return this.f1682k[this.f1681j.length - 1];
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: c */
    public final String mo1280c() {
        return new C0681b(m1322p()).mo1280c();
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: d */
    public final int mo1281d(byte[] bArr, int i3) {
        AbstractC0011i.m26e(bArr, "other");
        return new C0681b(m1322p()).mo1281d(bArr, i3);
    }

    @Override // p067R2.C0681b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0681b) {
            C0681b c0681b = (C0681b) obj;
            if (c0681b.mo1279b() == mo1279b() && mo1285j(0, c0681b, mo1279b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: f */
    public final byte[] mo1282f() {
        return m1322p();
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: g */
    public final byte mo1283g(int i3) {
        byte[][] bArr = this.f1681j;
        int length = bArr.length - 1;
        int[] iArr = this.f1682k;
        AbstractC0872a.m1648f(iArr[length], i3, 1L);
        int iM1337e = AbstractC0713a.m1337e(this, i3);
        return bArr[iM1337e][(i3 - (iM1337e == 0 ? 0 : iArr[iM1337e - 1])) + iArr[bArr.length + iM1337e]];
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: h */
    public final int mo1284h(byte[] bArr, int i3) {
        AbstractC0011i.m26e(bArr, "other");
        return new C0681b(m1322p()).mo1284h(bArr, i3);
    }

    @Override // p067R2.C0681b
    public final int hashCode() {
        int i3 = this.f1638g;
        if (i3 != 0) {
            return i3;
        }
        byte[][] bArr = this.f1681j;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i4 < length) {
            int[] iArr = this.f1682k;
            int i7 = iArr[length + i4];
            int i8 = iArr[i4];
            byte[] bArr2 = bArr[i4];
            int i9 = (i8 - i6) + i7;
            while (i7 < i9) {
                i5 = (i5 * 31) + bArr2[i7];
                i7++;
            }
            i4++;
            i6 = i8;
        }
        this.f1638g = i5;
        return i5;
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: j */
    public final boolean mo1285j(int i3, C0681b c0681b, int i4) {
        AbstractC0011i.m26e(c0681b, "other");
        if (i3 < 0 || i3 > mo1279b() - i4) {
            return false;
        }
        int i5 = i4 + i3;
        int iM1337e = AbstractC0713a.m1337e(this, i3);
        int i6 = 0;
        while (i3 < i5) {
            int[] iArr = this.f1682k;
            int i7 = iM1337e == 0 ? 0 : iArr[iM1337e - 1];
            int i8 = iArr[iM1337e] - i7;
            byte[][] bArr = this.f1681j;
            int i9 = iArr[bArr.length + iM1337e];
            int iMin = Math.min(i5, i8 + i7) - i3;
            if (!c0681b.mo1286k(i6, bArr[iM1337e], (i3 - i7) + i9, iMin)) {
                return false;
            }
            i6 += iMin;
            i3 += iMin;
            iM1337e++;
        }
        return true;
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: k */
    public final boolean mo1286k(int i3, byte[] bArr, int i4, int i5) {
        AbstractC0011i.m26e(bArr, "other");
        if (i3 < 0 || i3 > mo1279b() - i5 || i4 < 0 || i4 > bArr.length - i5) {
            return false;
        }
        int i6 = i5 + i3;
        int iM1337e = AbstractC0713a.m1337e(this, i3);
        while (i3 < i6) {
            int[] iArr = this.f1682k;
            int i7 = iM1337e == 0 ? 0 : iArr[iM1337e - 1];
            int i8 = iArr[iM1337e] - i7;
            byte[][] bArr2 = this.f1681j;
            int i9 = iArr[bArr2.length + iM1337e];
            int iMin = Math.min(i6, i8 + i7) - i3;
            if (!AbstractC0872a.m1642a((i3 - i7) + i9, i4, iMin, bArr2[iM1337e], bArr)) {
                return false;
            }
            i4 += iMin;
            i3 += iMin;
            iM1337e++;
        }
        return true;
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: l */
    public final C0681b mo1287l(int i3, int i4) {
        if (i4 == -1234567890) {
            i4 = mo1279b();
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(i3, "beginIndex=", " < 0").toString());
        }
        if (i4 > mo1279b()) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(i4, "endIndex=", " > length(");
            sbM3554d.append(mo1279b());
            sbM3554d.append(')');
            throw new IllegalArgumentException(sbM3554d.toString().toString());
        }
        int i5 = i4 - i3;
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m16k("endIndex=", i4, " < beginIndex=", i3).toString());
        }
        if (i3 == 0 && i4 == mo1279b()) {
            return this;
        }
        if (i3 == i4) {
            return C0681b.f1636i;
        }
        int iM1337e = AbstractC0713a.m1337e(this, i3);
        int iM1337e2 = AbstractC0713a.m1337e(this, i4 - 1);
        int i6 = iM1337e2 + 1;
        byte[][] bArr = this.f1681j;
        AbstractC0011i.m26e(bArr, "<this>");
        AbstractC0872a.m1658k(i6, bArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(bArr, iM1337e, i6);
        AbstractC0011i.m25d(objArrCopyOfRange, "copyOfRange(...)");
        byte[][] bArr2 = (byte[][]) objArrCopyOfRange;
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f1682k;
        if (iM1337e <= iM1337e2) {
            int i7 = iM1337e;
            int i8 = 0;
            while (true) {
                iArr[i8] = Math.min(iArr2[i7] - i3, i5);
                int i9 = i8 + 1;
                iArr[i8 + bArr2.length] = iArr2[bArr.length + i7];
                if (i7 == iM1337e2) {
                    break;
                }
                i7++;
                i8 = i9;
            }
        }
        int i10 = iM1337e != 0 ? iArr2[iM1337e - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i3 - i10) + iArr[length];
        return new C0698s(bArr2, iArr);
    }

    @Override // p067R2.C0681b
    /* JADX INFO: renamed from: o */
    public final void mo1289o(C0680a c0680a, int i3) {
        AbstractC0011i.m26e(c0680a, "buffer");
        int iM1337e = AbstractC0713a.m1337e(this, 0);
        int i4 = 0;
        while (i4 < i3) {
            int[] iArr = this.f1682k;
            int i5 = iM1337e == 0 ? 0 : iArr[iM1337e - 1];
            int i6 = iArr[iM1337e] - i5;
            byte[][] bArr = this.f1681j;
            int i7 = iArr[bArr.length + iM1337e];
            int iMin = Math.min(i3, i6 + i5) - i4;
            int i8 = (i4 - i5) + i7;
            C0696q c0696q = new C0696q(bArr[iM1337e], i8, i8 + iMin, true);
            C0696q c0696q2 = c0680a.f1634f;
            if (c0696q2 == null) {
                c0696q.f1677g = c0696q;
                c0696q.f1676f = c0696q;
                c0680a.f1634f = c0696q;
            } else {
                C0696q c0696q3 = c0696q2.f1677g;
                AbstractC0011i.m23b(c0696q3);
                c0696q3.m1317b(c0696q);
            }
            i4 += iMin;
            iM1337e++;
        }
        c0680a.f1635g += (long) i3;
    }

    /* JADX INFO: renamed from: p */
    public final byte[] m1322p() {
        byte[] bArr = new byte[mo1279b()];
        byte[][] bArr2 = this.f1681j;
        int length = bArr2.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.f1682k;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = i7 - i4;
            AbstractC1987c.m3815K0(i5, i6, i6 + i8, bArr2[i3], bArr);
            i5 += i8;
            i3++;
            i4 = i7;
        }
        return bArr;
    }

    @Override // p067R2.C0681b
    public final String toString() {
        return new C0681b(m1322p()).toString();
    }
}
