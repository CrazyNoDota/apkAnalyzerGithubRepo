package p156r0;

import p128k.AbstractC1664d0;
import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p166u0.C2100f;
import p173w1.C2119a;
import p173w1.InterfaceC2123e;

/* JADX INFO: renamed from: r0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2029f implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C2029f f5585a = new C2029f();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5586b = new C2075c("currentCacheSizeBytes", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(1))));

    /* JADX INFO: renamed from: c */
    public static final C2075c f5587c = new C2075c("maxCacheSizeBytes", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(2))));

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        C2100f c2100f = (C2100f) obj;
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        interfaceC2077e.mo3918e(f5586b, c2100f.f5711a);
        interfaceC2077e.mo3918e(f5587c, c2100f.f5712b);
    }
}
