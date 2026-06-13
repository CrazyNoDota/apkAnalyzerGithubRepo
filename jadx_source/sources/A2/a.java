package A2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, B2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object[] f0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1g;

    public a(Object[] objArr) {
        this.f0f = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1g < this.f0f.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f0f;
            int i3 = this.f1g;
            this.f1g = i3 + 1;
            return objArr[i3];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f1g--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
