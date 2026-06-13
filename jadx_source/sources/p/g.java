package p;

import a.AbstractC0119a;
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
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Future {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f5102i = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Logger f5103j = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC0119a f5104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f5105l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f5106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile C0628c f5107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile f f5108h;

    static {
        AbstractC0119a eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "h"), AtomicReferenceFieldUpdater.newUpdater(g.class, C0628c.class, "g"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "f"));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f5104k = eVar;
        if (th != null) {
            f5103j.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5105l = new Object();
    }

    public static void d(g gVar) {
        f fVar;
        C0628c c0628c;
        do {
            fVar = gVar.f5108h;
        } while (!f5104k.d(gVar, fVar, f.f5099c));
        while (fVar != null) {
            Thread thread = fVar.f5100a;
            if (thread != null) {
                fVar.f5100a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f5101b;
        }
        gVar.c();
        do {
            c0628c = gVar.f5107g;
        } while (!f5104k.b(gVar, c0628c));
        C0628c c0628c2 = null;
        while (c0628c != null) {
            C0628c c0628c3 = c0628c.f5094a;
            c0628c.f5094a = c0628c2;
            c0628c2 = c0628c;
            c0628c = c0628c3;
        }
        while (c0628c2 != null) {
            c0628c2 = c0628c2.f5094a;
            try {
                throw null;
            } catch (RuntimeException e) {
                f5103j.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof C0626a) {
            CancellationException cancellationException = ((C0626a) obj).f5091b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C0627b) {
            throw new ExecutionException(((C0627b) obj).f5092a);
        }
        if (obj == f5105l) {
            return null;
        }
        return obj;
    }

    public static Object f(g gVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = gVar.get();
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

    public final void b(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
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
        Object obj = this.f5106f;
        if (obj != null) {
            return false;
        }
        if (!f5104k.c(this, obj, f5102i ? new C0626a(z3, new CancellationException("Future.cancel() was called.")) : z3 ? C0626a.f5088c : C0626a.f5089d)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void g(f fVar) {
        fVar.f5100a = null;
        while (true) {
            f fVar2 = this.f5108h;
            if (fVar2 == f.f5099c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f5101b;
                if (fVar2.f5100a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f5101b = fVar4;
                    if (fVar3.f5100a == null) {
                        break;
                    }
                } else if (!f5104k.d(this, fVar2, fVar4)) {
                    break;
                }
                fVar2 = fVar4;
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
        Object obj = this.f5106f;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar = this.f5108h;
            f fVar2 = f.f5099c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    AbstractC0119a abstractC0119a = f5104k;
                    abstractC0119a.n0(fVar3, fVar);
                    if (abstractC0119a.d(this, fVar, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5106f;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(fVar3);
                    } else {
                        fVar = this.f5108h;
                    }
                } while (fVar != fVar2);
            }
            return e(this.f5106f);
        }
        while (nanos > 0) {
            Object obj3 = this.f5106f;
            if (obj3 != null) {
                return e(obj3);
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
        String strA = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strA2 = d0.a(strA, " (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z3 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strA3 = strA2 + jConvert + " " + lowerCase;
                if (z3) {
                    strA3 = d0.a(strA3, ",");
                }
                strA2 = d0.a(strA3, " ");
            }
            if (z3) {
                strA2 = strA2 + nanos2 + " nanoseconds ";
            }
            strA = d0.a(strA2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(d0.a(strA, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strA + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5106f instanceof C0626a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5106f != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f5106f instanceof C0626a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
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
                b(sb);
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
            Object obj2 = this.f5106f;
            if (obj2 != null) {
                return e(obj2);
            }
            f fVar = this.f5108h;
            f fVar2 = f.f5099c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    AbstractC0119a abstractC0119a = f5104k;
                    abstractC0119a.n0(fVar3, fVar);
                    if (abstractC0119a.d(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5106f;
                            } else {
                                g(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    fVar = this.f5108h;
                } while (fVar != fVar2);
            }
            return e(this.f5106f);
        }
        throw new InterruptedException();
    }

    public void c() {
    }
}
