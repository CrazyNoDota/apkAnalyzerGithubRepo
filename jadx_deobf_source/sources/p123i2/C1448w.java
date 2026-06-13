package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1448w {

    /* JADX INFO: renamed from: a */
    public C1437l f3882a;

    /* JADX INFO: renamed from: b */
    public List f3883b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1448w.class != obj.getClass()) {
            return false;
        }
        C1448w c1448w = (C1448w) obj;
        return this.f3882a.equals(c1448w.f3882a) && this.f3883b.equals(c1448w.f3883b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3882a, this.f3883b);
    }
}
