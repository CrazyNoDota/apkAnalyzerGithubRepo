package q0;

import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5190a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5191b = C0689c.a("eventTimeMs");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5192c = C0689c.a("eventCode");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0689c f5193d = C0689c.a("eventUptimeMs");
    public static final C0689c e = C0689c.a("sourceExtension");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0689c f5194f = C0689c.a("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0689c f5195g = C0689c.a("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0689c f5196h = C0689c.a("networkConnectionInfo");

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        k kVar = (k) ((r) obj);
        interfaceC0691e.e(f5191b, kVar.f5220a);
        interfaceC0691e.c(f5192c, kVar.f5221b);
        interfaceC0691e.e(f5193d, kVar.f5222c);
        interfaceC0691e.c(e, kVar.f5223d);
        interfaceC0691e.c(f5194f, kVar.e);
        interfaceC0691e.e(f5195g, kVar.f5224f);
        interfaceC0691e.c(f5196h, kVar.f5225g);
    }
}
