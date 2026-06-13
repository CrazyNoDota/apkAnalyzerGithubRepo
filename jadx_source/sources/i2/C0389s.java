package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0389s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0382l f3690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3691b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0389s.class != obj.getClass()) {
            return false;
        }
        C0389s c0389s = (C0389s) obj;
        return this.f3690a.equals(c0389s.f3690a) && this.f3691b.equals(c0389s.f3691b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3690a, this.f3691b);
    }
}
