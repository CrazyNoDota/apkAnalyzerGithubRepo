package G2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator, B2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Iterator f440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f441g;

    public f(g gVar) {
        this.f441g = gVar;
        this.f440f = new H2.b(gVar.f442a);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f440f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f441g.f443b.j(this.f440f.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
