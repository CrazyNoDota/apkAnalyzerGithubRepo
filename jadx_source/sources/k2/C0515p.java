package k2;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: k2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0515p implements L2.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L2.d f4622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ N.e f4623h;

    public /* synthetic */ C0515p(L2.d dVar, N.e eVar, int i3) {
        this.f4621f = i3;
        this.f4622g = dVar;
        this.f4623h = eVar;
    }

    @Override // L2.d
    public final Object g(L2.e eVar, InterfaceC0670d interfaceC0670d) {
        switch (this.f4621f) {
            case 0:
                Object objG = this.f4622g.g(new C0514o(eVar, this.f4623h, 0), interfaceC0670d);
                if (objG != EnumC0678a.f5389f) {
                    break;
                }
                break;
            case 1:
                Object objG2 = this.f4622g.g(new C0514o(eVar, this.f4623h, 1), interfaceC0670d);
                if (objG2 != EnumC0678a.f5389f) {
                    break;
                }
                break;
            case 2:
                Object objG3 = this.f4622g.g(new C0514o(eVar, this.f4623h, 2), interfaceC0670d);
                if (objG3 != EnumC0678a.f5389f) {
                    break;
                }
                break;
            default:
                Object objG4 = this.f4622g.g(new C0514o(eVar, this.f4623h, 3), interfaceC0670d);
                if (objG4 != EnumC0678a.f5389f) {
                    break;
                }
                break;
        }
        return C0638h.f5170a;
    }
}
