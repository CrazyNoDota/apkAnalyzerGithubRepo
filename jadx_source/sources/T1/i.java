package T1;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f1826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f1827b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1828c = new AtomicBoolean(false);

    public i(ExecutorService executorService) {
        this.f1826a = executorService;
    }

    @Override // T1.e
    public final void a(c cVar) {
        this.f1827b.add(cVar);
        this.f1826a.execute(new h(this, 0));
    }

    public final void b() {
        ExecutorService executorService = this.f1826a;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f1827b;
        AtomicBoolean atomicBoolean = this.f1828c;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable != null) {
                    runnable.run();
                }
            } finally {
                atomicBoolean.set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    executorService.execute(new h(this, 1));
                }
            }
        }
    }
}
