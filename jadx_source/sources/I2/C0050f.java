package I2;

import N2.AbstractC0095a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.AbstractC0635e;
import q2.C0643b;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: renamed from: I2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0050f extends B implements InterfaceC0049e, t2.c, m0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f697k = AtomicIntegerFieldUpdater.newUpdater(C0050f.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f698l = AtomicReferenceFieldUpdater.newUpdater(C0050f.class, Object.class, "_state");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f699m = AtomicReferenceFieldUpdater.newUpdater(C0050f.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0670d f700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0675i f701j;

    public C0050f(int i3, InterfaceC0670d interfaceC0670d) {
        super(i3);
        this.f700i = interfaceC0670d;
        this.f701j = interfaceC0670d.h();
        this._decisionAndIndex = 536870911;
        this._state = C0046b.f692f;
    }

    public static Object D(d0 d0Var, Object obj, int i3, z2.l lVar) {
        if ((obj instanceof C0058n) || !AbstractC0066w.f(i3)) {
            return obj;
        }
        if (lVar != null || (d0Var instanceof E)) {
            return new C0057m(obj, d0Var instanceof E ? (E) d0Var : null, lVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void z(d0 d0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + d0Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        InterfaceC0670d interfaceC0670d = this.f700i;
        Throwable th = null;
        N2.h hVar = interfaceC0670d instanceof N2.h ? (N2.h) interfaceC0670d : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.h.f1245m;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                N2.w wVar = AbstractC0095a.f1236d;
                if (obj == wVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, wVar, this)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != wVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            r();
            q(th);
        }
    }

    public final void C(Object obj, int i3, z2.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f698l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d0) {
                Object objD = D((d0) obj2, obj, i3, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!y()) {
                    r();
                }
                s(i3);
                return;
            }
            if (obj2 instanceof C0051g) {
                C0051g c0051g = (C0051g) obj2;
                c0051g.getClass();
                if (C0051g.f702c.compareAndSet(c0051g, 0, 1)) {
                    if (lVar != null) {
                        n(lVar, c0051g.f714a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // I2.m0
    public final void a(N2.u uVar, int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f697k;
            i4 = atomicIntegerFieldUpdater.get(this);
            if ((i4 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, ((i4 >> 29) << 29) + i3));
        x(uVar);
    }

    @Override // I2.B
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f698l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0058n) {
                return;
            }
            if (!(obj2 instanceof C0057m)) {
                C0057m c0057m = new C0057m(obj2, (E) null, (z2.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0057m)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C0057m c0057m2 = (C0057m) obj2;
            if (c0057m2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0057m c0057mA = C0057m.a(c0057m2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0057mA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            E e = c0057m2.f710b;
            if (e != null) {
                l(e, cancellationException);
            }
            z2.l lVar = c0057m2.f711c;
            if (lVar != null) {
                n(lVar, cancellationException);
                return;
            }
            return;
        }
    }

    @Override // I2.B
    public final InterfaceC0670d c() {
        return this.f700i;
    }

    @Override // I2.B
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // I2.B
    public final Object e(Object obj) {
        return obj instanceof C0057m ? ((C0057m) obj).f709a : obj;
    }

    @Override // I2.InterfaceC0049e
    public final void f(Object obj, z2.l lVar) {
        C(obj, this.f655h, lVar);
    }

    @Override // t2.c
    public final t2.c g() {
        InterfaceC0670d interfaceC0670d = this.f700i;
        if (interfaceC0670d instanceof t2.c) {
            return (t2.c) interfaceC0670d;
        }
        return null;
    }

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        return this.f701j;
    }

    @Override // I2.B
    public final Object j() {
        return f698l.get(this);
    }

    @Override // I2.InterfaceC0049e
    public final N2.w k(Object obj, z2.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f698l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof d0;
            N2.w wVar = AbstractC0066w.f726a;
            if (!z3) {
                boolean z4 = obj2 instanceof C0057m;
                return null;
            }
            Object objD = D((d0) obj2, obj, this.f655h, lVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (y()) {
                return wVar;
            }
            r();
            return wVar;
        }
    }

    public final void l(E e, Throwable th) {
        try {
            e.b(th);
        } catch (Throwable th2) {
            AbstractC0066w.d(new H0.b("Exception in invokeOnCancellation handler for " + this, th2), this.f701j);
        }
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        Throwable thA = AbstractC0635e.a(obj);
        if (thA != null) {
            obj = new C0058n(thA, false);
        }
        C(obj, this.f655h, null);
    }

    public final void n(z2.l lVar, Throwable th) {
        try {
            lVar.j(th);
        } catch (Throwable th2) {
            AbstractC0066w.d(new H0.b("Exception in resume onCancellation handler for " + this, th2), this.f701j);
        }
    }

    @Override // I2.InterfaceC0049e
    public final void o(Object obj) {
        s(this.f655h);
    }

    public final void p(N2.u uVar, Throwable th) {
        InterfaceC0675i interfaceC0675i = this.f701j;
        int i3 = f697k.get(this) & 536870911;
        if (i3 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            uVar.g(i3, interfaceC0675i);
        } catch (Throwable th2) {
            AbstractC0066w.d(new H0.b("Exception in invokeOnCancellation handler for " + this, th2), interfaceC0675i);
        }
    }

    public final void q(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f698l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof d0) {
                C0051g c0051g = new C0051g(this, th, (obj instanceof E) || (obj instanceof N2.u));
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0051g)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                d0 d0Var = (d0) obj;
                if (d0Var instanceof E) {
                    l((E) obj, th);
                } else if (d0Var instanceof N2.u) {
                    p((N2.u) obj, th);
                }
                if (!y()) {
                    r();
                }
                s(this.f655h);
                return;
            }
            return;
        }
    }

    public final void r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f699m;
        D d3 = (D) atomicReferenceFieldUpdater.get(this);
        if (d3 == null) {
            return;
        }
        d3.c();
        atomicReferenceFieldUpdater.set(this, c0.f695f);
    }

    public final void s(int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f697k;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z3 = i3 == 4;
                InterfaceC0670d interfaceC0670d = this.f700i;
                if (z3 || !(interfaceC0670d instanceof N2.h) || AbstractC0066w.f(i3) != AbstractC0066w.f(this.f655h)) {
                    AbstractC0066w.i(this, interfaceC0670d, z3);
                    return;
                }
                AbstractC0062s abstractC0062s = ((N2.h) interfaceC0670d).f1246i;
                InterfaceC0675i interfaceC0675iH = ((N2.h) interfaceC0670d).f1247j.h();
                if (abstractC0062s.h()) {
                    abstractC0062s.g(interfaceC0675iH, this);
                    return;
                }
                I iA = i0.a();
                if (iA.f664h < 4294967296L) {
                    iA.k(true);
                    try {
                        AbstractC0066w.i(this, interfaceC0670d, true);
                        do {
                        } while (iA.m());
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return;
                }
                C0643b c0643b = iA.f666j;
                if (c0643b == null) {
                    c0643b = new C0643b();
                    iA.f666j = c0643b;
                }
                c0643b.addLast(this);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1073741824 + (536870911 & i4)));
    }

    public Throwable t(a0 a0Var) {
        return a0Var.A();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(AbstractC0066w.k(this.f700i));
        sb.append("){");
        Object obj = f698l.get(this);
        sb.append(obj instanceof d0 ? "Active" : obj instanceof C0051g ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC0066w.b(this));
        return sb.toString();
    }

    public final Object u() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        boolean zY = y();
        do {
            atomicIntegerFieldUpdater = f697k;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zY) {
                    B();
                }
                Object obj = f698l.get(this);
                if (obj instanceof C0058n) {
                    throw ((C0058n) obj).f714a;
                }
                if (AbstractC0066w.f(this.f655h)) {
                    Q q3 = (Q) this.f701j.n(C0063t.f725g);
                    if (q3 != null && !q3.b()) {
                        CancellationException cancellationExceptionA = ((a0) q3).A();
                        b(obj, cancellationExceptionA);
                        throw cancellationExceptionA;
                    }
                }
                return e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 536870912 + (536870911 & i3)));
        if (((D) f699m.get(this)) == null) {
            w();
        }
        if (zY) {
            B();
        }
        return EnumC0678a.f5389f;
    }

    public final void v() {
        D dW = w();
        if (dW == null || (f698l.get(this) instanceof d0)) {
            return;
        }
        dW.c();
        f699m.set(this, c0.f695f);
    }

    public final D w() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Q q3 = (Q) this.f701j.n(C0063t.f725g);
        if (q3 == null) {
            return null;
        }
        D dE = AbstractC0066w.e(q3, true, new C0052h(this), 2);
        do {
            atomicReferenceFieldUpdater = f699m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, dE)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return dE;
    }

    public final void x(d0 d0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f698l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0046b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, d0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof E ? true : obj instanceof N2.u) {
                z(d0Var, obj);
                throw null;
            }
            if (obj instanceof C0058n) {
                C0058n c0058n = (C0058n) obj;
                c0058n.getClass();
                if (!C0058n.f713b.compareAndSet(c0058n, 0, 1)) {
                    z(d0Var, obj);
                    throw null;
                }
                if (obj instanceof C0051g) {
                    if (!(obj instanceof C0058n)) {
                        c0058n = null;
                    }
                    Throwable th = c0058n != null ? c0058n.f714a : null;
                    if (d0Var instanceof E) {
                        l((E) d0Var, th);
                        return;
                    } else {
                        A2.i.c(d0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        p((N2.u) d0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0057m)) {
                if (d0Var instanceof N2.u) {
                    return;
                }
                A2.i.c(d0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0057m c0057m = new C0057m(obj, (E) d0Var, (z2.l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0057m)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0057m c0057m2 = (C0057m) obj;
            if (c0057m2.f710b != null) {
                z(d0Var, obj);
                throw null;
            }
            if (d0Var instanceof N2.u) {
                return;
            }
            A2.i.c(d0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            E e = (E) d0Var;
            Throwable th2 = c0057m2.e;
            if (th2 != null) {
                l(e, th2);
                return;
            }
            C0057m c0057mA = C0057m.a(c0057m2, e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0057mA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    public final boolean y() {
        if (this.f655h == 2) {
            InterfaceC0670d interfaceC0670d = this.f700i;
            A2.i.c(interfaceC0670d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (N2.h.f1245m.get((N2.h) interfaceC0670d) != null) {
                return true;
            }
        }
        return false;
    }
}
