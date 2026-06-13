package o0;

/* JADX INFO: renamed from: o0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0621b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f5079a;

    public C0621b(Integer num) {
        this.f5079a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0621b)) {
            return false;
        }
        C0621b c0621b = (C0621b) obj;
        Integer num = this.f5079a;
        return num == null ? c0621b.f5079a == null : num.equals(c0621b.f5079a);
    }

    public final int hashCode() {
        Integer num = this.f5079a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f5079a + "}";
    }
}
