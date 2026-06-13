package p150p2;

import p003A2.AbstractC0011i;
import p019E2.C0164c;

/* JADX INFO: renamed from: p2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1943b implements Comparable {

    /* JADX INFO: renamed from: g */
    public static final C1943b f5401g = new C1943b();

    /* JADX INFO: renamed from: f */
    public final int f5402f;

    public C1943b() {
        if (!new C0164c(0, 255, 1).m534g(1) || !new C0164c(0, 255, 1).m534g(9) || !new C0164c(0, 255, 1).m534g(24)) {
            throw new IllegalArgumentException("Version components are out of range: 1.9.24".toString());
        }
        this.f5402f = 67864;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1943b c1943b = (C1943b) obj;
        AbstractC0011i.m26e(c1943b, "other");
        return this.f5402f - c1943b.f5402f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C1943b c1943b = obj instanceof C1943b ? (C1943b) obj : null;
        return c1943b != null && this.f5402f == c1943b.f5402f;
    }

    public final int hashCode() {
        return this.f5402f;
    }

    public final String toString() {
        return "1.9.24";
    }
}
