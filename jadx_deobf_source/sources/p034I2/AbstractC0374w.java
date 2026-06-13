package p034I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p003A2.AbstractC0011i;
import p038J2.C0439b;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p052N2.C0560h;
import p052N2.C0572t;
import p052N2.C0575w;
import p059P2.C0609d;
import p074T2.AbstractC0776a;
import p150p2.AbstractC1946e;
import p157r2.C2043e;
import p157r2.C2048j;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p164t2.AbstractC2081b;
import p164t2.AbstractC2085f;
import p164t2.InterfaceC2082c;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: I2.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0374w {

    /* JADX INFO: renamed from: a */
    public static final C0575w f768a = new C0575w("RESUME_TOKEN");

    /* JADX INFO: renamed from: b */
    public static final C0575w f769b = new C0575w("CLOSED_EMPTY");

    /* JADX INFO: renamed from: c */
    public static final C0575w f770c = new C0575w("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: d */
    public static final C0575w f771d = new C0575w("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: e */
    public static final C0575w f772e = new C0575w("COMPLETING_RETRY");

    /* JADX INFO: renamed from: f */
    public static final C0575w f773f = new C0575w("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: g */
    public static final C0575w f774g = new C0575w("SEALED");

    /* JADX INFO: renamed from: h */
    public static final C0319F f775h = new C0319F(false);

    /* JADX INFO: renamed from: i */
    public static final C0319F f776i = new C0319F(true);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2047i m869a(InterfaceC2047i interfaceC2047i, InterfaceC2047i interfaceC2047i2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        C0367p c0367p = C0367p.f760i;
        boolean zBooleanValue = ((Boolean) interfaceC2047i.mo831e(bool, c0367p)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC2047i2.mo831e(bool, c0367p)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC2047i.mo830d(interfaceC2047i2);
        }
        C2048j c2048j = C2048j.f5625f;
        InterfaceC2047i interfaceC2047i3 = (InterfaceC2047i) interfaceC2047i.mo831e(c2048j, new C0367p(2, 2));
        Object objMo831e = interfaceC2047i2;
        if (zBooleanValue2) {
            objMo831e = interfaceC2047i2.mo831e(c2048j, C0367p.f759h);
        }
        return interfaceC2047i3.mo830d((InterfaceC2047i) objMo831e);
    }

    /* JADX INFO: renamed from: b */
    public static final String m870b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final C0349f m871c(InterfaceC2042d interfaceC2042d) {
        C0349f c0349f;
        C0349f c0349f2;
        if (!(interfaceC2042d instanceof C0560h)) {
            return new C0349f(1, interfaceC2042d);
        }
        C0560h c0560h = (C0560h) interfaceC2042d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0560h.f1296m;
            Object obj = atomicReferenceFieldUpdater.get(c0560h);
            C0575w c0575w = AbstractC0553a.f1286d;
            c0349f = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c0560h, c0575w);
                c0349f2 = null;
                break;
            }
            if (obj instanceof C0349f) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c0560h, obj, c0575w)) {
                    if (atomicReferenceFieldUpdater.get(c0560h) != obj) {
                        break;
                    }
                }
                c0349f2 = (C0349f) obj;
                break loop0;
            }
            if (obj != c0575w && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0349f2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0349f.f739l;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0349f2);
            if (!(obj2 instanceof C0363m) || ((C0363m) obj2).f753d == null) {
                C0349f.f738k.set(c0349f2, 536870911);
                atomicReferenceFieldUpdater2.set(c0349f2, C0341b.f733f);
                c0349f = c0349f2;
            } else {
                c0349f2.m856r();
            }
            if (c0349f != null) {
                return c0349f;
            }
        }
        return new C0349f(2, interfaceC2042d);
    }

    /* JADX INFO: renamed from: d */
    public static final void m872d(Throwable th, InterfaceC2047i interfaceC2047i) {
        try {
            C0439b c0439b = (C0439b) interfaceC2047i.mo832n(C0371t.f766f);
            if (c0439b != null) {
                c0439b.m909g(th, interfaceC2047i);
            } else {
                AbstractC0553a.m1083d(th, interfaceC2047i);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0511a.m1023a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0553a.m1083d(th, interfaceC2047i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC0317D m873e(InterfaceC0330Q interfaceC0330Q, boolean z3, AbstractC0334V abstractC0334V, int i3) {
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        return ((C0340a0) interfaceC0330Q).m820I(z3, (i3 & 2) != 0, abstractC0334V);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m874f(int i3) {
        return i3 == 1 || i3 == 2;
    }

    /* JADX INFO: renamed from: g */
    public static C0350f0 m875g(InterfaceC0372u interfaceC0372u, InterfaceC2203p interfaceC2203p) {
        InterfaceC2047i interfaceC2047iM869a = m869a(interfaceC0372u.mo810j(), C2048j.f5625f, true);
        C0609d c0609d = AbstractC0316C.f696a;
        if (interfaceC2047iM869a != c0609d && interfaceC2047iM869a.mo832n(C2043e.f5624f) == null) {
            interfaceC2047iM869a = interfaceC2047iM869a.mo830d(c0609d);
        }
        C0350f0 c0350f0 = new C0350f0(interfaceC2047iM869a, true);
        c0350f0.m808W(1, c0350f0, interfaceC2203p);
        return c0350f0;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m876h(Object obj) {
        return obj instanceof C0365n ? AbstractC0776a.m1445l(((C0365n) obj).f756a) : obj;
    }

    /* JADX INFO: renamed from: i */
    public static final void m877i(C0349f c0349f, InterfaceC2042d interfaceC2042d, boolean z3) {
        Object obj = C0349f.f739l.get(c0349f);
        Throwable thMo773d = c0349f.mo773d(obj);
        Object objM1445l = thMo773d != null ? AbstractC0776a.m1445l(thMo773d) : c0349f.mo774e(obj);
        if (!z3) {
            interfaceC2042d.mo811m(objM1445l);
            return;
        }
        AbstractC0011i.m24c(interfaceC2042d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0560h c0560h = (C0560h) interfaceC2042d;
        AbstractC2081b abstractC2081b = c0560h.f1298j;
        InterfaceC2047i interfaceC2047iMo809h = abstractC2081b.mo809h();
        Object objM1092m = AbstractC0553a.m1092m(interfaceC2047iMo809h, c0560h.f1300l);
        C0360k0 c0360k0M881m = objM1092m != AbstractC0553a.f1288f ? m881m(abstractC2081b, interfaceC2047iMo809h, objM1092m) : null;
        try {
            abstractC2081b.mo811m(objM1445l);
        } finally {
            if (c0360k0M881m == null || c0360k0M881m.m864X()) {
                AbstractC0553a.m1086g(interfaceC2047iMo809h, objM1092m);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m878j(InterfaceC2203p interfaceC2203p) throws Throwable {
        C2048j c2048j = C2048j.f5625f;
        Thread threadCurrentThread = Thread.currentThread();
        C2043e c2043e = C2043e.f5624f;
        AbstractC0322I abstractC0322IM863a = AbstractC0356i0.m863a();
        InterfaceC2047i interfaceC2047iM869a = m869a(c2048j, abstractC0322IM863a, true);
        C0609d c0609d = AbstractC0316C.f696a;
        if (interfaceC2047iM869a != c0609d && interfaceC2047iM869a.mo832n(c2043e) == null) {
            interfaceC2047iM869a = interfaceC2047iM869a.mo830d(c0609d);
        }
        C0343c c0343c = new C0343c(interfaceC2047iM869a, threadCurrentThread, abstractC0322IM863a);
        c0343c.m808W(1, c0343c, interfaceC2203p);
        AbstractC0322I abstractC0322I = c0343c.f735j;
        if (abstractC0322I != null) {
            int i3 = AbstractC0322I.f703k;
            abstractC0322I.m787k(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jMo782l = abstractC0322I != null ? abstractC0322I.mo782l() : Long.MAX_VALUE;
                if (!(c0343c.m817E() instanceof InterfaceC0326M)) {
                    if (abstractC0322I != null) {
                        int i4 = AbstractC0322I.f703k;
                        abstractC0322I.m785i(false);
                    }
                    Object objM880l = m880l(c0343c.m817E());
                    C0365n c0365n = objM880l instanceof C0365n ? (C0365n) objM880l : null;
                    if (c0365n == null) {
                        return objM880l;
                    }
                    throw c0365n.f756a;
                }
                LockSupport.parkNanos(c0343c, jMo782l);
            } catch (Throwable th) {
                if (abstractC0322I != null) {
                    int i5 = AbstractC0322I.f703k;
                    abstractC0322I.m785i(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0343c.m834s(interruptedException);
        throw interruptedException;
    }

    /* JADX INFO: renamed from: k */
    public static final String m879k(InterfaceC2042d interfaceC2042d) {
        Object objM1445l;
        if (interfaceC2042d instanceof C0560h) {
            return interfaceC2042d.toString();
        }
        try {
            objM1445l = interfaceC2042d + '@' + m870b(interfaceC2042d);
        } catch (Throwable th) {
            objM1445l = AbstractC0776a.m1445l(th);
        }
        if (AbstractC1946e.m3807a(objM1445l) != null) {
            objM1445l = interfaceC2042d.getClass().getName() + '@' + m870b(interfaceC2042d);
        }
        return (String) objM1445l;
    }

    /* JADX INFO: renamed from: l */
    public static final Object m880l(Object obj) {
        InterfaceC0326M interfaceC0326M;
        C0327N c0327n = obj instanceof C0327N ? (C0327N) obj : null;
        return (c0327n == null || (interfaceC0326M = c0327n.f709a) == null) ? obj : interfaceC0326M;
    }

    /* JADX INFO: renamed from: m */
    public static final C0360k0 m881m(InterfaceC2042d interfaceC2042d, InterfaceC2047i interfaceC2047i, Object obj) {
        C0360k0 c0360k0 = null;
        if (!(interfaceC2042d instanceof InterfaceC2082c)) {
            return null;
        }
        if (interfaceC2047i.mo832n(C0362l0.f749f) != null) {
            InterfaceC2082c interfaceC2082cMo851g = (InterfaceC2082c) interfaceC2042d;
            while (true) {
                if ((interfaceC2082cMo851g instanceof C0314A) || (interfaceC2082cMo851g = interfaceC2082cMo851g.mo851g()) == null) {
                    break;
                }
                if (interfaceC2082cMo851g instanceof C0360k0) {
                    c0360k0 = (C0360k0) interfaceC2082cMo851g;
                    break;
                }
            }
            if (c0360k0 != null) {
                c0360k0.m865Y(interfaceC2047i, obj);
            }
        }
        return c0360k0;
    }

    /* JADX INFO: renamed from: n */
    public static final Object m882n(InterfaceC2047i interfaceC2047i, InterfaceC2203p interfaceC2203p, AbstractC2085f abstractC2085f) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        InterfaceC2047i interfaceC2047i2 = abstractC2085f.f5662g;
        AbstractC0011i.m23b(interfaceC2047i2);
        InterfaceC2047i interfaceC2047iMo830d = !((Boolean) interfaceC2047i.mo831e(Boolean.FALSE, C0367p.f760i)).booleanValue() ? interfaceC2047i2.mo830d(interfaceC2047i) : m869a(interfaceC2047i2, interfaceC2047i, false);
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC2047iMo830d.mo832n(C0371t.f767g);
        if (interfaceC0330Q != null && !interfaceC0330Q.mo791b()) {
            throw ((C0340a0) interfaceC0330Q).m815A();
        }
        if (interfaceC2047iMo830d == interfaceC2047i2) {
            C0572t c0572t = new C0572t(abstractC2085f, interfaceC2047iMo830d);
            return AbstractC0776a.m1421Q(c0572t, c0572t, interfaceC2203p);
        }
        C2043e c2043e = C2043e.f5624f;
        if (AbstractC0011i.m22a(interfaceC2047iMo830d.mo832n(c2043e), interfaceC2047i2.mo832n(c2043e))) {
            C0360k0 c0360k0 = new C0360k0(interfaceC2047iMo830d, abstractC2085f);
            InterfaceC2047i interfaceC2047i3 = c0360k0.f730h;
            Object objM1092m = AbstractC0553a.m1092m(interfaceC2047i3, null);
            try {
                return AbstractC0776a.m1421Q(c0360k0, c0360k0, interfaceC2203p);
            } finally {
                AbstractC0553a.m1086g(interfaceC2047i3, objM1092m);
            }
        }
        C0314A c0314a = new C0314A(abstractC2085f, interfaceC2047iMo830d);
        AbstractC0511a.m1016G(interfaceC2203p, c0314a, c0314a);
        do {
            atomicIntegerFieldUpdater = C0314A.f694j;
            int i3 = atomicIntegerFieldUpdater.get(c0314a);
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                Object objM880l = m880l(c0314a.m817E());
                if (objM880l instanceof C0365n) {
                    throw ((C0365n) objM880l).f756a;
                }
                return objM880l;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(c0314a, 0, 1));
        return EnumC2064a.f5641f;
    }
}
