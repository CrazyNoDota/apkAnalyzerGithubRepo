package q0;

import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;

/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5204a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5205b = C0689c.a("networkType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5206c = C0689c.a("mobileSubtype");

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        n nVar = (n) ((v) obj);
        interfaceC0691e.c(f5205b, nVar.f5232a);
        interfaceC0691e.c(f5206c, nVar.f5233b);
    }
}
