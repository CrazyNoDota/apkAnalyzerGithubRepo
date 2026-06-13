package p041K2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0022t;
import p028H0.C0248b;
import p034I2.AbstractC0374w;
import p034I2.C0349f;
import p034I2.InterfaceC0347e;
import p034I2.InterfaceC0364m0;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0573u;
import p052N2.C0568p;
import p052N2.C0575w;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: K2.b */
/* JADX INFO: loaded from: classes.dex */
public class C0450b implements InterfaceC0454f {

    /* JADX INFO: renamed from: h */
    public static final AtomicLongFieldUpdater f1019h = AtomicLongFieldUpdater.newUpdater(C0450b.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: i */
    public static final AtomicLongFieldUpdater f1020i = AtomicLongFieldUpdater.newUpdater(C0450b.class, "receivers");

    /* JADX INFO: renamed from: j */
    public static final AtomicLongFieldUpdater f1021j = AtomicLongFieldUpdater.newUpdater(C0450b.class, "bufferEnd");

    /* JADX INFO: renamed from: k */
    public static final AtomicLongFieldUpdater f1022k = AtomicLongFieldUpdater.newUpdater(C0450b.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater f1023l = AtomicReferenceFieldUpdater.newUpdater(C0450b.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f1024m = AtomicReferenceFieldUpdater.newUpdater(C0450b.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: n */
    public static final AtomicReferenceFieldUpdater f1025n = AtomicReferenceFieldUpdater.newUpdater(C0450b.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f1026o = AtomicReferenceFieldUpdater.newUpdater(C0450b.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: p */
    public static final AtomicReferenceFieldUpdater f1027p = AtomicReferenceFieldUpdater.newUpdater(C0450b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: f */
    public final int f1028f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2199l f1029g;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public C0450b(int i3, InterfaceC2199l interfaceC2199l) {
        this.f1028f = i3;
        this.f1029g = interfaceC2199l;
        if (i3 < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(i3, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C0458j c0458j = AbstractC0452d.f1031a;
        this.bufferEnd = i3 != 0 ? i3 != Integer.MAX_VALUE ? i3 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f1021j.get(this);
        C0458j c0458j2 = new C0458j(0L, null, this, 3);
        this.sendSegment = c0458j2;
        this.receiveSegment = c0458j2;
        if (m951u()) {
            c0458j2 = AbstractC0452d.f1031a;
            AbstractC0011i.m24c(c0458j2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = c0458j2;
        this._closeCause = AbstractC0452d.f1049s;
    }

    /* JADX INFO: renamed from: b */
    public static final C0458j m927b(C0450b c0450b, long j3, C0458j c0458j) {
        Object objM1081b;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        c0450b.getClass();
        C0458j c0458j2 = AbstractC0452d.f1031a;
        C0451c c0451c = C0451c.f1030n;
        loop0: while (true) {
            objM1081b = AbstractC0553a.m1081b(c0458j, j3, c0451c);
            if (!AbstractC0553a.m1084e(objM1081b)) {
                AbstractC0573u abstractC0573uM1082c = AbstractC0553a.m1082c(objM1081b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1023l;
                    AbstractC0573u abstractC0573u = (AbstractC0573u) atomicReferenceFieldUpdater.get(c0450b);
                    if (abstractC0573u.f1325h >= abstractC0573uM1082c.f1325h) {
                        break loop0;
                    }
                    if (!abstractC0573uM1082c.m1116i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0450b, abstractC0573u, abstractC0573uM1082c)) {
                        if (atomicReferenceFieldUpdater.get(c0450b) != abstractC0573u) {
                            if (abstractC0573uM1082c.m1114e()) {
                                abstractC0573uM1082c.m1097d();
                            }
                        }
                    }
                    if (abstractC0573u.m1114e()) {
                        abstractC0573u.m1097d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM1084e = AbstractC0553a.m1084e(objM1081b);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1020i;
        if (zM1084e) {
            c0450b.m949s();
            if (c0458j.f1325h * ((long) AbstractC0452d.f1032b) >= atomicLongFieldUpdater2.get(c0450b)) {
                return null;
            }
            c0458j.m1094a();
            return null;
        }
        C0458j c0458j3 = (C0458j) AbstractC0553a.m1082c(objM1081b);
        long j6 = c0458j3.f1325h;
        if (j6 <= j3) {
            return c0458j3;
        }
        long j7 = ((long) AbstractC0452d.f1032b) * j6;
        do {
            atomicLongFieldUpdater = f1019h;
            j4 = atomicLongFieldUpdater.get(c0450b);
            j5 = 1152921504606846975L & j4;
            if (j5 >= j7) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(c0450b, j4, j5 + (((long) ((int) (j4 >> 60))) << 60)));
        if (j6 * ((long) AbstractC0452d.f1032b) >= atomicLongFieldUpdater2.get(c0450b)) {
            return null;
        }
        c0458j3.m1094a();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m928c(C0450b c0450b, Object obj, C0349f c0349f) {
        C0248b c0248bM1080a;
        InterfaceC2199l interfaceC2199l = c0450b.f1029g;
        if (interfaceC2199l != null && (c0248bM1080a = AbstractC0553a.m1080a(interfaceC2199l, obj, null)) != null) {
            AbstractC0374w.m872d(c0248bM1080a, c0349f.f742j);
        }
        c0349f.mo811m(AbstractC0776a.m1445l(c0450b.m946o()));
    }

    /* JADX INFO: renamed from: d */
    public static final int m929d(C0450b c0450b, C0458j c0458j, int i3, Object obj, long j3, Object obj2, boolean z3) {
        c0450b.getClass();
        c0458j.m964m(i3, obj);
        if (z3) {
            return c0450b.m933B(c0458j, i3, obj, j3, obj2, z3);
        }
        Object objM962k = c0458j.m962k(i3);
        if (objM962k == null) {
            if (c0450b.m936e(j3)) {
                if (c0458j.m961j(null, i3, AbstractC0452d.f1034d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c0458j.m961j(null, i3, obj2)) {
                    return 2;
                }
            }
        } else if (objM962k instanceof InterfaceC0364m0) {
            c0458j.m964m(i3, null);
            if (c0450b.m955y(objM962k, obj)) {
                c0458j.m965n(i3, AbstractC0452d.f1039i);
                return 0;
            }
            C0575w c0575w = AbstractC0452d.f1041k;
            if (c0458j.f1056k.getAndSet((i3 * 2) + 1, c0575w) != c0575w) {
                c0458j.m963l(i3, true);
            }
            return 5;
        }
        return c0450b.m933B(c0458j, i3, obj, j3, obj2, z3);
    }

    /* JADX INFO: renamed from: q */
    public static void m930q(C0450b c0450b) {
        c0450b.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1022k;
        if ((atomicLongFieldUpdater.addAndGet(c0450b, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c0450b) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m931z(Object obj) {
        if (obj instanceof InterfaceC0347e) {
            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC0452d.m956a((InterfaceC0347e) obj, C1949h.f5410a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public final Object m932A(C0458j c0458j, int i3, long j3, Object obj) {
        Object objM962k = c0458j.m962k(i3);
        AtomicReferenceArray atomicReferenceArray = c0458j.f1056k;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1019h;
        if (objM962k == null) {
            if (j3 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC0452d.f1044n;
                }
                if (c0458j.m961j(objM962k, i3, obj)) {
                    m941j();
                    return AbstractC0452d.f1043m;
                }
            }
        } else if (objM962k == AbstractC0452d.f1034d && c0458j.m961j(objM962k, i3, AbstractC0452d.f1039i)) {
            m941j();
            Object obj2 = atomicReferenceArray.get(i3 * 2);
            c0458j.m964m(i3, null);
            return obj2;
        }
        while (true) {
            Object objM962k2 = c0458j.m962k(i3);
            if (objM962k2 == null || objM962k2 == AbstractC0452d.f1035e) {
                if (j3 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c0458j.m961j(objM962k2, i3, AbstractC0452d.f1038h)) {
                        m941j();
                        return AbstractC0452d.f1045o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC0452d.f1044n;
                    }
                    if (c0458j.m961j(objM962k2, i3, obj)) {
                        m941j();
                        return AbstractC0452d.f1043m;
                    }
                }
            } else if (objM962k2 != AbstractC0452d.f1034d) {
                C0575w c0575w = AbstractC0452d.f1040j;
                if (objM962k2 == c0575w) {
                    return AbstractC0452d.f1045o;
                }
                if (objM962k2 == AbstractC0452d.f1038h) {
                    return AbstractC0452d.f1045o;
                }
                if (objM962k2 == AbstractC0452d.f1042l) {
                    m941j();
                    return AbstractC0452d.f1045o;
                }
                if (objM962k2 != AbstractC0452d.f1037g && c0458j.m961j(objM962k2, i3, AbstractC0452d.f1036f)) {
                    boolean z3 = objM962k2 instanceof C0467s;
                    if (z3) {
                        objM962k2 = ((C0467s) objM962k2).f1063a;
                    }
                    if (m931z(objM962k2)) {
                        c0458j.m965n(i3, AbstractC0452d.f1039i);
                        m941j();
                        Object obj3 = atomicReferenceArray.get(i3 * 2);
                        c0458j.m964m(i3, null);
                        return obj3;
                    }
                    c0458j.m965n(i3, c0575w);
                    c0458j.m1115h();
                    if (z3) {
                        m941j();
                    }
                    return AbstractC0452d.f1045o;
                }
            } else if (c0458j.m961j(objM962k2, i3, AbstractC0452d.f1039i)) {
                m941j();
                Object obj4 = atomicReferenceArray.get(i3 * 2);
                c0458j.m964m(i3, null);
                return obj4;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final int m933B(C0458j c0458j, int i3, Object obj, long j3, Object obj2, boolean z3) {
        while (true) {
            Object objM962k = c0458j.m962k(i3);
            if (objM962k == null) {
                if (!m936e(j3) || z3) {
                    if (z3) {
                        if (c0458j.m961j(null, i3, AbstractC0452d.f1040j)) {
                            c0458j.m1115h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c0458j.m961j(null, i3, obj2)) {
                            return 2;
                        }
                    }
                } else if (c0458j.m961j(null, i3, AbstractC0452d.f1034d)) {
                    return 1;
                }
            } else {
                if (objM962k != AbstractC0452d.f1035e) {
                    C0575w c0575w = AbstractC0452d.f1041k;
                    if (objM962k == c0575w) {
                        c0458j.m964m(i3, null);
                        return 5;
                    }
                    if (objM962k == AbstractC0452d.f1038h) {
                        c0458j.m964m(i3, null);
                        return 5;
                    }
                    if (objM962k == AbstractC0452d.f1042l) {
                        c0458j.m964m(i3, null);
                        m949s();
                        return 4;
                    }
                    c0458j.m964m(i3, null);
                    if (objM962k instanceof C0467s) {
                        objM962k = ((C0467s) objM962k).f1063a;
                    }
                    if (m955y(objM962k, obj)) {
                        c0458j.m965n(i3, AbstractC0452d.f1039i);
                        return 0;
                    }
                    if (c0458j.f1056k.getAndSet((i3 * 2) + 1, c0575w) == c0575w) {
                        return 5;
                    }
                    c0458j.m963l(i3, true);
                    return 5;
                }
                if (c0458j.m961j(objM962k, i3, AbstractC0452d.f1034d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m934C(long j3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        if (m951u()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f1021j;
        } while (atomicLongFieldUpdater.get(this) <= j3);
        int i3 = AbstractC0452d.f1033c;
        int i4 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1022k;
            if (i4 >= i3) {
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, 4611686018427387904L + (j4 & 4611686018427387903L)));
                while (true) {
                    long j6 = atomicLongFieldUpdater.get(this);
                    long j7 = atomicLongFieldUpdater2.get(this);
                    long j8 = j7 & 4611686018427387903L;
                    boolean z3 = (j7 & 4611686018427387904L) != 0;
                    if (j6 == j8 && j6 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z3) {
                        atomicLongFieldUpdater2.compareAndSet(this, j7, j8 + 4611686018427387904L);
                    }
                }
                do {
                    j5 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j5, j5 & 4611686018427387903L));
                return;
            }
            long j9 = atomicLongFieldUpdater.get(this);
            if (j9 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j9 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // p041K2.InterfaceC0465q
    /* JADX INFO: renamed from: a */
    public final void mo935a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m937f(cancellationException, true);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m936e(long j3) {
        return j3 < f1021j.get(this) || j3 < f1020i.get(this) + ((long) this.f1028f);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m937f(Throwable th, boolean z3) {
        boolean z4;
        long j3;
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1019h;
        if (z3) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
                if (((int) (j7 >> 60)) != 0) {
                    break;
                }
                C0458j c0458j = AbstractC0452d.f1031a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j7, (((long) 1) << 60) + (j7 & 1152921504606846975L)));
        }
        C0575w c0575w = AbstractC0452d.f1049s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1026o;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0575w, th)) {
                z4 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c0575w) {
                z4 = false;
                break;
            }
        }
        if (z3) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 3) << 60) + (j6 & 1152921504606846975L)));
        } else {
            do {
                j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 >> 60);
                if (i3 == 0) {
                    j4 = j3 & 1152921504606846975L;
                    j5 = 2;
                } else {
                    if (i3 != 1) {
                        break;
                    }
                    j4 = j3 & 1152921504606846975L;
                    j5 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j3, (j5 << 60) + j4));
        }
        m949s();
        if (z4) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1027p;
                obj = atomicReferenceFieldUpdater2.get(this);
                C0575w c0575w2 = obj == null ? AbstractC0452d.f1047q : AbstractC0452d.f1048r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0575w2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                AbstractC0022t.m35a(1, obj);
                ((InterfaceC2199l) obj).mo32j(m944m());
            }
        }
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (p041K2.C0458j) ((p052N2.AbstractC0556d) p052N2.AbstractC0556d.f1292g.get(r1));
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p041K2.C0458j m938g(long r13) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.m938g(long):K2.j");
    }

    /* JADX INFO: renamed from: h */
    public final void m939h(long j3) {
        C0248b c0248bM1080a;
        C0458j c0458j = (C0458j) f1024m.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1020i;
            long j4 = atomicLongFieldUpdater.get(this);
            if (j3 < Math.max(((long) this.f1028f) + j4, f1021j.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j4, j4 + 1)) {
                long j5 = AbstractC0452d.f1032b;
                long j6 = j4 / j5;
                int i3 = (int) (j4 % j5);
                if (c0458j.f1325h != j6) {
                    C0458j c0458jM942k = m942k(j6, c0458j);
                    if (c0458jM942k == null) {
                        continue;
                    } else {
                        c0458j = c0458jM942k;
                    }
                }
                Object objM932A = m932A(c0458j, i3, j4, null);
                if (objM932A != AbstractC0452d.f1045o) {
                    c0458j.m1094a();
                    InterfaceC2199l interfaceC2199l = this.f1029g;
                    if (interfaceC2199l != null && (c0248bM1080a = AbstractC0553a.m1080a(interfaceC2199l, objM932A, null)) != null) {
                        throw c0248bM1080a;
                    }
                } else if (j4 < m947p()) {
                    c0458j.m1094a();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r1;
     */
    @Override // p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo940i(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.mo940i(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0195, code lost:
    
        m930q(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0198, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m941j() {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.m941j():void");
    }

    /* JADX INFO: renamed from: k */
    public final C0458j m942k(long j3, C0458j c0458j) {
        Object objM1081b;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        C0458j c0458j2 = AbstractC0452d.f1031a;
        C0451c c0451c = C0451c.f1030n;
        loop0: while (true) {
            objM1081b = AbstractC0553a.m1081b(c0458j, j3, c0451c);
            if (!AbstractC0553a.m1084e(objM1081b)) {
                AbstractC0573u abstractC0573uM1082c = AbstractC0553a.m1082c(objM1081b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1024m;
                    AbstractC0573u abstractC0573u = (AbstractC0573u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0573u.f1325h >= abstractC0573uM1082c.f1325h) {
                        break loop0;
                    }
                    if (!abstractC0573uM1082c.m1116i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC0573u, abstractC0573uM1082c)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC0573u) {
                            if (abstractC0573uM1082c.m1114e()) {
                                abstractC0573uM1082c.m1097d();
                            }
                        }
                    }
                    if (abstractC0573u.m1114e()) {
                        abstractC0573u.m1097d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0553a.m1084e(objM1081b)) {
            m949s();
            if (c0458j.f1325h * ((long) AbstractC0452d.f1032b) >= m947p()) {
                return null;
            }
            c0458j.m1094a();
            return null;
        }
        C0458j c0458j3 = (C0458j) AbstractC0553a.m1082c(objM1081b);
        boolean zM951u = m951u();
        long j5 = c0458j3.f1325h;
        if (!zM951u && j3 <= f1021j.get(this) / ((long) AbstractC0452d.f1032b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1025n;
                AbstractC0573u abstractC0573u2 = (AbstractC0573u) atomicReferenceFieldUpdater2.get(this);
                if (abstractC0573u2.f1325h >= j5 || !c0458j3.m1116i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, abstractC0573u2, c0458j3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != abstractC0573u2) {
                        if (c0458j3.m1114e()) {
                            c0458j3.m1097d();
                        }
                    }
                }
                if (abstractC0573u2.m1114e()) {
                    abstractC0573u2.m1097d();
                }
            }
        }
        if (j5 <= j3) {
            return c0458j3;
        }
        long j6 = ((long) AbstractC0452d.f1032b) * j5;
        do {
            atomicLongFieldUpdater = f1020i;
            j4 = atomicLongFieldUpdater.get(this);
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, j6));
        if (j5 * ((long) AbstractC0452d.f1032b) >= m947p()) {
            return null;
        }
        c0458j3.m1094a();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ee, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        m928c(r26, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f6, code lost:
    
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fb, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014c, code lost:
    
        if (r24 >= r5.get(r26)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014e, code lost:
    
        r19.m1094a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0151, code lost:
    
        r1 = r27;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0155, code lost:
    
        m928c(r26, r1, r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [I2.f] */
    @Override // p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo943l(java.lang.Object r27, p157r2.InterfaceC2042d r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.mo943l(java.lang.Object, r2.d):java.lang.Object");
    }

    /* JADX INFO: renamed from: m */
    public final Throwable m944m() {
        return (Throwable) f1026o.get(this);
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m945n() {
        Throwable thM944m = m944m();
        return thM944m == null ? new C0459k("Channel was closed") : thM944m;
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m946o() {
        Throwable thM944m = m944m();
        return thM944m == null ? new C0460l("Channel was closed") : thM944m;
    }

    /* JADX INFO: renamed from: p */
    public final long m947p() {
        return f1019h.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        r0 = (p041K2.C0458j) ((p052N2.AbstractC0556d) p052N2.AbstractC0556d.f1292g.get(r0));
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m948r(long r19, boolean r21) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.m948r(long, boolean):boolean");
    }

    /* JADX INFO: renamed from: s */
    public final boolean m949s() {
        return m948r(f1019h.get(this), false);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo950t() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x019a, code lost:
    
        r3 = (p041K2.C0458j) r3.m1095b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a1, code lost:
    
        if (r3 != null) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.toString():java.lang.String");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m951u() {
        long j3 = f1021j.get(this);
        return j3 == 0 || j3 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m952v(long r5, p041K2.C0458j r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f1325h
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            N2.d r0 = r7.m1095b()
            K2.j r0 = (p041K2.C0458j) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.mo1096c()
            if (r5 == 0) goto L22
            N2.d r5 = r7.m1095b()
            K2.j r5 = (p041K2.C0458j) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p041K2.C0450b.f1025n
            java.lang.Object r6 = r5.get(r4)
            N2.u r6 = (p052N2.AbstractC0573u) r6
            long r0 = r6.f1325h
            long r2 = r7.f1325h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.m1116i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.m1114e()
            if (r5 == 0) goto L49
            r6.m1097d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.m1114e()
            if (r5 == 0) goto L22
            r7.m1097d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0450b.m952v(long, K2.j):void");
    }

    /* JADX INFO: renamed from: w */
    public final Object m953w(Object obj, InterfaceC2042d interfaceC2042d) throws Throwable {
        C0248b c0248bM1080a;
        C0349f c0349f = new C0349f(1, AbstractC0511a.m1036u(interfaceC2042d));
        c0349f.m859v();
        InterfaceC2199l interfaceC2199l = this.f1029g;
        if (interfaceC2199l == null || (c0248bM1080a = AbstractC0553a.m1080a(interfaceC2199l, obj, null)) == null) {
            c0349f.mo811m(AbstractC0776a.m1445l(m946o()));
        } else {
            AbstractC0511a.m1023a(c0248bM1080a, m946o());
            c0349f.mo811m(AbstractC0776a.m1445l(c0248bM1080a));
        }
        Object objM858u = c0349f.m858u();
        return objM858u == EnumC2064a.f5641f ? objM858u : C1949h.f5410a;
    }

    /* JADX INFO: renamed from: x */
    public final void m954x(InterfaceC0364m0 interfaceC0364m0, boolean z3) {
        if (interfaceC0364m0 instanceof InterfaceC0347e) {
            ((InterfaceC2042d) interfaceC0364m0).mo811m(AbstractC0776a.m1445l(z3 ? m945n() : m946o()));
            return;
        }
        if (!(interfaceC0364m0 instanceof C0449a)) {
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC0364m0).toString());
        }
        C0449a c0449a = (C0449a) interfaceC0364m0;
        C0349f c0349f = c0449a.f1017g;
        AbstractC0011i.m23b(c0349f);
        c0449a.f1017g = null;
        c0449a.f1016f = AbstractC0452d.f1042l;
        Throwable thM944m = c0449a.f1018h.m944m();
        if (thM944m == null) {
            c0349f.mo811m(Boolean.FALSE);
        } else {
            c0349f.mo811m(AbstractC0776a.m1445l(thM944m));
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m955y(Object obj, Object obj2) {
        if (!(obj instanceof C0449a)) {
            if (!(obj instanceof InterfaceC0347e)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0347e interfaceC0347e = (InterfaceC0347e) obj;
            InterfaceC2199l interfaceC2199l = this.f1029g;
            return AbstractC0452d.m956a(interfaceC0347e, obj2, interfaceC2199l != null ? new C0568p(interfaceC2199l, obj2, interfaceC0347e.mo809h()) : null);
        }
        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C0449a c0449a = (C0449a) obj;
        C0349f c0349f = c0449a.f1017g;
        AbstractC0011i.m23b(c0349f);
        c0449a.f1017g = null;
        c0449a.f1016f = obj2;
        Boolean bool = Boolean.TRUE;
        InterfaceC2199l interfaceC2199l2 = c0449a.f1018h.f1029g;
        return AbstractC0452d.m956a(c0349f, bool, interfaceC2199l2 != null ? new C0568p(interfaceC2199l2, obj2, c0349f.f742j) : null);
    }
}
