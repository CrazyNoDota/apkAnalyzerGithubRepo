package p113g0;

import p003A2.AbstractC0011i;
import p104d0.C1312b;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1365c {

    /* JADX INFO: renamed from: a */
    public final C1312b f3599a;

    /* JADX INFO: renamed from: b */
    public final C1364b f3600b;

    /* JADX INFO: renamed from: c */
    public final C1364b f3601c;

    public C1365c(C1312b c1312b, C1364b c1364b, C1364b c1364b2) {
        this.f3599a = c1312b;
        this.f3600b = c1364b;
        this.f3601c = c1364b2;
        if (c1312b.m2974b() == 0 && c1312b.m2973a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (c1312b.f3449a != 0 && c1312b.f3450b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1365c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C1365c c1365c = (C1365c) obj;
        return AbstractC0011i.m22a(this.f3599a, c1365c.f3599a) && AbstractC0011i.m22a(this.f3600b, c1365c.f3600b) && AbstractC0011i.m22a(this.f3601c, c1365c.f3601c);
    }

    public final int hashCode() {
        return this.f3601c.hashCode() + ((this.f3600b.hashCode() + (this.f3599a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C1365c.class.getSimpleName() + " { " + this.f3599a + ", type=" + this.f3600b + ", state=" + this.f3601c + " }";
    }
}
