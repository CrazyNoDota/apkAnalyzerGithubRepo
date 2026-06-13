package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1443r {

    /* JADX INFO: renamed from: a */
    public String f3848a;

    /* JADX INFO: renamed from: b */
    public String f3849b;

    /* JADX INFO: renamed from: c */
    public String f3850c;

    /* JADX INFO: renamed from: d */
    public EnumC1445t f3851d;

    /* JADX INFO: renamed from: e */
    public String f3852e;

    /* JADX INFO: renamed from: f */
    public C1439n f3853f;

    /* JADX INFO: renamed from: g */
    public List f3854g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1443r.class != obj.getClass()) {
            return false;
        }
        C1443r c1443r = (C1443r) obj;
        return this.f3848a.equals(c1443r.f3848a) && this.f3849b.equals(c1443r.f3849b) && this.f3850c.equals(c1443r.f3850c) && this.f3851d.equals(c1443r.f3851d) && this.f3852e.equals(c1443r.f3852e) && Objects.equals(this.f3853f, c1443r.f3853f) && Objects.equals(this.f3854g, c1443r.f3854g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3848a, this.f3849b, this.f3850c, this.f3851d, this.f3852e, this.f3853f, this.f3854g);
    }
}
