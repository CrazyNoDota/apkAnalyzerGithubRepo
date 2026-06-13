package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t2 */
/* JADX INFO: loaded from: classes.dex */
public class C1211t2 implements InterfaceFutureC1056A0 {

    /* JADX INFO: renamed from: i */
    public static final boolean f3222i = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: j */
    public static final Logger f3223j = Logger.getLogger(C1211t2.class.getName());

    /* JADX INFO: renamed from: k */
    public static final AbstractC1154f1 f3224k;

    /* JADX INFO: renamed from: l */
    public static final Object f3225l;

    /* JADX INFO: renamed from: f */
    public volatile Object f3226f;

    /* JADX INFO: renamed from: g */
    public volatile C1078H1 f3227g;

    /* JADX INFO: renamed from: h */
    public volatile C1207s2 f3228h;

    static {
        AbstractC1154f1 c1203r2;
        try {
            c1203r2 = new C1155f2(AtomicReferenceFieldUpdater.newUpdater(C1207s2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1207s2.class, C1207s2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C1211t2.class, C1207s2.class, "h"), AtomicReferenceFieldUpdater.newUpdater(C1211t2.class, C1078H1.class, "g"), AtomicReferenceFieldUpdater.newUpdater(C1211t2.class, Object.class, "f"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1203r2 = new C1203r2(9);
        }
        Throwable th2 = th;
        f3224k = c1203r2;
        if (th2 != null) {
            f3223j.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f3225l = new Object();
    }

    /* JADX INFO: renamed from: c */
    public static void m2584c(C1211t2 c1211t2) {
        C1207s2 c1207s2;
        C1078H1 c1078h1;
        C1078H1 c1078h12;
        C1078H1 c1078h13;
        do {
            c1207s2 = c1211t2.f3228h;
        } while (!f3224k.mo2497H(c1211t2, c1207s2, C1207s2.f3214c));
        while (true) {
            c1078h1 = null;
            if (c1207s2 == null) {
                break;
            }
            Thread thread = c1207s2.f3215a;
            if (thread != null) {
                c1207s2.f3215a = null;
                LockSupport.unpark(thread);
            }
            c1207s2 = c1207s2.f3216b;
        }
        do {
            c1078h12 = c1211t2.f3227g;
        } while (!f3224k.mo2505z(c1211t2, c1078h12, C1078H1.f3023d));
        while (true) {
            c1078h13 = c1078h1;
            c1078h1 = c1078h12;
            if (c1078h1 == null) {
                break;
            }
            c1078h12 = c1078h1.f3026c;
            c1078h1.f3026c = c1078h13;
        }
        while (c1078h13 != null) {
            Runnable runnable = c1078h13.f3024a;
            C1078H1 c1078h14 = c1078h13.f3026c;
            m2585e(runnable, c1078h13.f3025b);
            c1078h13 = c1078h14;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2585e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f3223j.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Object m2586g(Object obj) throws ExecutionException {
        if (obj instanceof C1127Y0) {
            CancellationException cancellationException = ((C1127Y0) obj).f3102a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C1202r1) {
            throw new ExecutionException(((C1202r1) obj).f3211a);
        }
        if (obj == f3225l) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0
    /* JADX INFO: renamed from: a */
    public final void mo2275a(Runnable runnable, Executor executor) {
        executor.getClass();
        C1078H1 c1078h1 = this.f3227g;
        C1078H1 c1078h12 = C1078H1.f3023d;
        if (c1078h1 != c1078h12) {
            C1078H1 c1078h13 = new C1078H1(runnable, executor);
            do {
                c1078h13.f3026c = c1078h1;
                if (f3224k.mo2505z(this, c1078h1, c1078h13)) {
                    return;
                } else {
                    c1078h1 = this.f3227g;
                }
            } while (c1078h1 != c1078h12);
        }
        m2585e(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public String mo2587b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        Object obj = this.f3226f;
        if (obj != null) {
            return false;
        }
        if (!f3224k.mo2495C(this, obj, f3222i ? new C1127Y0(new CancellationException("Future.cancel() was called.")) : z3 ? C1127Y0.f3100b : C1127Y0.f3101c)) {
            return false;
        }
        m2584c(this);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m2588d(StringBuilder sb) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z3 = true;
                } catch (Throwable th) {
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    /* JADX INFO: renamed from: f */
    public final void m2589f(C1207s2 c1207s2) {
        c1207s2.f3215a = null;
        while (true) {
            C1207s2 c1207s22 = this.f3228h;
            if (c1207s22 != C1207s2.f3214c) {
                C1207s2 c1207s23 = null;
                while (c1207s22 != null) {
                    C1207s2 c1207s24 = c1207s22.f3216b;
                    if (c1207s22.f3215a != null) {
                        c1207s23 = c1207s22;
                    } else if (c1207s23 != null) {
                        c1207s23.f3216b = c1207s24;
                        if (c1207s23.f3215a == null) {
                            break;
                        }
                    } else if (!f3224k.mo2497H(this, c1207s22, c1207s24)) {
                        break;
                    }
                    c1207s22 = c1207s24;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f3226f;
        if (obj2 != null) {
            return m2586g(obj2);
        }
        C1207s2 c1207s2 = this.f3228h;
        C1207s2 c1207s22 = C1207s2.f3214c;
        if (c1207s2 != c1207s22) {
            C1207s2 c1207s23 = new C1207s2();
            do {
                AbstractC1154f1 abstractC1154f1 = f3224k;
                abstractC1154f1.mo2501i(c1207s23, c1207s2);
                if (abstractC1154f1.mo2497H(this, c1207s2, c1207s23)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m2589f(c1207s23);
                            throw new InterruptedException();
                        }
                        obj = this.f3226f;
                    } while (obj == null);
                    return m2586g(obj);
                }
                c1207s2 = this.f3228h;
            } while (c1207s2 != c1207s22);
        }
        return m2586g(this.f3226f);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3226f instanceof C1127Y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3226f != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3226f instanceof C1127Y0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m2588d(sb);
        } else {
            try {
                strConcat = mo2587b();
            } catch (RuntimeException e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                m2588d(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (!Thread.interrupted()) {
            Object obj = this.f3226f;
            if (obj != null) {
                return m2586g(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C1207s2 c1207s2 = this.f3228h;
                C1207s2 c1207s22 = C1207s2.f3214c;
                if (c1207s2 != c1207s22) {
                    C1207s2 c1207s23 = new C1207s2();
                    do {
                        AbstractC1154f1 abstractC1154f1 = f3224k;
                        abstractC1154f1.mo2501i(c1207s23, c1207s2);
                        if (abstractC1154f1.mo2497H(this, c1207s2, c1207s23)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f3226f;
                                    if (obj2 != null) {
                                        return m2586g(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m2589f(c1207s23);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m2589f(c1207s23);
                        } else {
                            c1207s2 = this.f3228h;
                        }
                    } while (c1207s2 != c1207s22);
                }
                return m2586g(this.f3226f);
            }
            while (nanos > 0) {
                Object obj3 = this.f3226f;
                if (obj3 != null) {
                    return m2586g(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j4 = -nanos;
                long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(jConvert);
                boolean z3 = true;
                if (jConvert != 0 && nanos2 <= 1000) {
                    z3 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z3) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z3) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
