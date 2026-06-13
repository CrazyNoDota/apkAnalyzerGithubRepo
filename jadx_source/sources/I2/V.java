package I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class V extends N2.k implements D, M, z2.l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a0 f676i;

    @Override // I2.M
    public final boolean b() {
        return true;
    }

    @Override // I2.D
    public final void c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        a0 a0VarN = n();
        while (true) {
            Object objE = a0VarN.E();
            if (objE instanceof V) {
                if (objE != this) {
                    return;
                }
                F f2 = AbstractC0066w.f733i;
                do {
                    atomicReferenceFieldUpdater2 = a0.f690f;
                    if (atomicReferenceFieldUpdater2.compareAndSet(a0VarN, objE, f2)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(a0VarN) == objE);
            } else {
                if (!(objE instanceof M) || ((M) objE).f() == null) {
                    return;
                }
                while (true) {
                    Object objK = k();
                    if (objK instanceof N2.r) {
                        N2.k kVar = ((N2.r) objK).f1270a;
                        return;
                    }
                    if (objK == this) {
                        return;
                    }
                    A2.i.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    N2.k kVar2 = (N2.k) objK;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = N2.k.f1257h;
                    N2.r rVar = (N2.r) atomicReferenceFieldUpdater3.get(kVar2);
                    if (rVar == null) {
                        rVar = new N2.r(kVar2);
                        atomicReferenceFieldUpdater3.lazySet(kVar2, rVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = N2.k.f1255f;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objK, rVar)) {
                            kVar2.g();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objK);
                }
            }
        }
    }

    @Override // I2.M
    public final b0 f() {
        return null;
    }

    public Q getParent() {
        return n();
    }

    public final a0 n() {
        a0 a0Var = this.f676i;
        if (a0Var != null) {
            return a0Var;
        }
        A2.i.g("job");
        throw null;
    }

    public abstract void o(Throwable th);

    @Override // N2.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0066w.b(this) + "[job@" + AbstractC0066w.b(n()) + ']';
    }
}
