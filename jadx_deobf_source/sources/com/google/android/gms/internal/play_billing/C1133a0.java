package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1133a0 extends AbstractC1082J {

    /* JADX INFO: renamed from: k */
    public static final C1133a0 f3118k;

    /* JADX INFO: renamed from: j */
    public final transient AbstractC1064D f3119j;

    static {
        C1055A c1055a = AbstractC1064D.f3000g;
        f3118k = new C1133a0(C1111T.f3066j, C1094N.f3052f);
    }

    public C1133a0(AbstractC1064D abstractC1064D, Comparator comparator) {
        super(comparator);
        this.f3119j = abstractC1064D;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iM2414q = m2414q(obj, true);
        AbstractC1064D abstractC1064D = this.f3119j;
        if (iM2414q == abstractC1064D.size()) {
            return null;
        }
        return abstractC1064D.get(iM2414q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f3119j, obj, this.f3028h) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.f3028h;
        if (!AbstractC1154f1.m2482k(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        C1055A c1055aListIterator = this.f3119j.listIterator(0);
        Iterator it = collection.iterator();
        if (!c1055aListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        Object next2 = c1055aListIterator.next();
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
                    if (!c1055aListIterator.hasNext()) {
                        return false;
                    }
                    next2 = c1055aListIterator.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f3119j.mo2277m().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        AbstractC1064D abstractC1064D = this.f3119j;
        if (abstractC1064D.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f3028h;
        if (!AbstractC1154f1.m2482k(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            C1055A c1055aListIterator = abstractC1064D.listIterator(0);
            while (c1055aListIterator.hasNext()) {
                Object next = c1055aListIterator.next();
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC1082J, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f3119j.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iM2413p = m2413p(obj, true) - 1;
        if (iM2413p == -1) {
            return null;
        }
        return this.f3119j.get(iM2413p);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        return this.f3119j.mo2285g(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: h */
    public final int mo2279h() {
        return this.f3119j.mo2279h();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iM2414q = m2414q(obj, false);
        AbstractC1064D abstractC1064D = this.f3119j;
        if (iM2414q == abstractC1064D.size()) {
            return null;
        }
        return abstractC1064D.get(iM2414q);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: i */
    public final int mo2280i() {
        return this.f3119j.mo2280i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f3119j.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: j */
    public final AbstractC1064D mo2286j() {
        return this.f3119j;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: l */
    public final Object[] mo2281l() {
        return this.f3119j.mo2281l();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1082J, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f3119j.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iM2413p = m2413p(obj, false) - 1;
        if (iM2413p == -1) {
            return null;
        }
        return this.f3119j.get(iM2413p);
    }

    /* JADX INFO: renamed from: p */
    public final int m2413p(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f3119j, obj, this.f3028h);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    /* JADX INFO: renamed from: q */
    public final int m2414q(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f3119j, obj, this.f3028h);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    /* JADX INFO: renamed from: r */
    public final C1133a0 m2415r(int i3, int i4) {
        AbstractC1064D abstractC1064D = this.f3119j;
        if (i3 == 0) {
            if (i4 == abstractC1064D.size()) {
                return this;
            }
            i3 = 0;
        }
        Comparator comparator = this.f3028h;
        if (i3 < i4) {
            return new C1133a0(abstractC1064D.subList(i3, i4), comparator);
        }
        if (C1094N.f3052f.equals(comparator)) {
            return f3118k;
        }
        C1055A c1055a = AbstractC1064D.f3000g;
        return new C1133a0(C1111T.f3066j, comparator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3119j.size();
    }
}
