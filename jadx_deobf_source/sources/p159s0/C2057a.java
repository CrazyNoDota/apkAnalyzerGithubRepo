package p159s0;

import p045M.AbstractC0509j;

/* JADX INFO: renamed from: s0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2057a {

    /* JADX INFO: renamed from: a */
    public final int f5627a;

    /* JADX INFO: renamed from: b */
    public final long f5628b;

    public C2057a(long j3, int i3) {
        if (i3 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f5627a = i3;
        this.f5628b = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2057a)) {
            return false;
        }
        C2057a c2057a = (C2057a) obj;
        return AbstractC0509j.m988a(this.f5627a, c2057a.f5627a) && this.f5628b == c2057a.f5628b;
    }

    public final int hashCode() {
        int iM989b = (AbstractC0509j.m989b(this.f5627a) ^ 1000003) * 1000003;
        long j3 = this.f5628b;
        return iM989b ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i3 = this.f5627a;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.f5628b);
        sb.append("}");
        return sb.toString();
    }
}
