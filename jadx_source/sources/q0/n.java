package q0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f5232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f5233b;

    public n(u uVar, t tVar) {
        this.f5232a = uVar;
        this.f5233b = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        u uVar = this.f5232a;
        if (uVar != null ? uVar.equals(((n) vVar).f5232a) : ((n) vVar).f5232a == null) {
            t tVar = this.f5233b;
            if (tVar == null) {
                if (((n) vVar).f5233b == null) {
                    return true;
                }
            } else if (tVar.equals(((n) vVar).f5233b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        u uVar = this.f5232a;
        int iHashCode = ((uVar == null ? 0 : uVar.hashCode()) ^ 1000003) * 1000003;
        t tVar = this.f5233b;
        return (tVar != null ? tVar.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f5232a + ", mobileSubtype=" + this.f5233b + "}";
    }
}
