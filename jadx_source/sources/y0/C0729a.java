package y0;

/* JADX INFO: renamed from: y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0729a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0729a f5557f = new C0729a(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5561d;
    public final int e;

    public C0729a(long j3, int i3, int i4, long j4, int i5) {
        this.f5558a = j3;
        this.f5559b = i3;
        this.f5560c = i4;
        this.f5561d = j4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0729a)) {
            return false;
        }
        C0729a c0729a = (C0729a) obj;
        return this.f5558a == c0729a.f5558a && this.f5559b == c0729a.f5559b && this.f5560c == c0729a.f5560c && this.f5561d == c0729a.f5561d && this.e == c0729a.e;
    }

    public final int hashCode() {
        long j3 = this.f5558a;
        int i3 = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f5559b) * 1000003) ^ this.f5560c) * 1000003;
        long j4 = this.f5561d;
        return ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.e;
    }

    public final String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f5558a + ", loadBatchSize=" + this.f5559b + ", criticalSectionEnterTimeoutMs=" + this.f5560c + ", eventCleanUpAge=" + this.f5561d + ", maxBlobByteSizePerRow=" + this.e + "}";
    }
}
