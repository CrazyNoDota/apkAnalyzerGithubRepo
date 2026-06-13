package P2;

import I2.AbstractC0066w;
import N2.s;
import N2.w;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor, Closeable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1356m = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1357n = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1358o = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final w f1359p = new w("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f1364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f1365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f1366l;
    private volatile long parkedWorkersStack;

    public b(int i3, int i4, long j3, String str) {
        this.f1360f = i3;
        this.f1361g = i4;
        this.f1362h = j3;
        this.f1363i = str;
        if (i3 < 1) {
            throw new IllegalArgumentException(A2.h.i(i3, "Core pool size ", " should be at least 1").toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(A2.h.k("Max pool size ", i4, " should be greater than or equals to core pool size ", i3).toString());
        }
        if (i4 > 2097150) {
            throw new IllegalArgumentException(A2.h.i(i4, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j3 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.f1364j = new e();
        this.f1365k = new e();
        this.f1366l = new s((i3 + 1) * 2);
        this.controlState = ((long) i3) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f1366l) {
            try {
                if (f1358o.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f1357n;
                long j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 & 2097151);
                int i4 = i3 - ((int) ((j3 & 4398044413952L) >> 21));
                if (i4 < 0) {
                    i4 = 0;
                }
                if (i4 >= this.f1360f) {
                    return 0;
                }
                if (i3 >= this.f1361g) {
                    return 0;
                }
                int i5 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i5 <= 0 || this.f1366l.b(i5) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i5);
                this.f1366l.c(i5, aVar);
                if (i5 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i6 = i4 + 1;
                aVar.start();
                return i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, i iVar, boolean z3) {
        h jVar;
        int i3;
        k.f1380f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            jVar = (h) runnable;
            jVar.f1372f = jNanoTime;
            jVar.f1373g = iVar;
        } else {
            jVar = new j(runnable, jNanoTime, iVar);
        }
        boolean z4 = false;
        boolean z5 = jVar.f1373g.f1374a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1357n;
        long jAddAndGet = z5 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !A2.i.a(aVar.f1355m, this)) {
            aVar = null;
        }
        if (aVar != null && (i3 = aVar.f1350h) != 5 && (jVar.f1373g.f1374a != 0 || i3 != 2)) {
            aVar.f1354l = true;
            m mVar = aVar.f1348f;
            if (z3) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                h hVar = (h) m.f1384b.getAndSet(mVar, jVar);
                jVar = hVar == null ? null : mVar.a(hVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f1373g.f1374a == 1 ? this.f1365k.a(jVar) : this.f1364j.a(jVar))) {
                throw new RejectedExecutionException(d0.c(new StringBuilder(), this.f1363i, " was terminated"));
            }
        }
        if (z3 && aVar != null) {
            z4 = true;
        }
        if (z5) {
            if (z4 || e() || d(jAddAndGet)) {
                return;
            }
            e();
            return;
        }
        if (z4 || e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(a aVar, int i3, int i4) {
        while (true) {
            long j3 = f1356m.get(this);
            int i5 = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (i5 == i3) {
                if (i4 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == f1359p) {
                            i5 = -1;
                            break;
                        }
                        if (objC == null) {
                            i5 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i5 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i5 = i4;
                }
            }
            if (i5 >= 0) {
                if (f1356m.compareAndSet(this, j3, ((long) i5) | j4)) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = P2.b.f1358o
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Laf
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof P2.a
            r3 = 0
            if (r1 == 0) goto L18
            P2.a r0 = (P2.a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            P2.b r1 = r0.f1355m
            boolean r1 = A2.i.a(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            N2.s r1 = r8.f1366l
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = P2.b.f1357n     // Catch: java.lang.Throwable -> Lc1
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L77
            r1 = r2
        L37:
            N2.s r5 = r8.f1366l
            java.lang.Object r5 = r5.b(r1)
            A2.i.b(r5)
            P2.a r5 = (P2.a) r5
            if (r5 == r0) goto L72
        L44:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L53
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L53:
            P2.m r5 = r5.f1348f
            P2.e r6 = r8.f1365k
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = P2.m.f1384b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            P2.h r7 = (P2.h) r7
            if (r7 == 0) goto L67
            r6.a(r7)
        L67:
            P2.h r7 = r5.b()
            if (r7 != 0) goto L6e
            goto L72
        L6e:
            r6.a(r7)
            goto L67
        L72:
            if (r1 == r4) goto L77
            int r1 = r1 + 1
            goto L37
        L77:
            P2.e r1 = r8.f1365k
            r1.b()
            P2.e r1 = r8.f1364j
            r1.b()
        L81:
            if (r0 == 0) goto L89
            P2.h r1 = r0.a(r2)
            if (r1 != 0) goto Lb0
        L89:
            P2.e r1 = r8.f1364j
            java.lang.Object r1 = r1.d()
            P2.h r1 = (P2.h) r1
            if (r1 != 0) goto Lb0
            P2.e r1 = r8.f1365k
            java.lang.Object r1 = r1.d()
            P2.h r1 = (P2.h) r1
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto La3
            r1 = 5
            r0.h(r1)
        La3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = P2.b.f1356m
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = P2.b.f1357n
            r0.set(r8, r1)
        Laf:
            return
        Lb0:
            r1.run()     // Catch: java.lang.Throwable -> Lb4
            goto L81
        Lb4:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L81
        Lc1:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.b.close():void");
    }

    public final boolean d(long j3) {
        int i3 = ((int) (2097151 & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.f1360f;
        if (i3 < i4) {
            int iA = a();
            if (iA == 1 && i4 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        w wVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1356m;
            long j3 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f1366l.b((int) (2097151 & j3));
            if (aVar == null) {
                aVar = null;
            } else {
                long j4 = (2097152 + j3) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    wVar = f1359p;
                    if (objC == wVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j3, j4 | ((long) iB))) {
                    aVar.g(wVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f1347n.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, k.f1381g, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        s sVar = this.f1366l;
        int iA = sVar.a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < iA; i8++) {
            a aVar = (a) sVar.b(i8);
            if (aVar != null) {
                m mVar = aVar.f1348f;
                mVar.getClass();
                int i9 = m.f1384b.get(mVar) != null ? (m.f1385c.get(mVar) - m.f1386d.get(mVar)) + 1 : m.f1385c.get(mVar) - m.f1386d.get(mVar);
                int iB = M.j.b(aVar.f1350h);
                if (iB == 0) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i9);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iB == 1) {
                    i4++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i9);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iB == 2) {
                    i5++;
                } else if (iB == 3) {
                    i6++;
                    if (i9 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i9);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iB == 4) {
                    i7++;
                }
            }
        }
        long j3 = f1357n.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f1363i);
        sb4.append('@');
        sb4.append(AbstractC0066w.b(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.f1360f;
        sb4.append(i10);
        sb4.append(", max = ");
        sb4.append(this.f1361g);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i3);
        sb4.append(", blocking = ");
        sb4.append(i4);
        sb4.append(", parked = ");
        sb4.append(i5);
        sb4.append(", dormant = ");
        sb4.append(i6);
        sb4.append(", terminated = ");
        sb4.append(i7);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f1364j.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f1365k.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j3));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j3) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i10 - ((int) ((j3 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
