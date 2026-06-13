package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableFutureC1089L0 extends AbstractC1213u0 implements RunnableFuture {

    /* JADX INFO: renamed from: m */
    public volatile RunnableC1086K0 f3047m;

    public RunnableFutureC1089L0(Callable callable) {
        this.f3047m = new RunnableC1086K0(this, callable);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1193p0
    /* JADX INFO: renamed from: b */
    public final String mo2295b() {
        RunnableC1086K0 runnableC1086K0 = this.f3047m;
        return runnableC1086K0 != null ? AbstractC1664d0.m3552b("task=[", runnableC1086K0.toString(), "]") : super.mo2295b();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1193p0
    /* JADX INFO: renamed from: c */
    public final void mo2338c() {
        RunnableC1086K0 runnableC1086K0;
        Object obj = this.f3195f;
        if (((obj instanceof C1149e0) && ((C1149e0) obj).f3137a) && (runnableC1086K0 = this.f3047m) != null) {
            RunnableC1229y0 runnableC1229y0 = RunnableC1086K0.f3042i;
            RunnableC1229y0 runnableC1229y02 = RunnableC1086K0.f3041h;
            Runnable runnable = (Runnable) runnableC1086K0.get();
            if (runnable instanceof Thread) {
                RunnableC1225x0 runnableC1225x0 = new RunnableC1225x0(runnableC1086K0);
                runnableC1225x0.setExclusiveOwnerThread(Thread.currentThread());
                if (runnableC1086K0.compareAndSet(runnable, runnableC1225x0)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) runnableC1086K0.getAndSet(runnableC1229y02)) == runnableC1229y0) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) runnableC1086K0.getAndSet(runnableC1229y02)) == runnableC1229y0) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f3047m = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        RunnableC1086K0 runnableC1086K0 = this.f3047m;
        if (runnableC1086K0 != null) {
            runnableC1086K0.run();
        }
        this.f3047m = null;
    }
}
