package m1;

/* JADX INFO: renamed from: m1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0550a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4848c;

    public C0550a(long j3, long j4, long j5) {
        this.f4846a = j3;
        this.f4847b = j4;
        this.f4848c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0550a)) {
            return false;
        }
        C0550a c0550a = (C0550a) obj;
        return this.f4846a == c0550a.f4846a && this.f4847b == c0550a.f4847b && this.f4848c == c0550a.f4848c;
    }

    public final int hashCode() {
        long j3 = this.f4846a;
        long j4 = this.f4847b;
        int i3 = (((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        long j5 = this.f4848c;
        return i3 ^ ((int) ((j5 >>> 32) ^ j5));
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f4846a + ", elapsedRealtime=" + this.f4847b + ", uptimeMillis=" + this.f4848c + "}";
    }
}
