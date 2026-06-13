package p152q0;

/* JADX INFO: renamed from: q0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1964n extends AbstractC1972v {

    /* JADX INFO: renamed from: a */
    public final EnumC1971u f5478a;

    /* JADX INFO: renamed from: b */
    public final EnumC1970t f5479b;

    public C1964n(EnumC1971u enumC1971u, EnumC1970t enumC1970t) {
        this.f5478a = enumC1971u;
        this.f5479b = enumC1970t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1972v)) {
            return false;
        }
        AbstractC1972v abstractC1972v = (AbstractC1972v) obj;
        EnumC1971u enumC1971u = this.f5478a;
        if (enumC1971u != null ? enumC1971u.equals(((C1964n) abstractC1972v).f5478a) : ((C1964n) abstractC1972v).f5478a == null) {
            EnumC1970t enumC1970t = this.f5479b;
            if (enumC1970t == null) {
                if (((C1964n) abstractC1972v).f5479b == null) {
                    return true;
                }
            } else if (enumC1970t.equals(((C1964n) abstractC1972v).f5479b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC1971u enumC1971u = this.f5478a;
        int iHashCode = ((enumC1971u == null ? 0 : enumC1971u.hashCode()) ^ 1000003) * 1000003;
        EnumC1970t enumC1970t = this.f5479b;
        return (enumC1970t != null ? enumC1970t.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f5478a + ", mobileSubtype=" + this.f5479b + "}";
    }
}
