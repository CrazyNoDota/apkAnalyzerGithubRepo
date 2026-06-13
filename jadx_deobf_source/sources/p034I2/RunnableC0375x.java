package p034I2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: I2.x */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0375x extends AbstractC0321H implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: o */
    public static final RunnableC0375x f777o;

    /* JADX INFO: renamed from: p */
    public static final long f778p;

    static {
        Long l3;
        RunnableC0375x runnableC0375x = new RunnableC0375x();
        f777o = runnableC0375x;
        runnableC0375x.m787k(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        f778p = timeUnit.toNanos(l3.longValue());
    }

    @Override // p034I2.AbstractC0322I
    /* JADX INFO: renamed from: j */
    public final Thread mo786j() {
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

    @Override // p034I2.AbstractC0321H
    /* JADX INFO: renamed from: o */
    public final void mo783o(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo783o(runnable);
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m883q() {
        int i3 = debugStatus;
        if (i3 == 2 || i3 == 3) {
            debugStatus = 3;
            AbstractC0321H.f700l.set(this, null);
            AbstractC0321H.f701m.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zM784p;
        AbstractC0356i0.f745a.set(this);
        try {
            synchronized (this) {
                int i3 = debugStatus;
                if (i3 == 2 || i3 == 3) {
                    if (zM784p) {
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
                    long jMo782l = mo782l();
                    if (jMo782l == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j3 == Long.MAX_VALUE) {
                            j3 = f778p + jNanoTime;
                        }
                        long j4 = j3 - jNanoTime;
                        if (j4 <= 0) {
                            _thread = null;
                            m883q();
                            if (m784p()) {
                                return;
                            }
                            mo786j();
                            return;
                        }
                        if (jMo782l > j4) {
                            jMo782l = j4;
                        }
                    } else {
                        j3 = Long.MAX_VALUE;
                    }
                    if (jMo782l > 0) {
                        int i4 = debugStatus;
                        if (i4 == 2 || i4 == 3) {
                            _thread = null;
                            m883q();
                            if (m784p()) {
                                return;
                            }
                            mo786j();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo782l);
                    }
                }
            }
        } finally {
            _thread = null;
            m883q();
            if (!m784p()) {
                mo786j();
            }
        }
    }

    @Override // p034I2.AbstractC0321H, p034I2.AbstractC0322I
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
