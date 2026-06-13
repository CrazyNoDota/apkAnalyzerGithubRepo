package p178y;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: y.i */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2155i implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C2154h(runnable);
    }
}
