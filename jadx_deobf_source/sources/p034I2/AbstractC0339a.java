package p034I2;

import p003A2.AbstractC0022t;
import p028H0.C0248b;
import p045M.AbstractC0509j;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p074T2.AbstractC0776a;
import p150p2.AbstractC1946e;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p164t2.AbstractC2081b;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: I2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0339a extends C0340a0 implements InterfaceC2042d, InterfaceC0372u {

    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i f730h;

    public AbstractC0339a(InterfaceC2047i interfaceC2047i, boolean z3) {
        super(z3);
        m819H((InterfaceC0330Q) interfaceC2047i.mo832n(C0371t.f767g));
        this.f730h = interfaceC2047i.mo830d(this);
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: G */
    public final void mo804G(C0248b c0248b) {
        AbstractC0374w.m872d(c0248b, this.f730h);
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: O */
    public final void mo805O(Object obj) {
        if (!(obj instanceof C0365n)) {
            mo807V(obj);
        } else {
            C0365n c0365n = (C0365n) obj;
            mo806U(c0365n.f756a, C0365n.f755b.get(c0365n) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W */
    public final void m808W(int i3, AbstractC0339a abstractC0339a, InterfaceC2203p interfaceC2203p) {
        int iM989b = AbstractC0509j.m989b(i3);
        if (iM989b == 0) {
            AbstractC0511a.m1016G(interfaceC2203p, abstractC0339a, this);
            return;
        }
        if (iM989b != 1) {
            if (iM989b == 2) {
                AbstractC0511a.m1036u(((AbstractC2081b) interfaceC2203p).mo885c(abstractC0339a, this)).mo811m(C1949h.f5410a);
                return;
            }
            if (iM989b != 3) {
                throw new C0248b();
            }
            try {
                InterfaceC2047i interfaceC2047i = this.f730h;
                Object objM1092m = AbstractC0553a.m1092m(interfaceC2047i, null);
                try {
                    AbstractC0022t.m35a(2, interfaceC2203p);
                    Object objMo664i = interfaceC2203p.mo664i(abstractC0339a, this);
                    if (objMo664i != EnumC2064a.f5641f) {
                        mo811m(objMo664i);
                    }
                } finally {
                    AbstractC0553a.m1086g(interfaceC2047i, objM1092m);
                }
            } catch (Throwable th) {
                mo811m(AbstractC0776a.m1445l(th));
            }
        }
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        return this.f730h;
    }

    @Override // p034I2.InterfaceC0372u
    /* JADX INFO: renamed from: j */
    public final InterfaceC2047i mo810j() {
        return this.f730h;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        Throwable thM3807a = AbstractC1946e.m3807a(obj);
        if (thM3807a != null) {
            obj = new C0365n(thM3807a, false);
        }
        Object objM823L = m823L(obj);
        if (objM823L == AbstractC0374w.f771d) {
            return;
        }
        mo770r(objM823L);
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: v */
    public final String mo812v() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    /* JADX INFO: renamed from: V */
    public void mo807V(Object obj) {
    }

    /* JADX INFO: renamed from: U */
    public void mo806U(Throwable th, boolean z3) {
    }
}
