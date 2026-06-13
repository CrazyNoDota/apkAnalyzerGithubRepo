package p152q0;

import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;

/* JADX INFO: renamed from: q0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1957g implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C1957g f5447a = new C1957g();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5448b = C2075c.m3915a("networkType");

    /* JADX INFO: renamed from: c */
    public static final C2075c f5449c = C2075c.m3915a("mobileSubtype");

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        C1964n c1964n = (C1964n) ((AbstractC1972v) obj);
        interfaceC2077e.mo3916c(f5448b, c1964n.f5478a);
        interfaceC2077e.mo3916c(f5449c, c1964n.f5479b);
    }
}
