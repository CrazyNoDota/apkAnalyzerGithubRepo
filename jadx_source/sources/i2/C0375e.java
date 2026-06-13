package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0375e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3640b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0375e.class != obj.getClass()) {
            return false;
        }
        C0375e c0375e = (C0375e) obj;
        return Objects.equals(this.f3639a, c0375e.f3639a) && Objects.equals(this.f3640b, c0375e.f3640b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3639a, this.f3640b);
    }
}
