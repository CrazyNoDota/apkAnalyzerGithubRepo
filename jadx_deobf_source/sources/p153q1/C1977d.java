package p153q1;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p096b0.C1021n;

/* JADX INFO: renamed from: q1.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1977d implements InterfaceC1981h {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5501f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ScheduledExecutorServiceC1980g f5502g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Runnable f5503h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f5504i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f5505j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ TimeUnit f5506k;

    public /* synthetic */ C1977d(ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g, Runnable runnable, long j3, long j4, TimeUnit timeUnit, int i3) {
        this.f5501f = i3;
        this.f5502g = scheduledExecutorServiceC1980g;
        this.f5503h = runnable;
        this.f5504i = j3;
        this.f5505j = j4;
        this.f5506k = timeUnit;
    }

    @Override // p153q1.InterfaceC1981h
    /* JADX INFO: renamed from: a */
    public final ScheduledFuture mo3810a(C1021n c1021n) {
        switch (this.f5501f) {
            case 0:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g = this.f5502g;
                scheduledExecutorServiceC1980g.getClass();
                return scheduledExecutorServiceC1980g.f5515g.scheduleAtFixedRate(new RunnableC1978e(scheduledExecutorServiceC1980g, this.f5503h, c1021n, 0), this.f5504i, this.f5505j, this.f5506k);
            default:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g2 = this.f5502g;
                scheduledExecutorServiceC1980g2.getClass();
                return scheduledExecutorServiceC1980g2.f5515g.scheduleWithFixedDelay(new RunnableC1978e(scheduledExecutorServiceC1980g2, this.f5503h, c1021n, 2), this.f5504i, this.f5505j, this.f5506k);
        }
    }
}
