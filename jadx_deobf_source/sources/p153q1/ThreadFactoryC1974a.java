package p153q1;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p033I1.RunnableC0300m;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1974a implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f5488e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f5489a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f5490b;

    /* JADX INFO: renamed from: c */
    public final int f5491c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f5492d;

    public ThreadFactoryC1974a(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        this.f5490b = str;
        this.f5491c = i3;
        this.f5492d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f5488e.newThread(new RunnableC0300m(this, 9, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f5490b + " Thread #" + this.f5489a.getAndIncrement());
        return threadNewThread;
    }
}
