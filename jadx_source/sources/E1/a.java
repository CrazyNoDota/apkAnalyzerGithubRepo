package E1;

import M.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f232d;
    public final int e;

    public a(String str, String str2, String str3, c cVar, int i3) {
        this.f229a = str;
        this.f230b = str2;
        this.f231c = str3;
        this.f232d = cVar;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f229a;
        if (str != null ? str.equals(aVar.f229a) : aVar.f229a == null) {
            String str2 = this.f230b;
            if (str2 != null ? str2.equals(aVar.f230b) : aVar.f230b == null) {
                String str3 = this.f231c;
                if (str3 != null ? str3.equals(aVar.f231c) : aVar.f231c == null) {
                    c cVar = this.f232d;
                    if (cVar != null ? cVar.equals(aVar.f232d) : aVar.f232d == null) {
                        int i3 = this.e;
                        if (i3 == 0) {
                            if (aVar.e == 0) {
                                return true;
                            }
                        } else if (j.a(i3, aVar.e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f229a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f230b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f231c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        c cVar = this.f232d;
        int iHashCode4 = (iHashCode3 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        int i3 = this.e;
        return (i3 != 0 ? j.b(i3) : 0) ^ iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f229a);
        sb.append(", fid=");
        sb.append(this.f230b);
        sb.append(", refreshToken=");
        sb.append(this.f231c);
        sb.append(", authToken=");
        sb.append(this.f232d);
        sb.append(", responseCode=");
        int i3 = this.e;
        sb.append(i3 != 1 ? i3 != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
