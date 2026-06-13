package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0196a0 extends J {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0196a0 f2977k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient D f2978j;

    static {
        A a3 = D.f2862g;
        f2977k = new C0196a0(T.f2926j, N.f2913f);
    }

    public C0196a0(D d3, Comparator comparator) {
        super(comparator);
        this.f2978j = d3;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iQ = q(obj, true);
        D d3 = this.f2978j;
        if (iQ == d3.size()) {
            return null;
        }
        return d3.get(iQ);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f2978j, obj, this.f2890h) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.f2890h;
        if (!AbstractC0212f1.k(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        A aListIterator = this.f2978j.listIterator(0);
        Iterator it = collection.iterator();
        if (!aListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        Object next2 = aListIterator.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare >= 0) {
                    if (iCompare != 0) {
                        break;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                } else {
                    if (!aListIterator.hasNext()) {
                        return false;
                    }
                    next2 = aListIterator.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f2978j.m().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.I, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        D d3 = this.f2978j;
        if (d3.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f2890h;
        if (!AbstractC0212f1.k(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            A aListIterator = d3.listIterator(0);
            while (aListIterator.hasNext()) {
                Object next = aListIterator.next();
                Object next2 = it.next();
                if (next2 == null || comparator.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.J, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f2978j.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iP = p(obj, true) - 1;
        if (iP == -1) {
            return null;
        }
        return this.f2978j.get(iP);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        return this.f2978j.g(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int h() {
        return this.f2978j.h();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iQ = q(obj, false);
        D d3 = this.f2978j;
        if (iQ == d3.size()) {
            return null;
        }
        return d3.get(iQ);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int i() {
        return this.f2978j.i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f2978j.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.I, com.google.android.gms.internal.play_billing.AbstractC0266y
    public final D j() {
        return this.f2978j;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final Object[] l() {
        return this.f2978j.l();
    }

    @Override // com.google.android.gms.internal.play_billing.J, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f2978j.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iP = p(obj, false) - 1;
        if (iP == -1) {
            return null;
        }
        return this.f2978j.get(iP);
    }

    public final int p(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f2978j, obj, this.f2890h);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    public final int q(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f2978j, obj, this.f2890h);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    public final C0196a0 r(int i3, int i4) {
        D d3 = this.f2978j;
        if (i3 == 0) {
            if (i4 == d3.size()) {
                return this;
            }
            i3 = 0;
        }
        Comparator comparator = this.f2890h;
        if (i3 < i4) {
            return new C0196a0(d3.subList(i3, i4), comparator);
        }
        if (N.f2913f.equals(comparator)) {
            return f2977k;
        }
        A a3 = D.f2862g;
        return new C0196a0(T.f2926j, comparator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2978j.size();
    }
}
