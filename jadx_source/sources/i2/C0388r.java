package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0388r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumC0390t f3687d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0384n f3688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f3689g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0388r.class != obj.getClass()) {
            return false;
        }
        C0388r c0388r = (C0388r) obj;
        return this.f3684a.equals(c0388r.f3684a) && this.f3685b.equals(c0388r.f3685b) && this.f3686c.equals(c0388r.f3686c) && this.f3687d.equals(c0388r.f3687d) && this.e.equals(c0388r.e) && Objects.equals(this.f3688f, c0388r.f3688f) && Objects.equals(this.f3689g, c0388r.f3689g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3684a, this.f3685b, this.f3686c, this.f3687d, this.e, this.f3688f, this.f3689g);
    }
}
