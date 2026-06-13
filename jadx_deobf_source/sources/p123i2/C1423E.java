package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1423E {

    /* JADX INFO: renamed from: a */
    public String f3782a;

    /* JADX INFO: renamed from: b */
    public String f3783b;

    /* JADX INFO: renamed from: c */
    public EnumC1445t f3784c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1423E.class != obj.getClass()) {
            return false;
        }
        C1423E c1423e = (C1423E) obj;
        return this.f3782a.equals(c1423e.f3782a) && Objects.equals(this.f3783b, c1423e.f3783b) && this.f3784c.equals(c1423e.f3784c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3782a, this.f3783b, this.f3784c);
    }
}
