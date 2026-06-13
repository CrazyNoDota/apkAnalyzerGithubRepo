package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1447v {

    /* JADX INFO: renamed from: a */
    public Long f3875a;

    /* JADX INFO: renamed from: b */
    public Long f3876b;

    /* JADX INFO: renamed from: c */
    public String f3877c;

    /* JADX INFO: renamed from: d */
    public String f3878d;

    /* JADX INFO: renamed from: e */
    public String f3879e;

    /* JADX INFO: renamed from: f */
    public String f3880f;

    /* JADX INFO: renamed from: g */
    public List f3881g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1447v.class != obj.getClass()) {
            return false;
        }
        C1447v c1447v = (C1447v) obj;
        return this.f3875a.equals(c1447v.f3875a) && this.f3876b.equals(c1447v.f3876b) && Objects.equals(this.f3877c, c1447v.f3877c) && this.f3878d.equals(c1447v.f3878d) && this.f3879e.equals(c1447v.f3879e) && this.f3880f.equals(c1447v.f3880f) && this.f3881g.equals(c1447v.f3881g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3875a, this.f3876b, this.f3877c, this.f3878d, this.f3879e, this.f3880f, this.f3881g);
    }
}
