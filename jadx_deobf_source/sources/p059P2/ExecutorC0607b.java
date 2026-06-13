package p059P2;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p034I2.AbstractC0374w;
import p045M.AbstractC0509j;
import p052N2.C0571s;
import p052N2.C0575w;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: P2.b */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0607b implements Executor, Closeable {

    /* JADX INFO: renamed from: m */
    public static final AtomicLongFieldUpdater f1410m = AtomicLongFieldUpdater.newUpdater(ExecutorC0607b.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: n */
    public static final AtomicLongFieldUpdater f1411n = AtomicLongFieldUpdater.newUpdater(ExecutorC0607b.class, "controlState");

    /* JADX INFO: renamed from: o */
    public static final AtomicIntegerFieldUpdater f1412o = AtomicIntegerFieldUpdater.newUpdater(ExecutorC0607b.class, "_isTerminated");

    /* JADX INFO: renamed from: p */
    public static final C0575w f1413p = new C0575w("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;

    /* JADX INFO: renamed from: f */
    public final int f1414f;

    /* JADX INFO: renamed from: g */
    public final int f1415g;

    /* JADX INFO: renamed from: h */
    public final long f1416h;

    /* JADX INFO: renamed from: i */
    public final String f1417i;

    /* JADX INFO: renamed from: j */
    public final C0610e f1418j;

    /* JADX INFO: renamed from: k */
    public final C0610e f1419k;

    /* JADX INFO: renamed from: l */
    public final C0571s f1420l;
    private volatile long parkedWorkersStack;

    public ExecutorC0607b(int i3, int i4, long j3, String str) {
        this.f1414f = i3;
        this.f1415g = i4;
        this.f1416h = j3;
        this.f1417i = str;
        if (i3 < 1) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(i3, "Core pool size ", " should be at least 1").toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(AbstractC0010h.m16k("Max pool size ", i4, " should be greater than or equals to core pool size ", i3).toString());
        }
        if (i4 > 2097150) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(i4, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j3 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.f1418j = new C0610e();
        this.f1419k = new C0610e();
        this.f1420l = new C0571s((i3 + 1) * 2);
        this.controlState = ((long) i3) << 42;
        this._isTerminated = 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m1166a() {
        synchronized (this.f1420l) {
            try {
                if (f1412o.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f1411n;
                long j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 & 2097151);
                int i4 = i3 - ((int) ((j3 & 4398044413952L) >> 21));
                if (i4 < 0) {
                    i4 = 0;
                }
                if (i4 >= this.f1414f) {
                    return 0;
                }
                if (i3 >= this.f1415g) {
                    return 0;
                }
                int i5 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i5 <= 0 || this.f1420l.m1112b(i5) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C0606a c0606a = new C0606a(this, i5);
                this.f1420l.m1113c(i5, c0606a);
                if (i5 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i6 = i4 + 1;
                c0606a.start();
                return i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1167b(Runnable runnable, C0614i c0614i, boolean z3) {
        AbstractRunnableC0613h c0615j;
        int i3;
        AbstractC0616k.f1435f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC0613h) {
            c0615j = (AbstractRunnableC0613h) runnable;
            c0615j.f1426f = jNanoTime;
            c0615j.f1427g = c0614i;
        } else {
            c0615j = new C0615j(runnable, jNanoTime, c0614i);
        }
        boolean z4 = false;
        boolean z5 = c0615j.f1427g.f1428a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1411n;
        long jAddAndGet = z5 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C0606a c0606a = threadCurrentThread instanceof C0606a ? (C0606a) threadCurrentThread : null;
        if (c0606a == null || !AbstractC0011i.m22a(c0606a.f1409m, this)) {
            c0606a = null;
        }
        if (c0606a != null && (i3 = c0606a.f1404h) != 5 && (c0615j.f1427g.f1428a != 0 || i3 != 2)) {
            c0606a.f1408l = true;
            C0618m c0618m = c0606a.f1402f;
            if (z3) {
                c0615j = c0618m.m1172a(c0615j);
            } else {
                c0618m.getClass();
                AbstractRunnableC0613h abstractRunnableC0613h = (AbstractRunnableC0613h) C0618m.f1439b.getAndSet(c0618m, c0615j);
                c0615j = abstractRunnableC0613h == null ? null : c0618m.m1172a(abstractRunnableC0613h);
            }
        }
        if (c0615j != null) {
            if (!(c0615j.f1427g.f1428a == 1 ? this.f1419k.m1103a(c0615j) : this.f1418j.m1103a(c0615j))) {
                throw new RejectedExecutionException(AbstractC1664d0.m3553c(new StringBuilder(), this.f1417i, " was terminated"));
            }
        }
        if (z3 && c0606a != null) {
            z4 = true;
        }
        if (z5) {
            if (z4 || m1170e() || m1169d(jAddAndGet)) {
                return;
            }
            m1170e();
            return;
        }
        if (z4 || m1170e() || m1169d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m1170e();
    }

    /* JADX INFO: renamed from: c */
    public final void m1168c(C0606a c0606a, int i3, int i4) {
        while (true) {
            long j3 = f1410m.get(this);
            int i5 = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (i5 == i3) {
                if (i4 == 0) {
                    Object objM1159c = c0606a.m1159c();
                    while (true) {
                        if (objM1159c == f1413p) {
                            i5 = -1;
                            break;
                        }
                        if (objM1159c == null) {
                            i5 = 0;
                            break;
                        }
                        C0606a c0606a2 = (C0606a) objM1159c;
                        int iM1158b = c0606a2.m1158b();
                        if (iM1158b != 0) {
                            i5 = iM1158b;
                            break;
                        }
                        objM1159c = c0606a2.m1159c();
                    }
                } else {
                    i5 = i4;
                }
            }
            if (i5 >= 0) {
                if (f1410m.compareAndSet(this, j3, ((long) i5) | j4)) {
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
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p059P2.ExecutorC0607b.f1412o
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Laf
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof p059P2.C0606a
            r3 = 0
            if (r1 == 0) goto L18
            P2.a r0 = (p059P2.C0606a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            P2.b r1 = r0.f1409m
            boolean r1 = p003A2.AbstractC0011i.m22a(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            N2.s r1 = r8.f1420l
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = p059P2.ExecutorC0607b.f1411n     // Catch: java.lang.Throwable -> Lc1
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L77
            r1 = r2
        L37:
            N2.s r5 = r8.f1420l
            java.lang.Object r5 = r5.m1112b(r1)
            p003A2.AbstractC0011i.m23b(r5)
            P2.a r5 = (p059P2.C0606a) r5
            if (r5 == r0) goto L72
        L44:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L53
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L53:
            P2.m r5 = r5.f1402f
            P2.e r6 = r8.f1419k
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = p059P2.C0618m.f1439b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            P2.h r7 = (p059P2.AbstractRunnableC0613h) r7
            if (r7 == 0) goto L67
            r6.m1103a(r7)
        L67:
            P2.h r7 = r5.m1173b()
            if (r7 != 0) goto L6e
            goto L72
        L6e:
            r6.m1103a(r7)
            goto L67
        L72:
            if (r1 == r4) goto L77
            int r1 = r1 + 1
            goto L37
        L77:
            P2.e r1 = r8.f1419k
            r1.m1104b()
            P2.e r1 = r8.f1418j
            r1.m1104b()
        L81:
            if (r0 == 0) goto L89
            P2.h r1 = r0.m1157a(r2)
            if (r1 != 0) goto Lb0
        L89:
            P2.e r1 = r8.f1418j
            java.lang.Object r1 = r1.m1106d()
            P2.h r1 = (p059P2.AbstractRunnableC0613h) r1
            if (r1 != 0) goto Lb0
            P2.e r1 = r8.f1419k
            java.lang.Object r1 = r1.m1106d()
            P2.h r1 = (p059P2.AbstractRunnableC0613h) r1
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto La3
            r1 = 5
            r0.m1164h(r1)
        La3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p059P2.ExecutorC0607b.f1410m
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p059P2.ExecutorC0607b.f1411n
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
        throw new UnsupportedOperationException("Method not decompiled: p059P2.ExecutorC0607b.close():void");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1169d(long j3) {
        int i3 = ((int) (2097151 & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.f1414f;
        if (i3 < i4) {
            int iM1166a = m1166a();
            if (iM1166a == 1 && i4 > 1) {
                m1166a();
            }
            if (iM1166a > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1170e() {
        C0575w c0575w;
        int iM1158b;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1410m;
            long j3 = atomicLongFieldUpdater.get(this);
            C0606a c0606a = (C0606a) this.f1420l.m1112b((int) (2097151 & j3));
            if (c0606a == null) {
                c0606a = null;
            } else {
                long j4 = (2097152 + j3) & (-2097152);
                Object objM1159c = c0606a.m1159c();
                while (true) {
                    c0575w = f1413p;
                    if (objM1159c == c0575w) {
                        iM1158b = -1;
                        break;
                    }
                    if (objM1159c == null) {
                        iM1158b = 0;
                        break;
                    }
                    C0606a c0606a2 = (C0606a) objM1159c;
                    iM1158b = c0606a2.m1158b();
                    if (iM1158b != 0) {
                        break;
                    }
                    objM1159c = c0606a2.m1159c();
                }
                if (iM1158b >= 0 && atomicLongFieldUpdater.compareAndSet(this, j3, j4 | ((long) iM1158b))) {
                    c0606a.m1163g(c0575w);
                }
            }
            if (c0606a == null) {
                return false;
            }
            if (C0606a.f1401n.compareAndSet(c0606a, -1, 0)) {
                LockSupport.unpark(c0606a);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m1167b(runnable, AbstractC0616k.f1436g, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C0571s c0571s = this.f1420l;
        int iM1111a = c0571s.m1111a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < iM1111a; i8++) {
            C0606a c0606a = (C0606a) c0571s.m1112b(i8);
            if (c0606a != null) {
                C0618m c0618m = c0606a.f1402f;
                c0618m.getClass();
                int i9 = C0618m.f1439b.get(c0618m) != null ? (C0618m.f1440c.get(c0618m) - C0618m.f1441d.get(c0618m)) + 1 : C0618m.f1440c.get(c0618m) - C0618m.f1441d.get(c0618m);
                int iM989b = AbstractC0509j.m989b(c0606a.f1404h);
                if (iM989b == 0) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i9);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iM989b == 1) {
                    i4++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i9);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iM989b == 2) {
                    i5++;
                } else if (iM989b == 3) {
                    i6++;
                    if (i9 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i9);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iM989b == 4) {
                    i7++;
                }
            }
        }
        long j3 = f1411n.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f1417i);
        sb4.append('@');
        sb4.append(AbstractC0374w.m870b(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.f1414f;
        sb4.append(i10);
        sb4.append(", max = ");
        sb4.append(this.f1415g);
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
        sb4.append(this.f1418j.m1105c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f1419k.m1105c());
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
