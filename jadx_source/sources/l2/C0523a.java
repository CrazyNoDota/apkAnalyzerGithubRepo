package l2;

import java.util.Objects;

/* JADX INFO: renamed from: l2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0523a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f4673a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0523a.class != obj.getClass()) {
            return false;
        }
        return this.f4673a.equals(((C0523a) obj).f4673a);
    }

    public final int hashCode() {
        return Objects.hash(this.f4673a);
    }
}
