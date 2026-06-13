package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0395y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0382l f3722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3723b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0395y.class != obj.getClass()) {
            return false;
        }
        C0395y c0395y = (C0395y) obj;
        return this.f3722a.equals(c0395y.f3722a) && this.f3723b.equals(c0395y.f3723b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3722a, this.f3723b);
    }
}
