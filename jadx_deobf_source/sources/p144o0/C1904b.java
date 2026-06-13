package p144o0;

/* JADX INFO: renamed from: o0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1904b {

    /* JADX INFO: renamed from: a */
    public final Integer f5314a;

    public C1904b(Integer num) {
        this.f5314a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1904b)) {
            return false;
        }
        C1904b c1904b = (C1904b) obj;
        Integer num = this.f5314a;
        return num == null ? c1904b.f5314a == null : num.equals(c1904b.f5314a);
    }

    public final int hashCode() {
        Integer num = this.f5314a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f5314a + "}";
    }
}
