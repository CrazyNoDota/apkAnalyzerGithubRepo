package p048M2;

import p041K2.C0463o;
import p041K2.InterfaceC0464p;
import p044L2.InterfaceC0484e;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: M2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0535r implements InterfaceC0484e {

    /* JADX INFO: renamed from: f */
    public final InterfaceC0464p f1252f;

    public C0535r(InterfaceC0464p interfaceC0464p) {
        this.f1252f = interfaceC0464p;
    }

    @Override // p044L2.InterfaceC0484e
    /* JADX INFO: renamed from: b */
    public final Object mo903b(Object obj, InterfaceC2042d interfaceC2042d) {
        Object objMo943l = ((C0463o) this.f1252f).f1062i.mo943l(obj, interfaceC2042d);
        return objMo943l == EnumC2064a.f5641f ? objMo943l : C1949h.f5410a;
    }
}
