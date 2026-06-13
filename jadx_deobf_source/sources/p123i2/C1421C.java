package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1421C {

    /* JADX INFO: renamed from: a */
    public String f3773a;

    /* JADX INFO: renamed from: b */
    public String f3774b;

    /* JADX INFO: renamed from: c */
    public String f3775c;

    /* JADX INFO: renamed from: d */
    public List f3776d;

    /* JADX INFO: renamed from: e */
    public List f3777e;

    /* JADX INFO: renamed from: f */
    public C1438m f3778f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1421C.class != obj.getClass()) {
            return false;
        }
        C1421C c1421c = (C1421C) obj;
        return this.f3773a.equals(c1421c.f3773a) && Objects.equals(this.f3774b, c1421c.f3774b) && this.f3775c.equals(c1421c.f3775c) && this.f3776d.equals(c1421c.f3776d) && this.f3777e.equals(c1421c.f3777e) && Objects.equals(this.f3778f, c1421c.f3778f);
    }

    public final int hashCode() {
        return Objects.hash(this.f3773a, this.f3774b, this.f3775c, this.f3776d, this.f3777e, this.f3778f);
    }
}
