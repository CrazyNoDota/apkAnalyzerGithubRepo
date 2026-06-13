package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1439n {

    /* JADX INFO: renamed from: a */
    public Long f3836a;

    /* JADX INFO: renamed from: b */
    public String f3837b;

    /* JADX INFO: renamed from: c */
    public String f3838c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1439n.class != obj.getClass()) {
            return false;
        }
        C1439n c1439n = (C1439n) obj;
        return this.f3836a.equals(c1439n.f3836a) && this.f3837b.equals(c1439n.f3837b) && this.f3838c.equals(c1439n.f3838c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3836a, this.f3837b, this.f3838c);
    }
}
