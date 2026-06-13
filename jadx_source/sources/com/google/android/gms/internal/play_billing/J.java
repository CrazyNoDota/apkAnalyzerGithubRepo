package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class J extends I implements NavigableSet, InterfaceC0202c0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Comparator f2890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient J f2891i;

    public J(Comparator comparator) {
        this.f2890h = comparator;
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f2890h;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        J c0196a0 = this.f2891i;
        if (c0196a0 == null) {
            C0196a0 c0196a02 = (C0196a0) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(c0196a02.f2890h);
            if (!c0196a02.isEmpty()) {
                c0196a0 = new C0196a0(c0196a02.f2978j.m(), comparatorReverseOrder);
            } else if (N.f2913f.equals(comparatorReverseOrder)) {
                c0196a0 = C0196a0.f2977k;
            } else {
                A a3 = D.f2862g;
                c0196a0 = new C0196a0(T.f2926j, comparatorReverseOrder);
            }
            this.f2891i = c0196a0;
            c0196a0.f2891i = this;
        }
        return c0196a0;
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
        C0196a0 c0196a0 = (C0196a0) this;
        return c0196a0.r(0, c0196a0.p(obj, false));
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
        if (this.f2890h.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        C0196a0 c0196a0 = (C0196a0) this;
        C0196a0 c0196a0R = c0196a0.r(c0196a0.q(obj, z3), c0196a0.f2978j.size());
        return c0196a0R.r(0, c0196a0R.p(obj2, z4));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        C0196a0 c0196a0 = (C0196a0) this;
        return c0196a0.r(c0196a0.q(obj, true), c0196a0.f2978j.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z3) {
        obj.getClass();
        C0196a0 c0196a0 = (C0196a0) this;
        return c0196a0.r(0, c0196a0.p(obj, z3));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z3) {
        obj.getClass();
        C0196a0 c0196a0 = (C0196a0) this;
        return c0196a0.r(c0196a0.q(obj, z3), c0196a0.f2978j.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        if (this.f2890h.compare(obj, obj2) <= 0) {
            C0196a0 c0196a0 = (C0196a0) this;
            C0196a0 c0196a0R = c0196a0.r(c0196a0.q(obj, true), c0196a0.f2978j.size());
            return c0196a0R.r(0, c0196a0R.p(obj2, false));
        }
        throw new IllegalArgumentException();
    }
}
