package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0383m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f3671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f3672b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0383m.class != obj.getClass()) {
            return false;
        }
        C0383m c0383m = (C0383m) obj;
        return this.f3671a.equals(c0383m.f3671a) && this.f3672b.equals(c0383m.f3672b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3671a, this.f3672b);
    }
}
