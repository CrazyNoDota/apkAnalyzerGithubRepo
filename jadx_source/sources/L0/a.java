package L0;

import java.io.Serializable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f1059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f1060c;

    public a() {
        this.f1058a = 1;
        this.f1059b = Executors.defaultThreadFactory();
        this.f1060c = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1058a) {
            case 0:
                Thread threadNewThread = this.f1059b.newThread(new b(runnable, 0));
                threadNewThread.setName((String) this.f1060c);
                return threadNewThread;
            default:
                AtomicInteger atomicInteger = (AtomicInteger) this.f1060c;
                Thread threadNewThread2 = this.f1059b.newThread(runnable);
                threadNewThread2.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
                return threadNewThread2;
        }
    }

    public a(String str) {
        this.f1058a = 0;
        this.f1059b = Executors.defaultThreadFactory();
        this.f1060c = str;
    }
}
