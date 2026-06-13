package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C0916Y implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: f */
    public final Comparable f2564f;

    /* JADX INFO: renamed from: g */
    public Object f2565g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0915X f2566h;

    public C0916Y(C0915X c0915x, Comparable comparable, Object obj) {
        this.f2566h = c0915x;
        this.f2564f = comparable;
        this.f2565g = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f2564f.compareTo(((C0916Y) obj).f2564f);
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
        Comparable comparable = this.f2564f;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f2565g;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2564f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2565g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f2564f;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f2565g;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f2566h.m1922b();
        Object obj2 = this.f2565g;
        this.f2565g = obj;
        return obj2;
    }

    public final String toString() {
        return this.f2564f + "=" + this.f2565g;
    }
}
