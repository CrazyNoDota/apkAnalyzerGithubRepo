package p152q0;

/* JADX INFO: renamed from: q0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1960j extends AbstractC1967q {

    /* JADX INFO: renamed from: a */
    public final C1958h f5463a;

    public C1960j(C1958h c1958h) {
        this.f5463a = c1958h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1967q)) {
            return false;
        }
        AbstractC1967q abstractC1967q = (AbstractC1967q) obj;
        Object obj2 = EnumC1966p.f5480f;
        ((C1960j) abstractC1967q).getClass();
        return obj2.equals(obj2) && this.f5463a.equals(((C1960j) abstractC1967q).f5463a);
    }

    public final int hashCode() {
        return ((EnumC1966p.f5480f.hashCode() ^ 1000003) * 1000003) ^ this.f5463a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + EnumC1966p.f5480f + ", androidClientInfo=" + this.f5463a + "}";
    }
}
