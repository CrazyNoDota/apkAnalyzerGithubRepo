package p143o;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: o.k */
/* JADX INFO: loaded from: classes.dex */
public class C1901k {

    /* JADX INFO: renamed from: i */
    public static Object[] f5301i;

    /* JADX INFO: renamed from: j */
    public static int f5302j;

    /* JADX INFO: renamed from: k */
    public static Object[] f5303k;

    /* JADX INFO: renamed from: l */
    public static int f5304l;

    /* JADX INFO: renamed from: f */
    public int[] f5305f = AbstractC1894d.f5277a;

    /* JADX INFO: renamed from: g */
    public Object[] f5306g = AbstractC1894d.f5278b;

    /* JADX INFO: renamed from: h */
    public int f5307h = 0;

    /* JADX INFO: renamed from: b */
    public static void m3776b(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (C1901k.class) {
                try {
                    if (f5304l < 10) {
                        objArr[0] = f5303k;
                        objArr[1] = iArr;
                        for (int i4 = (i3 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f5303k = objArr;
                        f5304l++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C1901k.class) {
                try {
                    if (f5302j < 10) {
                        objArr[0] = f5301i;
                        objArr[1] = iArr;
                        for (int i5 = (i3 << 1) - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f5301i = objArr;
                        f5302j++;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3777a(int i3) {
        if (i3 == 8) {
            synchronized (C1901k.class) {
                try {
                    Object[] objArr = f5303k;
                    if (objArr != null) {
                        this.f5306g = objArr;
                        f5303k = (Object[]) objArr[0];
                        this.f5305f = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f5304l--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i3 == 4) {
            synchronized (C1901k.class) {
                try {
                    Object[] objArr2 = f5301i;
                    if (objArr2 != null) {
                        this.f5306g = objArr2;
                        f5301i = (Object[]) objArr2[0];
                        this.f5305f = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f5302j--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f5305f = new int[i3];
        this.f5306g = new Object[i3 << 1];
    }

    /* JADX INFO: renamed from: c */
    public final int m3778c(int i3, Object obj) {
        int i4 = this.f5307h;
        if (i4 == 0) {
            return -1;
        }
        try {
            int iM3770a = AbstractC1894d.m3770a(i4, i3, this.f5305f);
            if (iM3770a < 0 || obj.equals(this.f5306g[iM3770a << 1])) {
                return iM3770a;
            }
            int i5 = iM3770a + 1;
            while (i5 < i4 && this.f5305f[i5] == i3) {
                if (obj.equals(this.f5306g[i5 << 1])) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = iM3770a - 1; i6 >= 0 && this.f5305f[i6] == i3; i6--) {
                if (obj.equals(this.f5306g[i6 << 1])) {
                    return i6;
                }
            }
            return ~i5;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i3 = this.f5307h;
        if (i3 > 0) {
            int[] iArr = this.f5305f;
            Object[] objArr = this.f5306g;
            this.f5305f = AbstractC1894d.f5277a;
            this.f5306g = AbstractC1894d.f5278b;
            this.f5307h = 0;
            m3776b(iArr, objArr, i3);
        }
        if (this.f5307h > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return m3779d(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return m3781f(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m3779d(Object obj) {
        return obj == null ? m3780e() : m3778c(obj.hashCode(), obj);
    }

    /* JADX INFO: renamed from: e */
    public final int m3780e() {
        int i3 = this.f5307h;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iM3770a = AbstractC1894d.m3770a(i3, 0, this.f5305f);
            if (iM3770a < 0 || this.f5306g[iM3770a << 1] == null) {
                return iM3770a;
            }
            int i4 = iM3770a + 1;
            while (i4 < i3 && this.f5305f[i4] == 0) {
                if (this.f5306g[i4 << 1] == null) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iM3770a - 1; i5 >= 0 && this.f5305f[i5] == 0; i5--) {
                if (this.f5306g[i5 << 1] == null) {
                    return i5;
                }
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1901k) {
            C1901k c1901k = (C1901k) obj;
            if (this.f5307h != c1901k.f5307h) {
                return false;
            }
            for (int i3 = 0; i3 < this.f5307h; i3++) {
                try {
                    Object objM3782g = m3782g(i3);
                    Object objM3784i = m3784i(i3);
                    Object orDefault = c1901k.getOrDefault(objM3782g, null);
                    if (objM3784i == null) {
                        if (orDefault != null || !c1901k.containsKey(objM3782g)) {
                            return false;
                        }
                    } else if (!objM3784i.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f5307h != map.size()) {
                return false;
            }
            for (int i4 = 0; i4 < this.f5307h; i4++) {
                try {
                    Object objM3782g2 = m3782g(i4);
                    Object objM3784i2 = m3784i(i4);
                    Object obj2 = map.get(objM3782g2);
                    if (objM3784i2 == null) {
                        if (obj2 != null || !map.containsKey(objM3782g2)) {
                            return false;
                        }
                    } else if (!objM3784i2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m3781f(Object obj) {
        int i3 = this.f5307h * 2;
        Object[] objArr = this.f5306g;
        if (obj == null) {
            for (int i4 = 1; i4 < i3; i4 += 2) {
                if (objArr[i4] == null) {
                    return i4 >> 1;
                }
            }
            return -1;
        }
        for (int i5 = 1; i5 < i3; i5 += 2) {
            if (obj.equals(objArr[i5])) {
                return i5 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m3782g(int i3) {
        return this.f5306g[i3 << 1];
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM3779d = m3779d(obj);
        return iM3779d >= 0 ? this.f5306g[(iM3779d << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public final Object m3783h(int i3) {
        Object[] objArr = this.f5306g;
        int i4 = i3 << 1;
        Object obj = objArr[i4 + 1];
        int i5 = this.f5307h;
        int i6 = 0;
        if (i5 <= 1) {
            m3776b(this.f5305f, objArr, i5);
            this.f5305f = AbstractC1894d.f5277a;
            this.f5306g = AbstractC1894d.f5278b;
        } else {
            int i7 = i5 - 1;
            int[] iArr = this.f5305f;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                if (i3 < i7) {
                    int i8 = i3 + 1;
                    int i9 = i7 - i3;
                    System.arraycopy(iArr, i8, iArr, i3, i9);
                    Object[] objArr2 = this.f5306g;
                    System.arraycopy(objArr2, i8 << 1, objArr2, i4, i9 << 1);
                }
                Object[] objArr3 = this.f5306g;
                int i10 = i7 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            } else {
                m3777a(i5 > 8 ? i5 + (i5 >> 1) : 8);
                if (i5 != this.f5307h) {
                    throw new ConcurrentModificationException();
                }
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f5305f, 0, i3);
                    System.arraycopy(objArr, 0, this.f5306g, 0, i4);
                }
                if (i3 < i7) {
                    int i11 = i3 + 1;
                    int i12 = i7 - i3;
                    System.arraycopy(iArr, i11, this.f5305f, i3, i12);
                    System.arraycopy(objArr, i11 << 1, this.f5306g, i4, i12 << 1);
                }
            }
            i6 = i7;
        }
        if (i5 != this.f5307h) {
            throw new ConcurrentModificationException();
        }
        this.f5307h = i6;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f5305f;
        Object[] objArr = this.f5306g;
        int i3 = this.f5307h;
        int i4 = 1;
        int i5 = 0;
        int iHashCode = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i5];
            i5++;
            i4 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m3784i(int i3) {
        return this.f5306g[(i3 << 1) + 1];
    }

    public final boolean isEmpty() {
        return this.f5307h <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i3;
        int iM3778c;
        int i4 = this.f5307h;
        if (obj == null) {
            iM3778c = m3780e();
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iM3778c = m3778c(iHashCode, obj);
        }
        if (iM3778c >= 0) {
            int i5 = (iM3778c << 1) + 1;
            Object[] objArr = this.f5306g;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~iM3778c;
        int[] iArr = this.f5305f;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            Object[] objArr2 = this.f5306g;
            m3777a(i7);
            if (i4 != this.f5307h) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f5305f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f5306g, 0, objArr2.length);
            }
            m3776b(iArr, objArr2, i4);
        }
        if (i6 < i4) {
            int[] iArr3 = this.f5305f;
            int i8 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i8, i4 - i6);
            Object[] objArr3 = this.f5306g;
            System.arraycopy(objArr3, i6 << 1, objArr3, i8 << 1, (this.f5307h - i6) << 1);
        }
        int i9 = this.f5307h;
        if (i4 == i9) {
            int[] iArr4 = this.f5305f;
            if (i6 < iArr4.length) {
                iArr4[i6] = i3;
                Object[] objArr4 = this.f5306g;
                int i10 = i6 << 1;
                objArr4[i10] = obj;
                objArr4[i10 + 1] = obj2;
                this.f5307h = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int iM3779d = m3779d(obj);
        if (iM3779d >= 0) {
            return m3783h(iM3779d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM3779d = m3779d(obj);
        if (iM3779d < 0) {
            return null;
        }
        int i3 = (iM3779d << 1) + 1;
        Object[] objArr = this.f5306g;
        Object obj3 = objArr[i3];
        objArr[i3] = obj2;
        return obj3;
    }

    public final int size() {
        return this.f5307h;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5307h * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f5307h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objM3782g = m3782g(i3);
            if (objM3782g != this) {
                sb.append(objM3782g);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM3784i = m3784i(i3);
            if (objM3784i != this) {
                sb.append(objM3784i);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM3779d = m3779d(obj);
        if (iM3779d < 0) {
            return false;
        }
        Object objM3784i = m3784i(iM3779d);
        if (obj2 != objM3784i && (obj2 == null || !obj2.equals(objM3784i))) {
            return false;
        }
        m3783h(iM3779d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM3779d = m3779d(obj);
        if (iM3779d < 0) {
            return false;
        }
        Object objM3784i = m3784i(iM3779d);
        if (objM3784i != obj2 && (obj2 == null || !obj2.equals(objM3784i))) {
            return false;
        }
        int i3 = (iM3779d << 1) + 1;
        Object[] objArr = this.f5306g;
        Object obj4 = objArr[i3];
        objArr[i3] = obj3;
        return true;
    }
}
