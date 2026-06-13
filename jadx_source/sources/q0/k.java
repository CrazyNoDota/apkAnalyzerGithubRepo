package q0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f5223d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f5225g;

    public k(long j3, Integer num, long j4, byte[] bArr, String str, long j5, n nVar) {
        this.f5220a = j3;
        this.f5221b = num;
        this.f5222c = j4;
        this.f5223d = bArr;
        this.e = str;
        this.f5224f = j5;
        this.f5225g = nVar;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        k kVar = (k) rVar;
        if (this.f5220a == kVar.f5220a && ((num = this.f5221b) != null ? num.equals(kVar.f5221b) : kVar.f5221b == null)) {
            if (this.f5222c == kVar.f5222c) {
                if (Arrays.equals(this.f5223d, rVar instanceof k ? ((k) rVar).f5223d : kVar.f5223d)) {
                    String str = kVar.e;
                    String str2 = this.e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f5224f == kVar.f5224f) {
                            n nVar = kVar.f5225g;
                            n nVar2 = this.f5225g;
                            if (nVar2 == null) {
                                if (nVar == null) {
                                    return true;
                                }
                            } else if (nVar2.equals(nVar)) {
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
        long j3 = this.f5220a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f5221b;
        int iHashCode = (i3 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j4 = this.f5222c;
        int iHashCode2 = (((iHashCode ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f5223d)) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j5 = this.f5224f;
        int i4 = (iHashCode3 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        n nVar = this.f5225g;
        return i4 ^ (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f5220a + ", eventCode=" + this.f5221b + ", eventUptimeMs=" + this.f5222c + ", sourceExtension=" + Arrays.toString(this.f5223d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f5224f + ", networkConnectionInfo=" + this.f5225g + "}";
    }
}
