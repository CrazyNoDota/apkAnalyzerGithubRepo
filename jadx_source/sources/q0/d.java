package q0;

import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5187a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5188b = C0689c.a("clientType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5189c = C0689c.a("androidClientInfo");

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        j jVar = (j) ((q) obj);
        jVar.getClass();
        interfaceC0691e.c(f5188b, p.f5234f);
        interfaceC0691e.c(f5189c, jVar.f5219a);
    }
}
