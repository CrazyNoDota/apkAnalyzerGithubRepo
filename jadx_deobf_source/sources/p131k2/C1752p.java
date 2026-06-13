package p131k2;

import p044L2.InterfaceC0483d;
import p044L2.InterfaceC0484e;
import p049N.C0542e;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: k2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1752p implements InterfaceC0483d {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4836f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC0483d f4837g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0542e f4838h;

    public /* synthetic */ C1752p(InterfaceC0483d interfaceC0483d, C0542e c0542e, int i3) {
        this.f4836f = i3;
        this.f4837g = interfaceC0483d;
        this.f4838h = c0542e;
    }

    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    public final Object mo384g(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) {
        switch (this.f4836f) {
            case 0:
                Object objMo384g = this.f4837g.mo384g(new C1751o(interfaceC0484e, this.f4838h, 0), interfaceC2042d);
                if (objMo384g != EnumC2064a.f5641f) {
                    break;
                }
                break;
            case 1:
                Object objMo384g2 = this.f4837g.mo384g(new C1751o(interfaceC0484e, this.f4838h, 1), interfaceC2042d);
                if (objMo384g2 != EnumC2064a.f5641f) {
                    break;
                }
                break;
            case 2:
                Object objMo384g3 = this.f4837g.mo384g(new C1751o(interfaceC0484e, this.f4838h, 2), interfaceC2042d);
                if (objMo384g3 != EnumC2064a.f5641f) {
                    break;
                }
                break;
            default:
                Object objMo384g4 = this.f4837g.mo384g(new C1751o(interfaceC0484e, this.f4838h, 3), interfaceC2042d);
                if (objMo384g4 != EnumC2064a.f5641f) {
                    break;
                }
                break;
        }
        return C1949h.f5410a;
    }
}
