package p143o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: o.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1893c implements Collection, Set {

    /* JADX INFO: renamed from: j */
    public static final int[] f5267j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Object[] f5268k = new Object[0];

    /* JADX INFO: renamed from: l */
    public static Object[] f5269l;

    /* JADX INFO: renamed from: m */
    public static int f5270m;

    /* JADX INFO: renamed from: n */
    public static Object[] f5271n;

    /* JADX INFO: renamed from: o */
    public static int f5272o;

    /* JADX INFO: renamed from: f */
    public int[] f5273f;

    /* JADX INFO: renamed from: g */
    public Object[] f5274g;

    /* JADX INFO: renamed from: h */
    public int f5275h;

    /* JADX INFO: renamed from: i */
    public C1891a f5276i;

    public C1893c(int i3) {
        if (i3 == 0) {
            this.f5273f = f5267j;
            this.f5274g = f5268k;
        } else {
            m3766g(i3);
        }
        this.f5275h = 0;
    }

    /* JADX INFO: renamed from: h */
    public static void m3765h(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (C1893c.class) {
                try {
                    if (f5272o < 10) {
                        objArr[0] = f5271n;
                        objArr[1] = iArr;
                        for (int i4 = i3 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f5271n = objArr;
                        f5272o++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C1893c.class) {
                try {
                    if (f5270m < 10) {
                        objArr[0] = f5269l;
                        objArr[1] = iArr;
                        for (int i5 = i3 - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f5269l = objArr;
                        f5270m++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int iM3767i;
        if (obj == null) {
            iM3767i = m3768j();
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iM3767i = m3767i(iHashCode, obj);
        }
        if (iM3767i >= 0) {
            return false;
        }
        int i4 = ~iM3767i;
        int i5 = this.f5275h;
        int[] iArr = this.f5273f;
        if (i5 >= iArr.length) {
            int i6 = 8;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.f5274g;
            m3766g(i6);
            int[] iArr2 = this.f5273f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f5274g, 0, objArr.length);
            }
            m3765h(iArr, objArr, this.f5275h);
        }
        int i7 = this.f5275h;
        if (i4 < i7) {
            int[] iArr3 = this.f5273f;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f5274g;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f5275h - i4);
        }
        this.f5273f[i4] = i3;
        this.f5274g[i4] = obj;
        this.f5275h++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f5275h;
        int[] iArr = this.f5273f;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f5274g;
            m3766g(size);
            int i3 = this.f5275h;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f5273f, 0, i3);
                System.arraycopy(objArr, 0, this.f5274g, 0, this.f5275h);
            }
            m3765h(iArr, objArr, this.f5275h);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i3 = this.f5275h;
        if (i3 != 0) {
            m3765h(this.f5273f, this.f5274g, i3);
            this.f5273f = f5267j;
            this.f5274g = f5268k;
            this.f5275h = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f5275h != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f5275h; i3++) {
                try {
                    if (!set.contains(this.f5274g[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m3766g(int i3) {
        if (i3 == 8) {
            synchronized (C1893c.class) {
                try {
                    Object[] objArr = f5271n;
                    if (objArr != null) {
                        this.f5274g = objArr;
                        f5271n = (Object[]) objArr[0];
                        this.f5273f = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f5272o--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i3 == 4) {
            synchronized (C1893c.class) {
                try {
                    Object[] objArr2 = f5269l;
                    if (objArr2 != null) {
                        this.f5274g = objArr2;
                        f5269l = (Object[]) objArr2[0];
                        this.f5273f = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f5270m--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f5273f = new int[i3];
        this.f5274g = new Object[i3];
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f5273f;
        int i3 = this.f5275h;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    /* JADX INFO: renamed from: i */
    public final int m3767i(int i3, Object obj) {
        int i4 = this.f5275h;
        if (i4 == 0) {
            return -1;
        }
        int iM3770a = AbstractC1894d.m3770a(i4, i3, this.f5273f);
        if (iM3770a < 0 || obj.equals(this.f5274g[iM3770a])) {
            return iM3770a;
        }
        int i5 = iM3770a + 1;
        while (i5 < i4 && this.f5273f[i5] == i3) {
            if (obj.equals(this.f5274g[i5])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iM3770a - 1; i6 >= 0 && this.f5273f[i6] == i3; i6--) {
            if (obj.equals(this.f5274g[i6])) {
                return i6;
            }
        }
        return ~i5;
    }

    public final int indexOf(Object obj) {
        return obj == null ? m3768j() : m3767i(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f5275h <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f5276i == null) {
            this.f5276i = new C1891a(1, this);
        }
        C1891a c1891a = this.f5276i;
        if (((C1898h) c1891a.f3485b) == null) {
            c1891a.f3485b = new C1898h(c1891a, 1);
        }
        return ((C1898h) c1891a.f3485b).iterator();
    }

    /* JADX INFO: renamed from: j */
    public final int m3768j() {
        int i3 = this.f5275h;
        if (i3 == 0) {
            return -1;
        }
        int iM3770a = AbstractC1894d.m3770a(i3, 0, this.f5273f);
        if (iM3770a < 0 || this.f5274g[iM3770a] == null) {
            return iM3770a;
        }
        int i4 = iM3770a + 1;
        while (i4 < i3 && this.f5273f[i4] == 0) {
            if (this.f5274g[i4] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM3770a - 1; i5 >= 0 && this.f5273f[i5] == 0; i5--) {
            if (this.f5274g[i5] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: k */
    public final void m3769k(int i3) {
        Object[] objArr = this.f5274g;
        Object obj = objArr[i3];
        int i4 = this.f5275h;
        if (i4 <= 1) {
            m3765h(this.f5273f, objArr, i4);
            this.f5273f = f5267j;
            this.f5274g = f5268k;
            this.f5275h = 0;
            return;
        }
        int[] iArr = this.f5273f;
        if (iArr.length <= 8 || i4 >= iArr.length / 3) {
            int i5 = i4 - 1;
            this.f5275h = i5;
            if (i3 < i5) {
                int i6 = i3 + 1;
                System.arraycopy(iArr, i6, iArr, i3, i5 - i3);
                Object[] objArr2 = this.f5274g;
                System.arraycopy(objArr2, i6, objArr2, i3, this.f5275h - i3);
            }
            this.f5274g[this.f5275h] = null;
            return;
        }
        m3766g(i4 > 8 ? i4 + (i4 >> 1) : 8);
        this.f5275h--;
        if (i3 > 0) {
            System.arraycopy(iArr, 0, this.f5273f, 0, i3);
            System.arraycopy(objArr, 0, this.f5274g, 0, i3);
        }
        int i7 = this.f5275h;
        if (i3 < i7) {
            int i8 = i3 + 1;
            System.arraycopy(iArr, i8, this.f5273f, i3, i7 - i3);
            System.arraycopy(objArr, i8, this.f5274g, i3, this.f5275h - i3);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m3769k(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z3 = false;
        for (int i3 = this.f5275h - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.f5274g[i3])) {
                m3769k(i3);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f5275h;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i3 = this.f5275h;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f5274g, 0, objArr, 0, i3);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5275h * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f5275h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f5274g[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f5275h) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f5275h);
        }
        System.arraycopy(this.f5274g, 0, objArr, 0, this.f5275h);
        int length = objArr.length;
        int i3 = this.f5275h;
        if (length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
