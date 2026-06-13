package p149p1;

import p003A2.AbstractC0010h;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: p1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1932h {

    /* JADX INFO: renamed from: a */
    public final C1940p f5382a;

    /* JADX INFO: renamed from: b */
    public final int f5383b;

    /* JADX INFO: renamed from: c */
    public final int f5384c;

    public C1932h(Class cls, int i3, int i4) {
        this(C1940p.m3806a(cls), i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static C1932h m3802a(Class cls) {
        return new C1932h(cls, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1932h)) {
            return false;
        }
        C1932h c1932h = (C1932h) obj;
        return this.f5382a.equals(c1932h.f5382a) && this.f5383b == c1932h.f5383b && this.f5384c == c1932h.f5384c;
    }

    public final int hashCode() {
        return ((((this.f5382a.hashCode() ^ 1000003) * 1000003) ^ this.f5383b) * 1000003) ^ this.f5384c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f5382a);
        sb.append(", type=");
        int i3 = this.f5383b;
        sb.append(i3 == 1 ? "required" : i3 == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i4 = this.f5384c;
        if (i4 == 0) {
            str = "direct";
        } else if (i4 == 1) {
            str = "provider";
        } else {
            if (i4 != 2) {
                throw new AssertionError(AbstractC0010h.m15j("Unsupported injection: ", i4));
            }
            str = "deferred";
        }
        return AbstractC1664d0.m3553c(sb, str, "}");
    }

    public C1932h(C1940p c1940p, int i3, int i4) {
        this.f5382a = c1940p;
        this.f5383b = i3;
        this.f5384c = i4;
    }
}
