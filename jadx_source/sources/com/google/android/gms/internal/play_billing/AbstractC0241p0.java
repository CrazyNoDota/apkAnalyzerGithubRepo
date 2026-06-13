package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0241p0 extends M0 implements A0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f3050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0270z0 f3051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC0212f1 f3052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f3053l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f3054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile C0217h0 f3055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile C0238o0 f3056h;

    static {
        boolean z3;
        Throwable th;
        Throwable th2;
        AbstractC0212f1 c0226k0;
        int i3 = 7;
        try {
            z3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z3 = false;
        }
        f3050i = z3;
        f3051j = new C0270z0(AbstractC0241p0.class);
        try {
            c0226k0 = new C0235n0(i3);
            th2 = null;
            th = null;
        } catch (Error | Exception e) {
            try {
                th = null;
                th2 = e;
                c0226k0 = new C0220i0(AtomicReferenceFieldUpdater.newUpdater(C0238o0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0238o0.class, C0238o0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0241p0.class, C0238o0.class, "h"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0241p0.class, C0217h0.class, "g"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0241p0.class, Object.class, "f"));
            } catch (Error | Exception e3) {
                th = e3;
                th2 = e;
                c0226k0 = new C0226k0(i3);
            }
        }
        f3052k = c0226k0;
        if (th != null) {
            C0270z0 c0270z0 = f3051j;
            Logger loggerA = c0270z0.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c0270z0.a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f3053l = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(com.google.android.gms.internal.play_billing.A0 r6) {
        /*
            java.lang.String r0 = "get() did not throw CancellationException, despite reporting isCancelled() == true: "
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.InterfaceC0229l0
            r2 = 0
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.p0 r6 = (com.google.android.gms.internal.play_billing.AbstractC0241p0) r6
            java.lang.Object r6 = r6.f3054f
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.C0208e0
            if (r0 == 0) goto L23
            r0 = r6
            com.google.android.gms.internal.play_billing.e0 r0 = (com.google.android.gms.internal.play_billing.C0208e0) r0
            boolean r1 = r0.f2996a
            if (r1 == 0) goto L23
            java.lang.RuntimeException r6 = r0.f2997b
            if (r6 == 0) goto L21
            com.google.android.gms.internal.play_billing.e0 r0 = new com.google.android.gms.internal.play_billing.e0
            r0.<init>(r2, r6)
            r6 = r0
            goto L23
        L21:
            com.google.android.gms.internal.play_billing.e0 r6 = com.google.android.gms.internal.play_billing.C0208e0.f2995d
        L23:
            java.util.Objects.requireNonNull(r6)
            return r6
        L27:
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.M0
            if (r1 == 0) goto L4c
            r1 = r6
            com.google.android.gms.internal.play_billing.M0 r1 = (com.google.android.gms.internal.play_billing.M0) r1
            com.google.android.gms.internal.play_billing.p0 r1 = (com.google.android.gms.internal.play_billing.AbstractC0241p0) r1
            r1.getClass()
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.InterfaceC0229l0
            if (r3 == 0) goto L42
            java.lang.Object r1 = r1.f3054f
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.C0214g0
            if (r3 == 0) goto L42
            com.google.android.gms.internal.play_billing.g0 r1 = (com.google.android.gms.internal.play_billing.C0214g0) r1
            java.lang.Throwable r1 = r1.f3012a
            goto L43
        L42:
            r1 = 0
        L43:
            if (r1 != 0) goto L46
            goto L4c
        L46:
            com.google.android.gms.internal.play_billing.g0 r6 = new com.google.android.gms.internal.play_billing.g0
            r6.<init>(r1)
            return r6
        L4c:
            boolean r1 = r6.isCancelled()
            boolean r3 = com.google.android.gms.internal.play_billing.AbstractC0241p0.f3050i
            r3 = r3 ^ 1
            r3 = r3 & r1
            if (r3 == 0) goto L5d
            com.google.android.gms.internal.play_billing.e0 r6 = com.google.android.gms.internal.play_billing.C0208e0.f2995d
            java.util.Objects.requireNonNull(r6)
            return r6
        L5d:
            java.lang.Object r3 = f(r6)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            if (r1 == 0) goto L7e
            com.google.android.gms.internal.play_billing.e0 r3 = new com.google.android.gms.internal.play_billing.e0     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            java.lang.String r5 = r0.concat(r5)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            r4.<init>(r5)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            r3.<init>(r2, r4)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
            return r3
        L76:
            r6 = move-exception
            goto L83
        L78:
            r6 = move-exception
            goto L83
        L7a:
            r0 = move-exception
            goto L89
        L7c:
            r3 = move-exception
            goto La6
        L7e:
            if (r3 != 0) goto L82
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.AbstractC0241p0.f3053l     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
        L82:
            return r3
        L83:
            com.google.android.gms.internal.play_billing.g0 r0 = new com.google.android.gms.internal.play_billing.g0
            r0.<init>(r6)
            return r0
        L89:
            if (r1 != 0) goto La0
            com.google.android.gms.internal.play_billing.g0 r1 = new com.google.android.gms.internal.play_billing.g0
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r3 = "get() threw CancellationException, despite reporting isCancelled() == false: "
            java.lang.String r6 = r3.concat(r6)
            r2.<init>(r6, r0)
            r1.<init>(r2)
            return r1
        La0:
            com.google.android.gms.internal.play_billing.e0 r6 = new com.google.android.gms.internal.play_billing.e0
            r6.<init>(r2, r0)
            return r6
        La6:
            if (r1 == 0) goto Lbb
            com.google.android.gms.internal.play_billing.e0 r1 = new com.google.android.gms.internal.play_billing.e0
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = r0.concat(r6)
            r4.<init>(r6, r3)
            r1.<init>(r2, r4)
            return r1
        Lbb:
            com.google.android.gms.internal.play_billing.g0 r6 = new com.google.android.gms.internal.play_billing.g0
            java.lang.Throwable r0 = r3.getCause()
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC0241p0.e(com.google.android.gms.internal.play_billing.A0):java.lang.Object");
    }

    public static Object f(A0 a02) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = a02.get();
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

    public static void h(AbstractC0241p0 abstractC0241p0) {
        C0217h0 c0217h0;
        C0217h0 c0217h02 = null;
        while (true) {
            for (C0238o0 c0238o0Q = f3052k.q(abstractC0241p0); c0238o0Q != null; c0238o0Q = c0238o0Q.f3048b) {
                Thread thread = c0238o0Q.f3047a;
                if (thread != null) {
                    c0238o0Q.f3047a = null;
                    LockSupport.unpark(thread);
                }
            }
            abstractC0241p0.c();
            C0217h0 c0217h03 = c0217h02;
            C0217h0 c0217h0D = f3052k.d(abstractC0241p0);
            C0217h0 c0217h04 = c0217h03;
            while (c0217h0D != null) {
                C0217h0 c0217h05 = c0217h0D.f3019c;
                c0217h0D.f3019c = c0217h04;
                c0217h04 = c0217h0D;
                c0217h0D = c0217h05;
            }
            while (c0217h04 != null) {
                Runnable runnable = c0217h04.f3017a;
                c0217h0 = c0217h04.f3019c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC0223j0) {
                    RunnableC0223j0 runnableC0223j0 = (RunnableC0223j0) runnable;
                    abstractC0241p0 = runnableC0223j0.f3029f;
                    if (abstractC0241p0.f3054f == runnableC0223j0) {
                        if (f3052k.K(abstractC0241p0, runnableC0223j0, e(runnableC0223j0.f3030g))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0217h04.f3018b;
                    Objects.requireNonNull(executor);
                    i(runnable, executor);
                }
                c0217h04 = c0217h0;
            }
            return;
            c0217h02 = c0217h0;
        }
    }

    public static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f3051j.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    public static final Object k(Object obj) throws ExecutionException {
        if (obj instanceof C0208e0) {
            RuntimeException runtimeException = ((C0208e0) obj).f2997b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C0214g0) {
            throw new ExecutionException(((C0214g0) obj).f3012a);
        }
        if (obj == f3053l) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.A0
    public final void a(Runnable runnable, Executor executor) {
        C0217h0 c0217h0;
        C0217h0 c0217h02;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (c0217h0 = this.f3055g) != (c0217h02 = C0217h0.f3016d)) {
            C0217h0 c0217h03 = new C0217h0(runnable, executor);
            do {
                c0217h03.f3019c = c0217h0;
                if (f3052k.G(this, c0217h0, c0217h03)) {
                    return;
                } else {
                    c0217h0 = this.f3055g;
                }
            } while (c0217h0 != c0217h02);
        }
        i(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        C0208e0 c0208e0;
        Object obj = this.f3054f;
        if (!(obj instanceof RunnableC0223j0) && !(obj == null)) {
            return false;
        }
        if (f3050i) {
            c0208e0 = new C0208e0(z3, new CancellationException("Future.cancel() was called."));
        } else {
            c0208e0 = z3 ? C0208e0.f2994c : C0208e0.f2995d;
            Objects.requireNonNull(c0208e0);
        }
        AbstractC0241p0 abstractC0241p0 = this;
        boolean z4 = false;
        while (true) {
            if (f3052k.K(abstractC0241p0, obj, c0208e0)) {
                h(abstractC0241p0);
                if (!(obj instanceof RunnableC0223j0)) {
                    break;
                }
                A0 a02 = ((RunnableC0223j0) obj).f3030g;
                if (!(a02 instanceof InterfaceC0229l0)) {
                    a02.cancel(z3);
                    break;
                }
                abstractC0241p0 = (AbstractC0241p0) a02;
                obj = abstractC0241p0.f3054f;
                if (!(obj == null) && !(obj instanceof RunnableC0223j0)) {
                    break;
                }
                z4 = true;
            } else {
                obj = abstractC0241p0.f3054f;
                if (!(obj instanceof RunnableC0223j0)) {
                    return z4;
                }
            }
        }
        return true;
    }

    public final void d(Throwable th) {
        if (f3052k.K(this, null, new C0214g0(th))) {
            h(this);
        }
    }

    public final void g(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            if (objF == null) {
                sb.append("null");
            } else if (objF == this) {
                sb.append("this future");
            } else {
                sb.append(objF.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objF)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f3054f;
        if ((obj2 != null) && (!(obj2 instanceof RunnableC0223j0))) {
            return k(obj2);
        }
        C0238o0 c0238o0 = this.f3056h;
        C0238o0 c0238o02 = C0238o0.f3046c;
        if (c0238o0 != c0238o02) {
            C0238o0 c0238o03 = new C0238o0();
            do {
                AbstractC0212f1 abstractC0212f1 = f3052k;
                abstractC0212f1.y(c0238o03, c0238o0);
                if (abstractC0212f1.M(this, c0238o0, c0238o03)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            j(c0238o03);
                            throw new InterruptedException();
                        }
                        obj = this.f3054f;
                    } while (!((obj != null) & (!(obj instanceof RunnableC0223j0))));
                    return k(obj);
                }
                c0238o0 = this.f3056h;
            } while (c0238o0 != c0238o02);
        }
        Object obj3 = this.f3054f;
        Objects.requireNonNull(obj3);
        return k(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3054f instanceof C0208e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.f3054f != null) & (!(r0 instanceof RunnableC0223j0));
    }

    public final void j(C0238o0 c0238o0) {
        c0238o0.f3047a = null;
        while (true) {
            C0238o0 c0238o02 = this.f3056h;
            if (c0238o02 != C0238o0.f3046c) {
                C0238o0 c0238o03 = null;
                while (c0238o02 != null) {
                    C0238o0 c0238o04 = c0238o02.f3048b;
                    if (c0238o02.f3047a != null) {
                        c0238o03 = c0238o02;
                    } else if (c0238o03 != null) {
                        c0238o03.f3048b = c0238o04;
                        if (c0238o03.f3047a == null) {
                            break;
                        }
                    } else if (!f3052k.M(this, c0238o02, c0238o04)) {
                        break;
                    }
                    c0238o02 = c0238o04;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC0241p0.toString():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00b4 -> B:36:0x007d). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(long r19, java.util.concurrent.TimeUnit r21) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC0241p0.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
