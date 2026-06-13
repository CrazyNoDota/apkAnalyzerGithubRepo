package p149p1;

/* JADX INFO: renamed from: p1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1931g {

    /* JADX INFO: renamed from: a */
    public final C1940p f5380a;

    /* JADX INFO: renamed from: b */
    public final boolean f5381b;

    public C1931g(C1940p c1940p, boolean z3) {
        this.f5380a = c1940p;
        this.f5381b = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1931g)) {
            return false;
        }
        C1931g c1931g = (C1931g) obj;
        return c1931g.f5380a.equals(this.f5380a) && c1931g.f5381b == this.f5381b;
    }

    public final int hashCode() {
        return ((this.f5380a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f5381b).hashCode();
    }
}
