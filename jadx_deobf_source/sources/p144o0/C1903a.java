package p144o0;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1903a {

    /* JADX INFO: renamed from: a */
    public final Object f5312a;

    /* JADX INFO: renamed from: b */
    public final C1904b f5313b;

    public C1903a(Object obj, C1904b c1904b) {
        this.f5312a = obj;
        this.f5313b = c1904b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1903a)) {
            return false;
        }
        C1903a c1903a = (C1903a) obj;
        c1903a.getClass();
        if (this.f5312a.equals(c1903a.f5312a)) {
            Object obj2 = EnumC1906d.f5316f;
            if (obj2.equals(obj2)) {
                C1904b c1904b = c1903a.f5313b;
                C1904b c1904b2 = this.f5313b;
                if (c1904b2 == null) {
                    if (c1904b == null) {
                        return true;
                    }
                } else if (c1904b2.equals(c1904b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f5312a.hashCode()) * 1000003) ^ EnumC1906d.f5316f.hashCode()) * 1000003;
        C1904b c1904b = this.f5313b;
        return (c1904b == null ? 0 : c1904b.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f5312a + ", priority=" + EnumC1906d.f5316f + ", productData=" + this.f5313b + "}";
    }
}
