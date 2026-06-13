package e1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f3361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f3362b;

    public q(Class cls, Class cls2) {
        this.f3361a = cls;
        this.f3362b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f3361a.equals(this.f3361a) && qVar.f3362b.equals(this.f3362b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3361a, this.f3362b);
    }

    public final String toString() {
        return this.f3361a.getSimpleName() + " with serialization type: " + this.f3362b.getSimpleName();
    }
}
