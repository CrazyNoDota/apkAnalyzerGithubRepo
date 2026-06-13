package com.google.crypto.tink.shaded.protobuf;

import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1274h0 implements ListIterator {

    /* JADX INFO: renamed from: f */
    public ListIterator f3347f;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3347f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3347f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f3347f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3347f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f3347f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3347f.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
