package A2;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends c implements F2.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f18l;

    public m(Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, true);
        this.f18l = false;
    }

    public final F2.a e() {
        if (this.f18l) {
            return this;
        }
        F2.a aVar = this.f3f;
        if (aVar != null) {
            return aVar;
        }
        F2.a aVarB = b();
        this.f3f = aVarB;
        return aVarB;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return c().equals(mVar.c()) && this.f6i.equals(mVar.f6i) && this.f7j.equals(mVar.f7j) && this.f4g.equals(mVar.f4g);
        }
        if (obj instanceof F2.c) {
            return obj.equals(e());
        }
        return false;
    }

    public final int hashCode() {
        return this.f7j.hashCode() + ((this.f6i.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        F2.a aVarE = e();
        return aVarE != this ? aVarE.toString() : d0.c(new StringBuilder("property "), this.f6i, " (Kotlin reflection is not available)");
    }
}
