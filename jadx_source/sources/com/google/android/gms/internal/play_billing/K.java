package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class K implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Iterator f2899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2901h;

    public K(Iterator it) {
        it.getClass();
        this.f2899f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2900g || this.f2899f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f2900g) {
            return this.f2899f.next();
        }
        Object obj = this.f2901h;
        this.f2900g = false;
        this.f2901h = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f2900g) {
            throw new IllegalStateException("Can't remove after you've peeked at next");
        }
        this.f2899f.remove();
    }
}
