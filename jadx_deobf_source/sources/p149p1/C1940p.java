package p149p1;

/* JADX INFO: renamed from: p1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1940p {

    /* JADX INFO: renamed from: a */
    public final Class f5397a;

    /* JADX INFO: renamed from: b */
    public final Class f5398b;

    public C1940p(Class cls, Class cls2) {
        this.f5397a = cls;
        this.f5398b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static C1940p m3806a(Class cls) {
        return new C1940p(InterfaceC1939o.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1940p.class != obj.getClass()) {
            return false;
        }
        C1940p c1940p = (C1940p) obj;
        if (this.f5398b.equals(c1940p.f5398b)) {
            return this.f5397a.equals(c1940p.f5397a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5397a.hashCode() + (this.f5398b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f5398b;
        Class cls2 = this.f5397a;
        if (cls2 == InterfaceC1939o.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
