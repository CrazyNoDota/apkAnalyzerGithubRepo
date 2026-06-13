package p1;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5141b;

    public g(p pVar, boolean z3) {
        this.f5140a = pVar;
        this.f5141b = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.f5140a.equals(this.f5140a) && gVar.f5141b == this.f5141b;
    }

    public final int hashCode() {
        return ((this.f5140a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f5141b).hashCode();
    }
}
