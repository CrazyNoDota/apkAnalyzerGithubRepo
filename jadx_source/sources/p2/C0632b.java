package p2;

import A2.i;

/* JADX INFO: renamed from: p2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0632b implements Comparable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0632b f5161g = new C0632b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5162f;

    public C0632b() {
        if (!new E2.c(0, 255, 1).g(1) || !new E2.c(0, 255, 1).g(9) || !new E2.c(0, 255, 1).g(24)) {
            throw new IllegalArgumentException("Version components are out of range: 1.9.24".toString());
        }
        this.f5162f = 67864;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0632b c0632b = (C0632b) obj;
        i.e(c0632b, "other");
        return this.f5162f - c0632b.f5162f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0632b c0632b = obj instanceof C0632b ? (C0632b) obj : null;
        return c0632b != null && this.f5162f == c0632b.f5162f;
    }

    public final int hashCode() {
        return this.f5162f;
    }

    public final String toString() {
        return "1.9.24";
    }
}
