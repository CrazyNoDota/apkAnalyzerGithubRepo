package x0;

import java.util.HashMap;
import o0.EnumC0623d;

/* JADX INFO: renamed from: x0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0717b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0.a f5501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5502b;

    public C0717b(A0.a aVar, HashMap map) {
        this.f5501a = aVar;
        this.f5502b = map;
    }

    public final long a(EnumC0623d enumC0623d, long j3, int i3) {
        long jA = j3 - this.f5501a.a();
        C0718c c0718c = (C0718c) this.f5502b.get(enumC0623d);
        long j4 = c0718c.f5503a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i3 - 1) * j4 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j4 > 1 ? j4 : 2L) * ((long) r12)))), jA), c0718c.f5504b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0717b)) {
            return false;
        }
        C0717b c0717b = (C0717b) obj;
        return this.f5501a.equals(c0717b.f5501a) && this.f5502b.equals(c0717b.f5502b);
    }

    public final int hashCode() {
        return ((this.f5501a.hashCode() ^ 1000003) * 1000003) ^ this.f5502b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f5501a + ", values=" + this.f5502b + "}";
    }
}
