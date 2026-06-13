package I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q2.C0643b;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public abstract class H extends I implements InterfaceC0069z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f660l = AtomicReferenceFieldUpdater.newUpdater(H.class, Object.class, "_queue");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f661m = AtomicReferenceFieldUpdater.newUpdater(H.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f662n = AtomicIntegerFieldUpdater.newUpdater(H.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        o(runnable);
    }

    @Override // I2.I
    public final long l() {
        Runnable runnable;
        if (m()) {
            return 0L;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f660l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof N2.n)) {
                if (obj != AbstractC0066w.f727b) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
                break;
            }
            N2.n nVar = (N2.n) obj;
            Object objD = nVar.d();
            if (objD != N2.n.f1261g) {
                runnable = (Runnable) objD;
                break;
            }
            N2.n nVarC = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C0643b c0643b = this.f666j;
        if (((c0643b == null || c0643b.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f660l.get(this);
        if (obj2 == null) {
        } else if (obj2 instanceof N2.n) {
            long j3 = N2.n.f1260f.get((N2.n) obj2);
            if (((int) (1073741823 & j3)) != ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        } else if (obj2 != AbstractC0066w.f727b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        I2.RunnableC0067x.f734o.o(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = I2.H.f660l
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = I2.H.f662n
            int r2 = r2.get(r5)
            if (r2 == 0) goto Lf
            goto L4a
        Lf:
            if (r1 != 0) goto L20
        L11:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L19
            goto L66
        L19:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L11
            goto L0
        L20:
            boolean r2 = r1 instanceof N2.n
            r3 = 1
            if (r2 == 0) goto L46
            r2 = r1
            N2.n r2 = (N2.n) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L66
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            N2.n r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            N2.w r2 = I2.AbstractC0066w.f727b
            if (r1 != r2) goto L50
        L4a:
            I2.x r0 = I2.RunnableC0067x.f734o
            r0.o(r6)
            goto L73
        L50:
            N2.n r2 = new N2.n
            r4 = 8
            r2.<init>(r4, r3)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r6)
        L60:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L74
        L66:
            java.lang.Thread r6 = r5.j()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r0 == r6) goto L73
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L73:
            return
        L74:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L60
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.H.o(java.lang.Runnable):void");
    }

    public final boolean p() {
        C0643b c0643b = this.f666j;
        if (!(c0643b != null ? c0643b.isEmpty() : true)) {
            return false;
        }
        Object obj = f660l.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof N2.n) {
            long j3 = N2.n.f1260f.get((N2.n) obj);
            if (((int) (1073741823 & j3)) == ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0066w.f727b) {
            return true;
        }
        return false;
    }

    @Override // I2.I
    public void shutdown() {
        i0.f704a.set(null);
        f662n.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f660l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            N2.w wVar = AbstractC0066w.f727b;
            if (obj != null) {
                if (!(obj instanceof N2.n)) {
                    if (obj != wVar) {
                        N2.n nVar = new N2.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((N2.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, wVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (l() <= 0) {
        }
        System.nanoTime();
    }
}
