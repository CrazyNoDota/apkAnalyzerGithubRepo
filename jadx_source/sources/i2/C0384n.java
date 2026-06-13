package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0384n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f3673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3675c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0384n.class != obj.getClass()) {
            return false;
        }
        C0384n c0384n = (C0384n) obj;
        return this.f3673a.equals(c0384n.f3673a) && this.f3674b.equals(c0384n.f3674b) && this.f3675c.equals(c0384n.f3675c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3673a, this.f3674b, this.f3675c);
    }
}
