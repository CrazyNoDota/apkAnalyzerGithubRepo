package p156r0;

import p128k.AbstractC1664d0;
import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p166u0.C2099e;
import p173w1.C2119a;
import p173w1.InterfaceC2123e;

/* JADX INFO: renamed from: r0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2027d implements InterfaceC2076d {

    /* JADX INFO: renamed from: a */
    public static final C2027d f5581a = new C2027d();

    /* JADX INFO: renamed from: b */
    public static final C2075c f5582b = new C2075c("logSource", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(1))));

    /* JADX INFO: renamed from: c */
    public static final C2075c f5583c = new C2075c("logEventDropped", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(2))));

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        C2099e c2099e = (C2099e) obj;
        InterfaceC2077e interfaceC2077e = (InterfaceC2077e) obj2;
        interfaceC2077e.mo3916c(f5582b, c2099e.f5709a);
        interfaceC2077e.mo3916c(f5583c, c2099e.f5710b);
    }
}
