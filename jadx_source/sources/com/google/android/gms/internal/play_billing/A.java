package com.google.android.gms.internal.play_billing;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0205d0 implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f2853h;

    public A(D d3, int i3) {
        int size = d3.size();
        AbstractC0212f1.t(i3, size);
        this.f2851f = size;
        this.f2852g = i3;
        this.f2853h = d3;
    }

    public final Object a(int i3) {
        return this.f2853h.get(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f2852g < this.f2851f;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2852g > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f2852g;
        this.f2852g = i3 + 1;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2852g;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f2852g - 1;
        this.f2852g = i3;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2852g - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
