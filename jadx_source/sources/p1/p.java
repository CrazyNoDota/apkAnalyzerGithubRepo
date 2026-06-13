package p1;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f5158b;

    public p(Class cls, Class cls2) {
        this.f5157a = cls;
        this.f5158b = cls2;
    }

    public static p a(Class cls) {
        return new p(o.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f5158b.equals(pVar.f5158b)) {
            return this.f5157a.equals(pVar.f5157a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5157a.hashCode() + (this.f5158b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f5158b;
        Class cls2 = this.f5157a;
        if (cls2 == o.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
