package p176x0;

import java.util.HashMap;
import p001A0.InterfaceC0001a;
import p144o0.EnumC1906d;

/* JADX INFO: renamed from: x0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2134b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0001a f5760a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5761b;

    public C2134b(InterfaceC0001a interfaceC0001a, HashMap map) {
        this.f5760a = interfaceC0001a;
        this.f5761b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m3984a(EnumC1906d enumC1906d, long j3, int i3) {
        long jMo0a = j3 - this.f5760a.mo0a();
        C2135c c2135c = (C2135c) this.f5761b.get(enumC1906d);
        long j4 = c2135c.f5762a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i3 - 1) * j4 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j4 > 1 ? j4 : 2L) * ((long) r12)))), jMo0a), c2135c.f5763b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2134b)) {
            return false;
        }
        C2134b c2134b = (C2134b) obj;
        return this.f5760a.equals(c2134b.f5760a) && this.f5761b.equals(c2134b.f5761b);
    }

    public final int hashCode() {
        return ((this.f5760a.hashCode() ^ 1000003) * 1000003) ^ this.f5761b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f5760a + ", values=" + this.f5761b + "}";
    }
}
