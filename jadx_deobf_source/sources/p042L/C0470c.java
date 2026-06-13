package p042L;

import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p024G0.C0214f;
import p035J.C0401Y;
import p067R2.AbstractC0685f;
import p067R2.C0691l;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: L.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0470c extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: g */
    public static final C0470c f1072g = new C0470c(2);

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        C0691l c0691l = (C0691l) obj;
        AbstractC0011i.m26e(c0691l, "path");
        AbstractC0011i.m26e((AbstractC0685f) obj2, "<anonymous parameter 1>");
        return new C0401Y(C0214f.m613k(c0691l.f1662f.m1288n(), true).f1662f.m1288n());
    }
}
