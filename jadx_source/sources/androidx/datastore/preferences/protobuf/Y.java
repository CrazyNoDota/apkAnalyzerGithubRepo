package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparable f2445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f2447h;

    public Y(X x2, Comparable comparable, Object obj) {
        this.f2447h = x2;
        this.f2445f = comparable;
        this.f2446g = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f2445f.compareTo(((Y) obj).f2445f);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f2445f;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f2446g;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2445f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2446g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f2445f;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f2446g;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f2447h.b();
        Object obj2 = this.f2446g;
        this.f2446g = obj;
        return obj2;
    }

    public final String toString() {
        return this.f2445f + "=" + this.f2446g;
    }
}
