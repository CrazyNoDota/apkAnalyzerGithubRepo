package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0393w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0382l f3715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3716b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0393w.class != obj.getClass()) {
            return false;
        }
        C0393w c0393w = (C0393w) obj;
        return this.f3715a.equals(c0393w.f3715a) && this.f3716b.equals(c0393w.f3716b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3715a, this.f3716b);
    }
}
