package m2;

import p2.AbstractC0635e;
import p2.C0638h;

/* JADX INFO: renamed from: m2.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0556B extends A2.j implements z2.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z1.g f4881h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0556B(z1.g gVar, int i3) {
        super(1);
        this.f4880g = i3;
        this.f4881h = gVar;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        switch (this.f4880g) {
            case 0:
                ((AbstractC0635e) obj).getClass();
                Throwable thA = AbstractC0635e.a(null);
                z1.g gVar = this.f4881h;
                if (thA != null) {
                    gVar.f(T2.a.X(thA));
                } else {
                    gVar.f(M0.a.v(null));
                }
                break;
            default:
                ((AbstractC0635e) obj).getClass();
                Throwable thA2 = AbstractC0635e.a(null);
                z1.g gVar2 = this.f4881h;
                if (thA2 != null) {
                    gVar2.f(T2.a.X(thA2));
                } else {
                    gVar2.f(M0.a.v(null));
                }
                break;
        }
        return C0638h.f5170a;
    }
}
