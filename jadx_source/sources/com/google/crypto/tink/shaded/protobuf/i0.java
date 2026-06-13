package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f3207f;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3207f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f3207f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
