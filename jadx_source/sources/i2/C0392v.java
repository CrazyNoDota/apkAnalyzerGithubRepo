package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f3709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f3710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3712d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f3714g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0392v.class != obj.getClass()) {
            return false;
        }
        C0392v c0392v = (C0392v) obj;
        return this.f3709a.equals(c0392v.f3709a) && this.f3710b.equals(c0392v.f3710b) && Objects.equals(this.f3711c, c0392v.f3711c) && this.f3712d.equals(c0392v.f3712d) && this.e.equals(c0392v.e) && this.f3713f.equals(c0392v.f3713f) && this.f3714g.equals(c0392v.f3714g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3709a, this.f3710b, this.f3711c, this.f3712d, this.e, this.f3713f, this.f3714g);
    }
}
