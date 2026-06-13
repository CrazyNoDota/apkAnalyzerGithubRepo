package p179y0;

/* JADX INFO: renamed from: y0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2156a {

    /* JADX INFO: renamed from: f */
    public static final C2156a f5819f = new C2156a(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f5820a;

    /* JADX INFO: renamed from: b */
    public final int f5821b;

    /* JADX INFO: renamed from: c */
    public final int f5822c;

    /* JADX INFO: renamed from: d */
    public final long f5823d;

    /* JADX INFO: renamed from: e */
    public final int f5824e;

    public C2156a(long j3, int i3, int i4, long j4, int i5) {
        this.f5820a = j3;
        this.f5821b = i3;
        this.f5822c = i4;
        this.f5823d = j4;
        this.f5824e = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2156a)) {
            return false;
        }
        C2156a c2156a = (C2156a) obj;
        return this.f5820a == c2156a.f5820a && this.f5821b == c2156a.f5821b && this.f5822c == c2156a.f5822c && this.f5823d == c2156a.f5823d && this.f5824e == c2156a.f5824e;
    }

    public final int hashCode() {
        long j3 = this.f5820a;
        int i3 = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f5821b) * 1000003) ^ this.f5822c) * 1000003;
        long j4 = this.f5823d;
        return ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f5824e;
    }

    public final String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f5820a + ", loadBatchSize=" + this.f5821b + ", criticalSectionEnterTimeoutMs=" + this.f5822c + ", eventCleanUpAge=" + this.f5823d + ", maxBlobByteSizePerRow=" + this.f5824e + "}";
    }
}
