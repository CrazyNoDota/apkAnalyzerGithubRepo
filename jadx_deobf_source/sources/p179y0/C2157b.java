package p179y0;

import p156r0.C2031h;
import p156r0.C2032i;

/* JADX INFO: renamed from: y0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2157b {

    /* JADX INFO: renamed from: a */
    public final long f5825a;

    /* JADX INFO: renamed from: b */
    public final C2032i f5826b;

    /* JADX INFO: renamed from: c */
    public final C2031h f5827c;

    public C2157b(long j3, C2032i c2032i, C2031h c2031h) {
        this.f5825a = j3;
        this.f5826b = c2032i;
        this.f5827c = c2031h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2157b)) {
            return false;
        }
        C2157b c2157b = (C2157b) obj;
        return this.f5825a == c2157b.f5825a && this.f5826b.equals(c2157b.f5826b) && this.f5827c.equals(c2157b.f5827c);
    }

    public final int hashCode() {
        long j3 = this.f5825a;
        return ((((((int) ((j3 >>> 32) ^ j3)) ^ 1000003) * 1000003) ^ this.f5826b.hashCode()) * 1000003) ^ this.f5827c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f5825a + ", transportContext=" + this.f5826b + ", event=" + this.f5827c + "}";
    }
}
