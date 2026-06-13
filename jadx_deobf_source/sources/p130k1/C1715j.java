package p130k1;

import p013D0.C0136g;
import p024G0.C0214f;
import p096b0.C1021n;
import p097b1.AbstractC1023a;
import p180y1.C2169d;

/* JADX INFO: renamed from: k1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1715j {

    /* JADX INFO: renamed from: b */
    public static final C1715j f4746b = new C1715j(new C0136g(14));

    /* JADX INFO: renamed from: c */
    public static final C1715j f4747c = new C1715j(new C0214f(15));

    /* JADX INFO: renamed from: a */
    public final InterfaceC1714i f4748a;

    static {
        new C1715j(new C0136g(16));
        new C1715j(new C2169d(15));
        new C1715j(new C0214f(14));
        new C1715j(new C0136g(15));
        new C1715j(new C2169d(14));
    }

    public C1715j(InterfaceC1716k interfaceC1716k) {
        if (AbstractC1023a.f2899b.get()) {
            this.f4748a = new C1713h(interfaceC1716k, 1);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f4748a = new C1713h(interfaceC1716k, 0);
        } else {
            this.f4748a = new C1021n(interfaceC1716k);
        }
    }
}
