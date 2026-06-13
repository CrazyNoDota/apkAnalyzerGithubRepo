package o;

import e1.AbstractC0315d;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: o.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0616i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5061f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315d f5064i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5063h = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5062g = -1;

    public C0616i(AbstractC0315d abstractC0315d) {
        this.f5064i = abstractC0315d;
        this.f5061f = abstractC0315d.d() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f5063h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i3 = this.f5062g;
        AbstractC0315d abstractC0315d = this.f5064i;
        Object objB = abstractC0315d.b(i3, 0);
        if (key != objB && (key == null || !key.equals(objB))) {
            return false;
        }
        Object value = entry.getValue();
        Object objB2 = abstractC0315d.b(this.f5062g, 1);
        return value == objB2 || (value != null && value.equals(objB2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f5063h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f5064i.b(this.f5062g, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f5063h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f5064i.b(this.f5062g, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5062g < this.f5061f;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f5063h) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i3 = this.f5062g;
        AbstractC0315d abstractC0315d = this.f5064i;
        Object objB = abstractC0315d.b(i3, 0);
        Object objB2 = abstractC0315d.b(this.f5062g, 1);
        return (objB == null ? 0 : objB.hashCode()) ^ (objB2 != null ? objB2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5062g++;
        this.f5063h = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5063h) {
            throw new IllegalStateException();
        }
        this.f5064i.h(this.f5062g);
        this.f5062g--;
        this.f5061f--;
        this.f5063h = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f5063h) {
            return this.f5064i.i(this.f5062g, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
