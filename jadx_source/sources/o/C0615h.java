package o;

import e1.AbstractC0315d;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: o.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0615h implements Set {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315d f5060g;

    public /* synthetic */ C0615h(AbstractC0315d abstractC0315d, int i3) {
        this.f5059f = i3;
        this.f5060g = abstractC0315d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f5059f) {
            case 0:
                AbstractC0315d abstractC0315d = this.f5060g;
                int iD = abstractC0315d.d();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    abstractC0315d.g(entry.getKey(), entry.getValue());
                }
                return iD != abstractC0315d.d();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f5059f) {
            case 0:
                this.f5060g.a();
                break;
            default:
                this.f5060g.a();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f5059f) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                AbstractC0315d abstractC0315d = this.f5060g;
                int iE = abstractC0315d.e(key);
                if (iE < 0) {
                    return false;
                }
                Object objB = abstractC0315d.b(iE, 1);
                Object value = entry.getValue();
                return objB == value || (objB != null && objB.equals(value));
            default:
                return this.f5060g.e(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f5059f) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Map mapC = this.f5060g.c();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapC.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f5059f) {
        }
        return AbstractC0315d.j(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f5059f) {
            case 0:
                AbstractC0315d abstractC0315d = this.f5060g;
                int iHashCode = 0;
                for (int iD = abstractC0315d.d() - 1; iD >= 0; iD--) {
                    Object objB = abstractC0315d.b(iD, 0);
                    Object objB2 = abstractC0315d.b(iD, 1);
                    iHashCode += (objB == null ? 0 : objB.hashCode()) ^ (objB2 == null ? 0 : objB2.hashCode());
                }
                return iHashCode;
            default:
                AbstractC0315d abstractC0315d2 = this.f5060g;
                int iHashCode2 = 0;
                for (int iD2 = abstractC0315d2.d() - 1; iD2 >= 0; iD2--) {
                    Object objB3 = abstractC0315d2.b(iD2, 0);
                    iHashCode2 += objB3 == null ? 0 : objB3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f5059f) {
            case 0:
                if (this.f5060g.d() == 0) {
                }
                break;
            default:
                if (this.f5060g.d() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f5059f) {
            case 0:
                return new C0616i(this.f5060g);
            default:
                return new C0614g(this.f5060g, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC0315d abstractC0315d = this.f5060g;
                int iE = abstractC0315d.e(obj);
                if (iE < 0) {
                    return false;
                }
                abstractC0315d.h(iE);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapC = this.f5060g.c();
                int size = mapC.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapC.remove(it.next());
                }
                return size != mapC.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapC = this.f5060g.c();
                int size = mapC.size();
                Iterator it = mapC.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mapC.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f5059f) {
        }
        return this.f5060g.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f5060g.q(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f5059f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC0315d abstractC0315d = this.f5060g;
                int iD = abstractC0315d.d();
                Object[] objArr = new Object[iD];
                for (int i3 = 0; i3 < iD; i3++) {
                    objArr[i3] = abstractC0315d.b(i3, 0);
                }
                return objArr;
        }
    }
}
