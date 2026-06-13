package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1444s {

    /* JADX INFO: renamed from: a */
    public C1437l f3855a;

    /* JADX INFO: renamed from: b */
    public List f3856b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1444s.class != obj.getClass()) {
            return false;
        }
        C1444s c1444s = (C1444s) obj;
        return this.f3855a.equals(c1444s.f3855a) && this.f3856b.equals(c1444s.f3856b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3855a, this.f3856b);
    }
}
