package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class H0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J0 f2884f;

    @Override // java.lang.Runnable
    public final void run() {
        A0 a02;
        C0214g0 c0214g0;
        J0 j02 = this.f2884f;
        if (j02 == null || (a02 = j02.f2892m) == null) {
            return;
        }
        this.f2884f = null;
        if (a02.isDone()) {
            Object obj = j02.f3054f;
            if (obj == null) {
                if (a02.isDone()) {
                    if (AbstractC0241p0.f3052k.K(j02, null, AbstractC0241p0.e(a02))) {
                        AbstractC0241p0.h(j02);
                        return;
                    }
                    return;
                }
                RunnableC0223j0 runnableC0223j0 = new RunnableC0223j0(j02, a02);
                if (AbstractC0241p0.f3052k.K(j02, null, runnableC0223j0)) {
                    try {
                        a02.a(runnableC0223j0, EnumC0252t0.f3077f);
                        return;
                    } catch (Throwable th) {
                        try {
                            c0214g0 = new C0214g0(th);
                        } catch (Error | Exception unused) {
                            c0214g0 = C0214g0.f3011b;
                        }
                        AbstractC0241p0.f3052k.K(j02, runnableC0223j0, c0214g0);
                        return;
                    }
                }
                obj = j02.f3054f;
            }
            if (obj instanceof C0208e0) {
                a02.cancel(((C0208e0) obj).f2996a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = j02.f2893n;
            j02.f2893n = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    j02.d(new I0(str));
                    throw th2;
                }
            }
            j02.d(new I0(str + ": " + a02.toString()));
        } finally {
            a02.cancel(true);
        }
    }
}
