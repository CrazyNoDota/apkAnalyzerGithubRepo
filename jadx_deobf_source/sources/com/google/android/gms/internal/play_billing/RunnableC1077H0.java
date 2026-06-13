package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.H0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1077H0 implements Runnable {

    /* JADX INFO: renamed from: f */
    public C1083J0 f3022f;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC1056A0 interfaceFutureC1056A0;
        C1157g0 c1157g0;
        C1083J0 c1083j0 = this.f3022f;
        if (c1083j0 == null || (interfaceFutureC1056A0 = c1083j0.f3030m) == null) {
            return;
        }
        this.f3022f = null;
        if (interfaceFutureC1056A0.isDone()) {
            Object obj = c1083j0.f3195f;
            if (obj == null) {
                if (interfaceFutureC1056A0.isDone()) {
                    if (AbstractC1193p0.f3193k.mo2498K(c1083j0, null, AbstractC1193p0.m2541e(interfaceFutureC1056A0))) {
                        AbstractC1193p0.m2543h(c1083j0);
                        return;
                    }
                    return;
                }
                RunnableC1169j0 runnableC1169j0 = new RunnableC1169j0(c1083j0, interfaceFutureC1056A0);
                if (AbstractC1193p0.f3193k.mo2498K(c1083j0, null, runnableC1169j0)) {
                    try {
                        interfaceFutureC1056A0.mo2275a(runnableC1169j0, EnumC1209t0.f3218f);
                        return;
                    } catch (Throwable th) {
                        try {
                            c1157g0 = new C1157g0(th);
                        } catch (Error | Exception unused) {
                            c1157g0 = C1157g0.f3152b;
                        }
                        AbstractC1193p0.f3193k.mo2498K(c1083j0, runnableC1169j0, c1157g0);
                        return;
                    }
                }
                obj = c1083j0.f3195f;
            }
            if (obj instanceof C1149e0) {
                interfaceFutureC1056A0.cancel(((C1149e0) obj).f3137a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c1083j0.f3031n;
            c1083j0.f3031n = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    c1083j0.m2546d(new C1080I0(str));
                    throw th2;
                }
            }
            c1083j0.m2546d(new C1080I0(str + ": " + interfaceFutureC1056A0.toString()));
        } finally {
            interfaceFutureC1056A0.cancel(true);
        }
    }
}
