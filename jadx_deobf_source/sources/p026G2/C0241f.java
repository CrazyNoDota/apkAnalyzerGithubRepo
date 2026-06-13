package p026G2;

import java.util.Iterator;
import p007B2.InterfaceC0076a;
import p030H2.C0251b;

/* JADX INFO: renamed from: G2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0241f implements Iterator, InterfaceC0076a {

    /* JADX INFO: renamed from: f */
    public final Iterator f472f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0242g f473g;

    public C0241f(C0242g c0242g) {
        this.f473g = c0242g;
        this.f472f = new C0251b(c0242g.f474a);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f472f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f473g.f475b.mo32j(this.f472f.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
