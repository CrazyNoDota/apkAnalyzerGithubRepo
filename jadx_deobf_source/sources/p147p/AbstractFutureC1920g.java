package p147p;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p091a.AbstractC0872a;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: p.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFutureC1920g implements Future {

    /* JADX INFO: renamed from: i */
    public static final boolean f5338i = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: j */
    public static final Logger f5339j = Logger.getLogger(AbstractFutureC1920g.class.getName());

    /* JADX INFO: renamed from: k */
    public static final AbstractC0872a f5340k;

    /* JADX INFO: renamed from: l */
    public static final Object f5341l;

    /* JADX INFO: renamed from: f */
    public volatile Object f5342f;

    /* JADX INFO: renamed from: g */
    public volatile C1916c f5343g;

    /* JADX INFO: renamed from: h */
    public volatile C1919f f5344h;

    static {
        AbstractC0872a c1918e;
        try {
            c1918e = new C1917d(AtomicReferenceFieldUpdater.newUpdater(C1919f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1919f.class, C1919f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1920g.class, C1919f.class, "h"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1920g.class, C1916c.class, "g"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1920g.class, Object.class, "f"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1918e = new C1918e();
        }
        f5340k = c1918e;
        if (th != null) {
            f5339j.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5341l = new Object();
    }

    /* JADX INFO: renamed from: d */
    public static void m3786d(AbstractFutureC1920g abstractFutureC1920g) {
        C1919f c1919f;
        C1916c c1916c;
        do {
            c1919f = abstractFutureC1920g.f5344h;
        } while (!f5340k.mo1693d(abstractFutureC1920g, c1919f, C1919f.f5335c));
        while (c1919f != null) {
            Thread thread = c1919f.f5336a;
            if (thread != null) {
                c1919f.f5336a = null;
                LockSupport.unpark(thread);
            }
            c1919f = c1919f.f5337b;
        }
        abstractFutureC1920g.mo3790c();
        do {
            c1916c = abstractFutureC1920g.f5343g;
        } while (!f5340k.mo1691b(abstractFutureC1920g, c1916c));
        C1916c c1916c2 = null;
        while (c1916c != null) {
            C1916c c1916c3 = c1916c.f5329a;
            c1916c.f5329a = c1916c2;
            c1916c2 = c1916c;
            c1916c = c1916c3;
        }
        while (c1916c2 != null) {
            c1916c2 = c1916c2.f5329a;
            try {
                throw null;
            } catch (RuntimeException e) {
                f5339j.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m3787e(Object obj) throws ExecutionException {
        if (obj instanceof C1914a) {
            CancellationException cancellationException = ((C1914a) obj).f5326b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C1915b) {
            throw new ExecutionException(((C1915b) obj).f5327a);
        }
        if (obj == f5341l) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m3788f(AbstractFutureC1920g abstractFutureC1920g) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = abstractFutureC1920g.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m3789b(StringBuilder sb) {
        try {
            Object objM3788f = m3788f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objM3788f == this ? "this future" : String.valueOf(objM3788f));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        Object obj = this.f5342f;
        if (obj != null) {
            return false;
        }
        if (!f5340k.mo1692c(this, obj, f5338i ? new C1914a(z3, new CancellationException("Future.cancel() was called.")) : z3 ? C1914a.f5323c : C1914a.f5324d)) {
            return false;
        }
        m3786d(this);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m3791g(C1919f c1919f) {
        c1919f.f5336a = null;
        while (true) {
            C1919f c1919f2 = this.f5344h;
            if (c1919f2 == C1919f.f5335c) {
                return;
            }
            C1919f c1919f3 = null;
            while (c1919f2 != null) {
                C1919f c1919f4 = c1919f2.f5337b;
                if (c1919f2.f5336a != null) {
                    c1919f3 = c1919f2;
                } else if (c1919f3 != null) {
                    c1919f3.f5337b = c1919f4;
                    if (c1919f3.f5336a == null) {
                        break;
                    }
                } else if (!f5340k.mo1693d(this, c1919f2, c1919f4)) {
                    break;
                }
                c1919f2 = c1919f4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5342f;
        if (obj != null) {
            return m3787e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1919f c1919f = this.f5344h;
            C1919f c1919f2 = C1919f.f5335c;
            if (c1919f != c1919f2) {
                C1919f c1919f3 = new C1919f();
                do {
                    AbstractC0872a abstractC0872a = f5340k;
                    abstractC0872a.mo1694n0(c1919f3, c1919f);
                    if (abstractC0872a.mo1693d(this, c1919f, c1919f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m3791g(c1919f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5342f;
                            if (obj2 != null) {
                                return m3787e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m3791g(c1919f3);
                    } else {
                        c1919f = this.f5344h;
                    }
                } while (c1919f != c1919f2);
            }
            return m3787e(this.f5342f);
        }
        while (nanos > 0) {
            Object obj3 = this.f5342f;
            if (obj3 != null) {
                return m3787e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strM3551a = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strM3551a2 = AbstractC1664d0.m3551a(strM3551a, " (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z3 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strM3551a3 = strM3551a2 + jConvert + " " + lowerCase;
                if (z3) {
                    strM3551a3 = AbstractC1664d0.m3551a(strM3551a3, ",");
                }
                strM3551a2 = AbstractC1664d0.m3551a(strM3551a3, " ");
            }
            if (z3) {
                strM3551a2 = strM3551a2 + nanos2 + " nanoseconds ";
            }
            strM3551a = AbstractC1664d0.m3551a(strM3551a2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC1664d0.m3551a(strM3551a, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strM3551a + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5342f instanceof C1914a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5342f != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f5342f instanceof C1914a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m3789b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m3789b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5342f;
            if (obj2 != null) {
                return m3787e(obj2);
            }
            C1919f c1919f = this.f5344h;
            C1919f c1919f2 = C1919f.f5335c;
            if (c1919f != c1919f2) {
                C1919f c1919f3 = new C1919f();
                do {
                    AbstractC0872a abstractC0872a = f5340k;
                    abstractC0872a.mo1694n0(c1919f3, c1919f);
                    if (abstractC0872a.mo1693d(this, c1919f, c1919f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5342f;
                            } else {
                                m3791g(c1919f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m3787e(obj);
                    }
                    c1919f = this.f5344h;
                } while (c1919f != c1919f2);
            }
            return m3787e(this.f5342f);
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: c */
    public void mo3790c() {
    }
}
