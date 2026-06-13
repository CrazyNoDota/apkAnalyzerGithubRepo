package r0;

import k.d0;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import w1.C0713a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f5335a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0689c f5336b = new C0689c("currentCacheSizeBytes", d0.f(d0.e(w1.e.class, new C0713a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0689c f5337c = new C0689c("maxCacheSizeBytes", d0.f(d0.e(w1.e.class, new C0713a(2))));

    @Override // t1.InterfaceC0687a
    public final void a(Object obj, Object obj2) {
        u0.f fVar = (u0.f) obj;
        InterfaceC0691e interfaceC0691e = (InterfaceC0691e) obj2;
        interfaceC0691e.e(f5336b, fVar.f5456a);
        interfaceC0691e.e(f5337c, fVar.f5457b);
    }
}
