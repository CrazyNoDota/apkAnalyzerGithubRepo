package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1441p {

    /* JADX INFO: renamed from: a */
    public Boolean f3841a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1441p.class != obj.getClass()) {
            return false;
        }
        return this.f3841a.equals(((C1441p) obj).f3841a);
    }

    public final int hashCode() {
        return Objects.hash(this.f3841a);
    }
}
