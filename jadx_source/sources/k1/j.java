package k1;

import b1.AbstractC0183a;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f4532b = new j(new D0.g(14));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f4533c = new j(new G0.f(15));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f4534a;

    static {
        new j(new D0.g(16));
        new j(new y1.d(15));
        new j(new G0.f(14));
        new j(new D0.g(15));
        new j(new y1.d(14));
    }

    public j(k kVar) {
        if (AbstractC0183a.f2764b.get()) {
            this.f4534a = new h(kVar, 1);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f4534a = new h(kVar, 0);
        } else {
            this.f4534a = new b0.n(kVar);
        }
    }
}
