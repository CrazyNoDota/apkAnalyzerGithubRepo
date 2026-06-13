package com.google.android.gms.internal.play_billing;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.A */
/* JADX INFO: loaded from: classes.dex */
public final class C1055A extends AbstractC1145d0 implements ListIterator {

    /* JADX INFO: renamed from: f */
    public final int f2989f;

    /* JADX INFO: renamed from: g */
    public int f2990g;

    /* JADX INFO: renamed from: h */
    public final AbstractC1064D f2991h;

    public C1055A(AbstractC1064D abstractC1064D, int i3) {
        int size = abstractC1064D.size();
        AbstractC1154f1.m2490t(i3, size);
        this.f2989f = size;
        this.f2990g = i3;
        this.f2991h = abstractC1064D;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2274a(int i3) {
        return this.f2991h.get(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f2990g < this.f2989f;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2990g > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f2990g;
        this.f2990g = i3 + 1;
        return m2274a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2990g;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f2990g - 1;
        this.f2990g = i3;
        return m2274a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2990g - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
