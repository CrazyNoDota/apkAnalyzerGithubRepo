package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1085K implements Iterator {

    /* JADX INFO: renamed from: f */
    public final Iterator f3038f;

    /* JADX INFO: renamed from: g */
    public boolean f3039g;

    /* JADX INFO: renamed from: h */
    public Object f3040h;

    public C1085K(Iterator it) {
        it.getClass();
        this.f3038f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3039g || this.f3038f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f3039g) {
            return this.f3038f.next();
        }
        Object obj = this.f3040h;
        this.f3039g = false;
        this.f3040h = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f3039g) {
            throw new IllegalStateException("Can't remove after you've peeked at next");
        }
        this.f3038f.remove();
    }
}
