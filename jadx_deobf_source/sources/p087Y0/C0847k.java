package p087Y0;

import java.util.Objects;

/* JADX INFO: renamed from: Y0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0847k extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f2088b;

    /* JADX INFO: renamed from: c */
    public final int f2089c;

    /* JADX INFO: renamed from: d */
    public final int f2090d;

    /* JADX INFO: renamed from: e */
    public final C0846j f2091e;

    /* JADX INFO: renamed from: f */
    public final C0846j f2092f;

    public C0847k(int i3, int i4, int i5, C0846j c0846j, C0846j c0846j2) {
        this.f2088b = i3;
        this.f2089c = i4;
        this.f2090d = i5;
        this.f2091e = c0846j;
        this.f2092f = c0846j2;
    }

    /* JADX INFO: renamed from: b */
    public final int m1554b() {
        C0846j c0846j = C0846j.f2070j;
        int i3 = this.f2090d;
        C0846j c0846j2 = this.f2091e;
        if (c0846j2 == c0846j) {
            return i3 + 16;
        }
        if (c0846j2 == C0846j.f2068h || c0846j2 == C0846j.f2069i) {
            return i3 + 21;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0847k)) {
            return false;
        }
        C0847k c0847k = (C0847k) obj;
        return c0847k.f2088b == this.f2088b && c0847k.f2089c == this.f2089c && c0847k.m1554b() == m1554b() && c0847k.f2091e == this.f2091e && c0847k.f2092f == this.f2092f;
    }

    public final int hashCode() {
        return Objects.hash(C0847k.class, Integer.valueOf(this.f2088b), Integer.valueOf(this.f2089c), Integer.valueOf(this.f2090d), this.f2091e, this.f2092f);
    }

    public final String toString() {
        return "AesCtrHmacAead Parameters (variant: " + this.f2091e + ", hashType: " + this.f2092f + ", " + this.f2090d + "-byte tags, and " + this.f2088b + "-byte AES key, and " + this.f2089c + "-byte HMAC key)";
    }
}
