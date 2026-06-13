package p153q1;

import p096b0.C1021n;
import p147p.AbstractFutureC1920g;

/* JADX INFO: renamed from: q1.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1978e implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5507f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ScheduledExecutorServiceC1980g f5508g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Runnable f5509h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C1021n f5510i;

    public /* synthetic */ RunnableC1978e(ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g, Runnable runnable, C1021n c1021n, int i3) {
        this.f5507f = i3;
        this.f5508g = scheduledExecutorServiceC1980g;
        this.f5509h = runnable;
        this.f5510i = c1021n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5507f) {
            case 0:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g = this.f5508g;
                scheduledExecutorServiceC1980g.getClass();
                final C1021n c1021n = this.f5510i;
                final Runnable runnable = this.f5509h;
                final int i3 = 0;
                scheduledExecutorServiceC1980g.f5514f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i3) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e) {
                                    c1021n.m2207k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e3) {
                                    c1021n.m2207k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                C1021n c1021n2 = c1021n;
                                try {
                                    runnable2.run();
                                    ScheduledFutureC1982i scheduledFutureC1982i = (ScheduledFutureC1982i) c1021n2.f2895f;
                                    scheduledFutureC1982i.getClass();
                                    if (AbstractFutureC1920g.f5340k.mo1692c(scheduledFutureC1982i, null, AbstractFutureC1920g.f5341l)) {
                                        AbstractFutureC1920g.m3786d(scheduledFutureC1982i);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    c1021n2.m2207k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g2 = this.f5508g;
                scheduledExecutorServiceC1980g2.getClass();
                final C1021n c1021n2 = this.f5510i;
                final Runnable runnable2 = this.f5509h;
                final int i4 = 2;
                scheduledExecutorServiceC1980g2.f5514f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    c1021n2.m2207k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e3) {
                                    c1021n2.m2207k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                C1021n c1021n22 = c1021n2;
                                try {
                                    runnable22.run();
                                    ScheduledFutureC1982i scheduledFutureC1982i = (ScheduledFutureC1982i) c1021n22.f2895f;
                                    scheduledFutureC1982i.getClass();
                                    if (AbstractFutureC1920g.f5340k.mo1692c(scheduledFutureC1982i, null, AbstractFutureC1920g.f5341l)) {
                                        AbstractFutureC1920g.m3786d(scheduledFutureC1982i);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    c1021n22.m2207k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g3 = this.f5508g;
                scheduledExecutorServiceC1980g3.getClass();
                final C1021n c1021n3 = this.f5510i;
                final Runnable runnable3 = this.f5509h;
                final int i5 = 1;
                scheduledExecutorServiceC1980g3.f5514f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i5) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e) {
                                    c1021n3.m2207k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e3) {
                                    c1021n3.m2207k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                C1021n c1021n22 = c1021n3;
                                try {
                                    runnable22.run();
                                    ScheduledFutureC1982i scheduledFutureC1982i = (ScheduledFutureC1982i) c1021n22.f2895f;
                                    scheduledFutureC1982i.getClass();
                                    if (AbstractFutureC1920g.f5340k.mo1692c(scheduledFutureC1982i, null, AbstractFutureC1920g.f5341l)) {
                                        AbstractFutureC1920g.m3786d(scheduledFutureC1982i);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    c1021n22.m2207k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
