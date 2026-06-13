package q0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f5228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f5229d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5230f;

    public l(long j3, long j4, j jVar, Integer num, String str, ArrayList arrayList) {
        w wVar = w.f5240f;
        this.f5226a = j3;
        this.f5227b = j4;
        this.f5228c = jVar;
        this.f5229d = num;
        this.e = str;
        this.f5230f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        l lVar = (l) ((s) obj);
        if (this.f5226a == lVar.f5226a) {
            if (this.f5227b == lVar.f5227b) {
                if (this.f5228c.equals(lVar.f5228c)) {
                    Integer num = lVar.f5229d;
                    Integer num2 = this.f5229d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = lVar.e;
                        String str2 = this.e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (this.f5230f.equals(lVar.f5230f)) {
                                Object obj2 = w.f5240f;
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
        long j3 = this.f5226a;
        long j4 = this.f5227b;
        int iHashCode = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f5228c.hashCode()) * 1000003;
        Integer num = this.f5229d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f5230f.hashCode()) * 1000003) ^ w.f5240f.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f5226a + ", requestUptimeMs=" + this.f5227b + ", clientInfo=" + this.f5228c + ", logSource=" + this.f5229d + ", logSourceName=" + this.e + ", logEvents=" + this.f5230f + ", qosTier=" + w.f5240f + "}";
    }
}
