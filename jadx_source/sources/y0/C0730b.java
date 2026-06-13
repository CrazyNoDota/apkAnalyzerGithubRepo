package y0;

/* JADX INFO: renamed from: y0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0730b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0.i f5563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0.h f5564c;

    public C0730b(long j3, r0.i iVar, r0.h hVar) {
        this.f5562a = j3;
        this.f5563b = iVar;
        this.f5564c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0730b)) {
            return false;
        }
        C0730b c0730b = (C0730b) obj;
        return this.f5562a == c0730b.f5562a && this.f5563b.equals(c0730b.f5563b) && this.f5564c.equals(c0730b.f5564c);
    }

    public final int hashCode() {
        long j3 = this.f5562a;
        return ((((((int) ((j3 >>> 32) ^ j3)) ^ 1000003) * 1000003) ^ this.f5563b.hashCode()) * 1000003) ^ this.f5564c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f5562a + ", transportContext=" + this.f5563b + ", event=" + this.f5564c + "}";
    }
}
