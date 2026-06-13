package p034I2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p028H0.C0248b;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0569q;
import p052N2.C0563k;
import p091a.AbstractC0872a;
import p157r2.C2040b;
import p157r2.C2048j;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2046h;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: I2.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C0340a0 implements InterfaceC0330Q, InterfaceC0348e0 {

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceFieldUpdater f731f = AtomicReferenceFieldUpdater.newUpdater(C0340a0.class, Object.class, "_state");

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceFieldUpdater f732g = AtomicReferenceFieldUpdater.newUpdater(C0340a0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public C0340a0(boolean z3) {
        this._state = z3 ? AbstractC0374w.f776i : AbstractC0374w.f775h;
    }

    /* JADX INFO: renamed from: M */
    public static C0357j m813M(C0563k c0563k) {
        while (c0563k.mo841m()) {
            C0563k c0563kM1099g = c0563k.m1099g();
            if (c0563kM1099g == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0563k.f1307g;
                Object obj = atomicReferenceFieldUpdater.get(c0563k);
                while (true) {
                    c0563k = (C0563k) obj;
                    if (!c0563k.mo841m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c0563k);
                }
            } else {
                c0563k = c0563kM1099g;
            }
        }
        while (true) {
            c0563k = c0563k.m1102l();
            if (!c0563k.mo841m()) {
                if (c0563k instanceof C0357j) {
                    return (C0357j) c0563k;
                }
                if (c0563k instanceof C0342b0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static String m814S(Object obj) {
        if (!(obj instanceof C0337Y)) {
            return obj instanceof InterfaceC0326M ? ((InterfaceC0326M) obj).mo779b() ? "Active" : "New" : obj instanceof C0365n ? "Cancelled" : "Completed";
        }
        C0337Y c0337y = (C0337Y) obj;
        return c0337y.m799d() ? "Cancelling" : c0337y.m800e() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: A */
    public final CancellationException m815A() {
        CancellationException cancellationException;
        Object objM817E = m817E();
        if (!(objM817E instanceof C0337Y)) {
            if (objM817E instanceof InterfaceC0326M) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objM817E instanceof C0365n)) {
                return new C0331S(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0365n) objM817E).f756a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C0331S(mo812v(), th, this) : cancellationException;
        }
        Throwable thM798c = ((C0337Y) objM817E).m798c();
        if (thM798c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thM798c instanceof CancellationException ? (CancellationException) thM798c : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = mo812v();
        }
        return new C0331S(strConcat, thM798c, this);
    }

    /* JADX INFO: renamed from: B */
    public boolean mo792B() {
        return true;
    }

    /* JADX INFO: renamed from: C */
    public boolean mo793C() {
        return this instanceof C0361l;
    }

    /* JADX INFO: renamed from: D */
    public final C0342b0 m816D(InterfaceC0326M interfaceC0326M) {
        C0342b0 c0342b0Mo780f = interfaceC0326M.mo780f();
        if (c0342b0Mo780f != null) {
            return c0342b0Mo780f;
        }
        if (interfaceC0326M instanceof C0319F) {
            return new C0342b0();
        }
        if (interfaceC0326M instanceof AbstractC0334V) {
            m826Q((AbstractC0334V) interfaceC0326M);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0326M).toString());
    }

    /* JADX INFO: renamed from: E */
    public final Object m817E() {
        while (true) {
            Object obj = f731f.get(this);
            if (!(obj instanceof AbstractC0569q)) {
                return obj;
            }
            ((AbstractC0569q) obj).mo1093a(this);
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean mo818F(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m819H(InterfaceC0330Q interfaceC0330Q) {
        int iM827R;
        C0344c0 c0344c0 = C0344c0.f736f;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f732g;
        if (interfaceC0330Q == null) {
            atomicReferenceFieldUpdater.set(this, c0344c0);
            return;
        }
        C0340a0 c0340a0 = (C0340a0) interfaceC0330Q;
        do {
            iM827R = c0340a0.m827R(c0340a0.m817E());
            if (iM827R == 0) {
                break;
            }
        } while (iM827R != 1);
        InterfaceC0355i interfaceC0355i = (InterfaceC0355i) AbstractC0374w.m873e(c0340a0, true, new C0357j(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0355i);
        if (m817E() instanceof InterfaceC0326M) {
            return;
        }
        interfaceC0355i.mo777c();
        atomicReferenceFieldUpdater.set(this, c0344c0);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b9 A[SYNTHETIC] */
    /* JADX INFO: renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p034I2.InterfaceC0317D m820I(boolean r8, boolean r9, p184z2.InterfaceC2199l r10) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p034I2.C0340a0.m820I(boolean, boolean, z2.l):I2.D");
    }

    /* JADX INFO: renamed from: J */
    public boolean mo821J() {
        return this instanceof C0343c;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m822K(Object obj) {
        Object objM828T;
        do {
            objM828T = m828T(m817E(), obj);
            if (objM828T == AbstractC0374w.f770c) {
                return false;
            }
            if (objM828T == AbstractC0374w.f771d) {
                return true;
            }
        } while (objM828T == AbstractC0374w.f772e);
        mo769q(objM828T);
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final Object m823L(Object obj) {
        Object objM828T;
        do {
            objM828T = m828T(m817E(), obj);
            if (objM828T == AbstractC0374w.f770c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0365n c0365n = obj instanceof C0365n ? (C0365n) obj : null;
                throw new IllegalStateException(str, c0365n != null ? c0365n.f756a : null);
            }
        } while (objM828T == AbstractC0374w.f772e);
        return objM828T;
    }

    /* JADX INFO: renamed from: N */
    public final void m824N(C0342b0 c0342b0, Throwable th) {
        Object objM1101k = c0342b0.m1101k();
        AbstractC0011i.m24c(objM1101k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0248b c0248b = null;
        for (C0563k c0563kM1102l = (C0563k) objM1101k; !c0563kM1102l.equals(c0342b0); c0563kM1102l = c0563kM1102l.m1102l()) {
            if (c0563kM1102l instanceof AbstractC0332T) {
                AbstractC0334V abstractC0334V = (AbstractC0334V) c0563kM1102l;
                try {
                    abstractC0334V.mo789o(th);
                } catch (Throwable th2) {
                    if (c0248b != null) {
                        AbstractC0511a.m1023a(c0248b, th2);
                    } else {
                        c0248b = new C0248b("Exception in completion handler " + abstractC0334V + " for " + this, th2);
                    }
                }
            }
        }
        if (c0248b != null) {
            mo804G(c0248b);
        }
        m836u(th);
    }

    /* JADX INFO: renamed from: Q */
    public final void m826Q(AbstractC0334V abstractC0334V) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0342b0 c0342b0 = new C0342b0();
        abstractC0334V.getClass();
        C0563k.f1307g.lazySet(c0342b0, abstractC0334V);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0563k.f1306f;
        atomicReferenceFieldUpdater2.lazySet(c0342b0, abstractC0334V);
        loop0: while (true) {
            if (abstractC0334V.m1101k() == abstractC0334V) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC0334V, abstractC0334V, c0342b0)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC0334V) != abstractC0334V) {
                        break;
                    }
                }
                c0342b0.m1100h(abstractC0334V);
                break loop0;
            }
            break;
        }
        C0563k c0563kM1102l = abstractC0334V.m1102l();
        do {
            atomicReferenceFieldUpdater = f731f;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0334V, c0563kM1102l)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC0334V);
    }

    /* JADX INFO: renamed from: R */
    public final int m827R(Object obj) {
        boolean z3 = obj instanceof C0319F;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f731f;
        if (z3) {
            if (((C0319F) obj).f699f) {
                return 0;
            }
            C0319F c0319f = AbstractC0374w.f776i;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0319f)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof C0325L)) {
            return 0;
        }
        C0342b0 c0342b0 = ((C0325L) obj).f708f;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0342b0)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: T */
    public final Object m828T(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC0326M)) {
            return AbstractC0374w.f770c;
        }
        if (((obj instanceof C0319F) || (obj instanceof AbstractC0334V)) && !(obj instanceof C0357j) && !(obj2 instanceof C0365n)) {
            InterfaceC0326M interfaceC0326M = (InterfaceC0326M) obj;
            Object c0327n = obj2 instanceof InterfaceC0326M ? new C0327N((InterfaceC0326M) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f731f;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0326M, c0327n)) {
                    mo805O(obj2);
                    m838x(interfaceC0326M, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0326M);
            return AbstractC0374w.f772e;
        }
        InterfaceC0326M interfaceC0326M2 = (InterfaceC0326M) obj;
        C0342b0 c0342b0M816D = m816D(interfaceC0326M2);
        if (c0342b0M816D == null) {
            return AbstractC0374w.f772e;
        }
        C0357j c0357jM813M = null;
        C0337Y c0337y = interfaceC0326M2 instanceof C0337Y ? (C0337Y) interfaceC0326M2 : null;
        if (c0337y == null) {
            c0337y = new C0337Y(c0342b0M816D, null);
        }
        synchronized (c0337y) {
            if (c0337y.m800e()) {
                return AbstractC0374w.f770c;
            }
            C0337Y.f722g.set(c0337y, 1);
            if (c0337y != interfaceC0326M2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f731f;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC0326M2, c0337y)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC0326M2) {
                        return AbstractC0374w.f772e;
                    }
                }
            }
            boolean zM799d = c0337y.m799d();
            C0365n c0365n = obj2 instanceof C0365n ? (C0365n) obj2 : null;
            if (c0365n != null) {
                c0337y.m797a(c0365n.f756a);
            }
            Throwable thM798c = c0337y.m798c();
            if (zM799d) {
                thM798c = null;
            }
            if (thM798c != null) {
                m824N(c0342b0M816D, thM798c);
            }
            C0357j c0357j = interfaceC0326M2 instanceof C0357j ? (C0357j) interfaceC0326M2 : null;
            if (c0357j == null) {
                C0342b0 c0342b0Mo780f = interfaceC0326M2.mo780f();
                if (c0342b0Mo780f != null) {
                    c0357jM813M = m813M(c0342b0Mo780f);
                }
            } else {
                c0357jM813M = c0357j;
            }
            if (c0357jM813M != null) {
                while (AbstractC0374w.m873e(c0357jM813M.f746j, false, new C0336X(this, c0337y, c0357jM813M, obj2), 1) == C0344c0.f736f) {
                    c0357jM813M = m813M(c0357jM813M);
                    if (c0357jM813M == null) {
                    }
                }
                return AbstractC0374w.f771d;
            }
            return m840z(c0337y, obj2);
        }
    }

    @Override // p034I2.InterfaceC0330Q
    /* JADX INFO: renamed from: a */
    public void mo790a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C0331S(mo812v(), null, this);
        }
        mo835t(cancellationException);
    }

    @Override // p034I2.InterfaceC0330Q
    /* JADX INFO: renamed from: b */
    public boolean mo791b() {
        Object objM817E = m817E();
        return (objM817E instanceof InterfaceC0326M) && ((InterfaceC0326M) objM817E).mo779b();
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public final InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
        return AbstractC0872a.m1663m0(this, interfaceC2046h);
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: d */
    public final InterfaceC2047i mo830d(InterfaceC2047i interfaceC2047i) {
        AbstractC0011i.m26e(interfaceC2047i, "context");
        return interfaceC2047i == C2048j.f5625f ? this : (InterfaceC2047i) interfaceC2047i.mo831e(this, C2040b.f5620i);
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: e */
    public final Object mo831e(Object obj, InterfaceC2203p interfaceC2203p) {
        return interfaceC2203p.mo664i(obj, this);
    }

    @Override // p157r2.InterfaceC2045g
    public final InterfaceC2046h getKey() {
        return C0371t.f767g;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public final InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        return AbstractC0872a.m1644c0(this, interfaceC2046h);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m833p(InterfaceC0326M interfaceC0326M, C0342b0 c0342b0, AbstractC0334V abstractC0334V) {
        char c3;
        C0338Z c0338z = new C0338Z(abstractC0334V, this, interfaceC0326M);
        do {
            C0563k c0563kM1099g = c0342b0.m1099g();
            if (c0563kM1099g == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0563k.f1307g;
                Object obj = atomicReferenceFieldUpdater.get(c0342b0);
                while (true) {
                    c0563kM1099g = (C0563k) obj;
                    if (!c0563kM1099g.mo841m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c0563kM1099g);
                }
            }
            C0563k.f1307g.lazySet(abstractC0334V, c0563kM1099g);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0563k.f1306f;
            atomicReferenceFieldUpdater2.lazySet(abstractC0334V, c0342b0);
            c0338z.f727c = c0342b0;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(c0563kM1099g, c0342b0, c0338z)) {
                    c3 = c0338z.mo1093a(c0563kM1099g) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(c0563kM1099g) != c0342b0) {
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

    /* JADX INFO: renamed from: r */
    public void mo770r(Object obj) {
        mo769q(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = r10;
     */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m834s(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p034I2.C0340a0.m834s(java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: t */
    public void mo835t(CancellationException cancellationException) {
        m834s(cancellationException);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + m814S(m817E()) + '}');
        sb.append('@');
        sb.append(AbstractC0374w.m870b(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m836u(Throwable th) {
        if (mo821J()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC0355i interfaceC0355i = (InterfaceC0355i) f732g.get(this);
        return (interfaceC0355i == null || interfaceC0355i == C0344c0.f736f) ? z3 : interfaceC0355i.mo842e(th) || z3;
    }

    /* JADX INFO: renamed from: v */
    public String mo812v() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: w */
    public boolean mo837w(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m834s(th) && mo792B();
    }

    /* JADX INFO: renamed from: x */
    public final void m838x(InterfaceC0326M interfaceC0326M, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f732g;
        InterfaceC0355i interfaceC0355i = (InterfaceC0355i) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0355i != null) {
            interfaceC0355i.mo777c();
            atomicReferenceFieldUpdater.set(this, C0344c0.f736f);
        }
        C0248b c0248b = null;
        C0365n c0365n = obj instanceof C0365n ? (C0365n) obj : null;
        Throwable th = c0365n != null ? c0365n.f756a : null;
        if (interfaceC0326M instanceof AbstractC0334V) {
            try {
                ((AbstractC0334V) interfaceC0326M).mo789o(th);
                return;
            } catch (Throwable th2) {
                mo804G(new C0248b("Exception in completion handler " + interfaceC0326M + " for " + this, th2));
                return;
            }
        }
        C0342b0 c0342b0Mo780f = interfaceC0326M.mo780f();
        if (c0342b0Mo780f != null) {
            Object objM1101k = c0342b0Mo780f.m1101k();
            AbstractC0011i.m24c(objM1101k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (C0563k c0563kM1102l = (C0563k) objM1101k; !c0563kM1102l.equals(c0342b0Mo780f); c0563kM1102l = c0563kM1102l.m1102l()) {
                if (c0563kM1102l instanceof AbstractC0334V) {
                    AbstractC0334V abstractC0334V = (AbstractC0334V) c0563kM1102l;
                    try {
                        abstractC0334V.mo789o(th);
                    } catch (Throwable th3) {
                        if (c0248b != null) {
                            AbstractC0511a.m1023a(c0248b, th3);
                        } else {
                            c0248b = new C0248b("Exception in completion handler " + abstractC0334V + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0248b != null) {
                mo804G(c0248b);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final Throwable m839y(Object obj) {
        Throwable thM798c;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C0340a0 c0340a0 = (C0340a0) ((InterfaceC0348e0) obj);
        Object objM817E = c0340a0.m817E();
        if (objM817E instanceof C0337Y) {
            thM798c = ((C0337Y) objM817E).m798c();
        } else if (objM817E instanceof C0365n) {
            thM798c = ((C0365n) objM817E).f756a;
        } else {
            if (objM817E instanceof InterfaceC0326M) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM817E).toString());
            }
            thM798c = null;
        }
        CancellationException c0331s = thM798c instanceof CancellationException ? (CancellationException) thM798c : null;
        if (c0331s == null) {
            c0331s = new C0331S("Parent job is ".concat(m814S(objM817E)), thM798c, c0340a0);
        }
        return c0331s;
    }

    /* JADX INFO: renamed from: z */
    public final Object m840z(C0337Y c0337y, Object obj) {
        Object obj2 = null;
        Throwable c0331s = null;
        C0365n c0365n = obj instanceof C0365n ? (C0365n) obj : null;
        Throwable th = c0365n != null ? c0365n.f756a : null;
        synchronized (c0337y) {
            c0337y.m799d();
            ArrayList<Throwable> arrayListM801g = c0337y.m801g(th);
            if (!arrayListM801g.isEmpty()) {
                Iterator it = arrayListM801g.iterator();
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
                c0331s = (Throwable) obj2;
                if (c0331s == null) {
                    c0331s = (Throwable) arrayListM801g.get(0);
                }
            } else if (c0337y.m799d()) {
                c0331s = new C0331S(mo812v(), null, this);
            }
            if (c0331s != null && arrayListM801g.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM801g.size()));
                for (Throwable th2 : arrayListM801g) {
                    if (th2 != c0331s && th2 != c0331s && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC0511a.m1023a(c0331s, th2);
                    }
                }
            }
        }
        if (c0331s != null && c0331s != th) {
            obj = new C0365n(c0331s, false);
        }
        if (c0331s != null && (m836u(c0331s) || mo818F(c0331s))) {
            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0365n.f755b.compareAndSet((C0365n) obj, 0, 1);
        }
        mo805O(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f731f;
        Object c0327n = obj instanceof InterfaceC0326M ? new C0327N((InterfaceC0326M) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c0337y, c0327n) && atomicReferenceFieldUpdater.get(this) == c0337y) {
        }
        m838x(c0337y, obj);
        return obj;
    }

    /* JADX INFO: renamed from: P */
    public void m825P() {
    }

    /* JADX INFO: renamed from: G */
    public void mo804G(C0248b c0248b) {
        throw c0248b;
    }

    /* JADX INFO: renamed from: O */
    public void mo805O(Object obj) {
    }

    /* JADX INFO: renamed from: q */
    public void mo769q(Object obj) {
    }
}
