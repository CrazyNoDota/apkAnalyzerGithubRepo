package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1430e {

    /* JADX INFO: renamed from: a */
    public String f3801a;

    /* JADX INFO: renamed from: b */
    public String f3802b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1430e.class != obj.getClass()) {
            return false;
        }
        C1430e c1430e = (C1430e) obj;
        return Objects.equals(this.f3801a, c1430e.f3801a) && Objects.equals(this.f3802b, c1430e.f3802b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3801a, this.f3802b);
    }
}
