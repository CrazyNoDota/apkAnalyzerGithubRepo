package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1435j {

    /* JADX INFO: renamed from: a */
    public String f3811a;

    /* JADX INFO: renamed from: b */
    public EnumC1420B f3812b;

    /* JADX INFO: renamed from: c */
    public String f3813c;

    /* JADX INFO: renamed from: d */
    public String f3814d;

    /* JADX INFO: renamed from: e */
    public String f3815e;

    /* JADX INFO: renamed from: f */
    public String f3816f;

    /* JADX INFO: renamed from: g */
    public String f3817g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1435j.class != obj.getClass()) {
            return false;
        }
        C1435j c1435j = (C1435j) obj;
        return this.f3811a.equals(c1435j.f3811a) && this.f3812b.equals(c1435j.f3812b) && Objects.equals(this.f3813c, c1435j.f3813c) && Objects.equals(this.f3814d, c1435j.f3814d) && Objects.equals(this.f3815e, c1435j.f3815e) && Objects.equals(this.f3816f, c1435j.f3816f) && Objects.equals(this.f3817g, c1435j.f3817g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3811a, this.f3812b, this.f3813c, this.f3814d, this.f3815e, this.f3816f, this.f3817g);
    }
}
