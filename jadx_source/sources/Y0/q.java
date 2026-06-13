package Y0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2010d;
    public final j e;

    public q(int i3, int i4, int i5, j jVar) {
        this.f2008b = i3;
        this.f2009c = i4;
        this.f2010d = i5;
        this.e = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f2008b == this.f2008b && qVar.f2009c == this.f2009c && qVar.f2010d == this.f2010d && qVar.e == this.e;
    }

    public final int hashCode() {
        return Objects.hash(q.class, Integer.valueOf(this.f2008b), Integer.valueOf(this.f2009c), Integer.valueOf(this.f2010d), this.e);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + this.e + ", " + this.f2009c + "-byte IV, " + this.f2010d + "-byte tag, and " + this.f2008b + "-byte key)";
    }
}
