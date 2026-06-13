package M2;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class r implements L2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K2.p f1202f;

    public r(K2.p pVar) {
        this.f1202f = pVar;
    }

    @Override // L2.e
    public final Object b(Object obj, InterfaceC0670d interfaceC0670d) {
        Object objL = ((K2.o) this.f1202f).f1016i.l(obj, interfaceC0670d);
        return objL == EnumC0678a.f5389f ? objL : C0638h.f5170a;
    }
}
