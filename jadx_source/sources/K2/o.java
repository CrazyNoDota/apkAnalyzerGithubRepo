package K2;

import I2.AbstractC0045a;
import I2.AbstractC0066w;
import I2.C0058n;
import I2.S;
import I2.Y;
import N2.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0045a implements p, f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f1016i;

    public o(InterfaceC0675i interfaceC0675i, b bVar) {
        super(interfaceC0675i, true);
        this.f1016i = bVar;
    }

    @Override // I2.AbstractC0045a
    public final void U(Throwable th, boolean z3) {
        if (this.f1016i.f(th, false) || z3) {
            return;
        }
        AbstractC0066w.d(th, this.f689h);
    }

    @Override // I2.AbstractC0045a
    public final void V(Object obj) {
        this.f1016i.f(null, false);
    }

    public final void X(H2.k kVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        b bVar = this.f1016i;
        bVar.getClass();
        do {
            atomicReferenceFieldUpdater = b.f982p;
            if (atomicReferenceFieldUpdater.compareAndSet(bVar, null, kVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(bVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(bVar);
            w wVar = d.f1001q;
            if (obj != wVar) {
                if (obj == d.f1002r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            w wVar2 = d.f1002r;
            while (!atomicReferenceFieldUpdater.compareAndSet(bVar, wVar, wVar2)) {
                if (atomicReferenceFieldUpdater.get(bVar) != wVar) {
                    break;
                }
            }
            kVar.j(bVar.m());
            return;
        }
    }

    @Override // I2.a0, I2.Q
    public final void a(CancellationException cancellationException) {
        Object objE = E();
        if (objE instanceof C0058n) {
            return;
        }
        if ((objE instanceof Y) && ((Y) objE).d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new S(v(), null, this);
        }
        t(cancellationException);
    }

    @Override // K2.r
    public final Object i(Object obj) {
        return this.f1016i.i(obj);
    }

    @Override // K2.r
    public final Object l(Object obj, InterfaceC0670d interfaceC0670d) {
        return this.f1016i.l(obj, interfaceC0670d);
    }

    @Override // I2.a0
    public final void t(CancellationException cancellationException) {
        this.f1016i.f(cancellationException, true);
        s(cancellationException);
    }
}
