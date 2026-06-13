package K2;

import A2.t;
import I2.AbstractC0066w;
import I2.C0050f;
import I2.InterfaceC0049e;
import I2.m0;
import N2.AbstractC0095a;
import N2.u;
import N2.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f974h = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f975i = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f976j = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f977k = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f978l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f979m = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f980n = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f981o = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f982p = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z2.l f984g;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public b(int i3, z2.l lVar) {
        this.f983f = i3;
        this.f984g = lVar;
        if (i3 < 0) {
            throw new IllegalArgumentException(A2.h.i(i3, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        j jVar = d.f986a;
        this.bufferEnd = i3 != 0 ? i3 != Integer.MAX_VALUE ? i3 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f976j.get(this);
        j jVar2 = new j(0L, null, this, 3);
        this.sendSegment = jVar2;
        this.receiveSegment = jVar2;
        if (u()) {
            jVar2 = d.f986a;
            A2.i.c(jVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = jVar2;
        this._closeCause = d.f1003s;
    }

    public static final j b(b bVar, long j3, j jVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        bVar.getClass();
        j jVar2 = d.f986a;
        c cVar = c.f985n;
        loop0: while (true) {
            objB = AbstractC0095a.b(jVar, j3, cVar);
            if (!AbstractC0095a.e(objB)) {
                u uVarC = AbstractC0095a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f978l;
                    u uVar = (u) atomicReferenceFieldUpdater.get(bVar);
                    if (uVar.f1273h >= uVarC.f1273h) {
                        break loop0;
                    }
                    if (!uVarC.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(bVar, uVar, uVarC)) {
                        if (atomicReferenceFieldUpdater.get(bVar) != uVar) {
                            if (uVarC.e()) {
                                uVarC.d();
                            }
                        }
                    }
                    if (uVar.e()) {
                        uVar.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = AbstractC0095a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f975i;
        if (zE) {
            bVar.s();
            if (jVar.f1273h * ((long) d.f987b) >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) AbstractC0095a.c(objB);
        long j6 = jVar3.f1273h;
        if (j6 <= j3) {
            return jVar3;
        }
        long j7 = ((long) d.f987b) * j6;
        do {
            atomicLongFieldUpdater = f974h;
            j4 = atomicLongFieldUpdater.get(bVar);
            j5 = 1152921504606846975L & j4;
            if (j5 >= j7) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(bVar, j4, j5 + (((long) ((int) (j4 >> 60))) << 60)));
        if (j6 * ((long) d.f987b) >= atomicLongFieldUpdater2.get(bVar)) {
            return null;
        }
        jVar3.a();
        return null;
    }

    public static final void c(b bVar, Object obj, C0050f c0050f) {
        H0.b bVarA;
        z2.l lVar = bVar.f984g;
        if (lVar != null && (bVarA = AbstractC0095a.a(lVar, obj, null)) != null) {
            AbstractC0066w.d(bVarA, c0050f.f701j);
        }
        c0050f.m(T2.a.l(bVar.o()));
    }

    public static final int d(b bVar, j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) {
        bVar.getClass();
        jVar.m(i3, obj);
        if (z3) {
            return bVar.B(jVar, i3, obj, j3, obj2, z3);
        }
        Object objK = jVar.k(i3);
        if (objK == null) {
            if (bVar.e(j3)) {
                if (jVar.j(null, i3, d.f989d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (jVar.j(null, i3, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof m0) {
            jVar.m(i3, null);
            if (bVar.y(objK, obj)) {
                jVar.n(i3, d.f993i);
                return 0;
            }
            w wVar = d.f995k;
            if (jVar.f1010k.getAndSet((i3 * 2) + 1, wVar) != wVar) {
                jVar.l(i3, true);
            }
            return 5;
        }
        return bVar.B(jVar, i3, obj, j3, obj2, z3);
    }

    public static void q(b bVar) {
        bVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f977k;
        if ((atomicLongFieldUpdater.addAndGet(bVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean z(Object obj) {
        if (obj instanceof InterfaceC0049e) {
            A2.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return d.a((InterfaceC0049e) obj, C0638h.f5170a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final Object A(j jVar, int i3, long j3, Object obj) {
        Object objK = jVar.k(i3);
        AtomicReferenceArray atomicReferenceArray = jVar.f1010k;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f974h;
        if (objK == null) {
            if (j3 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return d.f998n;
                }
                if (jVar.j(objK, i3, obj)) {
                    j();
                    return d.f997m;
                }
            }
        } else if (objK == d.f989d && jVar.j(objK, i3, d.f993i)) {
            j();
            Object obj2 = atomicReferenceArray.get(i3 * 2);
            jVar.m(i3, null);
            return obj2;
        }
        while (true) {
            Object objK2 = jVar.k(i3);
            if (objK2 == null || objK2 == d.e) {
                if (j3 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (jVar.j(objK2, i3, d.f992h)) {
                        j();
                        return d.f999o;
                    }
                } else {
                    if (obj == null) {
                        return d.f998n;
                    }
                    if (jVar.j(objK2, i3, obj)) {
                        j();
                        return d.f997m;
                    }
                }
            } else if (objK2 != d.f989d) {
                w wVar = d.f994j;
                if (objK2 == wVar) {
                    return d.f999o;
                }
                if (objK2 == d.f992h) {
                    return d.f999o;
                }
                if (objK2 == d.f996l) {
                    j();
                    return d.f999o;
                }
                if (objK2 != d.f991g && jVar.j(objK2, i3, d.f990f)) {
                    boolean z3 = objK2 instanceof s;
                    if (z3) {
                        objK2 = ((s) objK2).f1017a;
                    }
                    if (z(objK2)) {
                        jVar.n(i3, d.f993i);
                        j();
                        Object obj3 = atomicReferenceArray.get(i3 * 2);
                        jVar.m(i3, null);
                        return obj3;
                    }
                    jVar.n(i3, wVar);
                    jVar.h();
                    if (z3) {
                        j();
                    }
                    return d.f999o;
                }
            } else if (jVar.j(objK2, i3, d.f993i)) {
                j();
                Object obj4 = atomicReferenceArray.get(i3 * 2);
                jVar.m(i3, null);
                return obj4;
            }
        }
    }

    public final int B(j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) {
        while (true) {
            Object objK = jVar.k(i3);
            if (objK == null) {
                if (!e(j3) || z3) {
                    if (z3) {
                        if (jVar.j(null, i3, d.f994j)) {
                            jVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jVar.j(null, i3, obj2)) {
                            return 2;
                        }
                    }
                } else if (jVar.j(null, i3, d.f989d)) {
                    return 1;
                }
            } else {
                if (objK != d.e) {
                    w wVar = d.f995k;
                    if (objK == wVar) {
                        jVar.m(i3, null);
                        return 5;
                    }
                    if (objK == d.f992h) {
                        jVar.m(i3, null);
                        return 5;
                    }
                    if (objK == d.f996l) {
                        jVar.m(i3, null);
                        s();
                        return 4;
                    }
                    jVar.m(i3, null);
                    if (objK instanceof s) {
                        objK = ((s) objK).f1017a;
                    }
                    if (y(objK, obj)) {
                        jVar.n(i3, d.f993i);
                        return 0;
                    }
                    if (jVar.f1010k.getAndSet((i3 * 2) + 1, wVar) == wVar) {
                        return 5;
                    }
                    jVar.l(i3, true);
                    return 5;
                }
                if (jVar.j(objK, i3, d.f989d)) {
                    return 1;
                }
            }
        }
    }

    public final void C(long j3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        if (u()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f976j;
        } while (atomicLongFieldUpdater.get(this) <= j3);
        int i3 = d.f988c;
        int i4 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f977k;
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

    @Override // K2.q
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    public final boolean e(long j3) {
        return j3 < f976j.get(this) || j3 < f975i.get(this) + ((long) this.f983f);
    }

    public final boolean f(Throwable th, boolean z3) {
        boolean z4;
        long j3;
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f974h;
        if (z3) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
                if (((int) (j7 >> 60)) != 0) {
                    break;
                }
                j jVar = d.f986a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j7, (((long) 1) << 60) + (j7 & 1152921504606846975L)));
        }
        w wVar = d.f1003s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f981o;
            if (atomicReferenceFieldUpdater.compareAndSet(this, wVar, th)) {
                z4 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != wVar) {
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
        s();
        if (z4) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f982p;
                obj = atomicReferenceFieldUpdater2.get(this);
                w wVar2 = obj == null ? d.f1001q : d.f1002r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, wVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                t.a(1, obj);
                ((z2.l) obj).j(m());
            }
        }
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (K2.j) ((N2.d) N2.d.f1241g.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final K2.j g(long r13) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.g(long):K2.j");
    }

    public final void h(long j3) {
        H0.b bVarA;
        j jVar = (j) f979m.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f975i;
            long j4 = atomicLongFieldUpdater.get(this);
            if (j3 < Math.max(((long) this.f983f) + j4, f976j.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j4, j4 + 1)) {
                long j5 = d.f987b;
                long j6 = j4 / j5;
                int i3 = (int) (j4 % j5);
                if (jVar.f1273h != j6) {
                    j jVarK = k(j6, jVar);
                    if (jVarK == null) {
                        continue;
                    } else {
                        jVar = jVarK;
                    }
                }
                Object objA = A(jVar, i3, j4, null);
                if (objA != d.f999o) {
                    jVar.a();
                    z2.l lVar = this.f984g;
                    if (lVar != null && (bVarA = AbstractC0095a.a(lVar, objA, null)) != null) {
                        throw bVarA;
                    }
                } else if (j4 < p()) {
                    jVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r1;
     */
    @Override // K2.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.i(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0195, code lost:
    
        q(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0198, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.j():void");
    }

    public final j k(long j3, j jVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        j jVar2 = d.f986a;
        c cVar = c.f985n;
        loop0: while (true) {
            objB = AbstractC0095a.b(jVar, j3, cVar);
            if (!AbstractC0095a.e(objB)) {
                u uVarC = AbstractC0095a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f979m;
                    u uVar = (u) atomicReferenceFieldUpdater.get(this);
                    if (uVar.f1273h >= uVarC.f1273h) {
                        break loop0;
                    }
                    if (!uVarC.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, uVarC)) {
                        if (atomicReferenceFieldUpdater.get(this) != uVar) {
                            if (uVarC.e()) {
                                uVarC.d();
                            }
                        }
                    }
                    if (uVar.e()) {
                        uVar.d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0095a.e(objB)) {
            s();
            if (jVar.f1273h * ((long) d.f987b) >= p()) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) AbstractC0095a.c(objB);
        boolean zU = u();
        long j5 = jVar3.f1273h;
        if (!zU && j3 <= f976j.get(this) / ((long) d.f987b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f980n;
                u uVar2 = (u) atomicReferenceFieldUpdater2.get(this);
                if (uVar2.f1273h >= j5 || !jVar3.i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, uVar2, jVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != uVar2) {
                        if (jVar3.e()) {
                            jVar3.d();
                        }
                    }
                }
                if (uVar2.e()) {
                    uVar2.d();
                }
            }
        }
        if (j5 <= j3) {
            return jVar3;
        }
        long j6 = ((long) d.f987b) * j5;
        do {
            atomicLongFieldUpdater = f975i;
            j4 = atomicLongFieldUpdater.get(this);
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, j6));
        if (j5 * ((long) d.f987b) >= p()) {
            return null;
        }
        jVar3.a();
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
    
        c(r26, r27, r5);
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
    
        r19.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0151, code lost:
    
        r1 = r27;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0155, code lost:
    
        c(r26, r1, r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [I2.f] */
    @Override // K2.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(java.lang.Object r27, r2.InterfaceC0670d r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.l(java.lang.Object, r2.d):java.lang.Object");
    }

    public final Throwable m() {
        return (Throwable) f981o.get(this);
    }

    public final Throwable n() {
        Throwable thM = m();
        return thM == null ? new k("Channel was closed") : thM;
    }

    public final Throwable o() {
        Throwable thM = m();
        return thM == null ? new l("Channel was closed") : thM;
    }

    public final long p() {
        return f974h.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        r0 = (K2.j) ((N2.d) N2.d.f1241g.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(long r19, boolean r21) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(f974h.get(this), false);
    }

    public boolean t() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x019a, code lost:
    
        r3 = (K2.j) r3.b();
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
        throw new UnsupportedOperationException("Method not decompiled: K2.b.toString():java.lang.String");
    }

    public final boolean u() {
        long j3 = f976j.get(this);
        return j3 == 0 || j3 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(long r5, K2.j r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f1273h
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            N2.d r0 = r7.b()
            K2.j r0 = (K2.j) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            N2.d r5 = r7.b()
            K2.j r5 = (K2.j) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = K2.b.f980n
            java.lang.Object r6 = r5.get(r4)
            N2.u r6 = (N2.u) r6
            long r0 = r6.f1273h
            long r2 = r7.f1273h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.b.v(long, K2.j):void");
    }

    public final Object w(Object obj, InterfaceC0670d interfaceC0670d) throws Throwable {
        H0.b bVarA;
        C0050f c0050f = new C0050f(1, M0.a.u(interfaceC0670d));
        c0050f.v();
        z2.l lVar = this.f984g;
        if (lVar == null || (bVarA = AbstractC0095a.a(lVar, obj, null)) == null) {
            c0050f.m(T2.a.l(o()));
        } else {
            M0.a.a(bVarA, o());
            c0050f.m(T2.a.l(bVarA));
        }
        Object objU = c0050f.u();
        return objU == EnumC0678a.f5389f ? objU : C0638h.f5170a;
    }

    public final void x(m0 m0Var, boolean z3) {
        if (m0Var instanceof InterfaceC0049e) {
            ((InterfaceC0670d) m0Var).m(T2.a.l(z3 ? n() : o()));
            return;
        }
        if (!(m0Var instanceof a)) {
            throw new IllegalStateException(("Unexpected waiter: " + m0Var).toString());
        }
        a aVar = (a) m0Var;
        C0050f c0050f = aVar.f972g;
        A2.i.b(c0050f);
        aVar.f972g = null;
        aVar.f971f = d.f996l;
        Throwable thM = aVar.f973h.m();
        if (thM == null) {
            c0050f.m(Boolean.FALSE);
        } else {
            c0050f.m(T2.a.l(thM));
        }
    }

    public final boolean y(Object obj, Object obj2) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof InterfaceC0049e)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            A2.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0049e interfaceC0049e = (InterfaceC0049e) obj;
            z2.l lVar = this.f984g;
            return d.a(interfaceC0049e, obj2, lVar != null ? new N2.p(lVar, obj2, interfaceC0049e.h()) : null);
        }
        A2.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C0050f c0050f = aVar.f972g;
        A2.i.b(c0050f);
        aVar.f972g = null;
        aVar.f971f = obj2;
        Boolean bool = Boolean.TRUE;
        z2.l lVar2 = aVar.f973h.f984g;
        return d.a(c0050f, bool, lVar2 != null ? new N2.p(lVar2, obj2, c0050f.f701j) : null);
    }
}
