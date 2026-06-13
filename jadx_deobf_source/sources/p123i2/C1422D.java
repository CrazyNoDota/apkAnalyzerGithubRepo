package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.D */
/* JADX INFO: loaded from: classes.dex */
public final class C1422D {

    /* JADX INFO: renamed from: a */
    public String f3779a;

    /* JADX INFO: renamed from: b */
    public String f3780b;

    /* JADX INFO: renamed from: c */
    public List f3781c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1422D.class != obj.getClass()) {
            return false;
        }
        C1422D c1422d = (C1422D) obj;
        return Objects.equals(this.f3779a, c1422d.f3779a) && this.f3780b.equals(c1422d.f3780b) && this.f3781c.equals(c1422d.f3781c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3779a, this.f3780b, this.f3781c);
    }
}
