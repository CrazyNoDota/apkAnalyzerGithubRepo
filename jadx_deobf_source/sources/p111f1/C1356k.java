package p111f1;

import java.util.Objects;
import p087Y0.AbstractC0839c;

/* JADX INFO: renamed from: f1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1356k extends AbstractC0839c {

    /* JADX INFO: renamed from: b */
    public final int f3574b;

    /* JADX INFO: renamed from: c */
    public final int f3575c;

    /* JADX INFO: renamed from: d */
    public final C1349d f3576d;

    /* JADX INFO: renamed from: e */
    public final C1349d f3577e;

    public C1356k(int i3, int i4, C1349d c1349d, C1349d c1349d2) {
        this.f3574b = i3;
        this.f3575c = i4;
        this.f3576d = c1349d;
        this.f3577e = c1349d2;
    }

    /* JADX INFO: renamed from: b */
    public final int m3037b() {
        C1349d c1349d = C1349d.f3561o;
        int i3 = this.f3575c;
        C1349d c1349d2 = this.f3576d;
        if (c1349d2 == c1349d) {
            return i3;
        }
        if (c1349d2 == C1349d.f3558l) {
            return i3 + 5;
        }
        if (c1349d2 == C1349d.f3559m) {
            return i3 + 5;
        }
        if (c1349d2 == C1349d.f3560n) {
            return i3 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1356k)) {
            return false;
        }
        C1356k c1356k = (C1356k) obj;
        return c1356k.f3574b == this.f3574b && c1356k.m3037b() == m3037b() && c1356k.f3576d == this.f3576d && c1356k.f3577e == this.f3577e;
    }

    public final int hashCode() {
        return Objects.hash(C1356k.class, Integer.valueOf(this.f3574b), Integer.valueOf(this.f3575c), this.f3576d, this.f3577e);
    }

    public final String toString() {
        return "HMAC Parameters (variant: " + this.f3576d + ", hashType: " + this.f3577e + ", " + this.f3575c + "-byte tags, and " + this.f3574b + "-byte key)";
    }
}
