package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0385o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3677b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0385o.class != obj.getClass()) {
            return false;
        }
        C0385o c0385o = (C0385o) obj;
        return this.f3676a.equals(c0385o.f3676a) && this.f3677b.equals(c0385o.f3677b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3676a, this.f3677b);
    }
}
