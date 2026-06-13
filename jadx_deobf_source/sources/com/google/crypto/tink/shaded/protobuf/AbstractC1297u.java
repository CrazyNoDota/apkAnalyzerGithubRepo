package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1297u implements InterfaceC1250Q, Cloneable {

    /* JADX INFO: renamed from: f */
    public final AbstractC1299w f3397f;

    /* JADX INFO: renamed from: g */
    public AbstractC1299w f3398g;

    public AbstractC1297u(AbstractC1299w abstractC1299w) {
        this.f3397f = abstractC1299w;
        if (abstractC1299w.m2932p()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f3398g = abstractC1299w.m2935s();
    }

    /* JADX INFO: renamed from: f */
    public static void m2915f(Object obj, Object obj2) {
        C1258Z c1258z = C1258Z.f3317c;
        c1258z.getClass();
        c1258z.m2734a(obj.getClass()).mo2712b(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1299w m2916b() {
        AbstractC1299w abstractC1299wM2917c = m2917c();
        abstractC1299wM2917c.getClass();
        if (AbstractC1299w.m2923o(abstractC1299wM2917c, true)) {
            return abstractC1299wM2917c;
        }
        throw new C1268e0();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1299w m2917c() {
        if (!this.f3398g.m2932p()) {
            return this.f3398g;
        }
        AbstractC1299w abstractC1299w = this.f3398g;
        abstractC1299w.getClass();
        C1258Z c1258z = C1258Z.f3317c;
        c1258z.getClass();
        c1258z.m2734a(abstractC1299w.getClass()).mo2714d(abstractC1299w);
        abstractC1299w.m2933q();
        return this.f3398g;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1297u m2918d() {
        AbstractC1297u abstractC1297uMo2737d = this.f3397f.mo2737d();
        abstractC1297uMo2737d.f3398g = m2917c();
        return abstractC1297uMo2737d;
    }

    /* JADX INFO: renamed from: e */
    public final void m2919e() {
        if (this.f3398g.m2932p()) {
            return;
        }
        AbstractC1299w abstractC1299wM2935s = this.f3397f.m2935s();
        m2915f(abstractC1299wM2935s, this.f3398g);
        this.f3398g = abstractC1299wM2935s;
    }
}
