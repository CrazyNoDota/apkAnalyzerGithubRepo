package q0;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0640a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f5207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5210d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f5215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f5216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f5217l;

    public h(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f5207a = num;
        this.f5208b = str;
        this.f5209c = str2;
        this.f5210d = str3;
        this.e = str4;
        this.f5211f = str5;
        this.f5212g = str6;
        this.f5213h = str7;
        this.f5214i = str8;
        this.f5215j = str9;
        this.f5216k = str10;
        this.f5217l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0640a)) {
            return false;
        }
        AbstractC0640a abstractC0640a = (AbstractC0640a) obj;
        Integer num = this.f5207a;
        if (num != null ? num.equals(((h) abstractC0640a).f5207a) : ((h) abstractC0640a).f5207a == null) {
            String str = this.f5208b;
            if (str != null ? str.equals(((h) abstractC0640a).f5208b) : ((h) abstractC0640a).f5208b == null) {
                String str2 = this.f5209c;
                if (str2 != null ? str2.equals(((h) abstractC0640a).f5209c) : ((h) abstractC0640a).f5209c == null) {
                    String str3 = this.f5210d;
                    if (str3 != null ? str3.equals(((h) abstractC0640a).f5210d) : ((h) abstractC0640a).f5210d == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(((h) abstractC0640a).e) : ((h) abstractC0640a).e == null) {
                            String str5 = this.f5211f;
                            if (str5 != null ? str5.equals(((h) abstractC0640a).f5211f) : ((h) abstractC0640a).f5211f == null) {
                                String str6 = this.f5212g;
                                if (str6 != null ? str6.equals(((h) abstractC0640a).f5212g) : ((h) abstractC0640a).f5212g == null) {
                                    String str7 = this.f5213h;
                                    if (str7 != null ? str7.equals(((h) abstractC0640a).f5213h) : ((h) abstractC0640a).f5213h == null) {
                                        String str8 = this.f5214i;
                                        if (str8 != null ? str8.equals(((h) abstractC0640a).f5214i) : ((h) abstractC0640a).f5214i == null) {
                                            String str9 = this.f5215j;
                                            if (str9 != null ? str9.equals(((h) abstractC0640a).f5215j) : ((h) abstractC0640a).f5215j == null) {
                                                String str10 = this.f5216k;
                                                if (str10 != null ? str10.equals(((h) abstractC0640a).f5216k) : ((h) abstractC0640a).f5216k == null) {
                                                    String str11 = this.f5217l;
                                                    if (str11 == null) {
                                                        if (((h) abstractC0640a).f5217l == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(((h) abstractC0640a).f5217l)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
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
        Integer num = this.f5207a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f5208b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f5209c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f5210d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f5211f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f5212g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f5213h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f5214i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f5215j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f5216k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f5217l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f5207a);
        sb.append(", model=");
        sb.append(this.f5208b);
        sb.append(", hardware=");
        sb.append(this.f5209c);
        sb.append(", device=");
        sb.append(this.f5210d);
        sb.append(", product=");
        sb.append(this.e);
        sb.append(", osBuild=");
        sb.append(this.f5211f);
        sb.append(", manufacturer=");
        sb.append(this.f5212g);
        sb.append(", fingerprint=");
        sb.append(this.f5213h);
        sb.append(", locale=");
        sb.append(this.f5214i);
        sb.append(", country=");
        sb.append(this.f5215j);
        sb.append(", mccMnc=");
        sb.append(this.f5216k);
        sb.append(", applicationBuild=");
        return d0.c(sb, this.f5217l, "}");
    }
}
