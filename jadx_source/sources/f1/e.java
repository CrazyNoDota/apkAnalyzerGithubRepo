package f1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Y0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f3413d;

    public e(int i3, int i4, d dVar) {
        this.f3411b = i3;
        this.f3412c = i4;
        this.f3413d = dVar;
    }

    public final int b() {
        d dVar = d.f3399f;
        int i3 = this.f3412c;
        d dVar2 = this.f3413d;
        if (dVar2 == dVar) {
            return i3;
        }
        if (dVar2 == d.f3397c) {
            return i3 + 5;
        }
        if (dVar2 == d.f3398d) {
            return i3 + 5;
        }
        if (dVar2 == d.e) {
            return i3 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f3411b == this.f3411b && eVar.b() == b() && eVar.f3413d == this.f3413d;
    }

    public final int hashCode() {
        return Objects.hash(e.class, Integer.valueOf(this.f3411b), Integer.valueOf(this.f3412c), this.f3413d);
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + this.f3413d + ", " + this.f3412c + "-byte tags, and " + this.f3411b + "-byte key)";
    }
}
