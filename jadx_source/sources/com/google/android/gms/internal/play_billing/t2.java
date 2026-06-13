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

/* JADX INFO: loaded from: classes.dex */
public class t2 implements A0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f3081i = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Logger f3082j = Logger.getLogger(t2.class.getName());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC0212f1 f3083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f3084l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f3085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile H1 f3086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile s2 f3087h;

    static {
        AbstractC0212f1 r2Var;
        try {
            r2Var = new f2(AtomicReferenceFieldUpdater.newUpdater(s2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(s2.class, s2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(t2.class, s2.class, "h"), AtomicReferenceFieldUpdater.newUpdater(t2.class, H1.class, "g"), AtomicReferenceFieldUpdater.newUpdater(t2.class, Object.class, "f"));
            th = null;
        } catch (Throwable th) {
            th = th;
            r2Var = new r2(9);
        }
        Throwable th2 = th;
        f3083k = r2Var;
        if (th2 != null) {
            f3082j.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f3084l = new Object();
    }

    public static void c(t2 t2Var) {
        s2 s2Var;
        H1 h12;
        H1 h13;
        H1 h14;
        do {
            s2Var = t2Var.f3087h;
        } while (!f3083k.H(t2Var, s2Var, s2.f3073c));
        while (true) {
            h12 = null;
            if (s2Var == null) {
                break;
            }
            Thread thread = s2Var.f3074a;
            if (thread != null) {
                s2Var.f3074a = null;
                LockSupport.unpark(thread);
            }
            s2Var = s2Var.f3075b;
        }
        do {
            h13 = t2Var.f3086g;
        } while (!f3083k.z(t2Var, h13, H1.f2885d));
        while (true) {
            h14 = h12;
            h12 = h13;
            if (h12 == null) {
                break;
            }
            h13 = h12.f2888c;
            h12.f2888c = h14;
        }
        while (h14 != null) {
            Runnable runnable = h14.f2886a;
            H1 h15 = h14.f2888c;
            e(runnable, h14.f2887b);
            h14 = h15;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f3082j.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    public static final Object g(Object obj) throws ExecutionException {
        if (obj instanceof Y0) {
            CancellationException cancellationException = ((Y0) obj).f2961a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C0247r1) {
            throw new ExecutionException(((C0247r1) obj).f3070a);
        }
        if (obj == f3084l) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.A0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        H1 h12 = this.f3086g;
        H1 h13 = H1.f2885d;
        if (h12 != h13) {
            H1 h14 = new H1(runnable, executor);
            do {
                h14.f2888c = h12;
                if (f3083k.z(this, h12, h14)) {
                    return;
                } else {
                    h12 = this.f3086g;
                }
            } while (h12 != h13);
        }
        e(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        Object obj = this.f3085f;
        if (obj != null) {
            return false;
        }
        if (!f3083k.C(this, obj, f3081i ? new Y0(new CancellationException("Future.cancel() was called.")) : z3 ? Y0.f2959b : Y0.f2960c)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void d(StringBuilder sb) {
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

    public final void f(s2 s2Var) {
        s2Var.f3074a = null;
        while (true) {
            s2 s2Var2 = this.f3087h;
            if (s2Var2 != s2.f3073c) {
                s2 s2Var3 = null;
                while (s2Var2 != null) {
                    s2 s2Var4 = s2Var2.f3075b;
                    if (s2Var2.f3074a != null) {
                        s2Var3 = s2Var2;
                    } else if (s2Var3 != null) {
                        s2Var3.f3075b = s2Var4;
                        if (s2Var3.f3074a == null) {
                            break;
                        }
                    } else if (!f3083k.H(this, s2Var2, s2Var4)) {
                        break;
                    }
                    s2Var2 = s2Var4;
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
        Object obj2 = this.f3085f;
        if (obj2 != null) {
            return g(obj2);
        }
        s2 s2Var = this.f3087h;
        s2 s2Var2 = s2.f3073c;
        if (s2Var != s2Var2) {
            s2 s2Var3 = new s2();
            do {
                AbstractC0212f1 abstractC0212f1 = f3083k;
                abstractC0212f1.i(s2Var3, s2Var);
                if (abstractC0212f1.H(this, s2Var, s2Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            f(s2Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f3085f;
                    } while (obj == null);
                    return g(obj);
                }
                s2Var = this.f3087h;
            } while (s2Var != s2Var2);
        }
        return g(this.f3085f);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3085f instanceof Y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3085f != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3085f instanceof Y0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            d(sb);
        } else {
            try {
                strConcat = b();
            } catch (RuntimeException e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                d(sb);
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
            Object obj = this.f3085f;
            if (obj != null) {
                return g(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                s2 s2Var = this.f3087h;
                s2 s2Var2 = s2.f3073c;
                if (s2Var != s2Var2) {
                    s2 s2Var3 = new s2();
                    do {
                        AbstractC0212f1 abstractC0212f1 = f3083k;
                        abstractC0212f1.i(s2Var3, s2Var);
                        if (abstractC0212f1.H(this, s2Var, s2Var3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f3085f;
                                    if (obj2 != null) {
                                        return g(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    f(s2Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(s2Var3);
                        } else {
                            s2Var = this.f3087h;
                        }
                    } while (s2Var != s2Var2);
                }
                return g(this.f3085f);
            }
            while (nanos > 0) {
                Object obj3 = this.f3085f;
                if (obj3 != null) {
                    return g(obj3);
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
