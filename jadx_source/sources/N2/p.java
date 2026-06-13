package N2;

import I2.AbstractC0066w;
import p2.C0638h;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class p extends A2.j implements z2.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z2.l f1267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0675i f1269i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(z2.l lVar, Object obj, InterfaceC0675i interfaceC0675i) {
        super(1);
        this.f1267g = lVar;
        this.f1268h = obj;
        this.f1269i = interfaceC0675i;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        H0.b bVarA = AbstractC0095a.a(this.f1267g, this.f1268h, null);
        if (bVarA != null) {
            AbstractC0066w.d(bVarA, this.f1269i);
        }
        return C0638h.f5170a;
    }
}
