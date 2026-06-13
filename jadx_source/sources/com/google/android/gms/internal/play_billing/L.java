package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class L extends AbstractC0205d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2907g;

    public L(Object obj) {
        this.f2906f = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f2907g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2907g) {
            throw new NoSuchElementException();
        }
        this.f2907g = true;
        return this.f2906f;
    }
}
