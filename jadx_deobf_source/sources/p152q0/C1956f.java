package p152q0;

import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1956f implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C1956f f5439a = new C1956f();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5440b = C2075c.m3915a("requestTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C2075c f5441c = C2075c.m3915a("requestUptimeMs");

    /* JADX INFO: renamed from: d */
    public static final C2075c f5442d = C2075c.m3915a("clientInfo");

    /* JADX INFO: renamed from: e */
    public static final C2075c f5443e = C2075c.m3915a("logSource");

    /* JADX INFO: renamed from: f */
    public static final C2075c f5444f = C2075c.m3915a("logSourceName");

    /* JADX INFO: renamed from: g */
    public static final C2075c f5445g = C2075c.m3915a("logEvent");

    /* JADX INFO: renamed from: h */
    public static final C2075c f5446h = C2075c.m3915a("qosTier");

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        C1962l c1962l = (C1962l) ((AbstractC1969s) obj);
        interfaceC2077e.mo3918e(f5440b, c1962l.f5471a);
        interfaceC2077e.mo3918e(f5441c, c1962l.f5472b);
        interfaceC2077e.mo3916c(f5442d, c1962l.f5473c);
        interfaceC2077e.mo3916c(f5443e, c1962l.f5474d);
        interfaceC2077e.mo3916c(f5444f, c1962l.f5475e);
        interfaceC2077e.mo3916c(f5445g, c1962l.f5476f);
        interfaceC2077e.mo3916c(f5446h, EnumC1973w.f5486f);
    }
}
