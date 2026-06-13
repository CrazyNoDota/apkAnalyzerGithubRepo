package q2;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: q2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0643b extends AbstractList implements List, B2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f5281i = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f5283g = f5281i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5284h;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int length;
        int i4 = this.f5284h;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(A2.h.k("index: ", i3, ", size: ", i4));
        }
        if (i3 == i4) {
            addLast(obj);
            return;
        }
        if (i3 == 0) {
            addFirst(obj);
            return;
        }
        h(i4 + 1);
        int iJ = j(this.f5282f + i3);
        int i5 = this.f5284h;
        if (i3 < ((i5 + 1) >> 1)) {
            if (iJ == 0) {
                Object[] objArr = this.f5283g;
                A2.i.e(objArr, "<this>");
                iJ = objArr.length;
            }
            int i6 = iJ - 1;
            int i7 = this.f5282f;
            if (i7 == 0) {
                Object[] objArr2 = this.f5283g;
                A2.i.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i7 - 1;
            }
            int i8 = this.f5282f;
            if (i6 >= i8) {
                Object[] objArr3 = this.f5283g;
                objArr3[length] = objArr3[i8];
                AbstractC0644c.L0(i8, i8 + 1, i6 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f5283g;
                AbstractC0644c.L0(i8 - 1, i8, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f5283g;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC0644c.L0(0, 1, i6 + 1, objArr5, objArr5);
            }
            this.f5283g[i6] = obj;
            this.f5282f = length;
        } else {
            int iJ2 = j(this.f5282f + i5);
            if (iJ < iJ2) {
                Object[] objArr6 = this.f5283g;
                AbstractC0644c.L0(iJ + 1, iJ, iJ2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f5283g;
                AbstractC0644c.L0(1, 0, iJ2, objArr7, objArr7);
                Object[] objArr8 = this.f5283g;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC0644c.L0(iJ + 1, iJ, objArr8.length - 1, objArr8, objArr8);
            }
            this.f5283g[iJ] = obj;
        }
        this.f5284h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        A2.i.e(collection, "elements");
        int i4 = this.f5284h;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(A2.h.k("index: ", i3, ", size: ", i4));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i5 = this.f5284h;
        if (i3 == i5) {
            return addAll(collection);
        }
        h(collection.size() + i5);
        int iJ = j(this.f5282f + this.f5284h);
        int iJ2 = j(this.f5282f + i3);
        int size = collection.size();
        if (i3 < ((this.f5284h + 1) >> 1)) {
            int i6 = this.f5282f;
            int length = i6 - size;
            if (iJ2 < i6) {
                Object[] objArr = this.f5283g;
                AbstractC0644c.L0(length, i6, objArr.length, objArr, objArr);
                if (size >= iJ2) {
                    Object[] objArr2 = this.f5283g;
                    AbstractC0644c.L0(objArr2.length - size, 0, iJ2, objArr2, objArr2);
                } else {
                    Object[] objArr3 = this.f5283g;
                    AbstractC0644c.L0(objArr3.length - size, 0, size, objArr3, objArr3);
                    Object[] objArr4 = this.f5283g;
                    AbstractC0644c.L0(0, size, iJ2, objArr4, objArr4);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f5283g;
                AbstractC0644c.L0(length, i6, iJ2, objArr5, objArr5);
            } else {
                Object[] objArr6 = this.f5283g;
                length += objArr6.length;
                int i7 = iJ2 - i6;
                int length2 = objArr6.length - length;
                if (length2 >= i7) {
                    AbstractC0644c.L0(length, i6, iJ2, objArr6, objArr6);
                } else {
                    AbstractC0644c.L0(length, i6, i6 + length2, objArr6, objArr6);
                    Object[] objArr7 = this.f5283g;
                    AbstractC0644c.L0(0, this.f5282f + length2, iJ2, objArr7, objArr7);
                }
            }
            this.f5282f = length;
            int length3 = iJ2 - size;
            if (length3 < 0) {
                length3 += this.f5283g.length;
            }
            g(length3, collection);
        } else {
            int i8 = iJ2 + size;
            if (iJ2 < iJ) {
                int i9 = size + iJ;
                Object[] objArr8 = this.f5283g;
                if (i9 <= objArr8.length) {
                    AbstractC0644c.L0(i8, iJ2, iJ, objArr8, objArr8);
                } else if (i8 >= objArr8.length) {
                    AbstractC0644c.L0(i8 - objArr8.length, iJ2, iJ, objArr8, objArr8);
                } else {
                    int length4 = iJ - (i9 - objArr8.length);
                    AbstractC0644c.L0(0, length4, iJ, objArr8, objArr8);
                    Object[] objArr9 = this.f5283g;
                    AbstractC0644c.L0(i8, iJ2, length4, objArr9, objArr9);
                }
            } else {
                Object[] objArr10 = this.f5283g;
                AbstractC0644c.L0(size, 0, iJ, objArr10, objArr10);
                Object[] objArr11 = this.f5283g;
                if (i8 >= objArr11.length) {
                    AbstractC0644c.L0(i8 - objArr11.length, iJ2, objArr11.length, objArr11, objArr11);
                } else {
                    AbstractC0644c.L0(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                    Object[] objArr12 = this.f5283g;
                    AbstractC0644c.L0(i8, iJ2, objArr12.length - size, objArr12, objArr12);
                }
            }
            g(iJ2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        h(this.f5284h + 1);
        int length = this.f5282f;
        if (length == 0) {
            Object[] objArr = this.f5283g;
            A2.i.e(objArr, "<this>");
            length = objArr.length;
        }
        int i3 = length - 1;
        this.f5282f = i3;
        this.f5283g[i3] = obj;
        this.f5284h++;
    }

    public final void addLast(Object obj) {
        h(this.f5284h + 1);
        this.f5283g[j(this.f5282f + this.f5284h)] = obj;
        this.f5284h++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iJ = j(this.f5282f + this.f5284h);
        int i3 = this.f5282f;
        if (i3 < iJ) {
            Object[] objArr = this.f5283g;
            A2.i.e(objArr, "<this>");
            Arrays.fill(objArr, i3, iJ, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f5283g;
            Arrays.fill(objArr2, this.f5282f, objArr2.length, (Object) null);
            Object[] objArr3 = this.f5283g;
            A2.i.e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, iJ, (Object) null);
        }
        this.f5282f = 0;
        this.f5284h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void g(int i3, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f5283g.length;
        while (i3 < length && it.hasNext()) {
            this.f5283g[i3] = it.next();
            i3++;
        }
        int i4 = this.f5282f;
        for (int i5 = 0; i5 < i4 && it.hasNext(); i5++) {
            this.f5283g[i5] = it.next();
        }
        this.f5284h = collection.size() + this.f5284h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i4 = this.f5284h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(A2.h.k("index: ", i3, ", size: ", i4));
        }
        return this.f5283g[j(this.f5282f + i3)];
    }

    public final void h(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f5283g;
        if (i3 <= objArr.length) {
            return;
        }
        if (objArr == f5281i) {
            if (i3 < 10) {
                i3 = 10;
            }
            this.f5283g = new Object[i3];
            return;
        }
        int length = objArr.length;
        int i4 = length + (length >> 1);
        if (i4 - i3 < 0) {
            i4 = i3;
        }
        if (i4 - 2147483639 > 0) {
            i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i4];
        AbstractC0644c.L0(0, this.f5282f, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f5283g;
        int length2 = objArr3.length;
        int i5 = this.f5282f;
        AbstractC0644c.L0(length2 - i5, 0, i5, objArr3, objArr2);
        this.f5282f = 0;
        this.f5283g = objArr2;
    }

    public final int i(int i3) {
        A2.i.e(this.f5283g, "<this>");
        if (i3 == r0.length - 1) {
            return 0;
        }
        return i3 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i3;
        int iJ = j(this.f5282f + this.f5284h);
        int length = this.f5282f;
        if (length < iJ) {
            while (length < iJ) {
                if (A2.i.a(obj, this.f5283g[length])) {
                    i3 = this.f5282f;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iJ) {
            return -1;
        }
        int length2 = this.f5283g.length;
        while (true) {
            if (length >= length2) {
                for (int i4 = 0; i4 < iJ; i4++) {
                    if (A2.i.a(obj, this.f5283g[i4])) {
                        length = i4 + this.f5283g.length;
                        i3 = this.f5282f;
                    }
                }
                return -1;
            }
            if (A2.i.a(obj, this.f5283g[length])) {
                i3 = this.f5282f;
                break;
            }
            length++;
        }
        return length - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5284h == 0;
    }

    public final int j(int i3) {
        Object[] objArr = this.f5283g;
        return i3 >= objArr.length ? i3 - objArr.length : i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i3;
        int iJ = j(this.f5282f + this.f5284h);
        int i4 = this.f5282f;
        if (i4 < iJ) {
            length = iJ - 1;
            if (i4 <= length) {
                while (!A2.i.a(obj, this.f5283g[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i3 = this.f5282f;
                return length - i3;
            }
            return -1;
        }
        if (i4 > iJ) {
            int i5 = iJ - 1;
            while (true) {
                if (-1 >= i5) {
                    Object[] objArr = this.f5283g;
                    A2.i.e(objArr, "<this>");
                    length = objArr.length - 1;
                    int i6 = this.f5282f;
                    if (i6 <= length) {
                        while (!A2.i.a(obj, this.f5283g[length])) {
                            if (length != i6) {
                                length--;
                            }
                        }
                        i3 = this.f5282f;
                    }
                } else {
                    if (A2.i.a(obj, this.f5283g[i5])) {
                        length = i5 + this.f5283g.length;
                        i3 = this.f5282f;
                        break;
                    }
                    i5--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        int i4 = this.f5284h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(A2.h.k("index: ", i3, ", size: ", i4));
        }
        if (i3 == size() - 1) {
            return removeLast();
        }
        if (i3 == 0) {
            return removeFirst();
        }
        int iJ = j(this.f5282f + i3);
        Object[] objArr = this.f5283g;
        Object obj = objArr[iJ];
        if (i3 < (this.f5284h >> 1)) {
            int i5 = this.f5282f;
            if (iJ >= i5) {
                AbstractC0644c.L0(i5 + 1, i5, iJ, objArr, objArr);
            } else {
                AbstractC0644c.L0(1, 0, iJ, objArr, objArr);
                Object[] objArr2 = this.f5283g;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f5282f;
                AbstractC0644c.L0(i6 + 1, i6, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f5283g;
            int i7 = this.f5282f;
            objArr3[i7] = null;
            this.f5282f = i(i7);
        } else {
            int iJ2 = j((size() - 1) + this.f5282f);
            if (iJ <= iJ2) {
                Object[] objArr4 = this.f5283g;
                AbstractC0644c.L0(iJ, iJ + 1, iJ2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f5283g;
                AbstractC0644c.L0(iJ, iJ + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f5283g;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC0644c.L0(0, 1, iJ2 + 1, objArr6, objArr6);
            }
            this.f5283g[iJ2] = null;
        }
        this.f5284h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iJ;
        A2.i.e(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5283g.length != 0) {
            int iJ2 = j(this.f5282f + this.f5284h);
            int i3 = this.f5282f;
            if (i3 < iJ2) {
                iJ = i3;
                while (i3 < iJ2) {
                    Object obj = this.f5283g[i3];
                    if (collection.contains(obj)) {
                        z3 = true;
                    } else {
                        this.f5283g[iJ] = obj;
                        iJ++;
                    }
                    i3++;
                }
                Object[] objArr = this.f5283g;
                A2.i.e(objArr, "<this>");
                Arrays.fill(objArr, iJ, iJ2, (Object) null);
            } else {
                int length = this.f5283g.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.f5283g;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        z4 = true;
                    } else {
                        this.f5283g[i4] = obj2;
                        i4++;
                    }
                    i3++;
                }
                iJ = j(i4);
                for (int i5 = 0; i5 < iJ2; i5++) {
                    Object[] objArr3 = this.f5283g;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        z4 = true;
                    } else {
                        this.f5283g[iJ] = obj3;
                        iJ = i(iJ);
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iJ - this.f5282f;
                if (length2 < 0) {
                    length2 += this.f5283g.length;
                }
                this.f5284h = length2;
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f5283g;
        int i3 = this.f5282f;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f5282f = i(i3);
        this.f5284h--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iJ = j((size() - 1) + this.f5282f);
        Object[] objArr = this.f5283g;
        Object obj = objArr[iJ];
        objArr[iJ] = null;
        this.f5284h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iJ;
        A2.i.e(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5283g.length != 0) {
            int iJ2 = j(this.f5282f + this.f5284h);
            int i3 = this.f5282f;
            if (i3 < iJ2) {
                iJ = i3;
                while (i3 < iJ2) {
                    Object obj = this.f5283g[i3];
                    if (collection.contains(obj)) {
                        this.f5283g[iJ] = obj;
                        iJ++;
                    } else {
                        z3 = true;
                    }
                    i3++;
                }
                Object[] objArr = this.f5283g;
                A2.i.e(objArr, "<this>");
                Arrays.fill(objArr, iJ, iJ2, (Object) null);
            } else {
                int length = this.f5283g.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.f5283g;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        this.f5283g[i4] = obj2;
                        i4++;
                    } else {
                        z4 = true;
                    }
                    i3++;
                }
                iJ = j(i4);
                for (int i5 = 0; i5 < iJ2; i5++) {
                    Object[] objArr3 = this.f5283g;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        this.f5283g[iJ] = obj3;
                        iJ = i(iJ);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iJ - this.f5282f;
                if (length2 < 0) {
                    length2 += this.f5283g.length;
                }
                this.f5284h = length2;
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int i4 = this.f5284h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(A2.h.k("index: ", i3, ", size: ", i4));
        }
        int iJ = j(this.f5282f + i3);
        Object[] objArr = this.f5283g;
        Object obj2 = objArr[iJ];
        objArr[iJ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5284h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f5284h]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        A2.i.e(objArr, "array");
        int length = objArr.length;
        int i3 = this.f5284h;
        if (length < i3) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i3);
            A2.i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iJ = j(this.f5282f + this.f5284h);
        int i4 = this.f5282f;
        if (i4 < iJ) {
            AbstractC0644c.L0(0, i4, iJ, this.f5283g, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f5283g;
            AbstractC0644c.L0(0, this.f5282f, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f5283g;
            AbstractC0644c.L0(objArr3.length - this.f5282f, 0, iJ, objArr3, objArr);
        }
        int i5 = this.f5284h;
        if (i5 < objArr.length) {
            objArr[i5] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        A2.i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        h(collection.size() + this.f5284h);
        g(j(this.f5282f + this.f5284h), collection);
        return true;
    }
}
