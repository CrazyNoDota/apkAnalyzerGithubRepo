package p035J;

import p003A2.C0019q;
import p044L2.InterfaceC0484e;
import p048M2.C0518a;
import p066R1.C0666m;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: J.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0430y implements InterfaceC0484e {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f965f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f966g;

    public /* synthetic */ C0430y(int i3, Object obj) {
        this.f965f = i3;
        this.f966g = obj;
    }

    @Override // p044L2.InterfaceC0484e
    /* JADX INFO: renamed from: b */
    public final Object mo903b(Object obj, InterfaceC2042d interfaceC2042d) {
        Object objM889d;
        switch (this.f965f) {
            case 0:
                C0392O c0392o = (C0392O) this.f966g;
                boolean z3 = c0392o.f850m.m389l() instanceof C0393P;
                C1949h c1949h = C1949h.f5410a;
                return (z3 || (objM889d = C0392O.m889d(c0392o, true, interfaceC2042d)) != EnumC2064a.f5641f) ? c1949h : objM889d;
            case 1:
                ((C0019q) this.f966g).f22f = obj;
                throw new C0518a(this);
            default:
                ((C0666m) this.f966g).accept(obj);
                return C1949h.f5410a;
        }
    }
}
