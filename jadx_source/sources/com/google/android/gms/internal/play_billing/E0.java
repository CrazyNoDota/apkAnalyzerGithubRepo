package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends AbstractC0212f1 implements ScheduledFuture, A0, Future {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0241p0 f2871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture f2872h;

    public E0(AbstractC0241p0 abstractC0241p0, ScheduledFuture scheduledFuture) {
        super(4);
        this.f2871g = abstractC0241p0;
        this.f2872h = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.play_billing.A0
    public final void a(Runnable runnable, Executor executor) {
        this.f2871g.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean zCancel = this.f2871g.cancel(z3);
        if (zCancel) {
            this.f2872h.cancel(z3);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f2872h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f2871g.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f2872h.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2871g.f3054f instanceof C0208e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f2871g.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) {
        return this.f2871g.get(j3, timeUnit);
    }
}
