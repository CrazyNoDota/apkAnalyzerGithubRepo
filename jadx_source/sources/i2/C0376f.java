package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0376f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0382l f3641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3642b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0376f.class != obj.getClass()) {
            return false;
        }
        C0376f c0376f = (C0376f) obj;
        return this.f3641a.equals(c0376f.f3641a) && this.f3642b.equals(c0376f.f3642b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3641a, this.f3642b);
    }
}
