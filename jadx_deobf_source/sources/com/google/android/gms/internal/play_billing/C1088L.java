package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1088L extends AbstractC1145d0 {

    /* JADX INFO: renamed from: f */
    public final Object f3045f;

    /* JADX INFO: renamed from: g */
    public boolean f3046g;

    public C1088L(Object obj) {
        this.f3045f = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f3046g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3046g) {
            throw new NoSuchElementException();
        }
        this.f3046g = true;
        return this.f3045f;
    }
}
