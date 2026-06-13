package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends D0 implements C0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledExecutorService f2882g;

    public G0(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f2882g = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j3, TimeUnit timeUnit) {
        L0 l0 = new L0(Executors.callable(runnable, null));
        return new E0(l0, this.f2882g.schedule(l0, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        F0 f0 = new F0(runnable);
        return new E0(f0, this.f2882g.scheduleAtFixedRate(f0, j3, j4, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        F0 f0 = new F0(runnable);
        return new E0(f0, this.f2882g.scheduleWithFixedDelay(f0, j3, j4, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j3, TimeUnit timeUnit) {
        L0 l0 = new L0(callable);
        return new E0(l0, this.f2882g.schedule(l0, j3, timeUnit));
    }
}
