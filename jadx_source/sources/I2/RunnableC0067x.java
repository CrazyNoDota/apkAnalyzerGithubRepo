package I2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: I2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0067x extends H implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final RunnableC0067x f734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f735p;

    static {
        Long l3;
        RunnableC0067x runnableC0067x = new RunnableC0067x();
        f734o = runnableC0067x;
        runnableC0067x.k(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        f735p = timeUnit.toNanos(l3.longValue());
    }

    @Override // I2.I
    public final Thread j() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // I2.H
    public final void o(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.o(runnable);
    }

    public final synchronized void q() {
        int i3 = debugStatus;
        if (i3 == 2 || i3 == 3) {
            debugStatus = 3;
            H.f660l.set(this, null);
            H.f661m.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zP;
        i0.f704a.set(this);
        try {
            synchronized (this) {
                int i3 = debugStatus;
                if (i3 == 2 || i3 == 3) {
                    if (zP) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j3 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jL = l();
                    if (jL == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j3 == Long.MAX_VALUE) {
                            j3 = f735p + jNanoTime;
                        }
                        long j4 = j3 - jNanoTime;
                        if (j4 <= 0) {
                            _thread = null;
                            q();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        if (jL > j4) {
                            jL = j4;
                        }
                    } else {
                        j3 = Long.MAX_VALUE;
                    }
                    if (jL > 0) {
                        int i4 = debugStatus;
                        if (i4 == 2 || i4 == 3) {
                            _thread = null;
                            q();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        LockSupport.parkNanos(this, jL);
                    }
                }
            }
        } finally {
            _thread = null;
            q();
            if (!p()) {
                j();
            }
        }
    }

    @Override // I2.H, I2.I
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
