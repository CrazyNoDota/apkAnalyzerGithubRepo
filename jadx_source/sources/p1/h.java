package p1;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5144c;

    public h(Class cls, int i3, int i4) {
        this(p.a(cls), i3, i4);
    }

    public static h a(Class cls) {
        return new h(cls, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5142a.equals(hVar.f5142a) && this.f5143b == hVar.f5143b && this.f5144c == hVar.f5144c;
    }

    public final int hashCode() {
        return ((((this.f5142a.hashCode() ^ 1000003) * 1000003) ^ this.f5143b) * 1000003) ^ this.f5144c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f5142a);
        sb.append(", type=");
        int i3 = this.f5143b;
        sb.append(i3 == 1 ? "required" : i3 == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i4 = this.f5144c;
        if (i4 == 0) {
            str = "direct";
        } else if (i4 == 1) {
            str = "provider";
        } else {
            if (i4 != 2) {
                throw new AssertionError(A2.h.j("Unsupported injection: ", i4));
            }
            str = "deferred";
        }
        return d0.c(sb, str, "}");
    }

    public h(p pVar, int i3, int i4) {
        this.f5142a = pVar;
        this.f5143b = i3;
        this.f5144c = i4;
    }
}
