package I2;

/* JADX INFO: renamed from: I2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0059o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z2.l f716b;

    public C0059o(Object obj, z2.l lVar) {
        this.f715a = obj;
        this.f716b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0059o)) {
            return false;
        }
        C0059o c0059o = (C0059o) obj;
        return A2.i.a(this.f715a, c0059o.f715a) && A2.i.a(this.f716b, c0059o.f716b);
    }

    public final int hashCode() {
        Object obj = this.f715a;
        return this.f716b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f715a + ", onCancellation=" + this.f716b + ')';
    }
}
