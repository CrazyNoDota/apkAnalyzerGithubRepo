package p043L0;

import java.io.Serializable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: L0.a */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0478a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1106a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f1107b;

    /* JADX INFO: renamed from: c */
    public final Serializable f1108c;

    public ThreadFactoryC0478a() {
        this.f1106a = 1;
        this.f1107b = Executors.defaultThreadFactory();
        this.f1108c = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1106a) {
            case 0:
                Thread threadNewThread = this.f1107b.newThread(new RunnableC0479b(runnable, 0));
                threadNewThread.setName((String) this.f1108c);
                return threadNewThread;
            default:
                AtomicInteger atomicInteger = (AtomicInteger) this.f1108c;
                Thread threadNewThread2 = this.f1107b.newThread(runnable);
                threadNewThread2.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
                return threadNewThread2;
        }
    }

    public ThreadFactoryC0478a(String str) {
        this.f1106a = 0;
        this.f1107b = Executors.defaultThreadFactory();
        this.f1108c = str;
    }
}
