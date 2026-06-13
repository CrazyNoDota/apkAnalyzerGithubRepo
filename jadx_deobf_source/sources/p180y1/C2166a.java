package p180y1;

import java.util.ArrayList;

/* JADX INFO: renamed from: y1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2166a {

    /* JADX INFO: renamed from: a */
    public final String f5844a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f5845b;

    public C2166a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f5844a = str;
        this.f5845b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2166a)) {
            return false;
        }
        C2166a c2166a = (C2166a) obj;
        return this.f5844a.equals(c2166a.f5844a) && this.f5845b.equals(c2166a.f5845b);
    }

    public final int hashCode() {
        return ((this.f5844a.hashCode() ^ 1000003) * 1000003) ^ this.f5845b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f5844a + ", usedDates=" + this.f5845b + "}";
    }
}
