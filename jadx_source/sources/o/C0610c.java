package o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: o.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0610c implements Collection, Set {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f5033j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[] f5034k = new Object[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Object[] f5035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f5036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Object[] f5037n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f5038o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f5039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f5040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0608a f5042i;

    public C0610c(int i3) {
        if (i3 == 0) {
            this.f5039f = f5033j;
            this.f5040g = f5034k;
        } else {
            g(i3);
        }
        this.f5041h = 0;
    }

    public static void h(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (C0610c.class) {
                try {
                    if (f5038o < 10) {
                        objArr[0] = f5037n;
                        objArr[1] = iArr;
                        for (int i4 = i3 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f5037n = objArr;
                        f5038o++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C0610c.class) {
                try {
                    if (f5036m < 10) {
                        objArr[0] = f5035l;
                        objArr[1] = iArr;
                        for (int i5 = i3 - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f5035l = objArr;
                        f5036m++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int i4;
        if (obj == null) {
            i4 = j();
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            i4 = i(iHashCode, obj);
        }
        if (i4 >= 0) {
            return false;
        }
        int i5 = ~i4;
        int i6 = this.f5041h;
        int[] iArr = this.f5039f;
        if (i6 >= iArr.length) {
            int i7 = 8;
            if (i6 >= 8) {
                i7 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f5040g;
            g(i7);
            int[] iArr2 = this.f5039f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f5040g, 0, objArr.length);
            }
            h(iArr, objArr, this.f5041h);
        }
        int i8 = this.f5041h;
        if (i5 < i8) {
            int[] iArr3 = this.f5039f;
            int i9 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i9, i8 - i5);
            Object[] objArr2 = this.f5040g;
            System.arraycopy(objArr2, i5, objArr2, i9, this.f5041h - i5);
        }
        this.f5039f[i5] = i3;
        this.f5040g[i5] = obj;
        this.f5041h++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f5041h;
        int[] iArr = this.f5039f;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f5040g;
            g(size);
            int i3 = this.f5041h;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f5039f, 0, i3);
                System.arraycopy(objArr, 0, this.f5040g, 0, this.f5041h);
            }
            h(iArr, objArr, this.f5041h);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i3 = this.f5041h;
        if (i3 != 0) {
            h(this.f5039f, this.f5040g, i3);
            this.f5039f = f5033j;
            this.f5040g = f5034k;
            this.f5041h = 0;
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
            if (this.f5041h != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f5041h; i3++) {
                try {
                    if (!set.contains(this.f5040g[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final void g(int i3) {
        if (i3 == 8) {
            synchronized (C0610c.class) {
                try {
                    Object[] objArr = f5037n;
                    if (objArr != null) {
                        this.f5040g = objArr;
                        f5037n = (Object[]) objArr[0];
                        this.f5039f = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f5038o--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i3 == 4) {
            synchronized (C0610c.class) {
                try {
                    Object[] objArr2 = f5035l;
                    if (objArr2 != null) {
                        this.f5040g = objArr2;
                        f5035l = (Object[]) objArr2[0];
                        this.f5039f = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f5036m--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f5039f = new int[i3];
        this.f5040g = new Object[i3];
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f5039f;
        int i3 = this.f5041h;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    public final int i(int i3, Object obj) {
        int i4 = this.f5041h;
        if (i4 == 0) {
            return -1;
        }
        int iA = AbstractC0611d.a(i4, i3, this.f5039f);
        if (iA < 0 || obj.equals(this.f5040g[iA])) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f5039f[i5] == i3) {
            if (obj.equals(this.f5040g[i5])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f5039f[i6] == i3; i6--) {
            if (obj.equals(this.f5040g[i6])) {
                return i6;
            }
        }
        return ~i5;
    }

    public final int indexOf(Object obj) {
        return obj == null ? j() : i(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f5041h <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f5042i == null) {
            this.f5042i = new C0608a(1, this);
        }
        C0608a c0608a = this.f5042i;
        if (((C0615h) c0608a.f3336b) == null) {
            c0608a.f3336b = new C0615h(c0608a, 1);
        }
        return ((C0615h) c0608a.f3336b).iterator();
    }

    public final int j() {
        int i3 = this.f5041h;
        if (i3 == 0) {
            return -1;
        }
        int iA = AbstractC0611d.a(i3, 0, this.f5039f);
        if (iA < 0 || this.f5040g[iA] == null) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f5039f[i4] == 0) {
            if (this.f5040g[i4] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f5039f[i5] == 0; i5--) {
            if (this.f5040g[i5] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public final void k(int i3) {
        Object[] objArr = this.f5040g;
        Object obj = objArr[i3];
        int i4 = this.f5041h;
        if (i4 <= 1) {
            h(this.f5039f, objArr, i4);
            this.f5039f = f5033j;
            this.f5040g = f5034k;
            this.f5041h = 0;
            return;
        }
        int[] iArr = this.f5039f;
        if (iArr.length <= 8 || i4 >= iArr.length / 3) {
            int i5 = i4 - 1;
            this.f5041h = i5;
            if (i3 < i5) {
                int i6 = i3 + 1;
                System.arraycopy(iArr, i6, iArr, i3, i5 - i3);
                Object[] objArr2 = this.f5040g;
                System.arraycopy(objArr2, i6, objArr2, i3, this.f5041h - i3);
            }
            this.f5040g[this.f5041h] = null;
            return;
        }
        g(i4 > 8 ? i4 + (i4 >> 1) : 8);
        this.f5041h--;
        if (i3 > 0) {
            System.arraycopy(iArr, 0, this.f5039f, 0, i3);
            System.arraycopy(objArr, 0, this.f5040g, 0, i3);
        }
        int i7 = this.f5041h;
        if (i3 < i7) {
            int i8 = i3 + 1;
            System.arraycopy(iArr, i8, this.f5039f, i3, i7 - i3);
            System.arraycopy(objArr, i8, this.f5040g, i3, this.f5041h - i3);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        k(iIndexOf);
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
        for (int i3 = this.f5041h - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.f5040g[i3])) {
                k(i3);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f5041h;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i3 = this.f5041h;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f5040g, 0, objArr, 0, i3);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5041h * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f5041h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f5040g[i3];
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
        if (objArr.length < this.f5041h) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f5041h);
        }
        System.arraycopy(this.f5040g, 0, objArr, 0, this.f5041h);
        int length = objArr.length;
        int i3 = this.f5041h;
        if (length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
