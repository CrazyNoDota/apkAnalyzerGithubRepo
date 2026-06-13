package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1276i0 implements Iterator {

    /* JADX INFO: renamed from: f */
    public Iterator f3351f;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3351f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f3351f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
