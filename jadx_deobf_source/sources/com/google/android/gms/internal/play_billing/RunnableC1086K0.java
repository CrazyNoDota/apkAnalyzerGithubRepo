package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1086K0 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: h */
    public static final RunnableC1229y0 f3041h = new RunnableC1229y0();

    /* JADX INFO: renamed from: i */
    public static final RunnableC1229y0 f3042i = new RunnableC1229y0();

    /* JADX INFO: renamed from: f */
    public final Callable f3043f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RunnableFutureC1089L0 f3044g;

    public RunnableC1086K0(RunnableFutureC1089L0 runnableFutureC1089L0, Callable callable) {
        this.f3044g = runnableFutureC1089L0;
        callable.getClass();
        this.f3043f = callable;
    }

    /* JADX INFO: renamed from: a */
    public final void m2344a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC1225x0 runnableC1225x0 = null;
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            boolean z4 = runnable instanceof RunnableC1225x0;
            RunnableC1229y0 runnableC1229y0 = f3042i;
            if (!z4) {
                if (runnable != runnableC1229y0) {
                    break;
                }
            } else {
                runnableC1225x0 = (RunnableC1225x0) runnable;
            }
            i3++;
            if (i3 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC1229y0 || compareAndSet(runnable, runnableC1229y0)) {
                z3 = Thread.interrupted() || z3;
                LockSupport.park(runnableC1225x0);
            }
            runnable = (Runnable) get();
        }
        if (z3) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            RunnableFutureC1089L0 runnableFutureC1089L0 = this.f3044g;
            boolean zIsDone = runnableFutureC1089L0.isDone();
            RunnableC1229y0 runnableC1229y0 = f3041h;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = this.f3043f.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC1229y0)) {
                            m2344a(threadCurrentThread);
                        }
                        runnableFutureC1089L0.m2546d(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, runnableC1229y0)) {
                            m2344a(threadCurrentThread);
                        }
                        runnableFutureC1089L0.getClass();
                        if (AbstractC1193p0.f3193k.mo2498K(runnableFutureC1089L0, null, AbstractC1193p0.f3194l)) {
                            AbstractC1193p0.m2543h(runnableFutureC1089L0);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, runnableC1229y0)) {
                m2344a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            runnableFutureC1089L0.getClass();
            if (objCall == null) {
                objCall = AbstractC1193p0.f3194l;
            }
            if (AbstractC1193p0.f3193k.mo2498K(runnableFutureC1089L0, null, objCall)) {
                AbstractC1193p0.m2543h(runnableFutureC1089L0);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable runnable = (Runnable) get();
        return (runnable == f3041h ? "running=[DONE]" : runnable instanceof RunnableC1225x0 ? "running=[INTERRUPTED]" : runnable instanceof Thread ? AbstractC1664d0.m3552b("running=[RUNNING ON ", ((Thread) runnable).getName(), "]") : "running=[NOT STARTED YET]") + ", " + this.f3043f.toString();
    }
}
