package e1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f3349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f3350b;

    public l(Class cls, Class cls2) {
        this.f3349a = cls;
        this.f3350b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f3349a.equals(this.f3349a) && lVar.f3350b.equals(this.f3350b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3349a, this.f3350b);
    }

    public final String toString() {
        return this.f3349a.getSimpleName() + " with primitive type: " + this.f3350b.getSimpleName();
    }
}
