package q0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f5219a;

    public j(h hVar) {
        this.f5219a = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        Object obj2 = p.f5234f;
        ((j) qVar).getClass();
        return obj2.equals(obj2) && this.f5219a.equals(((j) qVar).f5219a);
    }

    public final int hashCode() {
        return ((p.f5234f.hashCode() ^ 1000003) * 1000003) ^ this.f5219a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + p.f5234f + ", androidClientInfo=" + this.f5219a + "}";
    }
}
