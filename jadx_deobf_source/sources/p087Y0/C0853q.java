package p087Y0;

import java.util.Objects;

/* JADX INFO: renamed from: Y0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0853q extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f2105b;

    /* JADX INFO: renamed from: c */
    public final int f2106c;

    /* JADX INFO: renamed from: d */
    public final int f2107d;

    /* JADX INFO: renamed from: e */
    public final C0846j f2108e;

    public C0853q(int i3, int i4, int i5, C0846j c0846j) {
        this.f2105b = i3;
        this.f2106c = i4;
        this.f2107d = i5;
        this.f2108e = c0846j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0853q)) {
            return false;
        }
        C0853q c0853q = (C0853q) obj;
        return c0853q.f2105b == this.f2105b && c0853q.f2106c == this.f2106c && c0853q.f2107d == this.f2107d && c0853q.f2108e == this.f2108e;
    }

    public final int hashCode() {
        return Objects.hash(C0853q.class, Integer.valueOf(this.f2105b), Integer.valueOf(this.f2106c), Integer.valueOf(this.f2107d), this.f2108e);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + this.f2108e + ", " + this.f2106c + "-byte IV, " + this.f2107d + "-byte tag, and " + this.f2105b + "-byte key)";
    }
}
