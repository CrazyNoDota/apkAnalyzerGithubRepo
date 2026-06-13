package p087Y0;

import java.util.Objects;

/* JADX INFO: renamed from: Y0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0850n extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f2097b;

    /* JADX INFO: renamed from: c */
    public final int f2098c;

    /* JADX INFO: renamed from: d */
    public final int f2099d;

    /* JADX INFO: renamed from: e */
    public final C0846j f2100e;

    public C0850n(int i3, int i4, int i5, C0846j c0846j) {
        this.f2097b = i3;
        this.f2098c = i4;
        this.f2099d = i5;
        this.f2100e = c0846j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0850n)) {
            return false;
        }
        C0850n c0850n = (C0850n) obj;
        return c0850n.f2097b == this.f2097b && c0850n.f2098c == this.f2098c && c0850n.f2099d == this.f2099d && c0850n.f2100e == this.f2100e;
    }

    public final int hashCode() {
        return Objects.hash(C0850n.class, Integer.valueOf(this.f2097b), Integer.valueOf(this.f2098c), Integer.valueOf(this.f2099d), this.f2100e);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + this.f2100e + ", " + this.f2098c + "-byte IV, " + this.f2099d + "-byte tag, and " + this.f2097b + "-byte key)";
    }
}
