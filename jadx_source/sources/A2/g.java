package A2;

import k.d0;
import p2.InterfaceC0631a;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends c implements f, F2.a, InterfaceC0631a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f14m;

    public g(int i3, Class cls, String str, String str2, int i4) {
        this(i3, b.f2f, cls, str, str2, i4);
    }

    @Override // A2.c
    public final F2.a b() {
        r.f23a.getClass();
        return this;
    }

    @Override // A2.f
    public final int d() {
        return this.f13l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f6i.equals(gVar.f6i) && this.f7j.equals(gVar.f7j) && this.f14m == gVar.f14m && this.f13l == gVar.f13l && this.f4g.equals(gVar.f4g) && c().equals(gVar.c());
        }
        if (!(obj instanceof g)) {
            return false;
        }
        F2.a aVar = this.f3f;
        if (aVar == null) {
            b();
            this.f3f = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    public final int hashCode() {
        c();
        return this.f7j.hashCode() + ((this.f6i.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        F2.a aVar = this.f3f;
        if (aVar == null) {
            b();
            this.f3f = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f6i;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : d0.b("function ", str, " (Kotlin reflection is not available)");
    }

    public g(int i3, Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f13l = i3;
        this.f14m = 0;
    }
}
