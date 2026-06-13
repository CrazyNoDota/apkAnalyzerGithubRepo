package Y0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1995d;
    public final j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1996f;

    public k(int i3, int i4, int i5, j jVar, j jVar2) {
        this.f1993b = i3;
        this.f1994c = i4;
        this.f1995d = i5;
        this.e = jVar;
        this.f1996f = jVar2;
    }

    public final int b() {
        j jVar = j.f1976j;
        int i3 = this.f1995d;
        j jVar2 = this.e;
        if (jVar2 == jVar) {
            return i3 + 16;
        }
        if (jVar2 == j.f1974h || jVar2 == j.f1975i) {
            return i3 + 21;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f1993b == this.f1993b && kVar.f1994c == this.f1994c && kVar.b() == b() && kVar.e == this.e && kVar.f1996f == this.f1996f;
    }

    public final int hashCode() {
        return Objects.hash(k.class, Integer.valueOf(this.f1993b), Integer.valueOf(this.f1994c), Integer.valueOf(this.f1995d), this.e, this.f1996f);
    }

    public final String toString() {
        return "AesCtrHmacAead Parameters (variant: " + this.e + ", hashType: " + this.f1996f + ", " + this.f1995d + "-byte tags, and " + this.f1993b + "-byte AES key, and " + this.f1994c + "-byte HMAC key)";
    }
}
