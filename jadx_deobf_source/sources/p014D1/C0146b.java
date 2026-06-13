package p014D1;

import p045M.AbstractC0509j;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: D1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0146b {

    /* JADX INFO: renamed from: a */
    public final String f232a;

    /* JADX INFO: renamed from: b */
    public final int f233b;

    /* JADX INFO: renamed from: c */
    public final String f234c;

    /* JADX INFO: renamed from: d */
    public final String f235d;

    /* JADX INFO: renamed from: e */
    public final long f236e;

    /* JADX INFO: renamed from: f */
    public final long f237f;

    /* JADX INFO: renamed from: g */
    public final String f238g;

    public C0146b(String str, int i3, String str2, String str3, long j3, long j4, String str4) {
        this.f232a = str;
        this.f233b = i3;
        this.f234c = str2;
        this.f235d = str3;
        this.f236e = j3;
        this.f237f = j4;
        this.f238g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final C0145a m500a() {
        C0145a c0145a = new C0145a();
        c0145a.f225a = this.f232a;
        c0145a.f226b = this.f233b;
        c0145a.f227c = this.f234c;
        c0145a.f228d = this.f235d;
        c0145a.f229e = Long.valueOf(this.f236e);
        c0145a.f230f = Long.valueOf(this.f237f);
        c0145a.f231g = this.f238g;
        return c0145a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0146b)) {
            return false;
        }
        C0146b c0146b = (C0146b) obj;
        String str = this.f232a;
        if (str != null ? str.equals(c0146b.f232a) : c0146b.f232a == null) {
            if (AbstractC0509j.m988a(this.f233b, c0146b.f233b)) {
                String str2 = c0146b.f234c;
                String str3 = this.f234c;
                if (str3 != null ? str3.equals(str2) : str2 == null) {
                    String str4 = c0146b.f235d;
                    String str5 = this.f235d;
                    if (str5 != null ? str5.equals(str4) : str4 == null) {
                        if (this.f236e == c0146b.f236e && this.f237f == c0146b.f237f) {
                            String str6 = c0146b.f238g;
                            String str7 = this.f238g;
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
        String str = this.f232a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ AbstractC0509j.m989b(this.f233b)) * 1000003;
        String str2 = this.f234c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f235d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j3 = this.f236e;
        int i3 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f237f;
        int i4 = (i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        String str4 = this.f238g;
        return (str4 != null ? str4.hashCode() : 0) ^ i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f232a);
        sb.append(", registrationStatus=");
        int i3 = this.f233b;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? "null" : "REGISTER_ERROR" : "REGISTERED" : "UNREGISTERED" : "NOT_GENERATED" : "ATTEMPT_MIGRATION");
        sb.append(", authToken=");
        sb.append(this.f234c);
        sb.append(", refreshToken=");
        sb.append(this.f235d);
        sb.append(", expiresInSecs=");
        sb.append(this.f236e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f237f);
        sb.append(", fisError=");
        return AbstractC1664d0.m3553c(sb, this.f238g, "}");
    }
}
