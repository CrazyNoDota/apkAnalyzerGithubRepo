package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1437l {

    /* JADX INFO: renamed from: a */
    public EnumC1436k f3832a;

    /* JADX INFO: renamed from: b */
    public String f3833b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1437l.class != obj.getClass()) {
            return false;
        }
        C1437l c1437l = (C1437l) obj;
        return this.f3832a.equals(c1437l.f3832a) && this.f3833b.equals(c1437l.f3833b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3832a, this.f3833b);
    }
}
