package q1;

import b0.n;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p.C0626a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p.g implements ScheduledFuture {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledFuture f5269m;

    public i(h hVar) {
        this.f5269m = hVar.a(new n(this));
    }

    @Override // p.g
    public final void c() {
        ScheduledFuture scheduledFuture = this.f5269m;
        Object obj = this.f5106f;
        scheduledFuture.cancel((obj instanceof C0626a) && ((C0626a) obj).f5090a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f5269m.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f5269m.getDelay(timeUnit);
    }
}
