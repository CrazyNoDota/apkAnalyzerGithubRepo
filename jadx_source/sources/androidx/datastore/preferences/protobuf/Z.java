package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2448f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Iterator f2450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f2451i;

    public Z(X x2) {
        this.f2451i = x2;
    }

    public final Iterator a() {
        if (this.f2450h == null) {
            this.f2450h = this.f2451i.f2441g.entrySet().iterator();
        }
        return this.f2450h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.f2448f + 1;
        X x2 = this.f2451i;
        if (i3 >= x2.f2440f.size()) {
            return !x2.f2441g.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f2449g = true;
        int i3 = this.f2448f + 1;
        this.f2448f = i3;
        X x2 = this.f2451i;
        return i3 < x2.f2440f.size() ? (Map.Entry) x2.f2440f.get(this.f2448f) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2449g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f2449g = false;
        int i3 = X.f2439k;
        X x2 = this.f2451i;
        x2.b();
        if (this.f2448f >= x2.f2440f.size()) {
            a().remove();
            return;
        }
        int i4 = this.f2448f;
        this.f2448f = i4 - 1;
        x2.h(i4);
    }
}
