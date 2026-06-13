package p034I2;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p052N2.AbstractC0555c;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: I2.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0324K extends AbstractC0323J implements InterfaceC0377z {

    /* JADX INFO: renamed from: h */
    public final Executor f707h;

    public C0324K(Executor executor) {
        Method method;
        this.f707h = executor;
        Method method2 = AbstractC0555c.f1290a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC0555c.f1290a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f707h;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0324K) && ((C0324K) obj).f707h == this.f707h;
    }

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        try {
            this.f707h.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC2047i.mo832n(C0371t.f767g);
            if (interfaceC0330Q != null) {
                interfaceC0330Q.mo790a(cancellationException);
            }
            AbstractC0316C.f697b.mo781g(interfaceC2047i, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f707h);
    }

    @Override // p034I2.AbstractC0370s
    public final String toString() {
        return this.f707h.toString();
    }
}
