package p152q0;

import java.util.ArrayList;

/* JADX INFO: renamed from: q0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1962l extends AbstractC1969s {

    /* JADX INFO: renamed from: a */
    public final long f5471a;

    /* JADX INFO: renamed from: b */
    public final long f5472b;

    /* JADX INFO: renamed from: c */
    public final C1960j f5473c;

    /* JADX INFO: renamed from: d */
    public final Integer f5474d;

    /* JADX INFO: renamed from: e */
    public final String f5475e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f5476f;

    public C1962l(long j3, long j4, C1960j c1960j, Integer num, String str, ArrayList arrayList) {
        EnumC1973w enumC1973w = EnumC1973w.f5486f;
        this.f5471a = j3;
        this.f5472b = j4;
        this.f5473c = c1960j;
        this.f5474d = num;
        this.f5475e = str;
        this.f5476f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1969s)) {
            return false;
        }
        C1962l c1962l = (C1962l) ((AbstractC1969s) obj);
        if (this.f5471a == c1962l.f5471a) {
            if (this.f5472b == c1962l.f5472b) {
                if (this.f5473c.equals(c1962l.f5473c)) {
                    Integer num = c1962l.f5474d;
                    Integer num2 = this.f5474d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = c1962l.f5475e;
                        String str2 = this.f5475e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (this.f5476f.equals(c1962l.f5476f)) {
                                Object obj2 = EnumC1973w.f5486f;
                                if (obj2.equals(obj2)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f5471a;
        long j4 = this.f5472b;
        int iHashCode = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f5473c.hashCode()) * 1000003;
        Integer num = this.f5474d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f5475e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f5476f.hashCode()) * 1000003) ^ EnumC1973w.f5486f.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f5471a + ", requestUptimeMs=" + this.f5472b + ", clientInfo=" + this.f5473c + ", logSource=" + this.f5474d + ", logSourceName=" + this.f5475e + ", logEvents=" + this.f5476f + ", qosTier=" + EnumC1973w.f5486f + "}";
    }
}
