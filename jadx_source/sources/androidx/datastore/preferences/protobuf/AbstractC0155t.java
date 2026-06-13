package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0155t implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0157v f2536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0157v f2537g;

    public AbstractC0155t(AbstractC0157v abstractC0157v) {
        this.f2536f = abstractC0157v;
        if (abstractC0157v.i()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f2537g = abstractC0157v.k();
    }

    public final AbstractC0157v a() {
        AbstractC0157v abstractC0157vB = b();
        abstractC0157vB.getClass();
        if (AbstractC0157v.h(abstractC0157vB, true)) {
            return abstractC0157vB;
        }
        throw new b0();
    }

    public final AbstractC0157v b() {
        if (!this.f2537g.i()) {
            return this.f2537g;
        }
        AbstractC0157v abstractC0157v = this.f2537g;
        abstractC0157v.getClass();
        S s3 = S.f2426c;
        s3.getClass();
        s3.a(abstractC0157v.getClass()).d(abstractC0157v);
        abstractC0157v.j();
        return this.f2537g;
    }

    public final void c() {
        if (this.f2537g.i()) {
            return;
        }
        AbstractC0157v abstractC0157vK = this.f2536f.k();
        AbstractC0157v abstractC0157v = this.f2537g;
        S s3 = S.f2426c;
        s3.getClass();
        s3.a(abstractC0157vK.getClass()).b(abstractC0157vK, abstractC0157v);
        this.f2537g = abstractC0157vK;
    }

    public final Object clone() {
        AbstractC0155t abstractC0155t = (AbstractC0155t) this.f2536f.e(5);
        abstractC0155t.f2537g = b();
        return abstractC0155t;
    }
}
