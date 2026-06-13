package f1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Y0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f3423d;
    public final d e;

    public k(int i3, int i4, d dVar, d dVar2) {
        this.f3421b = i3;
        this.f3422c = i4;
        this.f3423d = dVar;
        this.e = dVar2;
    }

    public final int b() {
        d dVar = d.f3408o;
        int i3 = this.f3422c;
        d dVar2 = this.f3423d;
        if (dVar2 == dVar) {
            return i3;
        }
        if (dVar2 == d.f3405l) {
            return i3 + 5;
        }
        if (dVar2 == d.f3406m) {
            return i3 + 5;
        }
        if (dVar2 == d.f3407n) {
            return i3 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f3421b == this.f3421b && kVar.b() == b() && kVar.f3423d == this.f3423d && kVar.e == this.e;
    }

    public final int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f3421b), Integer.valueOf(this.f3422c), this.f3423d, this.e);
    }

    public final String toString() {
        return "HMAC Parameters (variant: " + this.f3423d + ", hashType: " + this.e + ", " + this.f3422c + "-byte tags, and " + this.f3421b + "-byte key)";
    }
}
