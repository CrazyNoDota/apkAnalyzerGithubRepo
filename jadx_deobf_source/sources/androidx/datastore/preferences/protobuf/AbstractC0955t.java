package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0955t implements Cloneable {

    /* JADX INFO: renamed from: f */
    public final AbstractC0957v f2661f;

    /* JADX INFO: renamed from: g */
    public AbstractC0957v f2662g;

    public AbstractC0955t(AbstractC0957v abstractC0957v) {
        this.f2661f = abstractC0957v;
        if (abstractC0957v.m2104i()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f2662g = abstractC0957v.m2106k();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0957v m2095a() {
        AbstractC0957v abstractC0957vM2096b = m2096b();
        abstractC0957vM2096b.getClass();
        if (AbstractC0957v.m2100h(abstractC0957vM2096b, true)) {
            return abstractC0957vM2096b;
        }
        throw new C0921b0();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0957v m2096b() {
        if (!this.f2662g.m2104i()) {
            return this.f2662g;
        }
        AbstractC0957v abstractC0957v = this.f2662g;
        abstractC0957v.getClass();
        C0910S c0910s = C0910S.f2545c;
        c0910s.getClass();
        c0910s.m1867a(abstractC0957v.getClass()).mo1848d(abstractC0957v);
        abstractC0957v.m2105j();
        return this.f2662g;
    }

    /* JADX INFO: renamed from: c */
    public final void m2097c() {
        if (this.f2662g.m2104i()) {
            return;
        }
        AbstractC0957v abstractC0957vM2106k = this.f2661f.m2106k();
        AbstractC0957v abstractC0957v = this.f2662g;
        C0910S c0910s = C0910S.f2545c;
        c0910s.getClass();
        c0910s.m1867a(abstractC0957vM2106k.getClass()).mo1846b(abstractC0957vM2106k, abstractC0957v);
        this.f2662g = abstractC0957vM2106k;
    }

    public final Object clone() {
        AbstractC0955t abstractC0955t = (AbstractC0955t) this.f2661f.mo982e(5);
        abstractC0955t.f2662g = m2096b();
        return abstractC0955t;
    }
}
