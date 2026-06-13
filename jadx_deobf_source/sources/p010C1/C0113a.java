package p010C1;

/* JADX INFO: renamed from: C1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0113a {

    /* JADX INFO: renamed from: a */
    public final String f161a;

    /* JADX INFO: renamed from: b */
    public final long f162b;

    /* JADX INFO: renamed from: c */
    public final long f163c;

    public C0113a(String str, long j3, long j4) {
        this.f161a = str;
        this.f162b = j3;
        this.f163c = j4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0113a)) {
            return false;
        }
        C0113a c0113a = (C0113a) obj;
        return this.f161a.equals(c0113a.f161a) && this.f162b == c0113a.f162b && this.f163c == c0113a.f163c;
    }

    public final int hashCode() {
        int iHashCode = (this.f161a.hashCode() ^ 1000003) * 1000003;
        long j3 = this.f162b;
        long j4 = this.f163c;
        return ((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "InstallationTokenResult{token=" + this.f161a + ", tokenExpirationTimestamp=" + this.f162b + ", tokenCreationTimestamp=" + this.f163c + "}";
    }
}
