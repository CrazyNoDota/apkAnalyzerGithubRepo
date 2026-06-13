package I2;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class K extends J implements InterfaceC0069z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f667h;

    public K(Executor executor) {
        Method method;
        this.f667h = executor;
        Method method2 = N2.c.f1239a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = N2.c.f1239a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f667h;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof K) && ((K) obj).f667h == this.f667h;
    }

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        try {
            this.f667h.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            Q q3 = (Q) interfaceC0675i.n(C0063t.f725g);
            if (q3 != null) {
                q3.a(cancellationException);
            }
            C.f657b.g(interfaceC0675i, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f667h);
    }

    @Override // I2.AbstractC0062s
    public final String toString() {
        return this.f667h.toString();
    }
}
