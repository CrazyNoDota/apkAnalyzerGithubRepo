package q0;

import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f5197a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5198b = C0689c.a("requestTimeMs");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5199c = C0689c.a("requestUptimeMs");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0689c f5200d = C0689c.a("clientInfo");
    public static final C0689c e = C0689c.a("logSource");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0689c f5201f = C0689c.a("logSourceName");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0689c f5202g = C0689c.a("logEvent");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0689c f5203h = C0689c.a("qosTier");

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        l lVar = (l) ((s) obj);
        interfaceC0691e.e(f5198b, lVar.f5226a);
        interfaceC0691e.e(f5199c, lVar.f5227b);
        interfaceC0691e.c(f5200d, lVar.f5228c);
        interfaceC0691e.c(e, lVar.f5229d);
        interfaceC0691e.c(f5201f, lVar.e);
        interfaceC0691e.c(f5202g, lVar.f5230f);
        interfaceC0691e.c(f5203h, w.f5240f);
    }
}
