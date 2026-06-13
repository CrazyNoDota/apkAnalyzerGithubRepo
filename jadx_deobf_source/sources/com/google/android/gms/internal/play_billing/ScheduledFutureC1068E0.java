package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E0 */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledFutureC1068E0 extends AbstractC1154f1 implements ScheduledFuture, InterfaceFutureC1056A0, Future {

    /* JADX INFO: renamed from: g */
    public final AbstractC1193p0 f3009g;

    /* JADX INFO: renamed from: h */
    public final ScheduledFuture f3010h;

    public ScheduledFutureC1068E0(AbstractC1193p0 abstractC1193p0, ScheduledFuture scheduledFuture) {
        super(4);
        this.f3009g = abstractC1193p0;
        this.f3010h = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0
    /* JADX INFO: renamed from: a */
    public final void mo2275a(Runnable runnable, Executor executor) {
        this.f3009g.mo2275a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean zCancel = this.f3009g.cancel(z3);
        if (zCancel) {
            this.f3010h.cancel(z3);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f3010h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f3009g.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f3010h.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3009g.f3195f instanceof C1149e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3009g.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) {
        return this.f3009g.get(j3, timeUnit);
    }
}
