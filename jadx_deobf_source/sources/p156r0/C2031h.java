package p156r0;

import java.util.HashMap;
import p108e1.C1338n;

/* JADX INFO: renamed from: r0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2031h {

    /* JADX INFO: renamed from: a */
    public final String f5591a;

    /* JADX INFO: renamed from: b */
    public final Integer f5592b;

    /* JADX INFO: renamed from: c */
    public final C2034k f5593c;

    /* JADX INFO: renamed from: d */
    public final long f5594d;

    /* JADX INFO: renamed from: e */
    public final long f5595e;

    /* JADX INFO: renamed from: f */
    public final HashMap f5596f;

    public C2031h(String str, Integer num, C2034k c2034k, long j3, long j4, HashMap map) {
        this.f5591a = str;
        this.f5592b = num;
        this.f5593c = c2034k;
        this.f5594d = j3;
        this.f5595e = j4;
        this.f5596f = map;
    }

    /* JADX INFO: renamed from: a */
    public final String m3891a(String str) {
        String str2 = (String) this.f5596f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m3892b(String str) {
        String str2 = (String) this.f5596f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C1338n m3893c() {
        C1338n c1338n = new C1338n();
        String str = this.f5591a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c1338n.f3502a = str;
        c1338n.f3507f = this.f5592b;
        C2034k c2034k = this.f5593c;
        if (c2034k == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c1338n.f3503b = c2034k;
        c1338n.f3504c = Long.valueOf(this.f5594d);
        c1338n.f3505d = Long.valueOf(this.f5595e);
        c1338n.f3506e = new HashMap(this.f5596f);
        return c1338n;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2031h)) {
            return false;
        }
        C2031h c2031h = (C2031h) obj;
        if (this.f5591a.equals(c2031h.f5591a)) {
            Integer num = c2031h.f5592b;
            Integer num2 = this.f5592b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.f5593c.equals(c2031h.f5593c) && this.f5594d == c2031h.f5594d && this.f5595e == c2031h.f5595e && this.f5596f.equals(c2031h.f5596f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5591a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f5592b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f5593c.hashCode()) * 1000003;
        long j3 = this.f5594d;
        int i3 = (iHashCode2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f5595e;
        return ((i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ this.f5596f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f5591a + ", code=" + this.f5592b + ", encodedPayload=" + this.f5593c + ", eventMillis=" + this.f5594d + ", uptimeMillis=" + this.f5595e + ", autoMetadata=" + this.f5596f + "}";
    }
}
