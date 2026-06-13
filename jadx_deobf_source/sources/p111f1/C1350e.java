package p111f1;

import java.util.Objects;
import p087Y0.AbstractC0839c;

/* JADX INFO: renamed from: f1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1350e extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f3564b;

    /* JADX INFO: renamed from: c */
    public final int f3565c;

    /* JADX INFO: renamed from: d */
    public final C1349d f3566d;

    public C1350e(int i3, int i4, C1349d c1349d) {
        this.f3564b = i3;
        this.f3565c = i4;
        this.f3566d = c1349d;
    }

    /* JADX INFO: renamed from: b */
    public final int m3035b() {
        C1349d c1349d = C1349d.f3552f;
        int i3 = this.f3565c;
        C1349d c1349d2 = this.f3566d;
        if (c1349d2 == c1349d) {
            return i3;
        }
        if (c1349d2 == C1349d.f3549c) {
            return i3 + 5;
        }
        if (c1349d2 == C1349d.f3550d) {
            return i3 + 5;
        }
        if (c1349d2 == C1349d.f3551e) {
            return i3 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1350e)) {
            return false;
        }
        C1350e c1350e = (C1350e) obj;
        return c1350e.f3564b == this.f3564b && c1350e.m3035b() == m3035b() && c1350e.f3566d == this.f3566d;
    }

    public final int hashCode() {
        return Objects.hash(C1350e.class, Integer.valueOf(this.f3564b), Integer.valueOf(this.f3565c), this.f3566d);
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + this.f3566d + ", " + this.f3565c + "-byte tags, and " + this.f3564b + "-byte key)";
    }
}
