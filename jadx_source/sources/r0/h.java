package r0;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f5343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5344d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f5345f;

    public h(String str, Integer num, k kVar, long j3, long j4, HashMap map) {
        this.f5341a = str;
        this.f5342b = num;
        this.f5343c = kVar;
        this.f5344d = j3;
        this.e = j4;
        this.f5345f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f5345f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f5345f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final e1.n c() {
        e1.n nVar = new e1.n();
        String str = this.f5341a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        nVar.f3353a = str;
        nVar.f3357f = this.f5342b;
        k kVar = this.f5343c;
        if (kVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        nVar.f3354b = kVar;
        nVar.f3355c = Long.valueOf(this.f5344d);
        nVar.f3356d = Long.valueOf(this.e);
        nVar.e = new HashMap(this.f5345f);
        return nVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f5341a.equals(hVar.f5341a)) {
            Integer num = hVar.f5342b;
            Integer num2 = this.f5342b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.f5343c.equals(hVar.f5343c) && this.f5344d == hVar.f5344d && this.e == hVar.e && this.f5345f.equals(hVar.f5345f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5341a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f5342b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f5343c.hashCode()) * 1000003;
        long j3 = this.f5344d;
        int i3 = (iHashCode2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.e;
        return ((i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ this.f5345f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f5341a + ", code=" + this.f5342b + ", encodedPayload=" + this.f5343c + ", eventMillis=" + this.f5344d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f5345f + "}";
    }
}
