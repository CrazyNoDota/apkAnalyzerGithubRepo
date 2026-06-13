package p156r0;

import p128k.AbstractC1664d0;
import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p166u0.C2095a;
import p173w1.C2119a;
import p173w1.InterfaceC2123e;

/* JADX INFO: renamed from: r0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2024a implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C2024a f5571a = new C2024a();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5572b = new C2075c("window", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(1))));

    /* JADX INFO: renamed from: c */
    public static final C2075c f5573c = new C2075c("logSourceMetrics", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(2))));

    /* JADX INFO: renamed from: d */
    public static final C2075c f5574d = new C2075c("globalMetrics", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(3))));

    /* JADX INFO: renamed from: e */
    public static final C2075c f5575e = new C2075c("appNamespace", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(4))));

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        C2095a c2095a = (C2095a) obj;
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        interfaceC2077e.mo3916c(f5572b, c2095a.f5692a);
        interfaceC2077e.mo3916c(f5573c, c2095a.f5693b);
        interfaceC2077e.mo3916c(f5574d, c2095a.f5694c);
        interfaceC2077e.mo3916c(f5575e, c2095a.f5695d);
    }
}
