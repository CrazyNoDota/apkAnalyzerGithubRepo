package g0;

import d0.C0299b;

/* JADX INFO: renamed from: g0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0322c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0299b f3445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0321b f3446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0321b f3447c;

    public C0322c(C0299b c0299b, C0321b c0321b, C0321b c0321b2) {
        this.f3445a = c0299b;
        this.f3446b = c0321b;
        this.f3447c = c0321b2;
        if (c0299b.b() == 0 && c0299b.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (c0299b.f3300a != 0 && c0299b.f3301b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0322c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        A2.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C0322c c0322c = (C0322c) obj;
        return A2.i.a(this.f3445a, c0322c.f3445a) && A2.i.a(this.f3446b, c0322c.f3446b) && A2.i.a(this.f3447c, c0322c.f3447c);
    }

    public final int hashCode() {
        return this.f3447c.hashCode() + ((this.f3446b.hashCode() + (this.f3445a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C0322c.class.getSimpleName() + " { " + this.f3445a + ", type=" + this.f3446b + ", state=" + this.f3447c + " }";
    }
}
