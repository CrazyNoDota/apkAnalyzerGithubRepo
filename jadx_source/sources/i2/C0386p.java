package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0386p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f3678a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0386p.class != obj.getClass()) {
            return false;
        }
        return this.f3678a.equals(((C0386p) obj).f3678a);
    }

    public final int hashCode() {
        return Objects.hash(this.f3678a);
    }
}
