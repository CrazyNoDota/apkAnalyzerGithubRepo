package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1450y {

    /* JADX INFO: renamed from: a */
    public C1437l f3889a;

    /* JADX INFO: renamed from: b */
    public List f3890b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1450y.class != obj.getClass()) {
            return false;
        }
        C1450y c1450y = (C1450y) obj;
        return this.f3889a.equals(c1450y.f3889a) && this.f3890b.equals(c1450y.f3890b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3889a, this.f3890b);
    }
}
