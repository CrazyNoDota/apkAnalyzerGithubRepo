package q1;

import I1.RunnableC0038m;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: q1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0641a implements ThreadFactory {
    public static final ThreadFactory e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f5242a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f5245d;

    public ThreadFactoryC0641a(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        this.f5243b = str;
        this.f5244c = i3;
        this.f5245d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = e.newThread(new RunnableC0038m(this, 9, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f5243b + " Thread #" + this.f5242a.getAndIncrement());
        return threadNewThread;
    }
}
