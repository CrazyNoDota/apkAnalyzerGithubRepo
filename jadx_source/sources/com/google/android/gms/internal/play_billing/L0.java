package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends AbstractC0255u0 implements RunnableFuture {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile K0 f2908m;

    public L0(Callable callable) {
        this.f2908m = new K0(this, callable);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0241p0
    public final String b() {
        K0 k02 = this.f2908m;
        return k02 != null ? k.d0.b("task=[", k02.toString(), "]") : super.b();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0241p0
    public final void c() {
        K0 k02;
        Object obj = this.f3054f;
        if (((obj instanceof C0208e0) && ((C0208e0) obj).f2996a) && (k02 = this.f2908m) != null) {
            RunnableC0267y0 runnableC0267y0 = K0.f2903i;
            RunnableC0267y0 runnableC0267y02 = K0.f2902h;
            Runnable runnable = (Runnable) k02.get();
            if (runnable instanceof Thread) {
                RunnableC0264x0 runnableC0264x0 = new RunnableC0264x0(k02);
                runnableC0264x0.setExclusiveOwnerThread(Thread.currentThread());
                if (k02.compareAndSet(runnable, runnableC0264x0)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) k02.getAndSet(runnableC0267y02)) == runnableC0267y0) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) k02.getAndSet(runnableC0267y02)) == runnableC0267y0) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f2908m = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        K0 k02 = this.f2908m;
        if (k02 != null) {
            k02.run();
        }
        this.f2908m = null;
    }
}
