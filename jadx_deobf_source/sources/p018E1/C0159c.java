package p018E1;

import p045M.AbstractC0509j;

/* JADX INFO: renamed from: E1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0159c {

    /* JADX INFO: renamed from: a */
    public final String f253a;

    /* JADX INFO: renamed from: b */
    public final long f254b;

    /* JADX INFO: renamed from: c */
    public final int f255c;

    public C0159c(long j3, String str, int i3) {
        this.f253a = str;
        this.f254b = j3;
        this.f255c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C0158b m521a() {
        C0158b c0158b = new C0158b();
        c0158b.f252c = 0L;
        return c0158b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0159c)) {
            return false;
        }
        C0159c c0159c = (C0159c) obj;
        String str = this.f253a;
        if (str != null ? str.equals(c0159c.f253a) : c0159c.f253a == null) {
            if (this.f254b == c0159c.f254b) {
                int i3 = c0159c.f255c;
                int i4 = this.f255c;
                if (i4 == 0) {
                    if (i3 == 0) {
                        return true;
                    }
                } else if (AbstractC0509j.m988a(i4, i3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f253a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j3 = this.f254b;
        int i3 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        int i4 = this.f255c;
        return (i4 != 0 ? AbstractC0509j.m989b(i4) : 0) ^ i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f253a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f254b);
        sb.append(", responseCode=");
        int i3 = this.f255c;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
