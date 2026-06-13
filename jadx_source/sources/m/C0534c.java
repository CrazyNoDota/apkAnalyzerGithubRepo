package m;

import java.util.Map;

/* JADX INFO: renamed from: m.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0534c implements Map.Entry {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0534c f4690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0534c f4691i;

    public C0534c(Object obj, Object obj2) {
        this.f4688f = obj;
        this.f4689g = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0534c)) {
            return false;
        }
        C0534c c0534c = (C0534c) obj;
        return this.f4688f.equals(c0534c.f4688f) && this.f4689g.equals(c0534c.f4689g);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4688f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4689g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f4688f.hashCode() ^ this.f4689g.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f4688f + "=" + this.f4689g;
    }
}
