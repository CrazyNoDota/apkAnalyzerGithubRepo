package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0379i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0382l f3647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3648b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0379i.class != obj.getClass()) {
            return false;
        }
        C0379i c0379i = (C0379i) obj;
        return this.f3647a.equals(c0379i.f3647a) && this.f3648b.equals(c0379i.f3648b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3647a, this.f3648b);
    }
}
