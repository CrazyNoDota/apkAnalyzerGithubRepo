package p034I2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p028H0.C0248b;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0573u;
import p052N2.C0560h;
import p052N2.C0575w;
import p150p2.AbstractC1946e;
import p154q2.C1986b;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p164t2.InterfaceC2082c;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.f */
/* JADX INFO: loaded from: classes.dex */
public class C0349f extends AbstractC0315B implements InterfaceC0347e, InterfaceC2082c, InterfaceC0364m0 {

    /* JADX INFO: renamed from: k */
    public static final AtomicIntegerFieldUpdater f738k = AtomicIntegerFieldUpdater.newUpdater(C0349f.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater f739l = AtomicReferenceFieldUpdater.newUpdater(C0349f.class, Object.class, "_state");

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f740m = AtomicReferenceFieldUpdater.newUpdater(C0349f.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2042d f741i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2047i f742j;

    public C0349f(int i3, InterfaceC2042d interfaceC2042d) {
        super(i3);
        this.f741i = interfaceC2042d;
        this.f742j = interfaceC2042d.mo809h();
        this._decisionAndIndex = 536870911;
        this._state = C0341b.f733f;
    }

    /* JADX INFO: renamed from: D */
    public static Object m846D(InterfaceC0346d0 interfaceC0346d0, Object obj, int i3, InterfaceC2199l interfaceC2199l) {
        if ((obj instanceof C0365n) || !AbstractC0374w.m874f(i3)) {
            return obj;
        }
        if (interfaceC2199l != null || (interfaceC0346d0 instanceof C0318E)) {
            return new C0363m(obj, interfaceC0346d0 instanceof C0318E ? (C0318E) interfaceC0346d0 : null, interfaceC2199l, (CancellationException) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: z */
    public static void m847z(InterfaceC0346d0 interfaceC0346d0, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC0346d0 + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public String mo795A() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: B */
    public final void m848B() {
        InterfaceC2042d interfaceC2042d = this.f741i;
        Throwable th = null;
        C0560h c0560h = interfaceC2042d instanceof C0560h ? (C0560h) interfaceC2042d : null;
        if (c0560h != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0560h.f1296m;
                Object obj = atomicReferenceFieldUpdater.get(c0560h);
                C0575w c0575w = AbstractC0553a.f1286d;
                if (obj == c0575w) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0560h, c0575w, this)) {
                        if (atomicReferenceFieldUpdater.get(c0560h) != c0575w) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0560h, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c0560h) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m856r();
            m855q(th);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m849C(Object obj, int i3, InterfaceC2199l interfaceC2199l) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f739l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC0346d0) {
                Object objM846D = m846D((InterfaceC0346d0) obj2, obj, i3, interfaceC2199l);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM846D)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!m862y()) {
                    m856r();
                }
                m857s(i3);
                return;
            }
            if (obj2 instanceof C0351g) {
                C0351g c0351g = (C0351g) obj2;
                c0351g.getClass();
                if (C0351g.f743c.compareAndSet(c0351g, 0, 1)) {
                    if (interfaceC2199l != null) {
                        m853n(interfaceC2199l, c0351g.f756a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // p034I2.InterfaceC0364m0
    /* JADX INFO: renamed from: a */
    public final void mo850a(AbstractC0573u abstractC0573u, int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f738k;
            i4 = atomicIntegerFieldUpdater.get(this);
            if ((i4 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, ((i4 >> 29) << 29) + i3));
        m861x(abstractC0573u);
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: b */
    public final void mo771b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f739l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC0346d0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0365n) {
                return;
            }
            if (!(obj2 instanceof C0363m)) {
                C0363m c0363m = new C0363m(obj2, (C0318E) null, (InterfaceC2199l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0363m)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C0363m c0363m2 = (C0363m) obj2;
            if (c0363m2.f754e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0363m c0363mM867a = C0363m.m867a(c0363m2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0363mM867a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            C0318E c0318e = c0363m2.f751b;
            if (c0318e != null) {
                m852l(c0318e, cancellationException);
            }
            InterfaceC2199l interfaceC2199l = c0363m2.f752c;
            if (interfaceC2199l != null) {
                m853n(interfaceC2199l, cancellationException);
                return;
            }
            return;
        }
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo772c() {
        return this.f741i;
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: d */
    public final Throwable mo773d(Object obj) {
        Throwable thMo773d = super.mo773d(obj);
        if (thMo773d != null) {
            return thMo773d;
        }
        return null;
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: e */
    public final Object mo774e(Object obj) {
        return obj instanceof C0363m ? ((C0363m) obj).f750a : obj;
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: f */
    public final void mo843f(Object obj, InterfaceC2199l interfaceC2199l) {
        m849C(obj, this.f695h, interfaceC2199l);
    }

    @Override // p164t2.InterfaceC2082c
    /* JADX INFO: renamed from: g */
    public final InterfaceC2082c mo851g() {
        InterfaceC2042d interfaceC2042d = this.f741i;
        if (interfaceC2042d instanceof InterfaceC2082c) {
            return (InterfaceC2082c) interfaceC2042d;
        }
        return null;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        return this.f742j;
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: j */
    public final Object mo776j() {
        return f739l.get(this);
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: k */
    public final C0575w mo844k(Object obj, InterfaceC2199l interfaceC2199l) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f739l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof InterfaceC0346d0;
            C0575w c0575w = AbstractC0374w.f768a;
            if (!z3) {
                boolean z4 = obj2 instanceof C0363m;
                return null;
            }
            Object objM846D = m846D((InterfaceC0346d0) obj2, obj, this.f695h, interfaceC2199l);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM846D)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (m862y()) {
                return c0575w;
            }
            m856r();
            return c0575w;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m852l(C0318E c0318e, Throwable th) {
        try {
            c0318e.m778b(th);
        } catch (Throwable th2) {
            AbstractC0374w.m872d(new C0248b("Exception in invokeOnCancellation handler for " + this, th2), this.f742j);
        }
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        Throwable thM3807a = AbstractC1946e.m3807a(obj);
        if (thM3807a != null) {
            obj = new C0365n(thM3807a, false);
        }
        m849C(obj, this.f695h, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m853n(InterfaceC2199l interfaceC2199l, Throwable th) {
        try {
            interfaceC2199l.mo32j(th);
        } catch (Throwable th2) {
            AbstractC0374w.m872d(new C0248b("Exception in resume onCancellation handler for " + this, th2), this.f742j);
        }
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: o */
    public final void mo845o(Object obj) {
        m857s(this.f695h);
    }

    /* JADX INFO: renamed from: p */
    public final void m854p(AbstractC0573u abstractC0573u, Throwable th) {
        InterfaceC2047i interfaceC2047i = this.f742j;
        int i3 = f738k.get(this) & 536870911;
        if (i3 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC0573u.mo960g(i3, interfaceC2047i);
        } catch (Throwable th2) {
            AbstractC0374w.m872d(new C0248b("Exception in invokeOnCancellation handler for " + this, th2), interfaceC2047i);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m855q(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f739l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC0346d0) {
                C0351g c0351g = new C0351g(this, th, (obj instanceof C0318E) || (obj instanceof AbstractC0573u));
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0351g)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                InterfaceC0346d0 interfaceC0346d0 = (InterfaceC0346d0) obj;
                if (interfaceC0346d0 instanceof C0318E) {
                    m852l((C0318E) obj, th);
                } else if (interfaceC0346d0 instanceof AbstractC0573u) {
                    m854p((AbstractC0573u) obj, th);
                }
                if (!m862y()) {
                    m856r();
                }
                m857s(this.f695h);
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m856r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f740m;
        InterfaceC0317D interfaceC0317D = (InterfaceC0317D) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0317D == null) {
            return;
        }
        interfaceC0317D.mo777c();
        atomicReferenceFieldUpdater.set(this, C0344c0.f736f);
    }

    /* JADX INFO: renamed from: s */
    public final void m857s(int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f738k;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z3 = i3 == 4;
                InterfaceC2042d interfaceC2042d = this.f741i;
                if (z3 || !(interfaceC2042d instanceof C0560h) || AbstractC0374w.m874f(i3) != AbstractC0374w.m874f(this.f695h)) {
                    AbstractC0374w.m877i(this, interfaceC2042d, z3);
                    return;
                }
                AbstractC0370s abstractC0370s = ((C0560h) interfaceC2042d).f1297i;
                InterfaceC2047i interfaceC2047iMo809h = ((C0560h) interfaceC2042d).f1298j.mo809h();
                if (abstractC0370s.mo868h()) {
                    abstractC0370s.mo781g(interfaceC2047iMo809h, this);
                    return;
                }
                AbstractC0322I abstractC0322IM863a = AbstractC0356i0.m863a();
                if (abstractC0322IM863a.f704h < 4294967296L) {
                    abstractC0322IM863a.m787k(true);
                    try {
                        AbstractC0374w.m877i(this, interfaceC2042d, true);
                        do {
                        } while (abstractC0322IM863a.m788m());
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return;
                }
                C1986b c1986b = abstractC0322IM863a.f706j;
                if (c1986b == null) {
                    c1986b = new C1986b();
                    abstractC0322IM863a.f706j = c1986b;
                }
                c1986b.addLast(this);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1073741824 + (536870911 & i4)));
    }

    /* JADX INFO: renamed from: t */
    public Throwable mo796t(C0340a0 c0340a0) {
        return c0340a0.m815A();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo795A());
        sb.append('(');
        sb.append(AbstractC0374w.m879k(this.f741i));
        sb.append("){");
        Object obj = f739l.get(this);
        sb.append(obj instanceof InterfaceC0346d0 ? "Active" : obj instanceof C0351g ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC0374w.m870b(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final Object m858u() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        boolean zM862y = m862y();
        do {
            atomicIntegerFieldUpdater = f738k;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zM862y) {
                    m848B();
                }
                Object obj = f739l.get(this);
                if (obj instanceof C0365n) {
                    throw ((C0365n) obj).f756a;
                }
                if (AbstractC0374w.m874f(this.f695h)) {
                    InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) this.f742j.mo832n(C0371t.f767g);
                    if (interfaceC0330Q != null && !interfaceC0330Q.mo791b()) {
                        CancellationException cancellationExceptionM815A = ((C0340a0) interfaceC0330Q).m815A();
                        mo771b(obj, cancellationExceptionM815A);
                        throw cancellationExceptionM815A;
                    }
                }
                return mo774e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 536870912 + (536870911 & i3)));
        if (((InterfaceC0317D) f740m.get(this)) == null) {
            m860w();
        }
        if (zM862y) {
            m848B();
        }
        return EnumC2064a.f5641f;
    }

    /* JADX INFO: renamed from: v */
    public final void m859v() {
        InterfaceC0317D interfaceC0317DM860w = m860w();
        if (interfaceC0317DM860w == null || (f739l.get(this) instanceof InterfaceC0346d0)) {
            return;
        }
        interfaceC0317DM860w.mo777c();
        f740m.set(this, C0344c0.f736f);
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC0317D m860w() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) this.f742j.mo832n(C0371t.f767g);
        if (interfaceC0330Q == null) {
            return null;
        }
        InterfaceC0317D interfaceC0317DM873e = AbstractC0374w.m873e(interfaceC0330Q, true, new C0353h(this), 2);
        do {
            atomicReferenceFieldUpdater = f740m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC0317DM873e)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC0317DM873e;
    }

    /* JADX INFO: renamed from: x */
    public final void m861x(InterfaceC0346d0 interfaceC0346d0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f739l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0341b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC0346d0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof C0318E ? true : obj instanceof AbstractC0573u) {
                m847z(interfaceC0346d0, obj);
                throw null;
            }
            if (obj instanceof C0365n) {
                C0365n c0365n = (C0365n) obj;
                c0365n.getClass();
                if (!C0365n.f755b.compareAndSet(c0365n, 0, 1)) {
                    m847z(interfaceC0346d0, obj);
                    throw null;
                }
                if (obj instanceof C0351g) {
                    if (!(obj instanceof C0365n)) {
                        c0365n = null;
                    }
                    Throwable th = c0365n != null ? c0365n.f756a : null;
                    if (interfaceC0346d0 instanceof C0318E) {
                        m852l((C0318E) interfaceC0346d0, th);
                        return;
                    } else {
                        AbstractC0011i.m24c(interfaceC0346d0, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m854p((AbstractC0573u) interfaceC0346d0, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0363m)) {
                if (interfaceC0346d0 instanceof AbstractC0573u) {
                    return;
                }
                AbstractC0011i.m24c(interfaceC0346d0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0363m c0363m = new C0363m(obj, (C0318E) interfaceC0346d0, (InterfaceC2199l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0363m)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0363m c0363m2 = (C0363m) obj;
            if (c0363m2.f751b != null) {
                m847z(interfaceC0346d0, obj);
                throw null;
            }
            if (interfaceC0346d0 instanceof AbstractC0573u) {
                return;
            }
            AbstractC0011i.m24c(interfaceC0346d0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            C0318E c0318e = (C0318E) interfaceC0346d0;
            Throwable th2 = c0363m2.f754e;
            if (th2 != null) {
                m852l(c0318e, th2);
                return;
            }
            C0363m c0363mM867a = C0363m.m867a(c0363m2, c0318e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0363mM867a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m862y() {
        if (this.f695h == 2) {
            InterfaceC2042d interfaceC2042d = this.f741i;
            AbstractC0011i.m24c(interfaceC2042d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (C0560h.f1296m.get((C0560h) interfaceC2042d) != null) {
                return true;
            }
        }
        return false;
    }
}
