package o0;

/* JADX INFO: renamed from: o0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0620a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0621b f5078b;

    public C0620a(Object obj, C0621b c0621b) {
        this.f5077a = obj;
        this.f5078b = c0621b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0620a)) {
            return false;
        }
        C0620a c0620a = (C0620a) obj;
        c0620a.getClass();
        if (this.f5077a.equals(c0620a.f5077a)) {
            Object obj2 = EnumC0623d.f5081f;
            if (obj2.equals(obj2)) {
                C0621b c0621b = c0620a.f5078b;
                C0621b c0621b2 = this.f5078b;
                if (c0621b2 == null) {
                    if (c0621b == null) {
                        return true;
                    }
                } else if (c0621b2.equals(c0621b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f5077a.hashCode()) * 1000003) ^ EnumC0623d.f5081f.hashCode()) * 1000003;
        C0621b c0621b = this.f5078b;
        return (c0621b == null ? 0 : c0621b.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f5077a + ", priority=" + EnumC0623d.f5081f + ", productData=" + this.f5078b + "}";
    }
}
