package E2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f254i = new c(1, 0, 1);

    @Override // E2.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f247f == cVar.f247f) {
                    if (this.f248g == cVar.f248g) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean g(int i3) {
        return this.f247f <= i3 && i3 <= this.f248g;
    }

    @Override // E2.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f247f * 31) + this.f248g;
    }

    @Override // E2.a
    public final boolean isEmpty() {
        return this.f247f > this.f248g;
    }

    @Override // E2.a
    public final String toString() {
        return this.f247f + ".." + this.f248g;
    }
}
