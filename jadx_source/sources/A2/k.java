package A2;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f17a;

    public k(Class cls) {
        this.f17a = cls;
    }

    @Override // A2.d
    public final Class a() {
        return this.f17a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (i.a(this.f17a, ((k) obj).f17a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17a.hashCode();
    }

    public final String toString() {
        return this.f17a.toString() + " (Kotlin reflection is not available)";
    }
}
