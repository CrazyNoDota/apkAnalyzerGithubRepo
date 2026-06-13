package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0367D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f3619c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0367D.class != obj.getClass()) {
            return false;
        }
        C0367D c0367d = (C0367D) obj;
        return Objects.equals(this.f3617a, c0367d.f3617a) && this.f3618b.equals(c0367d.f3618b) && this.f3619c.equals(c0367d.f3619c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3617a, this.f3618b, this.f3619c);
    }
}
