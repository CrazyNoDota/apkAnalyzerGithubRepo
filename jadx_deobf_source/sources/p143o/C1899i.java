package p143o;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: o.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1899i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: f */
    public int f5296f;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC1328d f5299i;

    /* JADX INFO: renamed from: h */
    public boolean f5298h = false;

    /* JADX INFO: renamed from: g */
    public int f5297g = -1;

    public C1899i(AbstractC1328d abstractC1328d) {
        this.f5299i = abstractC1328d;
        this.f5296f = abstractC1328d.mo2991d() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f5298h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i3 = this.f5297g;
        AbstractC1328d abstractC1328d = this.f5299i;
        Object objMo2989b = abstractC1328d.mo2989b(i3, 0);
        if (key != objMo2989b && (key == null || !key.equals(objMo2989b))) {
            return false;
        }
        Object value = entry.getValue();
        Object objMo2989b2 = abstractC1328d.mo2989b(this.f5297g, 1);
        return value == objMo2989b2 || (value != null && value.equals(objMo2989b2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f5298h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f5299i.mo2989b(this.f5297g, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f5298h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f5299i.mo2989b(this.f5297g, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5297g < this.f5296f;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f5298h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i3 = this.f5297g;
        AbstractC1328d abstractC1328d = this.f5299i;
        Object objMo2989b = abstractC1328d.mo2989b(i3, 0);
        Object objMo2989b2 = abstractC1328d.mo2989b(this.f5297g, 1);
        return (objMo2989b == null ? 0 : objMo2989b.hashCode()) ^ (objMo2989b2 != null ? objMo2989b2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5297g++;
        this.f5298h = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5298h) {
            throw new IllegalStateException();
        }
        this.f5299i.mo2995h(this.f5297g);
        this.f5297g--;
        this.f5296f--;
        this.f5298h = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f5298h) {
            return this.f5299i.mo2996i(this.f5297g, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
