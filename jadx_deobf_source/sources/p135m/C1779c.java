package p135m;

import java.util.Map;

/* JADX INFO: renamed from: m.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1779c implements Map.Entry {

    /* JADX INFO: renamed from: f */
    public final Object f4905f;

    /* JADX INFO: renamed from: g */
    public final Object f4906g;

    /* JADX INFO: renamed from: h */
    public C1779c f4907h;

    /* JADX INFO: renamed from: i */
    public C1779c f4908i;

    public C1779c(Object obj, Object obj2) {
        this.f4905f = obj;
        this.f4906g = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1779c)) {
            return false;
        }
        C1779c c1779c = (C1779c) obj;
        return this.f4905f.equals(c1779c.f4905f) && this.f4906g.equals(c1779c.f4906g);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4905f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4906g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f4905f.hashCode() ^ this.f4906g.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f4905f + "=" + this.f4906g;
    }
}
