package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1431f {

    /* JADX INFO: renamed from: a */
    public C1437l f3803a;

    /* JADX INFO: renamed from: b */
    public String f3804b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1431f.class != obj.getClass()) {
            return false;
        }
        C1431f c1431f = (C1431f) obj;
        return this.f3803a.equals(c1431f.f3803a) && this.f3804b.equals(c1431f.f3804b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3803a, this.f3804b);
    }
}
