package Q2;

import I2.C0050f;
import I2.InterfaceC0049e;
import I2.m0;
import N2.u;
import N2.w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import r2.InterfaceC0675i;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0049e, m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0050f f1403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f1404g;

    public c(d dVar, C0050f c0050f) {
        this.f1404g = dVar;
        this.f1403f = c0050f;
    }

    @Override // I2.m0
    public final void a(u uVar, int i3) {
        this.f1403f.a(uVar, i3);
    }

    @Override // I2.InterfaceC0049e
    public final void f(Object obj, l lVar) {
        C0638h c0638h = C0638h.f5170a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f1405g;
        d dVar = this.f1404g;
        atomicReferenceFieldUpdater.set(dVar, null);
        this.f1403f.f(c0638h, new b(dVar, 0, this));
    }

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        return this.f1403f.f701j;
    }

    @Override // I2.InterfaceC0049e
    public final w k(Object obj, l lVar) {
        d dVar = this.f1404g;
        b bVar = new b(dVar, 1, this);
        w wVarK = this.f1403f.k((C0638h) obj, bVar);
        if (wVarK != null) {
            d.f1405g.set(dVar, null);
        }
        return wVarK;
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        this.f1403f.m(obj);
    }

    @Override // I2.InterfaceC0049e
    public final void o(Object obj) {
        this.f1403f.o(obj);
    }
}
