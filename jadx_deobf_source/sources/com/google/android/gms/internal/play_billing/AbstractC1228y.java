package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1228y extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final Object[] f3253f = new Object[0];

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo2285g(Object[] objArr);

    /* JADX INFO: renamed from: h */
    public int mo2279h() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: i */
    public int mo2280i() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC1064D mo2286j();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo2276k();

    /* JADX INFO: renamed from: l */
    public Object[] mo2281l() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f3253f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] objArrMo2281l = mo2281l();
            if (objArrMo2281l != null) {
                return Arrays.copyOfRange(objArrMo2281l, mo2280i(), mo2279h(), objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        mo2285g(objArr);
        return objArr;
    }
}
