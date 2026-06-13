package o;

import e1.AbstractC0315d;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: o.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0617j implements Collection {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315d f5065f;

    public C0617j(AbstractC0315d abstractC0315d) {
        this.f5065f = abstractC0315d;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f5065f.a();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f5065f.f(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f5065f.d() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0614g(this.f5065f, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        AbstractC0315d abstractC0315d = this.f5065f;
        int iF = abstractC0315d.f(obj);
        if (iF < 0) {
            return false;
        }
        abstractC0315d.h(iF);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC0315d abstractC0315d = this.f5065f;
        int iD = abstractC0315d.d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < iD) {
            if (collection.contains(abstractC0315d.b(i3, 1))) {
                abstractC0315d.h(i3);
                i3--;
                iD--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC0315d abstractC0315d = this.f5065f;
        int iD = abstractC0315d.d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < iD) {
            if (!collection.contains(abstractC0315d.b(i3, 1))) {
                abstractC0315d.h(i3);
                i3--;
                iD--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f5065f.d();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        AbstractC0315d abstractC0315d = this.f5065f;
        int iD = abstractC0315d.d();
        Object[] objArr = new Object[iD];
        for (int i3 = 0; i3 < iD; i3++) {
            objArr[i3] = abstractC0315d.b(i3, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f5065f.q(1, objArr);
    }
}
