package Y0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2003d;
    public final j e;

    public n(int i3, int i4, int i5, j jVar) {
        this.f2001b = i3;
        this.f2002c = i4;
        this.f2003d = i5;
        this.e = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f2001b == this.f2001b && nVar.f2002c == this.f2002c && nVar.f2003d == this.f2003d && nVar.e == this.e;
    }

    public final int hashCode() {
        return Objects.hash(n.class, Integer.valueOf(this.f2001b), Integer.valueOf(this.f2002c), Integer.valueOf(this.f2003d), this.e);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + this.e + ", " + this.f2002c + "-byte IV, " + this.f2003d + "-byte tag, and " + this.f2001b + "-byte key)";
    }
}
