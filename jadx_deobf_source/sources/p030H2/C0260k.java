package p030H2;

import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p019E2.C0164c;
import p034I2.C0349f;
import p035J.C0392O;
import p035J.C0393P;
import p042L.C0475h;
import p063Q2.C0630h;
import p138m2.C1841O;
import p150p2.AbstractC1946e;
import p150p2.C1948g;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: H2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0260k extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f507g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f508h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0260k(int i3, Object obj) {
        super(1);
        this.f507g = i3;
        this.f508h = obj;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        switch (this.f507g) {
            case 0:
                C0164c c0164c = (C0164c) obj;
                AbstractC0011i.m26e(c0164c, "it");
                break;
            case 1:
                Throwable th = (Throwable) obj;
                C0392O c0392o = (C0392O) this.f508h;
                if (th != null) {
                    c0392o.f850m.m380D(new C0393P(th));
                }
                if (c0392o.f852o.f5407g != C1948g.f5409a) {
                    ((C0475h) c0392o.f852o.m3808a()).close();
                }
                break;
            case 2:
                C1949h c1949h = C1949h.f5410a;
                ((C0349f) this.f508h).mo811m(c1949h);
                break;
            case 3:
                ((C0630h) this.f508h).m1182b();
                break;
            default:
                ((AbstractC1946e) obj).getClass();
                ((InterfaceC2199l) this.f508h).mo32j(new C1841O(null));
                break;
        }
        return C1949h.f5410a;
    }
}
