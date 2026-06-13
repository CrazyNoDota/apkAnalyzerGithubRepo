package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1074G0 extends C1065D0 implements InterfaceScheduledExecutorServiceC1062C0 {

    /* JADX INFO: renamed from: g */
    public final ScheduledExecutorService f3020g;

    public C1074G0(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f3020g = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j3, TimeUnit timeUnit) {
        RunnableFutureC1089L0 runnableFutureC1089L0 = new RunnableFutureC1089L0(Executors.callable(runnable, null));
        return new ScheduledFutureC1068E0(runnableFutureC1089L0, this.f3020g.schedule(runnableFutureC1089L0, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        RunnableC1071F0 runnableC1071F0 = new RunnableC1071F0(runnable);
        return new ScheduledFutureC1068E0(runnableC1071F0, this.f3020g.scheduleAtFixedRate(runnableC1071F0, j3, j4, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        RunnableC1071F0 runnableC1071F0 = new RunnableC1071F0(runnable);
        return new ScheduledFutureC1068E0(runnableC1071F0, this.f3020g.scheduleWithFixedDelay(runnableC1071F0, j3, j4, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j3, TimeUnit timeUnit) {
        RunnableFutureC1089L0 runnableFutureC1089L0 = new RunnableFutureC1089L0(callable);
        return new ScheduledFutureC1068E0(runnableFutureC1089L0, this.f3020g.schedule(runnableFutureC1089L0, j3, timeUnit));
    }
}
