package p108e1;

import java.util.Objects;

/* JADX INFO: renamed from: e1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1341q {

    /* JADX INFO: renamed from: a */
    public final Class f3511a;

    /* JADX INFO: renamed from: b */
    public final Class f3512b;

    public C1341q(Class cls, Class cls2) {
        this.f3511a = cls;
        this.f3512b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1341q)) {
            return false;
        }
        C1341q c1341q = (C1341q) obj;
        return c1341q.f3511a.equals(this.f3511a) && c1341q.f3512b.equals(this.f3512b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3511a, this.f3512b);
    }

    public final String toString() {
        return this.f3511a.getSimpleName() + " with serialization type: " + this.f3512b.getSimpleName();
    }
}
