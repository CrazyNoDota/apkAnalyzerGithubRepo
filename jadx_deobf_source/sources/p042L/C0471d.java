package p042L;

import p003A2.AbstractC0012j;
import p013D0.C0136g;
import p024G0.C0214f;
import p067R2.C0691l;
import p070S2.AbstractC0714b;
import p150p2.C1949h;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: L.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0471d extends AbstractC0012j implements InterfaceC2188a {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f1073g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0472e f1074h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0471d(C0472e c0472e, int i3) {
        super(0);
        this.f1073g = i3;
        this.f1074h = c0472e;
    }

    @Override // p184z2.InterfaceC2188a
    /* JADX INFO: renamed from: a */
    public final Object mo901a() {
        switch (this.f1073g) {
            case 0:
                C0472e c0472e = this.f1074h;
                C0691l c0691l = (C0691l) c0472e.f1079c.mo901a();
                if (AbstractC0714b.m1338a(c0691l) != -1) {
                    return C0214f.m613k(c0691l.f1662f.m1288n(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + c0472e.f1079c + ", instead got " + c0691l).toString());
            default:
                C0136g c0136g = C0472e.f1076f;
                C0472e c0472e2 = this.f1074h;
                synchronized (c0136g) {
                    C0472e.f1075e.remove(((C0691l) c0472e2.f1080d.m3808a()).f1662f.m1288n());
                }
                return C1949h.f5410a;
        }
    }
}
