package r0;

import k.d0;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import w1.C0713a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5328a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5329b = new C0689c("eventsDroppedCount", d0.f(d0.e(w1.e.class, new C0713a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5330c = new C0689c("reason", d0.f(d0.e(w1.e.class, new C0713a(3))));

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        u0.d dVar = (u0.d) obj;
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        interfaceC0691e.e(f5329b, dVar.f5451a);
        interfaceC0691e.c(f5330c, dVar.f5452b);
    }
}
