package p087Y0;

import java.util.Objects;

/* JADX INFO: renamed from: Y0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0856t extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f2113b;

    /* JADX INFO: renamed from: c */
    public final C0846j f2114c;

    public C0856t(int i3, C0846j c0846j) {
        this.f2113b = i3;
        this.f2114c = c0846j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0856t)) {
            return false;
        }
        C0856t c0856t = (C0856t) obj;
        return c0856t.f2113b == this.f2113b && c0856t.f2114c == this.f2114c;
    }

    public final int hashCode() {
        return Objects.hash(C0856t.class, Integer.valueOf(this.f2113b), this.f2114c);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f2114c + ", " + this.f2113b + "-byte key)";
    }
}
