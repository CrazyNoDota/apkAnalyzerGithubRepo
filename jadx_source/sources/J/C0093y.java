package J;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0093y implements L2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f923g;

    public /* synthetic */ C0093y(int i3, Object obj) {
        this.f922f = i3;
        this.f923g = obj;
    }

    @Override // L2.e
    public final Object b(Object obj, InterfaceC0670d interfaceC0670d) {
        Object objD;
        switch (this.f922f) {
            case 0:
                O o3 = (O) this.f923g;
                boolean z3 = o3.f807m.l() instanceof P;
                C0638h c0638h = C0638h.f5170a;
                return (z3 || (objD = O.d(o3, true, interfaceC0670d)) != EnumC0678a.f5389f) ? c0638h : objD;
            case 1:
                ((A2.q) this.f923g).f22f = obj;
                throw new M2.a(this);
            default:
                ((R1.m) this.f923g).accept(obj);
                return C0638h.f5170a;
        }
    }
}
