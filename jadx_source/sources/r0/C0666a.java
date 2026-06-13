package r0;

import k.d0;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import w1.C0713a;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0666a implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0666a f5322a = new C0666a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5323b = new C0689c("window", d0.f(d0.e(w1.e.class, new C0713a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5324c = new C0689c("logSourceMetrics", d0.f(d0.e(w1.e.class, new C0713a(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0689c f5325d = new C0689c("globalMetrics", d0.f(d0.e(w1.e.class, new C0713a(3))));
    public static final C0689c e = new C0689c("appNamespace", d0.f(d0.e(w1.e.class, new C0713a(4))));

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        u0.a aVar = (u0.a) obj;
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        interfaceC0691e.c(f5323b, aVar.f5437a);
        interfaceC0691e.c(f5324c, aVar.f5438b);
        interfaceC0691e.c(f5325d, aVar.f5439c);
        interfaceC0691e.c(e, aVar.f5440d);
    }
}
