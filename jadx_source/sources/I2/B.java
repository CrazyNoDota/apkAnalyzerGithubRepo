package I2;

import N2.AbstractC0095a;
import java.util.concurrent.CancellationException;
import p2.AbstractC0635e;
import p2.C0638h;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public abstract class B extends P2.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f655h;

    public B(int i3) {
        super(0L, P2.k.f1381g);
        this.f655h = i3;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract InterfaceC0670d c();

    public Throwable d(Object obj) {
        C0058n c0058n = obj instanceof C0058n ? (C0058n) obj : null;
        if (c0058n != null) {
            return c0058n.f714a;
        }
        return null;
    }

    public final void i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            M0.a.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        A2.i.b(th);
        AbstractC0066w.d(new C0065v("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().h());
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        Object objL = C0638h.f5170a;
        P2.i iVar = this.f1373g;
        try {
            InterfaceC0670d interfaceC0670dC = c();
            A2.i.c(interfaceC0670dC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            N2.h hVar = (N2.h) interfaceC0670dC;
            t2.b bVar = hVar.f1247j;
            Object obj = hVar.f1249l;
            InterfaceC0675i interfaceC0675iH = bVar.h();
            Object objM = AbstractC0095a.m(interfaceC0675iH, obj);
            k0 k0VarM = objM != AbstractC0095a.f1237f ? AbstractC0066w.m(bVar, interfaceC0675iH, objM) : null;
            try {
                InterfaceC0675i interfaceC0675iH2 = bVar.h();
                Object objJ = j();
                Throwable thD = d(objJ);
                Q q3 = (thD == null && AbstractC0066w.f(this.f655h)) ? (Q) interfaceC0675iH2.n(C0063t.f725g) : null;
                if (q3 != null && !q3.b()) {
                    CancellationException cancellationExceptionA = ((a0) q3).A();
                    b(objJ, cancellationExceptionA);
                    bVar.m(T2.a.l(cancellationExceptionA));
                } else if (thD != null) {
                    bVar.m(T2.a.l(thD));
                } else {
                    bVar.m(e(objJ));
                }
                if (k0VarM == null || k0VarM.X()) {
                    AbstractC0095a.g(interfaceC0675iH, objM);
                }
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objL = T2.a.l(th);
                }
                i(null, AbstractC0635e.a(objL));
            } catch (Throwable th2) {
                if (k0VarM == null || k0VarM.X()) {
                    AbstractC0095a.g(interfaceC0675iH, objM);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objL = T2.a.l(th4);
            }
            i(th3, AbstractC0635e.a(objL));
        }
    }

    public Object e(Object obj) {
        return obj;
    }
}
