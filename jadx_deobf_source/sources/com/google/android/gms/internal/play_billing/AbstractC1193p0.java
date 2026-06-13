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

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1193p0 extends AbstractC1092M0 implements InterfaceFutureC1056A0 {

    /* JADX INFO: renamed from: i */
    public static final boolean f3191i;

    /* JADX INFO: renamed from: j */
    public static final C1232z0 f3192j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC1154f1 f3193k;

    /* JADX INFO: renamed from: l */
    public static final Object f3194l;

    /* JADX INFO: renamed from: f */
    public volatile Object f3195f;

    /* JADX INFO: renamed from: g */
    public volatile C1161h0 f3196g;

    /* JADX INFO: renamed from: h */
    public volatile C1189o0 f3197h;

    static {
        boolean z3;
        Throwable th;
        Throwable th2;
        AbstractC1154f1 c1173k0;
        int i3 = 7;
        try {
            z3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z3 = false;
        }
        f3191i = z3;
        f3192j = new C1232z0(AbstractC1193p0.class);
        try {
            c1173k0 = new C1185n0(i3);
            th2 = null;
            th = null;
        } catch (Error | Exception e) {
            try {
                th = null;
                th2 = e;
                c1173k0 = new C1165i0(AtomicReferenceFieldUpdater.newUpdater(C1189o0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1189o0.class, C1189o0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1193p0.class, C1189o0.class, "h"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1193p0.class, C1161h0.class, "g"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1193p0.class, Object.class, "f"));
            } catch (Error | Exception e3) {
                th = e3;
                th2 = e;
                c1173k0 = new C1173k0(i3);
            }
        }
        f3193k = c1173k0;
        if (th != null) {
            C1232z0 c1232z0 = f3192j;
            Logger loggerM2629a = c1232z0.m2629a();
            Level level = Level.SEVERE;
            loggerM2629a.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c1232z0.m2629a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f3194l = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m2541e(com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0 r6) {
        /*
            java.lang.String r0 = "get() did not throw CancellationException, despite reporting isCancelled() == true: "
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.InterfaceC1177l0
            r2 = 0
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.p0 r6 = (com.google.android.gms.internal.play_billing.AbstractC1193p0) r6
            java.lang.Object r6 = r6.f3195f
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.C1149e0
            if (r0 == 0) goto L23
            r0 = r6
            com.google.android.gms.internal.play_billing.e0 r0 = (com.google.android.gms.internal.play_billing.C1149e0) r0
            boolean r1 = r0.f3137a
            if (r1 == 0) goto L23
            java.lang.RuntimeException r6 = r0.f3138b
            if (r6 == 0) goto L21
            com.google.android.gms.internal.play_billing.e0 r0 = new com.google.android.gms.internal.play_billing.e0
            r0.<init>(r2, r6)
            r6 = r0
            goto L23
        L21:
            com.google.android.gms.internal.play_billing.e0 r6 = com.google.android.gms.internal.play_billing.C1149e0.f3136d
        L23:
            java.util.Objects.requireNonNull(r6)
            return r6
        L27:
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.AbstractC1092M0
            if (r1 == 0) goto L4c
            r1 = r6
            com.google.android.gms.internal.play_billing.M0 r1 = (com.google.android.gms.internal.play_billing.AbstractC1092M0) r1
            com.google.android.gms.internal.play_billing.p0 r1 = (com.google.android.gms.internal.play_billing.AbstractC1193p0) r1
            r1.getClass()
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.InterfaceC1177l0
            if (r3 == 0) goto L42
            java.lang.Object r1 = r1.f3195f
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.C1157g0
            if (r3 == 0) goto L42
            com.google.android.gms.internal.play_billing.g0 r1 = (com.google.android.gms.internal.play_billing.C1157g0) r1
            java.lang.Throwable r1 = r1.f3153a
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
            boolean r3 = com.google.android.gms.internal.play_billing.AbstractC1193p0.f3191i
            r3 = r3 ^ 1
            r3 = r3 & r1
            if (r3 == 0) goto L5d
            com.google.android.gms.internal.play_billing.e0 r6 = com.google.android.gms.internal.play_billing.C1149e0.f3136d
            java.util.Objects.requireNonNull(r6)
            return r6
        L5d:
            java.lang.Object r3 = m2542f(r6)     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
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
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.AbstractC1193p0.f3194l     // Catch: java.lang.Error -> L76 java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7a java.util.concurrent.ExecutionException -> L7c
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1193p0.m2541e(com.google.android.gms.internal.play_billing.A0):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public static Object m2542f(InterfaceFutureC1056A0 interfaceFutureC1056A0) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = interfaceFutureC1056A0.get();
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

    /* JADX INFO: renamed from: h */
    public static void m2543h(AbstractC1193p0 abstractC1193p0) {
        C1161h0 c1161h0;
        C1161h0 c1161h02 = null;
        while (true) {
            for (C1189o0 c1189o0Mo2502q = f3193k.mo2502q(abstractC1193p0); c1189o0Mo2502q != null; c1189o0Mo2502q = c1189o0Mo2502q.f3189b) {
                Thread thread = c1189o0Mo2502q.f3188a;
                if (thread != null) {
                    c1189o0Mo2502q.f3188a = null;
                    LockSupport.unpark(thread);
                }
            }
            abstractC1193p0.mo2338c();
            C1161h0 c1161h03 = c1161h02;
            C1161h0 c1161h0Mo2500d = f3193k.mo2500d(abstractC1193p0);
            C1161h0 c1161h04 = c1161h03;
            while (c1161h0Mo2500d != null) {
                C1161h0 c1161h05 = c1161h0Mo2500d.f3160c;
                c1161h0Mo2500d.f3160c = c1161h04;
                c1161h04 = c1161h0Mo2500d;
                c1161h0Mo2500d = c1161h05;
            }
            while (c1161h04 != null) {
                Runnable runnable = c1161h04.f3158a;
                c1161h0 = c1161h04.f3160c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1169j0) {
                    RunnableC1169j0 runnableC1169j0 = (RunnableC1169j0) runnable;
                    abstractC1193p0 = runnableC1169j0.f3170f;
                    if (abstractC1193p0.f3195f == runnableC1169j0) {
                        if (f3193k.mo2498K(abstractC1193p0, runnableC1169j0, m2541e(runnableC1169j0.f3171g))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c1161h04.f3159b;
                    Objects.requireNonNull(executor);
                    m2544i(runnable, executor);
                }
                c1161h04 = c1161h0;
            }
            return;
            c1161h02 = c1161h0;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m2544i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f3192j.m2629a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Object m2545k(Object obj) throws ExecutionException {
        if (obj instanceof C1149e0) {
            RuntimeException runtimeException = ((C1149e0) obj).f3138b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C1157g0) {
            throw new ExecutionException(((C1157g0) obj).f3153a);
        }
        if (obj == f3194l) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0
    /* JADX INFO: renamed from: a */
    public final void mo2275a(Runnable runnable, Executor executor) {
        C1161h0 c1161h0;
        C1161h0 c1161h02;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (c1161h0 = this.f3196g) != (c1161h02 = C1161h0.f3157d)) {
            C1161h0 c1161h03 = new C1161h0(runnable, executor);
            do {
                c1161h03.f3160c = c1161h0;
                if (f3193k.mo2496G(this, c1161h0, c1161h03)) {
                    return;
                } else {
                    c1161h0 = this.f3196g;
                }
            } while (c1161h0 != c1161h02);
        }
        m2544i(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public String mo2295b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: c */
    public void mo2338c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        C1149e0 c1149e0;
        Object obj = this.f3195f;
        if (!(obj instanceof RunnableC1169j0) && !(obj == null)) {
            return false;
        }
        if (f3191i) {
            c1149e0 = new C1149e0(z3, new CancellationException("Future.cancel() was called."));
        } else {
            c1149e0 = z3 ? C1149e0.f3135c : C1149e0.f3136d;
            Objects.requireNonNull(c1149e0);
        }
        AbstractC1193p0 abstractC1193p0 = this;
        boolean z4 = false;
        while (true) {
            if (f3193k.mo2498K(abstractC1193p0, obj, c1149e0)) {
                m2543h(abstractC1193p0);
                if (!(obj instanceof RunnableC1169j0)) {
                    break;
                }
                InterfaceFutureC1056A0 interfaceFutureC1056A0 = ((RunnableC1169j0) obj).f3171g;
                if (!(interfaceFutureC1056A0 instanceof InterfaceC1177l0)) {
                    interfaceFutureC1056A0.cancel(z3);
                    break;
                }
                abstractC1193p0 = (AbstractC1193p0) interfaceFutureC1056A0;
                obj = abstractC1193p0.f3195f;
                if (!(obj == null) && !(obj instanceof RunnableC1169j0)) {
                    break;
                }
                z4 = true;
            } else {
                obj = abstractC1193p0.f3195f;
                if (!(obj instanceof RunnableC1169j0)) {
                    return z4;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m2546d(Throwable th) {
        if (f3193k.mo2498K(this, null, new C1157g0(th))) {
            m2543h(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2547g(StringBuilder sb) {
        try {
            Object objM2542f = m2542f(this);
            sb.append("SUCCESS, result=[");
            if (objM2542f == null) {
                sb.append("null");
            } else if (objM2542f == this) {
                sb.append("this future");
            } else {
                sb.append(objM2542f.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objM2542f)));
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
        Object obj2 = this.f3195f;
        if ((obj2 != null) && (!(obj2 instanceof RunnableC1169j0))) {
            return m2545k(obj2);
        }
        C1189o0 c1189o0 = this.f3197h;
        C1189o0 c1189o02 = C1189o0.f3187c;
        if (c1189o0 != c1189o02) {
            C1189o0 c1189o03 = new C1189o0();
            do {
                AbstractC1154f1 abstractC1154f1 = f3193k;
                abstractC1154f1.mo2504y(c1189o03, c1189o0);
                if (abstractC1154f1.mo2499M(this, c1189o0, c1189o03)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m2548j(c1189o03);
                            throw new InterruptedException();
                        }
                        obj = this.f3195f;
                    } while (!((obj != null) & (!(obj instanceof RunnableC1169j0))));
                    return m2545k(obj);
                }
                c1189o0 = this.f3197h;
            } while (c1189o0 != c1189o02);
        }
        Object obj3 = this.f3195f;
        Objects.requireNonNull(obj3);
        return m2545k(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3195f instanceof C1149e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.f3195f != null) & (!(r0 instanceof RunnableC1169j0));
    }

    /* JADX INFO: renamed from: j */
    public final void m2548j(C1189o0 c1189o0) {
        c1189o0.f3188a = null;
        while (true) {
            C1189o0 c1189o02 = this.f3197h;
            if (c1189o02 != C1189o0.f3187c) {
                C1189o0 c1189o03 = null;
                while (c1189o02 != null) {
                    C1189o0 c1189o04 = c1189o02.f3189b;
                    if (c1189o02.f3188a != null) {
                        c1189o03 = c1189o02;
                    } else if (c1189o03 != null) {
                        c1189o03.f3189b = c1189o04;
                        if (c1189o03.f3188a == null) {
                            break;
                        }
                    } else if (!f3193k.mo2499M(this, c1189o02, c1189o04)) {
                        break;
                    }
                    c1189o02 = c1189o04;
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1193p0.toString():java.lang.String");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1193p0.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
