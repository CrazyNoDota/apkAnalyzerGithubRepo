package H2;

import I2.C0050f;
import J.O;
import J.P;
import m2.C0569O;
import p2.AbstractC0635e;
import p2.C0637g;
import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class k extends A2.j implements z2.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f476h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i3, Object obj) {
        super(1);
        this.f475g = i3;
        this.f476h = obj;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        switch (this.f475g) {
            case 0:
                E2.c cVar = (E2.c) obj;
                A2.i.e(cVar, "it");
                break;
            case 1:
                Throwable th = (Throwable) obj;
                O o3 = (O) this.f476h;
                if (th != null) {
                    o3.f807m.D(new P(th));
                }
                if (o3.f809o.f5167g != C0637g.f5169a) {
                    ((L.h) o3.f809o.a()).close();
                }
                break;
            case 2:
                C0638h c0638h = C0638h.f5170a;
                ((C0050f) this.f476h).m(c0638h);
                break;
            case 3:
                ((Q2.h) this.f476h).b();
                break;
            default:
                ((AbstractC0635e) obj).getClass();
                ((z2.l) this.f476h).j(new C0569O(null));
                break;
        }
        return C0638h.f5170a;
    }
}
