package p018E1;

import p045M.AbstractC0509j;

/* JADX INFO: renamed from: E1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0157a {

    /* JADX INFO: renamed from: a */
    public final String f245a;

    /* JADX INFO: renamed from: b */
    public final String f246b;

    /* JADX INFO: renamed from: c */
    public final String f247c;

    /* JADX INFO: renamed from: d */
    public final C0159c f248d;

    /* JADX INFO: renamed from: e */
    public final int f249e;

    public C0157a(String str, String str2, String str3, C0159c c0159c, int i3) {
        this.f245a = str;
        this.f246b = str2;
        this.f247c = str3;
        this.f248d = c0159c;
        this.f249e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0157a)) {
            return false;
        }
        C0157a c0157a = (C0157a) obj;
        String str = this.f245a;
        if (str != null ? str.equals(c0157a.f245a) : c0157a.f245a == null) {
            String str2 = this.f246b;
            if (str2 != null ? str2.equals(c0157a.f246b) : c0157a.f246b == null) {
                String str3 = this.f247c;
                if (str3 != null ? str3.equals(c0157a.f247c) : c0157a.f247c == null) {
                    C0159c c0159c = this.f248d;
                    if (c0159c != null ? c0159c.equals(c0157a.f248d) : c0157a.f248d == null) {
                        int i3 = this.f249e;
                        if (i3 == 0) {
                            if (c0157a.f249e == 0) {
                                return true;
                            }
                        } else if (AbstractC0509j.m988a(i3, c0157a.f249e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f245a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f246b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f247c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        C0159c c0159c = this.f248d;
        int iHashCode4 = (iHashCode3 ^ (c0159c == null ? 0 : c0159c.hashCode())) * 1000003;
        int i3 = this.f249e;
        return (i3 != 0 ? AbstractC0509j.m989b(i3) : 0) ^ iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f245a);
        sb.append(", fid=");
        sb.append(this.f246b);
        sb.append(", refreshToken=");
        sb.append(this.f247c);
        sb.append(", authToken=");
        sb.append(this.f248d);
        sb.append(", responseCode=");
        int i3 = this.f249e;
        sb.append(i3 != 1 ? i3 != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
