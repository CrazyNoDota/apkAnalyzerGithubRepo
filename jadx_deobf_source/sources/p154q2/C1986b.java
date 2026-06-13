package p154q2;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p007B2.InterfaceC0076a;

/* JADX INFO: renamed from: q2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1986b extends AbstractList implements List, InterfaceC0076a {

    /* JADX INFO: renamed from: i */
    public static final Object[] f5528i = new Object[0];

    /* JADX INFO: renamed from: f */
    public int f5529f;

    /* JADX INFO: renamed from: g */
    public Object[] f5530g = f5528i;

    /* JADX INFO: renamed from: h */
    public int f5531h;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int length;
        int i4 = this.f5531h;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("index: ", i3, ", size: ", i4));
        }
        if (i3 == i4) {
            addLast(obj);
            return;
        }
        if (i3 == 0) {
            addFirst(obj);
            return;
        }
        m3812h(i4 + 1);
        int iM3814j = m3814j(this.f5529f + i3);
        int i5 = this.f5531h;
        if (i3 < ((i5 + 1) >> 1)) {
            if (iM3814j == 0) {
                Object[] objArr = this.f5530g;
                AbstractC0011i.m26e(objArr, "<this>");
                iM3814j = objArr.length;
            }
            int i6 = iM3814j - 1;
            int i7 = this.f5529f;
            if (i7 == 0) {
                Object[] objArr2 = this.f5530g;
                AbstractC0011i.m26e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i7 - 1;
            }
            int i8 = this.f5529f;
            if (i6 >= i8) {
                Object[] objArr3 = this.f5530g;
                objArr3[length] = objArr3[i8];
                AbstractC1987c.m3816L0(i8, i8 + 1, i6 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f5530g;
                AbstractC1987c.m3816L0(i8 - 1, i8, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f5530g;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC1987c.m3816L0(0, 1, i6 + 1, objArr5, objArr5);
            }
            this.f5530g[i6] = obj;
            this.f5529f = length;
        } else {
            int iM3814j2 = m3814j(this.f5529f + i5);
            if (iM3814j < iM3814j2) {
                Object[] objArr6 = this.f5530g;
                AbstractC1987c.m3816L0(iM3814j + 1, iM3814j, iM3814j2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f5530g;
                AbstractC1987c.m3816L0(1, 0, iM3814j2, objArr7, objArr7);
                Object[] objArr8 = this.f5530g;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC1987c.m3816L0(iM3814j + 1, iM3814j, objArr8.length - 1, objArr8, objArr8);
            }
            this.f5530g[iM3814j] = obj;
        }
        this.f5531h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        AbstractC0011i.m26e(collection, "elements");
        int i4 = this.f5531h;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("index: ", i3, ", size: ", i4));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i5 = this.f5531h;
        if (i3 == i5) {
            return addAll(collection);
        }
        m3812h(collection.size() + i5);
        int iM3814j = m3814j(this.f5529f + this.f5531h);
        int iM3814j2 = m3814j(this.f5529f + i3);
        int size = collection.size();
        if (i3 < ((this.f5531h + 1) >> 1)) {
            int i6 = this.f5529f;
            int length = i6 - size;
            if (iM3814j2 < i6) {
                Object[] objArr = this.f5530g;
                AbstractC1987c.m3816L0(length, i6, objArr.length, objArr, objArr);
                if (size >= iM3814j2) {
                    Object[] objArr2 = this.f5530g;
                    AbstractC1987c.m3816L0(objArr2.length - size, 0, iM3814j2, objArr2, objArr2);
                } else {
                    Object[] objArr3 = this.f5530g;
                    AbstractC1987c.m3816L0(objArr3.length - size, 0, size, objArr3, objArr3);
                    Object[] objArr4 = this.f5530g;
                    AbstractC1987c.m3816L0(0, size, iM3814j2, objArr4, objArr4);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f5530g;
                AbstractC1987c.m3816L0(length, i6, iM3814j2, objArr5, objArr5);
            } else {
                Object[] objArr6 = this.f5530g;
                length += objArr6.length;
                int i7 = iM3814j2 - i6;
                int length2 = objArr6.length - length;
                if (length2 >= i7) {
                    AbstractC1987c.m3816L0(length, i6, iM3814j2, objArr6, objArr6);
                } else {
                    AbstractC1987c.m3816L0(length, i6, i6 + length2, objArr6, objArr6);
                    Object[] objArr7 = this.f5530g;
                    AbstractC1987c.m3816L0(0, this.f5529f + length2, iM3814j2, objArr7, objArr7);
                }
            }
            this.f5529f = length;
            int length3 = iM3814j2 - size;
            if (length3 < 0) {
                length3 += this.f5530g.length;
            }
            m3811g(length3, collection);
        } else {
            int i8 = iM3814j2 + size;
            if (iM3814j2 < iM3814j) {
                int i9 = size + iM3814j;
                Object[] objArr8 = this.f5530g;
                if (i9 <= objArr8.length) {
                    AbstractC1987c.m3816L0(i8, iM3814j2, iM3814j, objArr8, objArr8);
                } else if (i8 >= objArr8.length) {
                    AbstractC1987c.m3816L0(i8 - objArr8.length, iM3814j2, iM3814j, objArr8, objArr8);
                } else {
                    int length4 = iM3814j - (i9 - objArr8.length);
                    AbstractC1987c.m3816L0(0, length4, iM3814j, objArr8, objArr8);
                    Object[] objArr9 = this.f5530g;
                    AbstractC1987c.m3816L0(i8, iM3814j2, length4, objArr9, objArr9);
                }
            } else {
                Object[] objArr10 = this.f5530g;
                AbstractC1987c.m3816L0(size, 0, iM3814j, objArr10, objArr10);
                Object[] objArr11 = this.f5530g;
                if (i8 >= objArr11.length) {
                    AbstractC1987c.m3816L0(i8 - objArr11.length, iM3814j2, objArr11.length, objArr11, objArr11);
                } else {
                    AbstractC1987c.m3816L0(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                    Object[] objArr12 = this.f5530g;
                    AbstractC1987c.m3816L0(i8, iM3814j2, objArr12.length - size, objArr12, objArr12);
                }
            }
            m3811g(iM3814j2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        m3812h(this.f5531h + 1);
        int length = this.f5529f;
        if (length == 0) {
            Object[] objArr = this.f5530g;
            AbstractC0011i.m26e(objArr, "<this>");
            length = objArr.length;
        }
        int i3 = length - 1;
        this.f5529f = i3;
        this.f5530g[i3] = obj;
        this.f5531h++;
    }

    public final void addLast(Object obj) {
        m3812h(this.f5531h + 1);
        this.f5530g[m3814j(this.f5529f + this.f5531h)] = obj;
        this.f5531h++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iM3814j = m3814j(this.f5529f + this.f5531h);
        int i3 = this.f5529f;
        if (i3 < iM3814j) {
            Object[] objArr = this.f5530g;
            AbstractC0011i.m26e(objArr, "<this>");
            Arrays.fill(objArr, i3, iM3814j, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f5530g;
            Arrays.fill(objArr2, this.f5529f, objArr2.length, (Object) null);
            Object[] objArr3 = this.f5530g;
            AbstractC0011i.m26e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, iM3814j, (Object) null);
        }
        this.f5529f = 0;
        this.f5531h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: g */
    public final void m3811g(int i3, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f5530g.length;
        while (i3 < length && it.hasNext()) {
            this.f5530g[i3] = it.next();
            i3++;
        }
        int i4 = this.f5529f;
        for (int i5 = 0; i5 < i4 && it.hasNext(); i5++) {
            this.f5530g[i5] = it.next();
        }
        this.f5531h = collection.size() + this.f5531h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i4 = this.f5531h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("index: ", i3, ", size: ", i4));
        }
        return this.f5530g[m3814j(this.f5529f + i3)];
    }

    /* JADX INFO: renamed from: h */
    public final void m3812h(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f5530g;
        if (i3 <= objArr.length) {
            return;
        }
        if (objArr == f5528i) {
            if (i3 < 10) {
                i3 = 10;
            }
            this.f5530g = new Object[i3];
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
        AbstractC1987c.m3816L0(0, this.f5529f, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f5530g;
        int length2 = objArr3.length;
        int i5 = this.f5529f;
        AbstractC1987c.m3816L0(length2 - i5, 0, i5, objArr3, objArr2);
        this.f5529f = 0;
        this.f5530g = objArr2;
    }

    /* JADX INFO: renamed from: i */
    public final int m3813i(int i3) {
        AbstractC0011i.m26e(this.f5530g, "<this>");
        if (i3 == r0.length - 1) {
            return 0;
        }
        return i3 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i3;
        int iM3814j = m3814j(this.f5529f + this.f5531h);
        int length = this.f5529f;
        if (length < iM3814j) {
            while (length < iM3814j) {
                if (AbstractC0011i.m22a(obj, this.f5530g[length])) {
                    i3 = this.f5529f;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM3814j) {
            return -1;
        }
        int length2 = this.f5530g.length;
        while (true) {
            if (length >= length2) {
                for (int i4 = 0; i4 < iM3814j; i4++) {
                    if (AbstractC0011i.m22a(obj, this.f5530g[i4])) {
                        length = i4 + this.f5530g.length;
                        i3 = this.f5529f;
                    }
                }
                return -1;
            }
            if (AbstractC0011i.m22a(obj, this.f5530g[length])) {
                i3 = this.f5529f;
                break;
            }
            length++;
        }
        return length - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5531h == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m3814j(int i3) {
        Object[] objArr = this.f5530g;
        return i3 >= objArr.length ? i3 - objArr.length : i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i3;
        int iM3814j = m3814j(this.f5529f + this.f5531h);
        int i4 = this.f5529f;
        if (i4 < iM3814j) {
            length = iM3814j - 1;
            if (i4 <= length) {
                while (!AbstractC0011i.m22a(obj, this.f5530g[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i3 = this.f5529f;
                return length - i3;
            }
            return -1;
        }
        if (i4 > iM3814j) {
            int i5 = iM3814j - 1;
            while (true) {
                if (-1 >= i5) {
                    Object[] objArr = this.f5530g;
                    AbstractC0011i.m26e(objArr, "<this>");
                    length = objArr.length - 1;
                    int i6 = this.f5529f;
                    if (i6 <= length) {
                        while (!AbstractC0011i.m22a(obj, this.f5530g[length])) {
                            if (length != i6) {
                                length--;
                            }
                        }
                        i3 = this.f5529f;
                    }
                } else {
                    if (AbstractC0011i.m22a(obj, this.f5530g[i5])) {
                        length = i5 + this.f5530g.length;
                        i3 = this.f5529f;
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
        int i4 = this.f5531h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("index: ", i3, ", size: ", i4));
        }
        if (i3 == size() - 1) {
            return removeLast();
        }
        if (i3 == 0) {
            return removeFirst();
        }
        int iM3814j = m3814j(this.f5529f + i3);
        Object[] objArr = this.f5530g;
        Object obj = objArr[iM3814j];
        if (i3 < (this.f5531h >> 1)) {
            int i5 = this.f5529f;
            if (iM3814j >= i5) {
                AbstractC1987c.m3816L0(i5 + 1, i5, iM3814j, objArr, objArr);
            } else {
                AbstractC1987c.m3816L0(1, 0, iM3814j, objArr, objArr);
                Object[] objArr2 = this.f5530g;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f5529f;
                AbstractC1987c.m3816L0(i6 + 1, i6, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f5530g;
            int i7 = this.f5529f;
            objArr3[i7] = null;
            this.f5529f = m3813i(i7);
        } else {
            int iM3814j2 = m3814j((size() - 1) + this.f5529f);
            if (iM3814j <= iM3814j2) {
                Object[] objArr4 = this.f5530g;
                AbstractC1987c.m3816L0(iM3814j, iM3814j + 1, iM3814j2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f5530g;
                AbstractC1987c.m3816L0(iM3814j, iM3814j + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f5530g;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC1987c.m3816L0(0, 1, iM3814j2 + 1, objArr6, objArr6);
            }
            this.f5530g[iM3814j2] = null;
        }
        this.f5531h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM3814j;
        AbstractC0011i.m26e(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5530g.length != 0) {
            int iM3814j2 = m3814j(this.f5529f + this.f5531h);
            int i3 = this.f5529f;
            if (i3 < iM3814j2) {
                iM3814j = i3;
                while (i3 < iM3814j2) {
                    Object obj = this.f5530g[i3];
                    if (collection.contains(obj)) {
                        z3 = true;
                    } else {
                        this.f5530g[iM3814j] = obj;
                        iM3814j++;
                    }
                    i3++;
                }
                Object[] objArr = this.f5530g;
                AbstractC0011i.m26e(objArr, "<this>");
                Arrays.fill(objArr, iM3814j, iM3814j2, (Object) null);
            } else {
                int length = this.f5530g.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.f5530g;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        z4 = true;
                    } else {
                        this.f5530g[i4] = obj2;
                        i4++;
                    }
                    i3++;
                }
                iM3814j = m3814j(i4);
                for (int i5 = 0; i5 < iM3814j2; i5++) {
                    Object[] objArr3 = this.f5530g;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        z4 = true;
                    } else {
                        this.f5530g[iM3814j] = obj3;
                        iM3814j = m3813i(iM3814j);
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iM3814j - this.f5529f;
                if (length2 < 0) {
                    length2 += this.f5530g.length;
                }
                this.f5531h = length2;
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f5530g;
        int i3 = this.f5529f;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f5529f = m3813i(i3);
        this.f5531h--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iM3814j = m3814j((size() - 1) + this.f5529f);
        Object[] objArr = this.f5530g;
        Object obj = objArr[iM3814j];
        objArr[iM3814j] = null;
        this.f5531h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM3814j;
        AbstractC0011i.m26e(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5530g.length != 0) {
            int iM3814j2 = m3814j(this.f5529f + this.f5531h);
            int i3 = this.f5529f;
            if (i3 < iM3814j2) {
                iM3814j = i3;
                while (i3 < iM3814j2) {
                    Object obj = this.f5530g[i3];
                    if (collection.contains(obj)) {
                        this.f5530g[iM3814j] = obj;
                        iM3814j++;
                    } else {
                        z3 = true;
                    }
                    i3++;
                }
                Object[] objArr = this.f5530g;
                AbstractC0011i.m26e(objArr, "<this>");
                Arrays.fill(objArr, iM3814j, iM3814j2, (Object) null);
            } else {
                int length = this.f5530g.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.f5530g;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        this.f5530g[i4] = obj2;
                        i4++;
                    } else {
                        z4 = true;
                    }
                    i3++;
                }
                iM3814j = m3814j(i4);
                for (int i5 = 0; i5 < iM3814j2; i5++) {
                    Object[] objArr3 = this.f5530g;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        this.f5530g[iM3814j] = obj3;
                        iM3814j = m3813i(iM3814j);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iM3814j - this.f5529f;
                if (length2 < 0) {
                    length2 += this.f5530g.length;
                }
                this.f5531h = length2;
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int i4 = this.f5531h;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("index: ", i3, ", size: ", i4));
        }
        int iM3814j = m3814j(this.f5529f + i3);
        Object[] objArr = this.f5530g;
        Object obj2 = objArr[iM3814j];
        objArr[iM3814j] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5531h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f5531h]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC0011i.m26e(objArr, "array");
        int length = objArr.length;
        int i3 = this.f5531h;
        if (length < i3) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i3);
            AbstractC0011i.m24c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iM3814j = m3814j(this.f5529f + this.f5531h);
        int i4 = this.f5529f;
        if (i4 < iM3814j) {
            AbstractC1987c.m3816L0(0, i4, iM3814j, this.f5530g, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f5530g;
            AbstractC1987c.m3816L0(0, this.f5529f, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f5530g;
            AbstractC1987c.m3816L0(objArr3.length - this.f5529f, 0, iM3814j, objArr3, objArr);
        }
        int i5 = this.f5531h;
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
        AbstractC0011i.m26e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m3812h(collection.size() + this.f5531h);
        m3811g(m3814j(this.f5529f + this.f5531h), collection);
        return true;
    }
}
