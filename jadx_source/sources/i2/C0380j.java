package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0380j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC0365B f3650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3652d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3654g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0380j.class != obj.getClass()) {
            return false;
        }
        C0380j c0380j = (C0380j) obj;
        return this.f3649a.equals(c0380j.f3649a) && this.f3650b.equals(c0380j.f3650b) && Objects.equals(this.f3651c, c0380j.f3651c) && Objects.equals(this.f3652d, c0380j.f3652d) && Objects.equals(this.e, c0380j.e) && Objects.equals(this.f3653f, c0380j.f3653f) && Objects.equals(this.f3654g, c0380j.f3654g);
    }

    public final int hashCode() {
        return Objects.hash(this.f3649a, this.f3650b, this.f3651c, this.f3652d, this.e, this.f3653f, this.f3654g);
    }
}
