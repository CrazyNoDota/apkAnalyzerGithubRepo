package p143o;

import java.util.Collection;
import java.util.Iterator;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: o.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1900j implements Collection {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC1328d f5300f;

    public C1900j(AbstractC1328d abstractC1328d) {
        this.f5300f = abstractC1328d;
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
        this.f5300f.mo2988a();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f5300f.mo2993f(obj) >= 0;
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
        return this.f5300f.mo2991d() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1897g(this.f5300f, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        AbstractC1328d abstractC1328d = this.f5300f;
        int iMo2993f = abstractC1328d.mo2993f(obj);
        if (iMo2993f < 0) {
            return false;
        }
        abstractC1328d.mo2995h(iMo2993f);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC1328d abstractC1328d = this.f5300f;
        int iMo2991d = abstractC1328d.mo2991d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < iMo2991d) {
            if (collection.contains(abstractC1328d.mo2989b(i3, 1))) {
                abstractC1328d.mo2995h(i3);
                i3--;
                iMo2991d--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC1328d abstractC1328d = this.f5300f;
        int iMo2991d = abstractC1328d.mo2991d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < iMo2991d) {
            if (!collection.contains(abstractC1328d.mo2989b(i3, 1))) {
                abstractC1328d.mo2995h(i3);
                i3--;
                iMo2991d--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f5300f.mo2991d();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        AbstractC1328d abstractC1328d = this.f5300f;
        int iMo2991d = abstractC1328d.mo2991d();
        Object[] objArr = new Object[iMo2991d];
        for (int i3 = 0; i3 < iMo2991d; i3++) {
            objArr[i3] = abstractC1328d.mo2989b(i3, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f5300f.m2998q(1, objArr);
    }
}
