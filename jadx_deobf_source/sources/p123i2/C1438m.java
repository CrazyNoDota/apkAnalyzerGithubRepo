package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1438m {

    /* JADX INFO: renamed from: a */
    public Long f3834a;

    /* JADX INFO: renamed from: b */
    public Long f3835b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1438m.class != obj.getClass()) {
            return false;
        }
        C1438m c1438m = (C1438m) obj;
        return this.f3834a.equals(c1438m.f3834a) && this.f3835b.equals(c1438m.f3835b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3834a, this.f3835b);
    }
}
