package Y0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f2016c;

    public t(int i3, j jVar) {
        this.f2015b = i3;
        this.f2016c = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f2015b == this.f2015b && tVar.f2016c == this.f2016c;
    }

    public final int hashCode() {
        return Objects.hash(t.class, Integer.valueOf(this.f2015b), this.f2016c);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f2016c + ", " + this.f2015b + "-byte key)";
    }
}
