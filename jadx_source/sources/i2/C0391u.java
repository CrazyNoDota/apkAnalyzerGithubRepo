package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0391u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f3698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3699d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f3700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f3701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f3704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Long f3705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public EnumC0394x f3706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0375e f3707m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0385o f3708n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0391u.class != obj.getClass()) {
            return false;
        }
        C0391u c0391u = (C0391u) obj;
        return Objects.equals(this.f3696a, c0391u.f3696a) && this.f3697b.equals(c0391u.f3697b) && this.f3698c.equals(c0391u.f3698c) && this.f3699d.equals(c0391u.f3699d) && this.e.equals(c0391u.e) && this.f3700f.equals(c0391u.f3700f) && this.f3701g.equals(c0391u.f3701g) && this.f3702h.equals(c0391u.f3702h) && this.f3703i.equals(c0391u.f3703i) && this.f3704j.equals(c0391u.f3704j) && this.f3705k.equals(c0391u.f3705k) && this.f3706l.equals(c0391u.f3706l) && Objects.equals(this.f3707m, c0391u.f3707m) && Objects.equals(this.f3708n, c0391u.f3708n);
    }

    public final int hashCode() {
        return Objects.hash(this.f3696a, this.f3697b, this.f3698c, this.f3699d, this.e, this.f3700f, this.f3701g, this.f3702h, this.f3703i, this.f3704j, this.f3705k, this.f3706l, this.f3707m, this.f3708n);
    }
}
