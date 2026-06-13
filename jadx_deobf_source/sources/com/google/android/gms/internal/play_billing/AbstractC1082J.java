package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1082J extends AbstractC1079I implements NavigableSet, InterfaceC1141c0 {

    /* JADX INFO: renamed from: h */
    public final transient Comparator f3028h;

    /* JADX INFO: renamed from: i */
    public transient AbstractC1082J f3029i;

    public AbstractC1082J(Comparator comparator) {
        this.f3028h = comparator;
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f3028h;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        AbstractC1082J c1133a0 = this.f3029i;
        if (c1133a0 == null) {
            C1133a0 c1133a02 = (C1133a0) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(c1133a02.f3028h);
            if (!c1133a02.isEmpty()) {
                c1133a0 = new C1133a0(c1133a02.f3119j.mo2277m(), comparatorReverseOrder);
            } else if (C1094N.f3052f.equals(comparatorReverseOrder)) {
                c1133a0 = C1133a0.f3118k;
            } else {
                C1055A c1055a = AbstractC1064D.f3000g;
                c1133a0 = new C1133a0(C1111T.f3066j, comparatorReverseOrder);
            }
            this.f3029i = c1133a0;
            c1133a0.f3029i = this;
        }
        return c1133a0;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        C1133a0 c1133a0 = (C1133a0) this;
        return c1133a0.m2415r(0, c1133a0.m2413p(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z3, Object obj2, boolean z4) {
        obj.getClass();
        obj2.getClass();
        if (this.f3028h.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        C1133a0 c1133a0 = (C1133a0) this;
        C1133a0 c1133a0M2415r = c1133a0.m2415r(c1133a0.m2414q(obj, z3), c1133a0.f3119j.size());
        return c1133a0M2415r.m2415r(0, c1133a0M2415r.m2413p(obj2, z4));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        C1133a0 c1133a0 = (C1133a0) this;
        return c1133a0.m2415r(c1133a0.m2414q(obj, true), c1133a0.f3119j.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z3) {
        obj.getClass();
        C1133a0 c1133a0 = (C1133a0) this;
        return c1133a0.m2415r(0, c1133a0.m2413p(obj, z3));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z3) {
        obj.getClass();
        C1133a0 c1133a0 = (C1133a0) this;
        return c1133a0.m2415r(c1133a0.m2414q(obj, z3), c1133a0.f3119j.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        if (this.f3028h.compare(obj, obj2) <= 0) {
            C1133a0 c1133a0 = (C1133a0) this;
            C1133a0 c1133a0M2415r = c1133a0.m2415r(c1133a0.m2414q(obj, true), c1133a0.f3119j.size());
            return c1133a0M2415r.m2415r(0, c1133a0M2415r.m2413p(obj2, false));
        }
        throw new IllegalArgumentException();
    }
}
