package x0;

import java.util.Set;

/* JADX INFO: renamed from: x0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0718c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f5505c;

    public C0718c(long j3, long j4, Set set) {
        this.f5503a = j3;
        this.f5504b = j4;
        this.f5505c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0718c)) {
            return false;
        }
        C0718c c0718c = (C0718c) obj;
        return this.f5503a == c0718c.f5503a && this.f5504b == c0718c.f5504b && this.f5505c.equals(c0718c.f5505c);
    }

    public final int hashCode() {
        long j3 = this.f5503a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        long j4 = this.f5504b;
        return ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f5505c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f5503a + ", maxAllowedDelay=" + this.f5504b + ", flags=" + this.f5505c + "}";
    }
}
