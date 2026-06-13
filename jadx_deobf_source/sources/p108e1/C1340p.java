package p108e1;

import java.util.Objects;
import p133l1.C1767a;

/* JADX INFO: renamed from: e1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1340p {

    /* JADX INFO: renamed from: a */
    public final Class f3509a;

    /* JADX INFO: renamed from: b */
    public final C1767a f3510b;

    public C1340p(Class cls, C1767a c1767a) {
        this.f3509a = cls;
        this.f3510b = c1767a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1340p)) {
            return false;
        }
        C1340p c1340p = (C1340p) obj;
        return c1340p.f3509a.equals(this.f3509a) && c1340p.f3510b.equals(this.f3510b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3509a, this.f3510b);
    }

    public final String toString() {
        return this.f3509a.getSimpleName() + ", object identifier: " + this.f3510b;
    }
}
