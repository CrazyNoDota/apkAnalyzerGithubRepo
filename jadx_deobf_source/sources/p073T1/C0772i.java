package p073T1;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: T1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0772i implements InterfaceC0768e {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f1912a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f1913b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f1914c = new AtomicBoolean(false);

    public C0772i(ExecutorService executorService) {
        this.f1912a = executorService;
    }

    @Override // p073T1.InterfaceC0768e
    /* JADX INFO: renamed from: a */
    public final void mo1404a(RunnableC0766c runnableC0766c) {
        this.f1913b.add(runnableC0766c);
        this.f1912a.execute(new RunnableC0771h(this, 0));
    }

    /* JADX INFO: renamed from: b */
    public final void m1405b() {
        ExecutorService executorService = this.f1912a;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f1913b;
        AtomicBoolean atomicBoolean = this.f1914c;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable != null) {
                    runnable.run();
                }
            } finally {
                atomicBoolean.set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    executorService.execute(new RunnableC0771h(this, 1));
                }
            }
        }
    }
}
