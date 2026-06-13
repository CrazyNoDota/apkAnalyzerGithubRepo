package I2;

import N2.AbstractC0095a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p2.AbstractC0635e;
import r2.C0671e;
import r2.C0676j;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: renamed from: I2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0066w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N2.w f726a = new N2.w("RESUME_TOKEN");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N2.w f727b = new N2.w("CLOSED_EMPTY");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N2.w f728c = new N2.w("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N2.w f729d = new N2.w("COMPLETING_WAITING_CHILDREN");
    public static final N2.w e = new N2.w("COMPLETING_RETRY");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N2.w f730f = new N2.w("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N2.w f731g = new N2.w("SEALED");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f732h = new F(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F f733i = new F(true);

    public static final InterfaceC0675i a(InterfaceC0675i interfaceC0675i, InterfaceC0675i interfaceC0675i2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        C0060p c0060p = C0060p.f718i;
        boolean zBooleanValue = ((Boolean) interfaceC0675i.e(bool, c0060p)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC0675i2.e(bool, c0060p)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC0675i.d(interfaceC0675i2);
        }
        C0676j c0676j = C0676j.f5373f;
        InterfaceC0675i interfaceC0675i3 = (InterfaceC0675i) interfaceC0675i.e(c0676j, new C0060p(2, 2));
        Object objE = interfaceC0675i2;
        if (zBooleanValue2) {
            objE = interfaceC0675i2.e(c0676j, C0060p.f717h);
        }
        return interfaceC0675i3.d((InterfaceC0675i) objE);
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0050f c(InterfaceC0670d interfaceC0670d) {
        C0050f c0050f;
        C0050f c0050f2;
        if (!(interfaceC0670d instanceof N2.h)) {
            return new C0050f(1, interfaceC0670d);
        }
        N2.h hVar = (N2.h) interfaceC0670d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.h.f1245m;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            N2.w wVar = AbstractC0095a.f1236d;
            c0050f = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, wVar);
                c0050f2 = null;
                break;
            }
            if (obj instanceof C0050f) {
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, wVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                        break;
                    }
                }
                c0050f2 = (C0050f) obj;
                break loop0;
            }
            if (obj != wVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0050f2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0050f.f698l;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0050f2);
            if (!(obj2 instanceof C0057m) || ((C0057m) obj2).f712d == null) {
                C0050f.f697k.set(c0050f2, 536870911);
                atomicReferenceFieldUpdater2.set(c0050f2, C0046b.f692f);
                c0050f = c0050f2;
            } else {
                c0050f2.r();
            }
            if (c0050f != null) {
                return c0050f;
            }
        }
        return new C0050f(2, interfaceC0670d);
    }

    public static final void d(Throwable th, InterfaceC0675i interfaceC0675i) {
        try {
            J2.b bVar = (J2.b) interfaceC0675i.n(C0063t.f724f);
            if (bVar != null) {
                bVar.g(th, interfaceC0675i);
            } else {
                AbstractC0095a.d(th, interfaceC0675i);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                M0.a.a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0095a.d(th, interfaceC0675i);
        }
    }

    public static /* synthetic */ D e(Q q3, boolean z3, V v3, int i3) {
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        return ((a0) q3).I(z3, (i3 & 2) != 0, v3);
    }

    public static final boolean f(int i3) {
        return i3 == 1 || i3 == 2;
    }

    public static f0 g(InterfaceC0064u interfaceC0064u, z2.p pVar) {
        InterfaceC0675i interfaceC0675iA = a(interfaceC0064u.j(), C0676j.f5373f, true);
        P2.d dVar = C.f656a;
        if (interfaceC0675iA != dVar && interfaceC0675iA.n(C0671e.f5372f) == null) {
            interfaceC0675iA = interfaceC0675iA.d(dVar);
        }
        f0 f0Var = new f0(interfaceC0675iA, true);
        f0Var.W(1, f0Var, pVar);
        return f0Var;
    }

    public static final Object h(Object obj) {
        return obj instanceof C0058n ? T2.a.l(((C0058n) obj).f714a) : obj;
    }

    public static final void i(C0050f c0050f, InterfaceC0670d interfaceC0670d, boolean z3) {
        Object obj = C0050f.f698l.get(c0050f);
        Throwable thD = c0050f.d(obj);
        Object objL = thD != null ? T2.a.l(thD) : c0050f.e(obj);
        if (!z3) {
            interfaceC0670d.m(objL);
            return;
        }
        A2.i.c(interfaceC0670d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        N2.h hVar = (N2.h) interfaceC0670d;
        t2.b bVar = hVar.f1247j;
        InterfaceC0675i interfaceC0675iH = bVar.h();
        Object objM = AbstractC0095a.m(interfaceC0675iH, hVar.f1249l);
        k0 k0VarM = objM != AbstractC0095a.f1237f ? m(bVar, interfaceC0675iH, objM) : null;
        try {
            bVar.m(objL);
        } finally {
            if (k0VarM == null || k0VarM.X()) {
                AbstractC0095a.g(interfaceC0675iH, objM);
            }
        }
    }

    public static Object j(z2.p pVar) throws Throwable {
        C0676j c0676j = C0676j.f5373f;
        Thread threadCurrentThread = Thread.currentThread();
        C0671e c0671e = C0671e.f5372f;
        I iA = i0.a();
        InterfaceC0675i interfaceC0675iA = a(c0676j, iA, true);
        P2.d dVar = C.f656a;
        if (interfaceC0675iA != dVar && interfaceC0675iA.n(c0671e) == null) {
            interfaceC0675iA = interfaceC0675iA.d(dVar);
        }
        C0047c c0047c = new C0047c(interfaceC0675iA, threadCurrentThread, iA);
        c0047c.W(1, c0047c, pVar);
        I i3 = c0047c.f694j;
        if (i3 != null) {
            int i4 = I.f663k;
            i3.k(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jL = i3 != null ? i3.l() : Long.MAX_VALUE;
                if (!(c0047c.E() instanceof M)) {
                    if (i3 != null) {
                        int i5 = I.f663k;
                        i3.i(false);
                    }
                    Object objL = l(c0047c.E());
                    C0058n c0058n = objL instanceof C0058n ? (C0058n) objL : null;
                    if (c0058n == null) {
                        return objL;
                    }
                    throw c0058n.f714a;
                }
                LockSupport.parkNanos(c0047c, jL);
            } catch (Throwable th) {
                if (i3 != null) {
                    int i6 = I.f663k;
                    i3.i(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0047c.s(interruptedException);
        throw interruptedException;
    }

    public static final String k(InterfaceC0670d interfaceC0670d) {
        Object objL;
        if (interfaceC0670d instanceof N2.h) {
            return interfaceC0670d.toString();
        }
        try {
            objL = interfaceC0670d + '@' + b(interfaceC0670d);
        } catch (Throwable th) {
            objL = T2.a.l(th);
        }
        if (AbstractC0635e.a(objL) != null) {
            objL = interfaceC0670d.getClass().getName() + '@' + b(interfaceC0670d);
        }
        return (String) objL;
    }

    public static final Object l(Object obj) {
        M m3;
        N n3 = obj instanceof N ? (N) obj : null;
        return (n3 == null || (m3 = n3.f669a) == null) ? obj : m3;
    }

    public static final k0 m(InterfaceC0670d interfaceC0670d, InterfaceC0675i interfaceC0675i, Object obj) {
        k0 k0Var = null;
        if (!(interfaceC0670d instanceof t2.c)) {
            return null;
        }
        if (interfaceC0675i.n(l0.f708f) != null) {
            t2.c cVarG = (t2.c) interfaceC0670d;
            while (true) {
                if ((cVarG instanceof A) || (cVarG = cVarG.g()) == null) {
                    break;
                }
                if (cVarG instanceof k0) {
                    k0Var = (k0) cVarG;
                    break;
                }
            }
            if (k0Var != null) {
                k0Var.Y(interfaceC0675i, obj);
            }
        }
        return k0Var;
    }

    public static final Object n(InterfaceC0675i interfaceC0675i, z2.p pVar, t2.f fVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        InterfaceC0675i interfaceC0675i2 = fVar.f5409g;
        A2.i.b(interfaceC0675i2);
        InterfaceC0675i interfaceC0675iD = !((Boolean) interfaceC0675i.e(Boolean.FALSE, C0060p.f718i)).booleanValue() ? interfaceC0675i2.d(interfaceC0675i) : a(interfaceC0675i2, interfaceC0675i, false);
        Q q3 = (Q) interfaceC0675iD.n(C0063t.f725g);
        if (q3 != null && !q3.b()) {
            throw ((a0) q3).A();
        }
        if (interfaceC0675iD == interfaceC0675i2) {
            N2.t tVar = new N2.t(fVar, interfaceC0675iD);
            return T2.a.Q(tVar, tVar, pVar);
        }
        C0671e c0671e = C0671e.f5372f;
        if (A2.i.a(interfaceC0675iD.n(c0671e), interfaceC0675i2.n(c0671e))) {
            k0 k0Var = new k0(interfaceC0675iD, fVar);
            InterfaceC0675i interfaceC0675i3 = k0Var.f689h;
            Object objM = AbstractC0095a.m(interfaceC0675i3, null);
            try {
                return T2.a.Q(k0Var, k0Var, pVar);
            } finally {
                AbstractC0095a.g(interfaceC0675i3, objM);
            }
        }
        A a3 = new A(fVar, interfaceC0675iD);
        M0.a.G(pVar, a3, a3);
        do {
            atomicIntegerFieldUpdater = A.f654j;
            int i3 = atomicIntegerFieldUpdater.get(a3);
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                Object objL = l(a3.E());
                if (objL instanceof C0058n) {
                    throw ((C0058n) objL).f714a;
                }
                return objL;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(a3, 0, 1));
        return EnumC0678a.f5389f;
    }
}
