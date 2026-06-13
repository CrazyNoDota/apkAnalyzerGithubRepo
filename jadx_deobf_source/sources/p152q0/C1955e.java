package p152q0;

import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;

/* JADX INFO: renamed from: q0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1955e implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C1955e f5431a = new C1955e();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5432b = C2075c.m3915a("eventTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C2075c f5433c = C2075c.m3915a("eventCode");

    /* JADX INFO: renamed from: d */
    public static final C2075c f5434d = C2075c.m3915a("eventUptimeMs");

    /* JADX INFO: renamed from: e */
    public static final C2075c f5435e = C2075c.m3915a("sourceExtension");

    /* JADX INFO: renamed from: f */
    public static final C2075c f5436f = C2075c.m3915a("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: g */
    public static final C2075c f5437g = C2075c.m3915a("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: h */
    public static final C2075c f5438h = C2075c.m3915a("networkConnectionInfo");

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        C1961k c1961k = (C1961k) ((AbstractC1968r) obj);
        interfaceC2077e.mo3918e(f5432b, c1961k.f5464a);
        interfaceC2077e.mo3916c(f5433c, c1961k.f5465b);
        interfaceC2077e.mo3918e(f5434d, c1961k.f5466c);
        interfaceC2077e.mo3916c(f5435e, c1961k.f5467d);
        interfaceC2077e.mo3916c(f5436f, c1961k.f5468e);
        interfaceC2077e.mo3918e(f5437g, c1961k.f5469f);
        interfaceC2077e.mo3916c(f5438h, c1961k.f5470g);
    }
}
