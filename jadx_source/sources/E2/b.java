package E2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, B2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f253i;

    public b(int i3, int i4, int i5) {
        this.f250f = i5;
        this.f251g = i4;
        boolean z3 = false;
        if (i5 <= 0 ? i3 >= i4 : i3 <= i4) {
            z3 = true;
        }
        this.f252h = z3;
        this.f253i = z3 ? i3 : i4;
    }

    public final int a() {
        int i3 = this.f253i;
        if (i3 != this.f251g) {
            this.f253i = this.f250f + i3;
        } else {
            if (!this.f252h) {
                throw new NoSuchElementException();
            }
            this.f252h = false;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f252h;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
