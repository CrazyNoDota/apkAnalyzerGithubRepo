package p108e1;

import java.util.Objects;

/* JADX INFO: renamed from: e1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1336l {

    /* JADX INFO: renamed from: a */
    public final Class f3498a;

    /* JADX INFO: renamed from: b */
    public final Class f3499b;

    public C1336l(Class cls, Class cls2) {
        this.f3498a = cls;
        this.f3499b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1336l)) {
            return false;
        }
        C1336l c1336l = (C1336l) obj;
        return c1336l.f3498a.equals(this.f3498a) && c1336l.f3499b.equals(this.f3499b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3498a, this.f3499b);
    }

    public final String toString() {
        return this.f3498a.getSimpleName() + " with primitive type: " + this.f3499b.getSimpleName();
    }
}
