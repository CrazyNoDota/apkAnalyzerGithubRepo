package p134l2;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: l2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1772e {

    /* JADX INFO: renamed from: a */
    public Boolean f4895a;

    /* JADX INFO: renamed from: b */
    public Boolean f4896b;

    /* JADX INFO: renamed from: c */
    public Map f4897c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1772e.class != obj.getClass()) {
            return false;
        }
        C1772e c1772e = (C1772e) obj;
        return this.f4895a.equals(c1772e.f4895a) && this.f4896b.equals(c1772e.f4896b) && this.f4897c.equals(c1772e.f4897c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4895a, this.f4896b, this.f4897c);
    }
}
