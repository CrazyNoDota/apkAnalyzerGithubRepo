package l2;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: l2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0527e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f4678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f4679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f4680c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0527e.class != obj.getClass()) {
            return false;
        }
        C0527e c0527e = (C0527e) obj;
        return this.f4678a.equals(c0527e.f4678a) && this.f4679b.equals(c0527e.f4679b) && this.f4680c.equals(c0527e.f4680c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4678a, this.f4679b, this.f4680c);
    }
}
