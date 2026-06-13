package p123i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1440o {

    /* JADX INFO: renamed from: a */
    public List f3839a;

    /* JADX INFO: renamed from: b */
    public String f3840b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1440o.class != obj.getClass()) {
            return false;
        }
        C1440o c1440o = (C1440o) obj;
        return this.f3839a.equals(c1440o.f3839a) && this.f3840b.equals(c1440o.f3840b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3839a, this.f3840b);
    }
}
