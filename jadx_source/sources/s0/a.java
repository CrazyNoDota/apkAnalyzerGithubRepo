package s0;

import M.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5376b;

    public a(long j3, int i3) {
        if (i3 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f5375a = i3;
        this.f5376b = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f5375a, aVar.f5375a) && this.f5376b == aVar.f5376b;
    }

    public final int hashCode() {
        int iB = (j.b(this.f5375a) ^ 1000003) * 1000003;
        long j3 = this.f5376b;
        return iB ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i3 = this.f5375a;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.f5376b);
        sb.append("}");
        return sb.toString();
    }
}
