package p143o;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: o.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1898h implements Set {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5294f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC1328d f5295g;

    public /* synthetic */ C1898h(AbstractC1328d abstractC1328d, int i3) {
        this.f5294f = i3;
        this.f5295g = abstractC1328d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f5294f) {
            case 0:
                AbstractC1328d abstractC1328d = this.f5295g;
                int iMo2991d = abstractC1328d.mo2991d();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    abstractC1328d.mo2994g(entry.getKey(), entry.getValue());
                }
                return iMo2991d != abstractC1328d.mo2991d();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f5294f) {
            case 0:
                this.f5295g.mo2988a();
                break;
            default:
                this.f5295g.mo2988a();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f5294f) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                AbstractC1328d abstractC1328d = this.f5295g;
                int iMo2992e = abstractC1328d.mo2992e(key);
                if (iMo2992e < 0) {
                    return false;
                }
                Object objMo2989b = abstractC1328d.mo2989b(iMo2992e, 1);
                Object value = entry.getValue();
                return objMo2989b == value || (objMo2989b != null && objMo2989b.equals(value));
            default:
                return this.f5295g.mo2992e(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f5294f) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Map mapMo2990c = this.f5295g.mo2990c();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapMo2990c.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f5294f) {
        }
        return AbstractC1328d.m2987j(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f5294f) {
            case 0:
                AbstractC1328d abstractC1328d = this.f5295g;
                int iHashCode = 0;
                for (int iMo2991d = abstractC1328d.mo2991d() - 1; iMo2991d >= 0; iMo2991d--) {
                    Object objMo2989b = abstractC1328d.mo2989b(iMo2991d, 0);
                    Object objMo2989b2 = abstractC1328d.mo2989b(iMo2991d, 1);
                    iHashCode += (objMo2989b == null ? 0 : objMo2989b.hashCode()) ^ (objMo2989b2 == null ? 0 : objMo2989b2.hashCode());
                }
                return iHashCode;
            default:
                AbstractC1328d abstractC1328d2 = this.f5295g;
                int iHashCode2 = 0;
                for (int iMo2991d2 = abstractC1328d2.mo2991d() - 1; iMo2991d2 >= 0; iMo2991d2--) {
                    Object objMo2989b3 = abstractC1328d2.mo2989b(iMo2991d2, 0);
                    iHashCode2 += objMo2989b3 == null ? 0 : objMo2989b3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f5294f) {
            case 0:
                if (this.f5295g.mo2991d() == 0) {
                }
                break;
            default:
                if (this.f5295g.mo2991d() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f5294f) {
            case 0:
                return new C1899i(this.f5295g);
            default:
                return new C1897g(this.f5295g, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC1328d abstractC1328d = this.f5295g;
                int iMo2992e = abstractC1328d.mo2992e(obj);
                if (iMo2992e < 0) {
                    return false;
                }
                abstractC1328d.mo2995h(iMo2992e);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapMo2990c = this.f5295g.mo2990c();
                int size = mapMo2990c.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapMo2990c.remove(it.next());
                }
                return size != mapMo2990c.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapMo2990c = this.f5295g.mo2990c();
                int size = mapMo2990c.size();
                Iterator it = mapMo2990c.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mapMo2990c.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f5294f) {
        }
        return this.f5295g.mo2991d();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f5295g.m2998q(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f5294f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC1328d abstractC1328d = this.f5295g;
                int iMo2991d = abstractC1328d.mo2991d();
                Object[] objArr = new Object[iMo2991d];
                for (int i3 = 0; i3 < iMo2991d; i3++) {
                    objArr[i3] = abstractC1328d.mo2989b(i3, 0);
                }
                return objArr;
        }
    }
}
