package I2;

import N2.AbstractC0095a;
import p2.AbstractC0635e;
import p2.C0638h;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: renamed from: I2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0045a extends a0 implements InterfaceC0670d, InterfaceC0064u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0675i f689h;

    public AbstractC0045a(InterfaceC0675i interfaceC0675i, boolean z3) {
        super(z3);
        H((Q) interfaceC0675i.n(C0063t.f725g));
        this.f689h = interfaceC0675i.d(this);
    }

    @Override // I2.a0
    public final void G(H0.b bVar) {
        AbstractC0066w.d(bVar, this.f689h);
    }

    @Override // I2.a0
    public final void O(Object obj) {
        if (!(obj instanceof C0058n)) {
            V(obj);
        } else {
            C0058n c0058n = (C0058n) obj;
            U(c0058n.f714a, C0058n.f713b.get(c0058n) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(int i3, AbstractC0045a abstractC0045a, z2.p pVar) {
        int iB = M.j.b(i3);
        if (iB == 0) {
            M0.a.G(pVar, abstractC0045a, this);
            return;
        }
        if (iB != 1) {
            if (iB == 2) {
                M0.a.u(((t2.b) pVar).c(abstractC0045a, this)).m(C0638h.f5170a);
                return;
            }
            if (iB != 3) {
                throw new H0.b();
            }
            try {
                InterfaceC0675i interfaceC0675i = this.f689h;
                Object objM = AbstractC0095a.m(interfaceC0675i, null);
                try {
                    A2.t.a(2, pVar);
                    Object objI = pVar.i(abstractC0045a, this);
                    if (objI != EnumC0678a.f5389f) {
                        m(objI);
                    }
                } finally {
                    AbstractC0095a.g(interfaceC0675i, objM);
                }
            } catch (Throwable th) {
                m(T2.a.l(th));
            }
        }
    }

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        return this.f689h;
    }

    @Override // I2.InterfaceC0064u
    public final InterfaceC0675i j() {
        return this.f689h;
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        Throwable thA = AbstractC0635e.a(obj);
        if (thA != null) {
            obj = new C0058n(thA, false);
        }
        Object objL = L(obj);
        if (objL == AbstractC0066w.f729d) {
            return;
        }
        r(objL);
    }

    @Override // I2.a0
    public final String v() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void V(Object obj) {
    }

    public void U(Throwable th, boolean z3) {
    }
}
