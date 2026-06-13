package h1;

import X0.f;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3511d;

    public b(f fVar, int i3, String str, String str2) {
        this.f3508a = fVar;
        this.f3509b = i3;
        this.f3510c = str;
        this.f3511d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3508a == bVar.f3508a && this.f3509b == bVar.f3509b && this.f3510c.equals(bVar.f3510c) && this.f3511d.equals(bVar.f3511d);
    }

    public final int hashCode() {
        return Objects.hash(this.f3508a, Integer.valueOf(this.f3509b), this.f3510c, this.f3511d);
    }

    public final String toString() {
        return "(status=" + this.f3508a + ", keyId=" + this.f3509b + ", keyType='" + this.f3510c + "', keyPrefix='" + this.f3511d + "')";
    }
}
