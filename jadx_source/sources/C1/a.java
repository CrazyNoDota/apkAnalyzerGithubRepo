package C1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f152c;

    public a(String str, long j3, long j4) {
        this.f150a = str;
        this.f151b = j3;
        this.f152c = j4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f150a.equals(aVar.f150a) && this.f151b == aVar.f151b && this.f152c == aVar.f152c;
    }

    public final int hashCode() {
        int iHashCode = (this.f150a.hashCode() ^ 1000003) * 1000003;
        long j3 = this.f151b;
        long j4 = this.f152c;
        return ((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "InstallationTokenResult{token=" + this.f150a + ", tokenExpirationTimestamp=" + this.f151b + ", tokenCreationTimestamp=" + this.f152c + "}";
    }
}
