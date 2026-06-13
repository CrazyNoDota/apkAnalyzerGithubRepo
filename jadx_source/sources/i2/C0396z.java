package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0396z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC0390t f3725b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0396z.class != obj.getClass()) {
            return false;
        }
        C0396z c0396z = (C0396z) obj;
        return this.f3724a.equals(c0396z.f3724a) && this.f3725b.equals(c0396z.f3725b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3724a, this.f3725b);
    }
}
