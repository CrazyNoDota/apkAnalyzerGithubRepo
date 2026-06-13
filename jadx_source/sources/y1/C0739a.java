package y1;

import java.util.ArrayList;

/* JADX INFO: renamed from: y1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0739a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5582b;

    public C0739a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f5581a = str;
        this.f5582b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0739a)) {
            return false;
        }
        C0739a c0739a = (C0739a) obj;
        return this.f5581a.equals(c0739a.f5581a) && this.f5582b.equals(c0739a.f5582b);
    }

    public final int hashCode() {
        return ((this.f5581a.hashCode() ^ 1000003) * 1000003) ^ this.f5582b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f5581a + ", usedDates=" + this.f5582b + "}";
    }
}
