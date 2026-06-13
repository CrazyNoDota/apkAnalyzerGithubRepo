package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1064D extends AbstractC1228y implements List, RandomAccess {

    /* JADX INFO: renamed from: g */
    public static final C1055A f3000g = new C1055A(C1111T.f3066j, 0);

    /* JADX INFO: renamed from: o */
    public static C1111T m2283o(int i3, Object[] objArr) {
        return i3 == 0 ? C1111T.f3066j : new C1111T(i3, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static AbstractC1064D m2284p(List list) {
        if (list instanceof AbstractC1228y) {
            AbstractC1064D abstractC1064DMo2286j = ((AbstractC1228y) list).mo2286j();
            if (!abstractC1064DMo2286j.mo2276k()) {
                return abstractC1064DMo2286j;
            }
            Object[] array = abstractC1064DMo2286j.toArray(AbstractC1228y.f3253f);
            return m2283o(array.length, array);
        }
        Object[] array2 = list.toArray();
        int length = array2.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (array2[i3] == null) {
                throw new NullPointerException(AbstractC0010h.m15j("at index ", i3));
            }
        }
        return m2283o(length, array2);
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i3 = 0; i3 < size; i3++) {
                        Object obj2 = get(i3);
                        Object obj3 = list.get(i3);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                        }
                    }
                    return true;
                }
                C1055A c1055aListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (true) {
                    if (c1055aListIterator.hasNext()) {
                        if (!it.hasNext() || ((next = c1055aListIterator.next()) != (next2 = it.next()) && (next == null || !next.equals(next2)))) {
                            break;
                        }
                    } else if (!it.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public int mo2285g(Object[] objArr) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i3] = get(i3);
        }
        return size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode = (iHashCode * 31) + get(i3).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (obj.equals(get(i3))) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: j */
    public final AbstractC1064D mo2286j() {
        return this;
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: m */
    public AbstractC1064D mo2277m() {
        return size() <= 1 ? this : new C1058B(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n */
    public AbstractC1064D subList(int i3, int i4) {
        AbstractC1154f1.m2463E(i3, i4, size());
        int i5 = i4 - i3;
        return i5 == size() ? this : i5 == 0 ? C1111T.f3066j : new C1061C(this, i3, i5);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final C1055A listIterator(int i3) {
        AbstractC1154f1.m2490t(i3, size());
        return isEmpty() ? f3000g : new C1055A(this, i3);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }
}
