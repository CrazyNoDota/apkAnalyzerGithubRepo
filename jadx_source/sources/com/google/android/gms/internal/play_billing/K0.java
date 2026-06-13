package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RunnableC0267y0 f2902h = new RunnableC0267y0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final RunnableC0267y0 f2903i = new RunnableC0267y0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Callable f2904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L0 f2905g;

    public K0(L0 l0, Callable callable) {
        this.f2905g = l0;
        callable.getClass();
        this.f2904f = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC0264x0 runnableC0264x0 = null;
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            boolean z4 = runnable instanceof RunnableC0264x0;
            RunnableC0267y0 runnableC0267y0 = f2903i;
            if (!z4) {
                if (runnable != runnableC0267y0) {
                    break;
                }
            } else {
                runnableC0264x0 = (RunnableC0264x0) runnable;
            }
            i3++;
            if (i3 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC0267y0 || compareAndSet(runnable, runnableC0267y0)) {
                z3 = Thread.interrupted() || z3;
                LockSupport.park(runnableC0264x0);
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
            L0 l0 = this.f2905g;
            boolean zIsDone = l0.isDone();
            RunnableC0267y0 runnableC0267y0 = f2902h;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = this.f2904f.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC0267y0)) {
                            a(threadCurrentThread);
                        }
                        l0.d(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, runnableC0267y0)) {
                            a(threadCurrentThread);
                        }
                        l0.getClass();
                        if (AbstractC0241p0.f3052k.K(l0, null, AbstractC0241p0.f3053l)) {
                            AbstractC0241p0.h(l0);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, runnableC0267y0)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            l0.getClass();
            if (objCall == null) {
                objCall = AbstractC0241p0.f3053l;
            }
            if (AbstractC0241p0.f3052k.K(l0, null, objCall)) {
                AbstractC0241p0.h(l0);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable runnable = (Runnable) get();
        return (runnable == f2902h ? "running=[DONE]" : runnable instanceof RunnableC0264x0 ? "running=[INTERRUPTED]" : runnable instanceof Thread ? k.d0.b("running=[RUNNING ON ", ((Thread) runnable).getName(), "]") : "running=[NOT STARTED YET]") + ", " + this.f2904f.toString();
    }
}
