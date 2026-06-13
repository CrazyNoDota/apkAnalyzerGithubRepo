package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0381k f3669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3670b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0382l.class != obj.getClass()) {
            return false;
        }
        C0382l c0382l = (C0382l) obj;
        return this.f3669a.equals(c0382l.f3669a) && this.f3670b.equals(c0382l.f3670b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3669a, this.f3670b);
    }
}
