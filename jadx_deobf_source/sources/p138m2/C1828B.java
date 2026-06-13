package p138m2;

import p003A2.AbstractC0012j;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p150p2.AbstractC1946e;
import p150p2.C1949h;
import p183z1.C2186g;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: m2.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1828B extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5111g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2186g f5112h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1828B(C2186g c2186g, int i3) {
        super(1);
        this.f5111g = i3;
        this.f5112h = c2186g;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        switch (this.f5111g) {
            case 0:
                ((AbstractC1946e) obj).getClass();
                Throwable thM3807a = AbstractC1946e.m3807a(null);
                C2186g c2186g = this.f5112h;
                if (thM3807a != null) {
                    c2186g.mo747f(AbstractC0776a.m1428X(thM3807a));
                } else {
                    c2186g.mo747f(AbstractC0511a.m1037v(null));
                }
                break;
            default:
                ((AbstractC1946e) obj).getClass();
                Throwable thM3807a2 = AbstractC1946e.m3807a(null);
                C2186g c2186g2 = this.f5112h;
                if (thM3807a2 != null) {
                    c2186g2.mo747f(AbstractC0776a.m1428X(thM3807a2));
                } else {
                    c2186g2.mo747f(AbstractC0511a.m1037v(null));
                }
                break;
        }
        return C1949h.f5410a;
    }
}
