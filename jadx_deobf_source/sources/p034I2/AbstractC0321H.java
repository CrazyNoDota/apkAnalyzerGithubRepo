package p034I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p052N2.C0566n;
import p052N2.C0575w;
import p154q2.C1986b;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: I2.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0321H extends AbstractC0322I implements InterfaceC0377z {

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater f700l = AtomicReferenceFieldUpdater.newUpdater(AbstractC0321H.class, Object.class, "_queue");

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f701m = AtomicReferenceFieldUpdater.newUpdater(AbstractC0321H.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: n */
    public static final AtomicIntegerFieldUpdater f702n = AtomicIntegerFieldUpdater.newUpdater(AbstractC0321H.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        mo783o(runnable);
    }

    @Override // p034I2.AbstractC0322I
    /* JADX INFO: renamed from: l */
    public final long mo782l() {
        Runnable runnable;
        if (m788m()) {
            return 0L;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f700l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof C0566n)) {
                if (obj != AbstractC0374w.f769b) {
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
            C0566n c0566n = (C0566n) obj;
            Object objM1110d = c0566n.m1110d();
            if (objM1110d != C0566n.f1313g) {
                runnable = (Runnable) objM1110d;
                break;
            }
            C0566n c0566nM1109c = c0566n.m1109c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0566nM1109c) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C1986b c1986b = this.f706j;
        if (((c1986b == null || c1986b.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f700l.get(this);
        if (obj2 == null) {
        } else if (obj2 instanceof C0566n) {
            long j3 = C0566n.f1312f.get((C0566n) obj2);
            if (((int) (1073741823 & j3)) != ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        } else if (obj2 != AbstractC0374w.f769b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        p034I2.RunnableC0375x.f777o.mo783o(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo783o(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p034I2.AbstractC0321H.f700l
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = p034I2.AbstractC0321H.f702n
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
            boolean r2 = r1 instanceof p052N2.C0566n
            r3 = 1
            if (r2 == 0) goto L46
            r2 = r1
            N2.n r2 = (p052N2.C0566n) r2
            int r4 = r2.m1107a(r6)
            if (r4 == 0) goto L66
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            N2.n r2 = r2.m1109c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            N2.w r2 = p034I2.AbstractC0374w.f769b
            if (r1 != r2) goto L50
        L4a:
            I2.x r0 = p034I2.RunnableC0375x.f777o
            r0.mo783o(r6)
            goto L73
        L50:
            N2.n r2 = new N2.n
            r4 = 8
            r2.<init>(r4, r3)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.m1107a(r3)
            r2.m1107a(r6)
        L60:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L74
        L66:
            java.lang.Thread r6 = r5.mo786j()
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
        throw new UnsupportedOperationException("Method not decompiled: p034I2.AbstractC0321H.mo783o(java.lang.Runnable):void");
    }

    /* JADX INFO: renamed from: p */
    public final boolean m784p() {
        C1986b c1986b = this.f706j;
        if (!(c1986b != null ? c1986b.isEmpty() : true)) {
            return false;
        }
        Object obj = f700l.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C0566n) {
            long j3 = C0566n.f1312f.get((C0566n) obj);
            if (((int) (1073741823 & j3)) == ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0374w.f769b) {
            return true;
        }
        return false;
    }

    @Override // p034I2.AbstractC0322I
    public void shutdown() {
        AbstractC0356i0.f745a.set(null);
        f702n.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f700l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C0575w c0575w = AbstractC0374w.f769b;
            if (obj != null) {
                if (!(obj instanceof C0566n)) {
                    if (obj != c0575w) {
                        C0566n c0566n = new C0566n(8, true);
                        c0566n.m1107a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0566n)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((C0566n) obj).m1108b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0575w)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (mo782l() <= 0) {
        }
        System.nanoTime();
    }
}
