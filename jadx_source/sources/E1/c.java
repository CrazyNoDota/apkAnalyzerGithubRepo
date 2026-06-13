package E1;

import M.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f238c;

    public c(long j3, String str, int i3) {
        this.f236a = str;
        this.f237b = j3;
        this.f238c = i3;
    }

    public static b a() {
        b bVar = new b();
        bVar.f235c = 0L;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f236a;
        if (str != null ? str.equals(cVar.f236a) : cVar.f236a == null) {
            if (this.f237b == cVar.f237b) {
                int i3 = cVar.f238c;
                int i4 = this.f238c;
                if (i4 == 0) {
                    if (i3 == 0) {
                        return true;
                    }
                } else if (j.a(i4, i3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f236a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j3 = this.f237b;
        int i3 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        int i4 = this.f238c;
        return (i4 != 0 ? j.b(i4) : 0) ^ i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f236a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f237b);
        sb.append(", responseCode=");
        int i3 = this.f238c;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
