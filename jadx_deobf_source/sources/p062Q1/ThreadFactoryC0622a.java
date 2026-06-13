package p062Q1;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: Q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0622a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public int f1456a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder sb = new StringBuilder("flutter-worker-");
        int i3 = this.f1456a;
        this.f1456a = i3 + 1;
        sb.append(i3);
        thread.setName(sb.toString());
        return thread;
    }
}
