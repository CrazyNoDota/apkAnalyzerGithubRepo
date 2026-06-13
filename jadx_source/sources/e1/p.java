package e1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f3359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1.a f3360b;

    public p(Class cls, l1.a aVar) {
        this.f3359a = cls;
        this.f3360b = aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return pVar.f3359a.equals(this.f3359a) && pVar.f3360b.equals(this.f3360b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3359a, this.f3360b);
    }

    public final String toString() {
        return this.f3359a.getSimpleName() + ", object identifier: " + this.f3360b;
    }
}
