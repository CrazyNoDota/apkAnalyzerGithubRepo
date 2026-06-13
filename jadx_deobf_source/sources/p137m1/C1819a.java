package p137m1;

/* JADX INFO: renamed from: m1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1819a {

    /* JADX INFO: renamed from: a */
    public final long f5075a;

    /* JADX INFO: renamed from: b */
    public final long f5076b;

    /* JADX INFO: renamed from: c */
    public final long f5077c;

    public C1819a(long j3, long j4, long j5) {
        this.f5075a = j3;
        this.f5076b = j4;
        this.f5077c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1819a)) {
            return false;
        }
        C1819a c1819a = (C1819a) obj;
        return this.f5075a == c1819a.f5075a && this.f5076b == c1819a.f5076b && this.f5077c == c1819a.f5077c;
    }

    public final int hashCode() {
        long j3 = this.f5075a;
        long j4 = this.f5076b;
        int i3 = (((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        long j5 = this.f5077c;
        return i3 ^ ((int) ((j5 >>> 32) ^ j5));
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f5075a + ", elapsedRealtime=" + this.f5076b + ", uptimeMillis=" + this.f5077c + "}";
    }
}
