package r0;

import k.d0;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import w1.C0713a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5338a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5339b = new C0689c("startMs", d0.f(d0.e(w1.e.class, new C0713a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5340c = new C0689c("endMs", d0.f(d0.e(w1.e.class, new C0713a(2))));

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        u0.g gVar = (u0.g) obj;
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        interfaceC0691e.e(f5339b, gVar.f5458a);
        interfaceC0691e.e(f5340c, gVar.f5459b);
    }
}
