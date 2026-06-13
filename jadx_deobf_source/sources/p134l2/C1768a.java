package p134l2;

import java.util.Objects;

/* JADX INFO: renamed from: l2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1768a {

    /* JADX INFO: renamed from: a */
    public Boolean f4890a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1768a.class != obj.getClass()) {
            return false;
        }
        return this.f4890a.equals(((C1768a) obj).f4890a);
    }

    public final int hashCode() {
        return Objects.hash(this.f4890a);
    }
}
