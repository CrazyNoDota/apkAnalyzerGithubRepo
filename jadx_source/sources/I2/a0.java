package I2;

import a.AbstractC0119a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r2.C0668b;
import r2.C0676j;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements Q, e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f690f = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_state");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f691g = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public a0(boolean z3) {
        this._state = z3 ? AbstractC0066w.f733i : AbstractC0066w.f732h;
    }

    public static C0054j M(N2.k kVar) {
        while (kVar.m()) {
            N2.k kVarG = kVar.g();
            if (kVarG == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.k.f1256g;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (N2.k) obj;
                    if (!kVar.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = kVarG;
            }
        }
        while (true) {
            kVar = kVar.l();
            if (!kVar.m()) {
                if (kVar instanceof C0054j) {
                    return (C0054j) kVar;
                }
                if (kVar instanceof b0) {
                    return null;
                }
            }
        }
    }

    public static String S(Object obj) {
        if (!(obj instanceof Y)) {
            return obj instanceof M ? ((M) obj).b() ? "Active" : "New" : obj instanceof C0058n ? "Cancelled" : "Completed";
        }
        Y y2 = (Y) obj;
        return y2.d() ? "Cancelling" : y2.e() ? "Completing" : "Active";
    }

    public final CancellationException A() {
        CancellationException cancellationException;
        Object objE = E();
        if (!(objE instanceof Y)) {
            if (objE instanceof M) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objE instanceof C0058n)) {
                return new S(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0058n) objE).f714a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new S(v(), th, this) : cancellationException;
        }
        Throwable thC = ((Y) objE).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = v();
        }
        return new S(strConcat, thC, this);
    }

    public boolean B() {
        return true;
    }

    public boolean C() {
        return this instanceof C0056l;
    }

    public final b0 D(M m3) {
        b0 b0VarF = m3.f();
        if (b0VarF != null) {
            return b0VarF;
        }
        if (m3 instanceof F) {
            return new b0();
        }
        if (m3 instanceof V) {
            Q((V) m3);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + m3).toString());
    }

    public final Object E() {
        while (true) {
            Object obj = f690f.get(this);
            if (!(obj instanceof N2.q)) {
                return obj;
            }
            ((N2.q) obj).a(this);
        }
    }

    public boolean F(Throwable th) {
        return false;
    }

    public final void H(Q q3) {
        int iR;
        c0 c0Var = c0.f695f;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f691g;
        if (q3 == null) {
            atomicReferenceFieldUpdater.set(this, c0Var);
            return;
        }
        a0 a0Var = (a0) q3;
        do {
            iR = a0Var.R(a0Var.E());
            if (iR == 0) {
                break;
            }
        } while (iR != 1);
        InterfaceC0053i interfaceC0053i = (InterfaceC0053i) AbstractC0066w.e(a0Var, true, new C0054j(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0053i);
        if (E() instanceof M) {
            return;
        }
        interfaceC0053i.c();
        atomicReferenceFieldUpdater.set(this, c0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I2.D I(boolean r8, boolean r9, z2.l r10) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.a0.I(boolean, boolean, z2.l):I2.D");
    }

    public boolean J() {
        return this instanceof C0047c;
    }

    public final boolean K(Object obj) {
        Object objT;
        do {
            objT = T(E(), obj);
            if (objT == AbstractC0066w.f728c) {
                return false;
            }
            if (objT == AbstractC0066w.f729d) {
                return true;
            }
        } while (objT == AbstractC0066w.e);
        q(objT);
        return true;
    }

    public final Object L(Object obj) {
        Object objT;
        do {
            objT = T(E(), obj);
            if (objT == AbstractC0066w.f728c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0058n c0058n = obj instanceof C0058n ? (C0058n) obj : null;
                throw new IllegalStateException(str, c0058n != null ? c0058n.f714a : null);
            }
        } while (objT == AbstractC0066w.e);
        return objT;
    }

    public final void N(b0 b0Var, Throwable th) {
        Object objK = b0Var.k();
        A2.i.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        H0.b bVar = null;
        for (N2.k kVarL = (N2.k) objK; !kVarL.equals(b0Var); kVarL = kVarL.l()) {
            if (kVarL instanceof T) {
                V v3 = (V) kVarL;
                try {
                    v3.o(th);
                } catch (Throwable th2) {
                    if (bVar != null) {
                        M0.a.a(bVar, th2);
                    } else {
                        bVar = new H0.b("Exception in completion handler " + v3 + " for " + this, th2);
                    }
                }
            }
        }
        if (bVar != null) {
            G(bVar);
        }
        u(th);
    }

    public final void Q(V v3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        b0 b0Var = new b0();
        v3.getClass();
        N2.k.f1256g.lazySet(b0Var, v3);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = N2.k.f1255f;
        atomicReferenceFieldUpdater2.lazySet(b0Var, v3);
        loop0: while (true) {
            if (v3.k() == v3) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(v3, v3, b0Var)) {
                    if (atomicReferenceFieldUpdater2.get(v3) != v3) {
                        break;
                    }
                }
                b0Var.h(v3);
                break loop0;
            }
            break;
        }
        N2.k kVarL = v3.l();
        do {
            atomicReferenceFieldUpdater = f690f;
            if (atomicReferenceFieldUpdater.compareAndSet(this, v3, kVarL)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == v3);
    }

    public final int R(Object obj) {
        boolean z3 = obj instanceof F;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f690f;
        if (z3) {
            if (((F) obj).f659f) {
                return 0;
            }
            F f2 = AbstractC0066w.f733i;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, f2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof L)) {
            return 0;
        }
        b0 b0Var = ((L) obj).f668f;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, b0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    public final Object T(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof M)) {
            return AbstractC0066w.f728c;
        }
        if (((obj instanceof F) || (obj instanceof V)) && !(obj instanceof C0054j) && !(obj2 instanceof C0058n)) {
            M m3 = (M) obj;
            Object n3 = obj2 instanceof M ? new N((M) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f690f;
                if (atomicReferenceFieldUpdater.compareAndSet(this, m3, n3)) {
                    O(obj2);
                    x(m3, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == m3);
            return AbstractC0066w.e;
        }
        M m4 = (M) obj;
        b0 b0VarD = D(m4);
        if (b0VarD == null) {
            return AbstractC0066w.e;
        }
        C0054j c0054jM = null;
        Y y2 = m4 instanceof Y ? (Y) m4 : null;
        if (y2 == null) {
            y2 = new Y(b0VarD, null);
        }
        synchronized (y2) {
            if (y2.e()) {
                return AbstractC0066w.f728c;
            }
            Y.f682g.set(y2, 1);
            if (y2 != m4) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f690f;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, m4, y2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != m4) {
                        return AbstractC0066w.e;
                    }
                }
            }
            boolean zD = y2.d();
            C0058n c0058n = obj2 instanceof C0058n ? (C0058n) obj2 : null;
            if (c0058n != null) {
                y2.a(c0058n.f714a);
            }
            Throwable thC = y2.c();
            if (zD) {
                thC = null;
            }
            if (thC != null) {
                N(b0VarD, thC);
            }
            C0054j c0054j = m4 instanceof C0054j ? (C0054j) m4 : null;
            if (c0054j == null) {
                b0 b0VarF = m4.f();
                if (b0VarF != null) {
                    c0054jM = M(b0VarF);
                }
            } else {
                c0054jM = c0054j;
            }
            if (c0054jM != null) {
                while (AbstractC0066w.e(c0054jM.f705j, false, new X(this, y2, c0054jM, obj2), 1) == c0.f695f) {
                    c0054jM = M(c0054jM);
                    if (c0054jM == null) {
                    }
                }
                return AbstractC0066w.f729d;
            }
            return z(y2, obj2);
        }
    }

    @Override // I2.Q
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new S(v(), null, this);
        }
        t(cancellationException);
    }

    @Override // I2.Q
    public boolean b() {
        Object objE = E();
        return (objE instanceof M) && ((M) objE).b();
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.m0(this, interfaceC0674h);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i == C0676j.f5373f ? this : (InterfaceC0675i) interfaceC0675i.e(this, C0668b.f5368i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, z2.p pVar) {
        return pVar.i(obj, this);
    }

    @Override // r2.InterfaceC0673g
    public final InterfaceC0674h getKey() {
        return C0063t.f725g;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.c0(this, interfaceC0674h);
    }

    public final boolean p(M m3, b0 b0Var, V v3) {
        char c3;
        Z z3 = new Z(v3, this, m3);
        do {
            N2.k kVarG = b0Var.g();
            if (kVarG == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.k.f1256g;
                Object obj = atomicReferenceFieldUpdater.get(b0Var);
                while (true) {
                    kVarG = (N2.k) obj;
                    if (!kVarG.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVarG);
                }
            }
            N2.k.f1256g.lazySet(v3, kVarG);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = N2.k.f1255f;
            atomicReferenceFieldUpdater2.lazySet(v3, b0Var);
            z3.f687c = b0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(kVarG, b0Var, z3)) {
                    c3 = z3.a(kVarG) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(kVarG) != b0Var) {
                    c3 = 0;
                    break;
                }
            }
            if (c3 == 1) {
                return true;
            }
        } while (c3 != 2);
        return false;
    }

    public void r(Object obj) {
        q(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.a0.s(java.lang.Object):boolean");
    }

    public void t(CancellationException cancellationException) {
        s(cancellationException);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + S(E()) + '}');
        sb.append('@');
        sb.append(AbstractC0066w.b(this));
        return sb.toString();
    }

    public final boolean u(Throwable th) {
        if (J()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC0053i interfaceC0053i = (InterfaceC0053i) f691g.get(this);
        return (interfaceC0053i == null || interfaceC0053i == c0.f695f) ? z3 : interfaceC0053i.e(th) || z3;
    }

    public String v() {
        return "Job was cancelled";
    }

    public boolean w(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && B();
    }

    public final void x(M m3, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f691g;
        InterfaceC0053i interfaceC0053i = (InterfaceC0053i) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0053i != null) {
            interfaceC0053i.c();
            atomicReferenceFieldUpdater.set(this, c0.f695f);
        }
        H0.b bVar = null;
        C0058n c0058n = obj instanceof C0058n ? (C0058n) obj : null;
        Throwable th = c0058n != null ? c0058n.f714a : null;
        if (m3 instanceof V) {
            try {
                ((V) m3).o(th);
                return;
            } catch (Throwable th2) {
                G(new H0.b("Exception in completion handler " + m3 + " for " + this, th2));
                return;
            }
        }
        b0 b0VarF = m3.f();
        if (b0VarF != null) {
            Object objK = b0VarF.k();
            A2.i.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (N2.k kVarL = (N2.k) objK; !kVarL.equals(b0VarF); kVarL = kVarL.l()) {
                if (kVarL instanceof V) {
                    V v3 = (V) kVarL;
                    try {
                        v3.o(th);
                    } catch (Throwable th3) {
                        if (bVar != null) {
                            M0.a.a(bVar, th3);
                        } else {
                            bVar = new H0.b("Exception in completion handler " + v3 + " for " + this, th3);
                        }
                    }
                }
            }
            if (bVar != null) {
                G(bVar);
            }
        }
    }

    public final Throwable y(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        a0 a0Var = (a0) ((e0) obj);
        Object objE = a0Var.E();
        if (objE instanceof Y) {
            thC = ((Y) objE).c();
        } else if (objE instanceof C0058n) {
            thC = ((C0058n) objE).f714a;
        } else {
            if (objE instanceof M) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objE).toString());
            }
            thC = null;
        }
        CancellationException s3 = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (s3 == null) {
            s3 = new S("Parent job is ".concat(S(objE)), thC, a0Var);
        }
        return s3;
    }

    public final Object z(Y y2, Object obj) {
        Object obj2 = null;
        Throwable s3 = null;
        C0058n c0058n = obj instanceof C0058n ? (C0058n) obj : null;
        Throwable th = c0058n != null ? c0058n.f714a : null;
        synchronized (y2) {
            y2.d();
            ArrayList<Throwable> arrayListG = y2.g(th);
            if (!arrayListG.isEmpty()) {
                Iterator it = arrayListG.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        obj2 = next;
                        break;
                    }
                }
                s3 = (Throwable) obj2;
                if (s3 == null) {
                    s3 = (Throwable) arrayListG.get(0);
                }
            } else if (y2.d()) {
                s3 = new S(v(), null, this);
            }
            if (s3 != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != s3 && th2 != s3 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        M0.a.a(s3, th2);
                    }
                }
            }
        }
        if (s3 != null && s3 != th) {
            obj = new C0058n(s3, false);
        }
        if (s3 != null && (u(s3) || F(s3))) {
            A2.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0058n.f713b.compareAndSet((C0058n) obj, 0, 1);
        }
        O(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f690f;
        Object n3 = obj instanceof M ? new N((M) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, y2, n3) && atomicReferenceFieldUpdater.get(this) == y2) {
        }
        x(y2, obj);
        return obj;
    }

    public void P() {
    }

    public void G(H0.b bVar) {
        throw bVar;
    }

    public void O(Object obj) {
    }

    public void q(Object obj) {
    }
}
