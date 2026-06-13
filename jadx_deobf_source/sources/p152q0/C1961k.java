package p152q0;

import java.util.Arrays;

/* JADX INFO: renamed from: q0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1961k extends AbstractC1968r {

    /* JADX INFO: renamed from: a */
    public final long f5464a;

    /* JADX INFO: renamed from: b */
    public final Integer f5465b;

    /* JADX INFO: renamed from: c */
    public final long f5466c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5467d;

    /* JADX INFO: renamed from: e */
    public final String f5468e;

    /* JADX INFO: renamed from: f */
    public final long f5469f;

    /* JADX INFO: renamed from: g */
    public final C1964n f5470g;

    public C1961k(long j3, Integer num, long j4, byte[] bArr, String str, long j5, C1964n c1964n) {
        this.f5464a = j3;
        this.f5465b = num;
        this.f5466c = j4;
        this.f5467d = bArr;
        this.f5468e = str;
        this.f5469f = j5;
        this.f5470g = c1964n;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1968r)) {
            return false;
        }
        AbstractC1968r abstractC1968r = (AbstractC1968r) obj;
        C1961k c1961k = (C1961k) abstractC1968r;
        if (this.f5464a == c1961k.f5464a && ((num = this.f5465b) != null ? num.equals(c1961k.f5465b) : c1961k.f5465b == null)) {
            if (this.f5466c == c1961k.f5466c) {
                if (Arrays.equals(this.f5467d, abstractC1968r instanceof C1961k ? ((C1961k) abstractC1968r).f5467d : c1961k.f5467d)) {
                    String str = c1961k.f5468e;
                    String str2 = this.f5468e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f5469f == c1961k.f5469f) {
                            C1964n c1964n = c1961k.f5470g;
                            C1964n c1964n2 = this.f5470g;
                            if (c1964n2 == null) {
                                if (c1964n == null) {
                                    return true;
                                }
                            } else if (c1964n2.equals(c1964n)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f5464a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f5465b;
        int iHashCode = (i3 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j4 = this.f5466c;
        int iHashCode2 = (((iHashCode ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f5467d)) * 1000003;
        String str = this.f5468e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j5 = this.f5469f;
        int i4 = (iHashCode3 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        C1964n c1964n = this.f5470g;
        return i4 ^ (c1964n != null ? c1964n.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f5464a + ", eventCode=" + this.f5465b + ", eventUptimeMs=" + this.f5466c + ", sourceExtension=" + Arrays.toString(this.f5467d) + ", sourceExtensionJsonProto3=" + this.f5468e + ", timezoneOffsetSeconds=" + this.f5469f + ", networkConnectionInfo=" + this.f5470g + "}";
    }
}
