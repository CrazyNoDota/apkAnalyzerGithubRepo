package p176x0;

import java.util.Set;

/* JADX INFO: renamed from: x0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2135c {

    /* JADX INFO: renamed from: a */
    public final long f5762a;

    /* JADX INFO: renamed from: b */
    public final long f5763b;

    /* JADX INFO: renamed from: c */
    public final Set f5764c;

    public C2135c(long j3, long j4, Set set) {
        this.f5762a = j3;
        this.f5763b = j4;
        this.f5764c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2135c)) {
            return false;
        }
        C2135c c2135c = (C2135c) obj;
        return this.f5762a == c2135c.f5762a && this.f5763b == c2135c.f5763b && this.f5764c.equals(c2135c.f5764c);
    }

    public final int hashCode() {
        long j3 = this.f5762a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        long j4 = this.f5763b;
        return ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f5764c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f5762a + ", maxAllowedDelay=" + this.f5763b + ", flags=" + this.f5764c + "}";
    }
}
