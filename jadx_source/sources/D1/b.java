package D1;

import M.j;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f220d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f222g;

    public b(String str, int i3, String str2, String str3, long j3, long j4, String str4) {
        this.f217a = str;
        this.f218b = i3;
        this.f219c = str2;
        this.f220d = str3;
        this.e = j3;
        this.f221f = j4;
        this.f222g = str4;
    }

    public final a a() {
        a aVar = new a();
        aVar.f211a = this.f217a;
        aVar.f212b = this.f218b;
        aVar.f213c = this.f219c;
        aVar.f214d = this.f220d;
        aVar.e = Long.valueOf(this.e);
        aVar.f215f = Long.valueOf(this.f221f);
        aVar.f216g = this.f222g;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f217a;
        if (str != null ? str.equals(bVar.f217a) : bVar.f217a == null) {
            if (j.a(this.f218b, bVar.f218b)) {
                String str2 = bVar.f219c;
                String str3 = this.f219c;
                if (str3 != null ? str3.equals(str2) : str2 == null) {
                    String str4 = bVar.f220d;
                    String str5 = this.f220d;
                    if (str5 != null ? str5.equals(str4) : str4 == null) {
                        if (this.e == bVar.e && this.f221f == bVar.f221f) {
                            String str6 = bVar.f222g;
                            String str7 = this.f222g;
                            if (str7 == null) {
                                if (str6 == null) {
                                    return true;
                                }
                            } else if (str7.equals(str6)) {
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
        String str = this.f217a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ j.b(this.f218b)) * 1000003;
        String str2 = this.f219c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f220d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j3 = this.e;
        int i3 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f221f;
        int i4 = (i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        String str4 = this.f222g;
        return (str4 != null ? str4.hashCode() : 0) ^ i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f217a);
        sb.append(", registrationStatus=");
        int i3 = this.f218b;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? "null" : "REGISTER_ERROR" : "REGISTERED" : "UNREGISTERED" : "NOT_GENERATED" : "ATTEMPT_MIGRATION");
        sb.append(", authToken=");
        sb.append(this.f219c);
        sb.append(", refreshToken=");
        sb.append(this.f220d);
        sb.append(", expiresInSecs=");
        sb.append(this.e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f221f);
        sb.append(", fisError=");
        return d0.c(sb, this.f222g, "}");
    }
}
