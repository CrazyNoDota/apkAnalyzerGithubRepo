package p153q1;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p096b0.C1021n;
import p147p.AbstractFutureC1920g;
import p147p.C1914a;

/* JADX INFO: renamed from: q1.i */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledFutureC1982i extends AbstractFutureC1920g implements ScheduledFuture {

    /* JADX INFO: renamed from: m */
    public final ScheduledFuture f5516m;

    public ScheduledFutureC1982i(InterfaceC1981h interfaceC1981h) {
        this.f5516m = interfaceC1981h.mo3810a(new C1021n(this));
    }

    @Override // p147p.AbstractFutureC1920g
    /* JADX INFO: renamed from: c */
    public final void mo3790c() {
        ScheduledFuture scheduledFuture = this.f5516m;
        Object obj = this.f5342f;
        scheduledFuture.cancel((obj instanceof C1914a) && ((C1914a) obj).f5325a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f5516m.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f5516m.getDelay(timeUnit);
    }
}
