package L;

import R2.l;
import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class d extends A2.j implements z2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f1028h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i3) {
        super(0);
        this.f1027g = i3;
        this.f1028h = eVar;
    }

    @Override // z2.a
    public final Object a() {
        switch (this.f1027g) {
            case 0:
                e eVar = this.f1028h;
                l lVar = (l) eVar.f1032c.a();
                if (S2.b.a(lVar) != -1) {
                    return G0.f.k(lVar.f1594f.n(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + eVar.f1032c + ", instead got " + lVar).toString());
            default:
                D0.g gVar = e.f1029f;
                e eVar2 = this.f1028h;
                synchronized (gVar) {
                    e.e.remove(((l) eVar2.f1033d.a()).f1594f.n());
                }
                return C0638h.f5170a;
        }
    }
}
