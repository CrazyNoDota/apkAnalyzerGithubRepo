package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1451z {

    /* JADX INFO: renamed from: a */
    public String f3891a;

    /* JADX INFO: renamed from: b */
    public EnumC1445t f3892b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1451z.class != obj.getClass()) {
            return false;
        }
        C1451z c1451z = (C1451z) obj;
        return this.f3891a.equals(c1451z.f3891a) && this.f3892b.equals(c1451z.f3892b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3891a, this.f3892b);
    }
}
