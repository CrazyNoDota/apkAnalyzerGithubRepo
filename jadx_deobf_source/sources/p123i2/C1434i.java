package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1434i {

    /* JADX INFO: renamed from: a */
    public C1437l f3809a;

    /* JADX INFO: renamed from: b */
    public String f3810b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1434i.class != obj.getClass()) {
            return false;
        }
        C1434i c1434i = (C1434i) obj;
        return this.f3809a.equals(c1434i.f3809a) && this.f3810b.equals(c1434i.f3810b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3809a, this.f3810b);
    }
}
